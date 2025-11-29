package d.b.a.q;

import a.b.a.h0;
import java.io.IOException;

/* compiled from: HttpException.java */
/* loaded from: classes.dex */
public final class e extends IOException {
    public static final int UNKNOWN = -1;

    /* renamed from: b  reason: collision with root package name */
    private static final long f6407b = 1;

    /* renamed from: a  reason: collision with root package name */
    private final int f6408a;

    public e(int i2) {
        this("Http request failed with status code: " + i2, i2);
    }

    public int a() {
        return this.f6408a;
    }

    public e(String str) {
        this(str, -1);
    }

    public e(String str, int i2) {
        this(str, i2, null);
    }

    public e(String str, int i2, @h0 Throwable th) {
        super(str, th);
        this.f6408a = i2;
    }
}
