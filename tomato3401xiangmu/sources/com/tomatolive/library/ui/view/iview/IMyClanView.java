package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.MyClanEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IMyClanView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MyClanEntity> list, boolean z, boolean z2);
}
