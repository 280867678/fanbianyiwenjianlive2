package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2503v0;

/* renamed from: c.i.a.a.c2.t */
/* loaded from: classes.dex */
public interface AbstractC1707t {

    /* renamed from: c.i.a.a.c2.t$a */
    /* loaded from: classes.dex */
    public static final class C1708a extends Exception {

        /* renamed from: a */
        public final C2503v0 f7525a;

        public C1708a(String str, C2503v0 c2503v0) {
            super(str);
            this.f7525a = c2503v0;
        }

        public C1708a(Throwable th, C2503v0 c2503v0) {
            super(th);
            this.f7525a = c2503v0;
        }
    }

    /* renamed from: c.i.a.a.c2.t$b */
    /* loaded from: classes.dex */
    public static final class C1709b extends Exception {

        /* renamed from: a */
        public final int f7526a;

        /* renamed from: b */
        public final boolean f7527b;

        /* renamed from: c */
        public final C2503v0 f7528c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1709b(int i, int i2, int i3, int i4, C2503v0 c2503v0, boolean z, Exception exc) {
            super(r2.toString(), exc);
            String str = z ? " (recoverable)" : "";
            StringBuilder sb = new StringBuilder(str.length() + 80);
            sb.append("AudioTrack init failed ");
            sb.append(i);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(i4);
            sb.append(")");
            sb.append(str);
            this.f7526a = i;
            this.f7527b = z;
            this.f7528c = c2503v0;
        }
    }

    /* renamed from: c.i.a.a.c2.t$c */
    /* loaded from: classes.dex */
    public interface AbstractC1710c {
        /* renamed from: a */
        void mo7187a(long j);

        /* renamed from: b */
        void mo7188b(int i, long j, long j2);

        /* renamed from: c */
        void mo7189c(long j);

        /* renamed from: d */
        void mo7190d();

        /* renamed from: e */
        void mo7191e();

        void onAudioSinkError(Exception exc);

        void onSkipSilenceEnabledChanged(boolean z);
    }

    /* renamed from: c.i.a.a.c2.t$d */
    /* loaded from: classes.dex */
    public static final class C1711d extends Exception {

        /* renamed from: a */
        public final int f7529a;

        /* renamed from: b */
        public final boolean f7530b;

        /* renamed from: c */
        public final C2503v0 f7531c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1711d(int i, C2503v0 c2503v0, boolean z) {
            super(r0.toString());
            StringBuilder sb = new StringBuilder(36);
            sb.append("AudioTrack write failed: ");
            sb.append(i);
            this.f7530b = z;
            this.f7529a = i;
            this.f7531c = c2503v0;
        }
    }

    /* renamed from: a */
    boolean mo7256a(C2503v0 c2503v0);

    /* renamed from: b */
    boolean mo7257b();

    /* renamed from: c */
    C2048j1 mo7258c();

    /* renamed from: d */
    void mo7259d(C2048j1 c2048j1);

    /* renamed from: e */
    void mo7260e();

    /* renamed from: f */
    boolean mo7261f();

    void flush();

    /* renamed from: g */
    void mo7263g(int i);

    /* renamed from: h */
    long mo7264h(boolean z);

    /* renamed from: i */
    void mo7265i();

    /* renamed from: j */
    void mo7266j(C1696n c1696n);

    /* renamed from: k */
    void mo7267k();

    /* renamed from: l */
    void mo7268l(float f);

    /* renamed from: m */
    void mo7269m();

    /* renamed from: n */
    void mo7270n();

    /* renamed from: o */
    boolean mo7271o(ByteBuffer byteBuffer, long j, int i);

    /* renamed from: p */
    void mo7272p(AbstractC1710c abstractC1710c);

    void pause();

    /* renamed from: q */
    int mo7274q(C2503v0 c2503v0);

    /* renamed from: r */
    void mo7275r(C2503v0 c2503v0, int i, int[] iArr);

    void reset();

    /* renamed from: s */
    void mo7277s();

    /* renamed from: t */
    void mo7278t(boolean z);

    /* renamed from: u */
    void mo7279u(C1716w c1716w);
}
