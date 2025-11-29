package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.q */
/* loaded from: classes.dex */
public interface AbstractC1743q {

    /* renamed from: a */
    public static final ByteBuffer f7551a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: c.j.a.a.c2.q$a */
    /* loaded from: classes.dex */
    public static final class C1744a {

        /* renamed from: a */
        public static final C1744a f7552a = new C1744a(-1, -1, -1);

        /* renamed from: b */
        public final int f7553b;

        /* renamed from: c */
        public final int f7554c;

        /* renamed from: d */
        public final int f7555d;

        /* renamed from: e */
        public final int f7556e;

        public C1744a(int i, int i2, int i3) {
            this.f7553b = i;
            this.f7554c = i2;
            this.f7555d = i3;
            this.f7556e = C2500p0.m18379p0(i3) ? C2500p0.m18409a0(i3, i2) : -1;
        }

        public String toString() {
            int i = this.f7553b;
            int i2 = this.f7554c;
            int i3 = this.f7555d;
            StringBuilder sb = new StringBuilder(83);
            sb.append("AudioFormat[sampleRate=");
            sb.append(i);
            sb.append(", channelCount=");
            sb.append(i2);
            sb.append(", encoding=");
            sb.append(i3);
            sb.append(']');
            return sb.toString();
        }
    }

    /* renamed from: c.j.a.a.c2.q$b */
    /* loaded from: classes.dex */
    public static final class C1745b extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1745b(C1744a c1744a) {
            super(r1.toString());
            String valueOf = String.valueOf(c1744a);
            StringBuilder sb = new StringBuilder(valueOf.length() + 18);
            sb.append("Unhandled format: ");
            sb.append(valueOf);
        }
    }

    /* renamed from: a */
    ByteBuffer mo21015a();

    /* renamed from: b */
    boolean mo21014b();

    /* renamed from: c */
    void mo21007c(ByteBuffer byteBuffer);

    /* renamed from: d */
    C1744a mo21013d(C1744a c1744a);

    /* renamed from: e */
    void mo21012e();

    /* renamed from: f */
    boolean mo21011f();

    void flush();

    void reset();
}
