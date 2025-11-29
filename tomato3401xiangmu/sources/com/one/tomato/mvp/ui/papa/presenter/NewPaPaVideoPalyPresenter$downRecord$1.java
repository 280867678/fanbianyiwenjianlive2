package com.one.tomato.mvp.ui.papa.presenter;

import com.one.tomato.entity.BaseResponse;
import com.one.tomato.utils.LogUtil;
import io.reactivex.functions.Consumer;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NewPaPaVideoPalyPresenter.kt */
/* loaded from: classes3.dex */
public final class NewPaPaVideoPalyPresenter$downRecord$1<T> implements Consumer<BaseResponse<Object>> {
    public static final NewPaPaVideoPalyPresenter$downRecord$1 INSTANCE = new NewPaPaVideoPalyPresenter$downRecord$1();

    NewPaPaVideoPalyPresenter$downRecord$1() {
    }

    public final void accept(BaseResponse<Object> baseResponse) {
        LogUtil.d("yan", "下載紀錄上報");
    }
}
