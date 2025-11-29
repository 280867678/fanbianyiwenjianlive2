package defpackage;

import kotlin.jvm.internal.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Sequences.kt */
/* renamed from: qu  reason: default package */
/* loaded from: classes2.dex */
public class qu extends pu {
    public static <T> mu<T> a(vt<? extends T> vtVar, wt<? super T, ? extends T> wtVar) {
        h.b(vtVar, "seedFunction");
        h.b(wtVar, "nextFunction");
        return new lu(vtVar, wtVar);
    }
}
