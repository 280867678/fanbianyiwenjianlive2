package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.q */
/* loaded from: classes.dex */
public interface AbstractC1719q {

    /* renamed from: a */
    public static final ByteBuffer f7523a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: c.i.a.a.c2.q$a */
    /* loaded from: classes.dex */
    public static final class C1720a {

        /* renamed from: a */
        public static final C1720a f7524a = new C1720a(-1, -1, -1);

        /* renamed from: b */
        public final int f7525b;

        /* renamed from: c */
        public final int f7526c;

        /* renamed from: d */
        public final int f7527d;

        /* renamed from: e */
        public final int f7528e;

        public C1720a(int i, int i2, int i3) {
            this.f7525b = i;
            this.f7526c = i2;
            this.f7527d = i3;
            this.f7528e = C2476p0.m17372p0(i3) ? C2476p0.m17402a0(i3, i2) : -1;
        }

        public String toString() {
            int i = this.f7525b;
            int i2 = this.f7526c;
            int i3 = this.f7527d;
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
    public static final class C1721b extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1721b(C1720a c1720a) {
            super(r1.toString());
            String valueOf = String.valueOf(c1720a);
            StringBuilder sb = new StringBuilder(valueOf.length() + 18);
            sb.append("Unhandled format: ");
            sb.append(valueOf);
        }
    }

    /* renamed from: a */
    ByteBuffer mo20008a();

    /* renamed from: b */
    boolean mo20007b();

    /* renamed from: c */
    void mo20000c(ByteBuffer byteBuffer);

    /* renamed from: d */
    C1720a mo20006d(C1720a c1720a);

    /* renamed from: e */
    void mo20005e();

    /* renamed from: f */
    boolean mo20004f();

    void flush();

    void reset();
}
