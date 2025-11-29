package tencent.p467o9;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: tencent.o9.k */
/* loaded from: classes.dex */
public class CLSUUID {

    /* renamed from: a */
    public static final AtomicLong f16270a = new AtomicLong(0);

    /* renamed from: b */
    public static String f16271b;

    public CLSUUID(IdManager k0Var) {
        long time = new Date().getTime();
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt((int) (time / 1000));
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        byte[] array = allocate.array();
        byte[] a = m5413a(time % 1000);
        byte[] a2 = m5413a(f16270a.incrementAndGet());
        byte[] a3 = m5413a(Integer.valueOf(Process.myPid()).shortValue());
        byte[] bArr = {array[0], array[1], array[2], array[3], a[0], a[1], a2[0], a2[1], a3[0], a3[1]};
        String l = C4069l.m5396l(k0Var.m5410c());
        String i = C4069l.m5399i(bArr);
        Locale locale = Locale.US;
        f16271b = String.format(locale, "%s%s%s%s", i.substring(0, 12), i.substring(12, 16), i.subSequence(16, 20), l.substring(0, 12)).toUpperCase(locale);
    }

    /* renamed from: a */
    public static byte[] m5413a(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(2);
        allocate.putShort((short) j);
        allocate.order(ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    public String toString() {
        return f16271b;
    }
}
