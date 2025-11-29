package org.jetbrains.anko;

import kotlin.e;
import kotlin.jvm.internal.Lambda;

/* compiled from: Async.kt */
/* loaded from: classes2.dex */
final class AsyncKt$doAsync$1 extends Lambda implements vt<e> {
    final /* synthetic */ a $context;
    final /* synthetic */ wt $exceptionHandler;
    final /* synthetic */ wt $task;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncKt$doAsync$1(wt wtVar, a aVar, wt wtVar2) {
        super(0);
        this.$task = wtVar;
        this.$context = aVar;
        this.$exceptionHandler = wtVar2;
    }

    @Override // defpackage.vt
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        try {
            e eVar = (e) this.$task.invoke(this.$context);
        } catch (Throwable th) {
            wt wtVar = this.$exceptionHandler;
            if ((wtVar != null ? (e) wtVar.invoke(th) : null) == null) {
                e eVar2 = e.a;
            }
        }
    }
}
