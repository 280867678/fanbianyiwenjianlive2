package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;

/* loaded from: classes4.dex */
public interface ICarMallDetailView extends BaseView {
    void onBuyCarFail(int i);

    void onBuyCarSuccess(String str, String str2);

    void onUserOverFail();

    void onUserOverSuccess(String str);
}
