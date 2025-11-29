package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MLBlacklistEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IMLBlacklistView */
/* loaded from: classes11.dex */
public interface IMLBlacklistView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MLBlacklistEntity> list, boolean z, boolean z2);

    void onMoveBlacklistSuccess(int i);
}
