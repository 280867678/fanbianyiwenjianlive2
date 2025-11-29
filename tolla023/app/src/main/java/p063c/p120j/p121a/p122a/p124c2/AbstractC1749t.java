package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2545v0;

/* renamed from: c.j.a.a.c2.t */
/* loaded from: classes.dex */
public interface AbstractC1749t {

    /* renamed from: c.j.a.a.c2.t$a */
    /* loaded from: classes.dex */
    public static final class C1750a extends Exception {

        /* renamed from: a */
        public final C2545v0 f7559a;

        public C1750a(String str, C2545v0 c2545v0) {
            super(str);
            this.f7559a = c2545v0;
        }

        public C1750a(Throwable th, C2545v0 c2545v0) {
            super(th);
            this.f7559a = c2545v0;
        }
    }

    /* renamed from: c.j.a.a.c2.t$b */
    /* loaded from: classes.dex */
    public static final class C1751b extends Exception {

        /* renamed from: a */
        public final int f7560a;

        /* renamed from: b */
        public final boolean f7561b;

        /* renamed from: c */
        public final C2545v0 f7562c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1751b(int i, int i2, int i3, int i4, C2545v0 c2545v0, boolean z, Exception exc) {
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
            this.f7560a = i;
            this.f7561b = z;
            this.f7562c = c2545v0;
        }
    }

    /* renamed from: c.j.a.a.c2.t$c */
    /* loaded from: classes.dex */
    public interface AbstractC1752c {
        /* renamed from: a */
        void mo21053a(long j);

        /* renamed from: b */
        void mo21052b(int i, long j, long j2);

        /* renamed from: c */
        void mo21051c(long j);

        /* renamed from: d */
        void mo21050d();

        /* renamed from: e */
        void mo21049e();

        void onAudioSinkError(Exception exc);

        void onSkipSilenceEnabledChanged(boolean z);
    }

    /* renamed from: c.j.a.a.c2.t$d */
    /* loaded from: classes.dex */
    public static final class C1753d extends Exception {

        /* renamed from: a */
        public final int f7563a;

        /* renamed from: b */
        public final boolean f7564b;

        /* renamed from: c */
        public final C2545v0 f7565c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1753d(int i, C2545v0 c2545v0, boolean z) {
            super(r0.toString());
            StringBuilder sb = new StringBuilder(36);
            sb.append("AudioTrack write failed: ");
            sb.append(i);
            this.f7564b = z;
            this.f7563a = i;
            this.f7565c = c2545v0;
        }
    }

    /* renamed from: a */
    boolean mo20976a(C2545v0 c2545v0);

    /* renamed from: b */
    boolean mo20974b();

    /* renamed from: c */
    C2090j1 mo20972c();

    /* renamed from: d */
    void mo20970d(C2090j1 c2090j1);

    /* renamed from: e */
    void mo20968e();

    /* renamed from: f */
    boolean mo20966f();

    void flush();

    /* renamed from: g */
    void mo20964g(int i);

    /* renamed from: h */
    long mo20962h(boolean z);

    /* renamed from: i */
    void mo20960i();

    /* renamed from: j */
    void mo20958j(C1738n c1738n);

    /* renamed from: k */
    void mo20956k();

    /* renamed from: l */
    void mo20954l(float f);

    /* renamed from: m */
    void mo20952m();

    /* renamed from: n */
    void mo20950n();

    /* renamed from: o */
    boolean mo20948o(ByteBuffer byteBuffer, long j, int i);

    /* renamed from: p */
    void mo20946p(AbstractC1752c abstractC1752c);

    void pause();

    /* renamed from: q */
    int mo20944q(C2545v0 c2545v0);

    /* renamed from: r */
    void mo20942r(C2545v0 c2545v0, int i, int[] iArr);

    void reset();

    /* renamed from: s */
    void mo20940s();

    /* renamed from: t */
    void mo20939t(boolean z);

    /* renamed from: u */
    void mo20938u(C1758w c1758w);
}
