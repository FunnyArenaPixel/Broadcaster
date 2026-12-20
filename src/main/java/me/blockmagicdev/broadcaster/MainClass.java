package me.blockmagicdev.broadcaster;

import cn.nukkit.plugin.PluginBase;
import me.blockmagicdev.broadcaster.provider.Provider;
import me.blockmagicdev.broadcaster.task.BroadcastScheduler;

public class MainClass extends PluginBase {

    protected Provider provider;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        this.provider = new Provider(this);
        this.provider.initConfig();
        Integer interval = this.getProvider().getMessageInterval();
        int seconds = (interval != null && interval > 0) ? interval : 60;
        this.getServer().getScheduler().scheduleRepeatingTask(this, new BroadcastScheduler(this), 20 * seconds, false);
    }

    public Provider getProvider(){
        return this.provider;
    }
}
