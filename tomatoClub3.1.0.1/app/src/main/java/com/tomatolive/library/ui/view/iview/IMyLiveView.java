package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.MyLiveEntity;

/* loaded from: classes2.dex */
public interface IMyLiveView extends BaseView {
    void onAnchorAuthSuccess(AnchorEntity anchorEntity);

    void onDataSuccess(MyLiveEntity myLiveEntity);

    void onUserGradeSuccess(AnchorEntity anchorEntity);
}
