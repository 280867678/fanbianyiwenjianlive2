package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.AppealInfoEntity;

/* loaded from: classes4.dex */
public interface IAppealInfoView extends BaseView {
    void onCancelAppealFailure();

    void onCancelAppealSuccess();

    void onGetAppealInfoFailure(int i, String str);

    void onGetAppealInfoSuccess(AppealInfoEntity appealInfoEntity);
}
