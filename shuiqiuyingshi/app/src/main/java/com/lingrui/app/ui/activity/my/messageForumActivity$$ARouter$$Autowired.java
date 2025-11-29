package com.lingrui.app.ui.activity.my;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;

/* loaded from: classes6.dex */
public class messageForumActivity$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override // com.alibaba.android.arouter.facade.template.ISyringe
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        messageForumActivity messageforumactivity = (messageForumActivity) obj;
        messageforumactivity.name = messageforumactivity.getIntent().getExtras() == null ? messageforumactivity.name : messageforumactivity.getIntent().getExtras().getString("name", messageforumactivity.name);
    }
}
