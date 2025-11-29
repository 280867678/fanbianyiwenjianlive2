package com.xiaomi.push;

import android.content.Context;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.ji */
/* loaded from: classes3.dex */
public final class C17081ji extends AbstractRunnableC17078jg {

    /* renamed from: a */
    final /* synthetic */ Runnable f54426a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17081ji(Context context, File file, Runnable runnable) {
        super(context, file, null);
        this.f54426a = runnable;
    }

    @Override // com.xiaomi.push.AbstractRunnableC17078jg
    /* renamed from: a */
    protected void mo19628a(Context context) {
        Runnable runnable = this.f54426a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
