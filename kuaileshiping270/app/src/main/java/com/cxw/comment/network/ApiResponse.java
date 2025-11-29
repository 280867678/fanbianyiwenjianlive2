package com.cxw.comment.network;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class ApiResponse<T> {
    public final int code;
    public final T data;
    public final String msg;

    public ApiResponse(T t, int i, String str) {
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        this.data = t;
        this.code = i;
        this.msg = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiResponse copy$default(ApiResponse apiResponse, Object obj, int i, String str, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = apiResponse.data;
        }
        if ((i2 & 2) != 0) {
            i = apiResponse.code;
        }
        if ((i2 & 4) != 0) {
            str = apiResponse.msg;
        }
        return apiResponse.copy(obj, i, str);
    }

    public final T component1() {
        return this.data;
    }

    public final int component2() {
        return this.code;
    }

    public final String component3() {
        return this.msg;
    }

    public final ApiResponse<T> copy(T t, int i, String str) {
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        return new ApiResponse<>(t, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiResponse)) {
            return false;
        }
        ApiResponse apiResponse = (ApiResponse) obj;
        return C1907tw.OooO00o(this.data, apiResponse.data) && this.code == apiResponse.code && C1907tw.OooO00o(this.msg, apiResponse.msg);
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        T t = this.data;
        int i = 0;
        int hashCode = (((t != null ? t.hashCode() : 0) * 31) + this.code) * 31;
        String str = this.msg;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final boolean isSuccess() {
        int i = this.code;
        return i == 0 || i == 1 || i == 200;
    }

    public String toString() {
        return "ApiResponse(data=" + this.data + ", code=" + this.code + ", msg=" + this.msg + ")";
    }
}
