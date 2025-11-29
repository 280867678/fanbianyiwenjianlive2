package tencent.p467o9;

import android.os.Looper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import tencent.p620t7.AbstractC5403a;
import tencent.p620t7.AbstractC5415h;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: Utils.java */
/* renamed from: tencent.o9.q0 */
/* loaded from: classes.dex */
public final class C4077q0 {

    /* renamed from: a */
    public static final ExecutorService f16308a = AnimatorSetCompat.m2348d("awaitEvenIfOnMainThread task continuation executor");

    /* renamed from: a */
    public static <T> T m5384a(AbstractC5415h<T> hVar) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        hVar.mo3376e(f16308a, new AbstractC5403a() { // from class: tencent.o9.g
            @Override // tencent.p620t7.AbstractC5403a
            /* renamed from: a */
            public final Object mo3388a(AbstractC5415h hVar2) {
                countDownLatch.countDown();
                return null;
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } else {
            countDownLatch.await();
        }
        if (hVar.mo3370k()) {
            return hVar.mo3373h();
        }
        if (hVar.mo3372i()) {
            throw new CancellationException("Task is already canceled");
        } else if (hVar.mo3371j()) {
            throw new IllegalStateException(hVar.mo3374g());
        } else {
            throw new TimeoutException();
        }
    }
}
