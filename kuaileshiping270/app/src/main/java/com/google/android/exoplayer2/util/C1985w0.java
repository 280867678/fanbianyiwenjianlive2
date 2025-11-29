package com.google.android.exoplayer2.util;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.MutableLiveData;
import com.cxw.comment.network.ApiResponse;

/* renamed from: com.google.android.exoplayer2.util.w0 */
/* loaded from: classes3.dex */
public final class C1985w0 {
    public static final <T> void OooO00o(MutableLiveData<AbstractC1948v0<T>> mutableLiveData, int i, String str) {
        C1907tw.OooO0o0(mutableLiveData, "$this$paresAppException");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        mutableLiveData.setValue(AbstractC1948v0.OooO00o.OooO00o(new C2057y(i, str)));
    }

    public static final <T> void OooO0O0(MutableLiveData<AbstractC1948v0<T>> mutableLiveData, Throwable th) {
        C1907tw.OooO0o0(mutableLiveData, "$this$paresException");
        C1907tw.OooO0o0(th, "e");
        mutableLiveData.setValue(AbstractC1948v0.OooO00o.OooO00o(C1197a0.OooO00o.OooO00o(th)));
    }

    public static final <T> void OooO0OO(MutableLiveData<AbstractC1948v0<T>> mutableLiveData, ApiResponse<T> apiResponse) {
        C1907tw.OooO0o0(mutableLiveData, "$this$paresResult");
        C1907tw.OooO0o0(apiResponse, "result");
        mutableLiveData.setValue(apiResponse.isSuccess() ? AbstractC1948v0.OooO00o.OooO0OO(apiResponse.getData()) : AbstractC1948v0.OooO00o.OooO00o(new C2057y(apiResponse.getCode(), apiResponse.getMsg())));
    }

    public static final <T> void OooO0Oo(MutableLiveData<AbstractC1948v0<T>> mutableLiveData, T t) {
        C1907tw.OooO0o0(mutableLiveData, "$this$paresResult");
        mutableLiveData.setValue(AbstractC1948v0.OooO00o.OooO0OO(t));
    }
}
