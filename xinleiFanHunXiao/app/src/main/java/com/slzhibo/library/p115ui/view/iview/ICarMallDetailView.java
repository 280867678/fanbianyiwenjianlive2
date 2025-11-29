package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;

/* renamed from: com.slzhibo.library.ui.view.iview.ICarMallDetailView */
/* loaded from: classes11.dex */
public interface ICarMallDetailView extends BaseView {
    void onBuyCarFail(int i);

    void onBuyCarSuccess(String str, String str2);

    void onUserOverFail();

    void onUserOverSuccess(String str);
}
