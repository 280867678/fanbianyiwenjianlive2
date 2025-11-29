package com.one.tomato.mvp.ui.circle.impl;

import com.one.tomato.entity.CircleCategory;
import com.one.tomato.entity.db.CircleAllBean;
import com.one.tomato.mvp.base.view.IBaseView;
import java.util.ArrayList;

/* compiled from: ICircleAllContact.kt */
/* loaded from: classes3.dex */
public interface ICircleAllContact$ICircleAllView extends IBaseView {
    void handlerCategoryCircleAllError();

    void handlerCategoryCircleAllSucess(ArrayList<CircleCategory> arrayList);

    void handlerCircleAll(ArrayList<CircleAllBean> arrayList);

    void handlerCircleFllowSuccess(int i);
}
