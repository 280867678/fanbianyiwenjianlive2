package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.q */
/* loaded from: classes.dex */
public interface AbstractC1701q {

    /* renamed from: a */
    public static final ByteBuffer f7517a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: c.i.a.a.c2.q$a */
    /* loaded from: classes.dex */
    public static final class C1702a {

        /* renamed from: a */
        public static final C1702a f7518a = new C1702a(-1, -1, -1);

        /* renamed from: b */
        public final int f7519b;

        /* renamed from: c */
        public final int f7520c;

        /* renamed from: d */
        public final int f7521d;

        /* renamed from: e */
        public final int f7522e;

        public C1702a(int i, int i2, int i3) {
            this.f7519b = i;
            this.f7520c = i2;
            this.f7521d = i3;
            this.f7522e = C2458p0.m11977p0(i3) ? C2458p0.m11947a0(i3, i2) : -1;
        }

        public String toString() {
            int i = this.f7519b;
            int i2 = this.f7520c;
            int i3 = this.f7521d;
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

    /* renamed from: c.i.a.a.c2.q$b */
    /* loaded from: classes.dex */
    public static final class C1703b extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1703b(C1702a c1702a) {
            super(r1.toString());
            String valueOf = String.valueOf(c1702a);
            StringBuilder sb = new StringBuilder(valueOf.length() + 18);
            sb.append("Unhandled format: ");
            sb.append(valueOf);
        }
    }

    /* renamed from: a */
    ByteBuffer mo7213a();

    /* renamed from: b */
    boolean mo7214b();

    /* renamed from: c */
    void mo7153c(ByteBuffer byteBuffer);

    /* renamed from: d */
    C1702a mo7215d(C1702a c1702a);

    /* renamed from: e */
    void mo7216e();

    /* renamed from: f */
    boolean mo7199f();

    void flush();

    void reset();
}
