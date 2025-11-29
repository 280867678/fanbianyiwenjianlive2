package com.one.tomato.mvp.ui.circle.impl;

import com.one.tomato.entity.db.CircleDiscoverListBean;
import com.one.tomato.mvp.base.view.IBaseView;
import java.util.ArrayList;

/* compiled from: ICircleTabContract.kt */
/* loaded from: classes3.dex */
public interface ICircleTabContract$ICircleView extends IBaseView {
    void handlerCircleDiscover(ArrayList<CircleDiscoverListBean> arrayList);

    void handlerCircleFllowSuccess(int i);
}
