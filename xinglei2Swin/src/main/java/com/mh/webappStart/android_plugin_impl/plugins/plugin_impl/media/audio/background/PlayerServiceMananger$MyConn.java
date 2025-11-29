package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.gen.mh.webapps.utils.Logger;

class PlayerServiceMananger$MyConn implements ServiceConnection {
    final /* synthetic */ PlayerServiceMananger this$0;

    private PlayerServiceMananger$MyConn(PlayerServiceMananger playerServiceMananger) {
        this.this$0 = playerServiceMananger;
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Logger.i("PlayerServiceMananger", "绑定后台播放服务成功");
        PlayerServiceMananger.access$102(this.this$0, (IBinderService) iBinder);
        if (PlayerServiceMananger.access$200(this.this$0) != null) {
            PlayerServiceMananger.access$200(this.this$0).onServiceCreated();
        }
        PlayerServiceMananger.access$302(this.this$0, true);
    }

    public void onServiceDisconnected(ComponentName componentName) {
        Logger.i("PlayerServiceMananger", "绑定后台播放服务失败");
        PlayerServiceMananger.access$302(this.this$0, false);
    }
}
