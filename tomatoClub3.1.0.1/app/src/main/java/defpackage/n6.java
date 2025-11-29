package defpackage;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: n6  reason: default package */
/* loaded from: classes.dex */
public class n6 implements ThreadFactory {
    /* JADX INFO: Access modifiers changed from: package-private */
    public n6(m6 m6Var) {
        new AtomicInteger();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        return new Thread(runnable);
    }
}
