package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MyCarEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IMyCarView */
/* loaded from: classes11.dex */
public interface IMyCarView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MyCarEntity> list, boolean z, boolean z2);

    void onUseCarFail();

    void onUseCarSuccess(MyCarEntity myCarEntity);
}
