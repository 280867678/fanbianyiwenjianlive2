package com.xiaomi.push;

import android.content.Context;
import java.io.File;

/* renamed from: com.xiaomi.push.w */
/* loaded from: classes2.dex */
final class C6752w extends AbstractRunnableC6751v {

    /* renamed from: a */
    final /* synthetic */ Runnable f26121a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6752w(Context context, File file, Runnable runnable) {
        super(context, file, null);
        this.f26121a = runnable;
    }

    @Override // com.xiaomi.push.AbstractRunnableC6751v
    /* renamed from: a */
    protected void mo409a(Context context) {
        Runnable runnable = this.f26121a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
