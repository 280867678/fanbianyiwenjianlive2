package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LiveEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IHomeSortView */
/* loaded from: classes11.dex */
public interface IHomeSortView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2);
}
