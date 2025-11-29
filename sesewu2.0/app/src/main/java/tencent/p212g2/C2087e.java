package tencent.p212g2;

import java.io.IOException;

/* compiled from: HttpException.java */
/* renamed from: tencent.g2.e */
/* loaded from: classes.dex */
public final class C2087e extends IOException {
    private static final long serialVersionUID = 1;
    private final int statusCode;

    public C2087e(String str, int i, Throwable th) {
        super(str + ", status code: " + i, th);
        this.statusCode = i;
    }
}
