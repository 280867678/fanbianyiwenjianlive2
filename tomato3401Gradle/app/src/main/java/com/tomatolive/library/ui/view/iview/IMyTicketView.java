package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.MyTicketEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IMyTicketView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MyTicketEntity> list, boolean z, boolean z2);
}
