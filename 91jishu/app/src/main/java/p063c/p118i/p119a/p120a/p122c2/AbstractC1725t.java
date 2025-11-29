package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2521v0;

/* renamed from: c.i.a.a.c2.t */
/* loaded from: classes.dex */
public interface AbstractC1725t {

    /* renamed from: c.i.a.a.c2.t$a */
    /* loaded from: classes.dex */
    public static final class C1726a extends Exception {

        /* renamed from: a */
        public final C2521v0 f7531a;

        public C1726a(String str, C2521v0 c2521v0) {
            super(str);
            this.f7531a = c2521v0;
        }

        public C1726a(Throwable th, C2521v0 c2521v0) {
            super(th);
            this.f7531a = c2521v0;
        }
    }

    /* renamed from: c.i.a.a.c2.t$b */
    /* loaded from: classes.dex */
    public static final class C1727b extends Exception {

        /* renamed from: a */
        public final int f7532a;

        /* renamed from: b */
        public final boolean f7533b;

        /* renamed from: c */
        public final C2521v0 f7534c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1727b(int i, int i2, int i3, int i4, C2521v0 c2521v0, boolean z, Exception exc) {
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
            this.f7532a = i;
            this.f7533b = z;
            this.f7534c = c2521v0;
        }
    }

    /* renamed from: c.i.a.a.c2.t$c */
    /* loaded from: classes.dex */
    public interface AbstractC1728c {
        /* renamed from: a */
        void mo20046a(long j);

        /* renamed from: b */
        void mo20045b(int i, long j, long j2);

        /* renamed from: c */
        void mo20044c(long j);

        /* renamed from: d */
        void mo20043d();

        /* renamed from: e */
        void mo20042e();

        void onAudioSinkError(Exception exc);

        void onSkipSilenceEnabledChanged(boolean z);
    }

    /* renamed from: c.i.a.a.c2.t$d */
    /* loaded from: classes.dex */
    public static final class C1729d extends Exception {

        /* renamed from: a */
        public final int f7535a;

        /* renamed from: b */
        public final boolean f7536b;

        /* renamed from: c */
        public final C2521v0 f7537c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1729d(int i, C2521v0 c2521v0, boolean z) {
            super(r0.toString());
            StringBuilder sb = new StringBuilder(36);
            sb.append("AudioTrack write failed: ");
            sb.append(i);
            this.f7536b = z;
            this.f7535a = i;
            this.f7537c = c2521v0;
        }
    }

    /* renamed from: a */
    boolean mo19969a(C2521v0 c2521v0);

    /* renamed from: b */
    boolean mo19967b();

    /* renamed from: c */
    C2066j1 mo19965c();

    /* renamed from: d */
    void mo19963d(C2066j1 c2066j1);

    /* renamed from: e */
    void mo19961e();

    /* renamed from: f */
    boolean mo19959f();

    void flush();

    /* renamed from: g */
    void mo19957g(int i);

    /* renamed from: h */
    long mo19955h(boolean z);

    /* renamed from: i */
    void mo19953i();

    /* renamed from: j */
    void mo19951j(C1714n c1714n);

    /* renamed from: k */
    void mo19949k();

    /* renamed from: l */
    void mo19947l(float f);

    /* renamed from: m */
    void mo19945m();

    /* renamed from: n */
    void mo19943n();

    /* renamed from: o */
    boolean mo19941o(ByteBuffer byteBuffer, long j, int i);

    /* renamed from: p */
    void mo19939p(AbstractC1728c abstractC1728c);

    void pause();

    /* renamed from: q */
    int mo19937q(C2521v0 c2521v0);

    /* renamed from: r */
    void mo19935r(C2521v0 c2521v0, int i, int[] iArr);

    void reset();

    /* renamed from: s */
    void mo19933s();

    /* renamed from: t */
    void mo19932t(boolean z);

    /* renamed from: u */
    void mo19931u(C1734w c1734w);
}
