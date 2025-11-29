package com.crashlytics.android.core;

import android.os.Process;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.IdManager;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.crashlytics.android.core.f */
/* loaded from: classes2.dex */
class C4231f {

    /* renamed from: a */
    private static final AtomicLong f12369a = new AtomicLong(0);

    /* renamed from: b */
    private static String f12370b;

    public C4231f(IdManager idManager) {
        byte[] bArr = new byte[10];
        m56463a(bArr);
        m56461b(bArr);
        m56460c(bArr);
        String a = CommonUtils.m17902a(idManager.m17860b());
        String a2 = CommonUtils.m17898a(bArr);
        f12370b = String.format(Locale.US, "%s-%s-%s-%s", a2.substring(0, 12), a2.substring(12, 16), a2.subSequence(16, 20), a.substring(0, 12)).toUpperCase(Locale.US);
    }

    /* renamed from: a */
    private void m56463a(byte[] bArr) {
        long time = new Date().getTime();
        byte[] a = m56464a(time / 1000);
        bArr[0] = a[0];
        bArr[1] = a[1];
        bArr[2] = a[2];
        bArr[3] = a[3];
        byte[] b = m56462b(time % 1000);
        bArr[4] = b[0];
        bArr[5] = b[1];
    }

    /* renamed from: b */
    private void m56461b(byte[] bArr) {
        byte[] b = m56462b(f12369a.incrementAndGet());
        bArr[6] = b[0];
        bArr[7] = b[1];
    }

    /* renamed from: c */
    private void m56460c(byte[] bArr) {
        byte[] b = m56462b(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = b[0];
        bArr[9] = b[1];
    }

    /* renamed from: a */
    private static byte[] m56464a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) j);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    /* renamed from: b */
    private static byte[] m56462b(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) j);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    public String toString() {
        return f12370b;
    }
}
