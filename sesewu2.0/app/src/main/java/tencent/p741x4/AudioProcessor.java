package tencent.p741x4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x4.r */
/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a */
    public static final ByteBuffer f25049a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* compiled from: AudioProcessor.java */
    /* renamed from: tencent.x4.r$a */
    /* loaded from: classes.dex */
    public static final class C6705a {

        /* renamed from: e */
        public static final C6705a f25050e = new C6705a(-1, -1, -1);

        /* renamed from: a */
        public final int f25051a;

        /* renamed from: b */
        public final int f25052b;

        /* renamed from: c */
        public final int f25053c;

        /* renamed from: d */
        public final int f25054d;

        public C6705a(int i, int i2, int i3) {
            this.f25051a = i;
            this.f25052b = i2;
            this.f25053c = i3;
            this.f25054d = C6958m0.m645H(i3) ? C6958m0.m605x(i3, i2) : -1;
        }

        public String toString() {
            int i = this.f25051a;
            int i2 = this.f25052b;
            int i3 = this.f25053c;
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

    /* compiled from: AudioProcessor.java */
    /* renamed from: tencent.x4.r$b */
    /* loaded from: classes.dex */
    public static final class C6706b extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C6706b(tencent.p741x4.AudioProcessor.C6705a r3) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                int r0 = r0 + 18
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "Unhandled format: "
                r1.append(r0)
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.AudioProcessor.C6706b.<init>(tencent.x4.r$a):void");
        }
    }

    /* renamed from: a */
    boolean mo1417a();

    /* renamed from: b */
    ByteBuffer mo1416b();

    /* renamed from: c */
    void mo1415c();

    /* renamed from: d */
    boolean mo1414d();

    /* renamed from: e */
    void mo1410e(ByteBuffer byteBuffer);

    /* renamed from: f */
    C6705a mo1413f(C6705a aVar);

    void flush();

    void reset();
}
