package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.os.Binder;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

public class PlayService$MyBinder extends Binder implements IBinderService {
    final /* synthetic */ PlayService this$0;

    public PlayService$MyBinder(PlayService playService) {
        this.this$0 = playService;
    }

    public ZZBMediaPlayer getMediaPlayer() {
        return PlayService.access$300(this.this$0);
    }
}
