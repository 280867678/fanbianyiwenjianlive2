package i.c.k;

import i.c.c;
import i.c.f;

/* compiled from: LocationAwareLogger.java */
/* loaded from: classes.dex */
public interface a extends c {
    public static final int DEBUG_INT = 10;
    public static final int ERROR_INT = 40;
    public static final int INFO_INT = 20;
    public static final int TRACE_INT = 0;
    public static final int WARN_INT = 30;

    void a(f fVar, String str, int i2, String str2, Object[] objArr, Throwable th);
}
