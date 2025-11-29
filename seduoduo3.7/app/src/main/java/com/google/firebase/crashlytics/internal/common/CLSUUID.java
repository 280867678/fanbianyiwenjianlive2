package com.google.firebase.crashlytics.internal.common;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public class CLSUUID {

    /* renamed from: a */
    public static final AtomicLong f26870a = new AtomicLong(0);

    /* renamed from: b */
    public static String f26871b;

    public CLSUUID(IdManager idManager) {
        byte[] bArr = new byte[10];
        m16490c(bArr);
        m16491b(bArr);
        m16493a(bArr);
        String c = CommonUtils.m16463c(idManager.mo16271a());
        String a = CommonUtils.m16473a(bArr);
        f26871b = String.format(Locale.US, "%s-%s-%s-%s", a.substring(0, 12), a.substring(12, 16), a.subSequence(16, 20), c.substring(0, 12)).toUpperCase(Locale.US);
    }

    /* renamed from: a */
    public final void m16493a(byte[] bArr) {
        byte[] b = m16492b(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = b[0];
        bArr[9] = b[1];
    }

    /* renamed from: b */
    public final void m16491b(byte[] bArr) {
        byte[] b = m16492b(f26870a.incrementAndGet());
        bArr[6] = b[0];
        bArr[7] = b[1];
    }

    /* renamed from: c */
    public final void m16490c(byte[] bArr) {
        long time = new Date().getTime();
        byte[] a = m16494a(time / 1000);
        bArr[0] = a[0];
        bArr[1] = a[1];
        bArr[2] = a[2];
        bArr[3] = a[3];
        byte[] b = m16492b(time % 1000);
        bArr[4] = b[0];
        bArr[5] = b[1];
    }

    public String toString() {
        return f26871b;
    }

    /* renamed from: b */
    public static byte[] m16492b(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) j);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    /* renamed from: a */
    public static byte[] m16494a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) j);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }
}
