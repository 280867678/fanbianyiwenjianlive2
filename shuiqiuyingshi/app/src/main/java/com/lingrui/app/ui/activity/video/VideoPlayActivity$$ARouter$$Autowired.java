package com.lingrui.app.ui.activity.video;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;

/* loaded from: classes6.dex */
public class VideoPlayActivity$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override // com.alibaba.android.arouter.facade.template.ISyringe
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        VideoPlayActivity videoPlayActivity = (VideoPlayActivity) obj;
        videoPlayActivity.continuePosition = videoPlayActivity.getIntent().getIntExtra("continuePosition", videoPlayActivity.continuePosition);
        videoPlayActivity.currentPositionWhenPlaying = videoPlayActivity.getIntent().getIntExtra("currentPositionWhenPlaying", videoPlayActivity.currentPositionWhenPlaying);
        videoPlayActivity.id = videoPlayActivity.getIntent().getIntExtra("id", videoPlayActivity.id);
        videoPlayActivity.typeId = videoPlayActivity.getIntent().getIntExtra("typeId", videoPlayActivity.typeId);
    }
}
