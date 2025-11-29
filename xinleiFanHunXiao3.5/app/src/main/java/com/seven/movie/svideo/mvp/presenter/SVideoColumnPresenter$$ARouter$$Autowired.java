package com.seven.movie.svideo.mvp.presenter;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.p069ad.service.ADBizService;

/* loaded from: classes4.dex */
public class SVideoColumnPresenter$$ARouter$$Autowired implements ISyringe {
    private SerializationService serializationService;

    @Override // com.alibaba.android.arouter.facade.template.ISyringe
    public void inject(Object obj) {
        this.serializationService = (SerializationService) ARouter.getInstance().navigation(SerializationService.class);
        ((SVideoColumnPresenter) obj).mADService = (ADBizService) ARouter.getInstance().build(RouterHub.ADComponent.FETCH_AD_SERVICE).navigation();
    }
}
