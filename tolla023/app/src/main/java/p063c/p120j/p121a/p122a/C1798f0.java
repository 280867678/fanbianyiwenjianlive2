package p063c.p120j.p121a.p122a;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import p063c.p120j.p121a.p122a.C1798f0;
import p063c.p120j.p121a.p122a.p124c2.C1738n;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.f0 */
/* loaded from: classes.dex */
public final class C1798f0 {

    /* renamed from: a */
    private final AudioManager f7787a;

    /* renamed from: b */
    private final C1799a f7788b;

    /* renamed from: c */
    private AbstractC1800b f7789c;

    /* renamed from: d */
    private C1738n f7790d;

    /* renamed from: f */
    private int f7792f;

    /* renamed from: h */
    private AudioFocusRequest f7794h;

    /* renamed from: i */
    private boolean f7795i;

    /* renamed from: g */
    private float f7793g = 1.0f;

    /* renamed from: e */
    private int f7791e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.f0$a */
    /* loaded from: classes.dex */
    public class C1799a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a */
        private final Handler f7796a;

        public C1799a(Handler handler) {
            this.f7796a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m20801b(int i) {
            C1798f0.this.m20812h(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f7796a.post(new Runnable() { // from class: c.j.a.a.b
                @Override // java.lang.Runnable
                public final void run() {
                    C1798f0.C1799a.this.m20801b(i);
                }
            });
        }
    }

    /* renamed from: c.j.a.a.f0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1800b {
        /* renamed from: c */
        void mo17858c(float f);

        /* renamed from: d */
        void mo17857d(int i);
    }

    public C1798f0(Context context, Handler handler, AbstractC1800b abstractC1800b) {
        this.f7787a = (AudioManager) C2469f.m18567e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f7789c = abstractC1800b;
        this.f7788b = new C1799a(handler);
    }

    /* renamed from: a */
    private void m20819a() {
        if (this.f7791e == 0) {
            return;
        }
        if (C2500p0.f10500a >= 26) {
            m20817c();
        } else {
            m20818b();
        }
        m20806n(0);
    }

    /* renamed from: b */
    private void m20818b() {
        this.f7787a.abandonAudioFocus(this.f7788b);
    }

    /* renamed from: c */
    private void m20817c() {
        AudioFocusRequest audioFocusRequest = this.f7794h;
        if (audioFocusRequest != null) {
            this.f7787a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    private static int m20815e(C1738n c1738n) {
        if (c1738n == null) {
            return 0;
        }
        int i = c1738n.f7540d;
        switch (i) {
            case 0:
                C2509u.m18303h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                break;
            case 11:
                if (c1738n.f7538b == 1) {
                    return 2;
                }
                break;
            case 15:
            default:
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unidentified audio usage: ");
                sb.append(i);
                C2509u.m18303h("AudioFocusManager", sb.toString());
                return 0;
            case 16:
                return C2500p0.f10500a >= 19 ? 4 : 2;
        }
        return 3;
    }

    /* renamed from: f */
    private void m20814f(int i) {
        AbstractC1800b abstractC1800b = this.f7789c;
        if (abstractC1800b != null) {
            abstractC1800b.mo17857d(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m20812h(int i) {
        int i2;
        if (i == -3 || i == -2) {
            if (i == -2 || m20803q()) {
                m20814f(0);
                i2 = 2;
            } else {
                i2 = 3;
            }
            m20806n(i2);
        } else if (i == -1) {
            m20814f(-1);
            m20819a();
        } else if (i == 1) {
            m20806n(1);
            m20814f(1);
        } else {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown focus change type: ");
            sb.append(i);
            C2509u.m18303h("AudioFocusManager", sb.toString());
        }
    }

    /* renamed from: j */
    private int m20810j() {
        if (this.f7791e == 1) {
            return 1;
        }
        if ((C2500p0.f10500a >= 26 ? m20808l() : m20809k()) == 1) {
            m20806n(1);
            return 1;
        }
        m20806n(0);
        return -1;
    }

    /* renamed from: k */
    private int m20809k() {
        return this.f7787a.requestAudioFocus(this.f7788b, C2500p0.m18405c0(((C1738n) C2469f.m18567e(this.f7790d)).f7540d), this.f7792f);
    }

    /* renamed from: l */
    private int m20808l() {
        AudioFocusRequest audioFocusRequest = this.f7794h;
        if (audioFocusRequest == null || this.f7795i) {
            this.f7794h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f7792f) : new AudioFocusRequest.Builder(this.f7794h)).setAudioAttributes(((C1738n) C2469f.m18567e(this.f7790d)).m21095a()).setWillPauseWhenDucked(m20803q()).setOnAudioFocusChangeListener(this.f7788b).build();
            this.f7795i = false;
        }
        return this.f7787a.requestAudioFocus(this.f7794h);
    }

    /* renamed from: n */
    private void m20806n(int i) {
        if (this.f7791e == i) {
            return;
        }
        this.f7791e = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.f7793g == f) {
            return;
        }
        this.f7793g = f;
        AbstractC1800b abstractC1800b = this.f7789c;
        if (abstractC1800b == null) {
            return;
        }
        abstractC1800b.mo17858c(f);
    }

    /* renamed from: o */
    private boolean m20805o(int i) {
        return i == 1 || this.f7792f != 1;
    }

    /* renamed from: q */
    private boolean m20803q() {
        C1738n c1738n = this.f7790d;
        return c1738n != null && c1738n.f7538b == 1;
    }

    /* renamed from: g */
    public float m20813g() {
        return this.f7793g;
    }

    /* renamed from: i */
    public void m20811i() {
        this.f7789c = null;
        m20819a();
    }

    /* renamed from: m */
    public void m20807m(C1738n c1738n) {
        if (!C2500p0.m18408b(this.f7790d, c1738n)) {
            this.f7790d = c1738n;
            int m20815e = m20815e(c1738n);
            this.f7792f = m20815e;
            boolean z = true;
            if (m20815e != 1 && m20815e != 0) {
                z = false;
            }
            C2469f.m18570b(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        }
    }

    /* renamed from: p */
    public int m20804p(boolean z, int i) {
        if (m20805o(i)) {
            m20819a();
            return z ? 1 : -1;
        } else if (!z) {
            return -1;
        } else {
            return m20810j();
        }
    }
}
