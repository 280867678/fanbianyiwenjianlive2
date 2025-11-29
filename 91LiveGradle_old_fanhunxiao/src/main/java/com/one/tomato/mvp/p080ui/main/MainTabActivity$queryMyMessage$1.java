package com.one.tomato.mvp.p080ui.main;

import android.view.View;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity$queryMyMessage$1 */
/* compiled from: MainTabActivity.kt */
public final class MainTabActivity$queryMyMessage$1 extends ApiDisposableObserver<String> {
    final /* synthetic */ MainTabActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    MainTabActivity$queryMyMessage$1(MainTabActivity mainTabActivity) {
        this.this$0 = mainTabActivity;
    }

    public void onResult(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("1");
            int i2 = jSONObject.getInt("2");
            int i3 = jSONObject.getInt("4");
            int i4 = jSONObject.getInt("6");
            int i5 = jSONObject.getInt("8");
            int i6 = jSONObject.getInt("9");
            int i7 = i + i2 + i3 + i4 + i5 + i6 + jSONObject.getInt("10") + jSONObject.getInt("3");
            if (i7 != 0) {
                BaseApplication.setIsMyMessageHave(i7);
                View _$_findCachedViewById = this.this$0._$_findCachedViewById(R$id.main_red_point);
                Intrinsics.checkExpressionValueIsNotNull(_$_findCachedViewById, "main_red_point");
                _$_findCachedViewById.setVisibility(0);
            }
        } catch (Exception unused) {
        }
    }
}
