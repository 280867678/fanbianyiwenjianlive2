package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MyNobilityEntity;

/* renamed from: com.slzhibo.library.ui.view.iview.INobilityPrivilegeView */
/* loaded from: classes6.dex */
public interface INobilityPrivilegeView extends BaseView {
    void onDataFail();

    void onDataSuccess(MyNobilityEntity myNobilityEntity);

    void onEnterHideFail(String str);

    void onEnterHideSuccess(boolean z);
}
