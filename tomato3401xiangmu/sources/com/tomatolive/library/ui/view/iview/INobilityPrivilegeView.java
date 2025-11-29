package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.MyNobilityEntity;

/* loaded from: classes4.dex */
public interface INobilityPrivilegeView extends BaseView {
    void onDataFail();

    void onDataSuccess(MyNobilityEntity myNobilityEntity);

    void onEnterHideFail(String str);

    void onEnterHideSuccess(boolean z);
}
