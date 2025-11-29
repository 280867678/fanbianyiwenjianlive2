package org.jetbrains.anko;

import kotlin.e;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;

/* compiled from: Async.kt */
/* loaded from: classes2.dex */
final class AsyncKt$crashLogger$1 extends Lambda implements wt<Throwable, e> {
    public static final AsyncKt$crashLogger$1 INSTANCE = new AsyncKt$crashLogger$1();

    AsyncKt$crashLogger$1() {
        super(1);
    }

    @Override // defpackage.wt
    public /* bridge */ /* synthetic */ e invoke(Throwable th) {
        invoke2(th);
        return e.a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        h.b(th, "throwable");
        th.printStackTrace();
    }
}
