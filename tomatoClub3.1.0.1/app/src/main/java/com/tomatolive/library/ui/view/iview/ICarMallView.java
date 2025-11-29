package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.CarEntity;
import com.tomatolive.library.model.CarHistoryRecordEntity;
import java.util.List;

/* loaded from: classes2.dex */
public interface ICarMallView extends BaseView {
    void onBuyCarSuccess();

    void onDataListFail(boolean z);

    void onDataListSuccess(List<CarEntity> list, boolean z, boolean z2);

    void onGetCarPurchaseCarouselRecordFail();

    void onGetCarPurchaseCarouselRecordSuccess(List<CarHistoryRecordEntity> list);
}
