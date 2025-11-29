package com.lingrui.app.ui.activity.video;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public class ScreenActivity$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override // com.alibaba.android.arouter.facade.template.ISyringe
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        ScreenActivity screenActivity = (ScreenActivity) obj;
        screenActivity.url = screenActivity.getIntent().getExtras() == null ? screenActivity.url : screenActivity.getIntent().getExtras().getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, screenActivity.url);
        screenActivity.friendlyName = screenActivity.getIntent().getExtras() == null ? screenActivity.friendlyName : screenActivity.getIntent().getExtras().getString("friendlyName", screenActivity.friendlyName);
        screenActivity.name = screenActivity.getIntent().getExtras() == null ? screenActivity.name : screenActivity.getIntent().getExtras().getString("name", screenActivity.name);
        screenActivity.id = screenActivity.getIntent().getIntExtra("id", screenActivity.id);
    }
}
