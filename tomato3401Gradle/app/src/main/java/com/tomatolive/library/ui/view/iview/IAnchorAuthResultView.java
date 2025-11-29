package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.LiveHelperAppConfigEntity;

/* loaded from: classes4.dex */
public interface IAnchorAuthResultView extends BaseView {
    void onAnchorAuthSuccess(AnchorEntity anchorEntity);

    void onCustomerServiceFail();

    void onCustomerServiceSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity);

    void onLiveListFail();
}
