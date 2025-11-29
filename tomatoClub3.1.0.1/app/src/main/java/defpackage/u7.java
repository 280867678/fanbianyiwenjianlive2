package defpackage;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: u7  reason: default package */
/* loaded from: classes.dex */
public class u7 implements ThreadFactory {
    /* JADX INFO: Access modifiers changed from: package-private */
    public u7(t7 t7Var) {
        new AtomicInteger();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NonNull Runnable runnable) {
        return new Thread(runnable);
    }
}
