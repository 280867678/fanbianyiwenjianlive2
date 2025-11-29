package com;

import java.io.IOException;

/* compiled from: ۖۢۖۖۖۢۖۖۖۢۖۢۢۢۢۢۖۖۖۖۖۖۖۖۢۢۖۢۢۢ */
/* renamed from: com.gn */
/* loaded from: classes6.dex */
public final class C5906gn extends IOException {
    public static final int UNKNOWN = -1;
    public static final long serialVersionUID = 1;
    public final int statusCode;

    public C5906gn(int i) {
        this("Http request failed with status code: " + i, i);
    }

    public C5906gn(String str) {
        this(str, -1);
    }

    public C5906gn(String str, int i) {
        this(str, i, null);
    }

    public C5906gn(String str, int i, Throwable th) {
        super(str, th);
        this.statusCode = i;
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
