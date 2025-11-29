package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;

/* renamed from: com.slzhibo.library.ui.view.iview.IAnchorAuthResultView */
/* loaded from: classes11.dex */
public interface IAnchorAuthResultView extends BaseView {
    void onAnchorAuthSuccess(AnchorEntity anchorEntity);

    void onCustomerServiceFail();

    void onCustomerServiceSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity);

    void onLiveListFail();
}
