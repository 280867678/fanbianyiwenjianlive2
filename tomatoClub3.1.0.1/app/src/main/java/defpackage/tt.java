package defpackage;

import kotlin.jvm.internal.h;

/* compiled from: JDK7PlatformImplementations.kt */
/* renamed from: tt  reason: default package */
/* loaded from: classes2.dex */
public class tt extends qt {
    @Override // defpackage.qt
    public void a(Throwable th, Throwable th2) {
        h.b(th, "cause");
        h.b(th2, "exception");
        th.addSuppressed(th2);
    }
}
