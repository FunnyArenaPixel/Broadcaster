package me.blockmagicdev.broadcaster.task;

import cn.nukkit.Server;
import cn.nukkit.command.CommandSender;
import cn.nukkit.scheduler.Task;
import me.blockmagicdev.broadcaster.MainClass;
import me.blockmagicdev.broadcaster.provider.Provider;

import java.util.HashSet;
import java.util.Set;

public class BroadcastScheduler extends Task{

    protected MainClass plugin;

    private final Set<CommandSender> recipients = new HashSet<>();

    private int messagesSize = -1;

    public BroadcastScheduler(MainClass plugin)
    {
        this.plugin = plugin;
    }

    @Override
    public void onRun(int i) {
        if (Provider.MESSAGE_LIST == null || Provider.MESSAGE_LIST.isEmpty()) {
            return;
        }
        messagesSize = (messagesSize + 1) % Provider.MESSAGE_LIST.size();
        String prefix = this.plugin.getProvider().getPrefix();
        String message = (prefix != null ? prefix : "") + Provider.MESSAGE_LIST.get(messagesSize);
        Server.getInstance().broadcastMessage(message);
    }
}
