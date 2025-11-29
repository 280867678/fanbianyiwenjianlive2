package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LiveEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IWatchRecordView */
/* loaded from: classes11.dex */
public interface IWatchRecordView extends BaseView {
    void onDataListFail();

    void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2);

    void onDeleteAllSuccess();

    void onDeleteSuccess(int i);
}
