package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class zzakh implements Runnable {
    public zzakh() {
    }

    public /* synthetic */ zzakh(zzakg zzakgVar) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        try {
            zzaki.zzc(MessageDigest.getInstance("MD5"));
            countDownLatch = zzaki.zzb;
        } catch (NoSuchAlgorithmException unused) {
            countDownLatch = zzaki.zzb;
        } catch (Throwable th) {
            zzaki.zzb.countDown();
            throw th;
        }
        countDownLatch.countDown();
    }
}
