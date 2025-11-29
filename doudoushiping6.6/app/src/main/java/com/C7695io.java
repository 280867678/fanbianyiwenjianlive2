package com;

import java.io.IOException;

/* compiled from: ۖۢۢۖۢۢۖۖۖۖۢۖۖۢۖۢۖۢۖۖۢۢۖۢۖۖۖۖۢۖ */
/* renamed from: com.io */
/* loaded from: classes6.dex */
public final class C7695io extends IOException {
    public static final long serialVersionUID = 1;

    public C7695io(String str) {
        super(str);
    }

    public C7695io(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public C7695io(Throwable th) {
        initCause(th);
    }
}
