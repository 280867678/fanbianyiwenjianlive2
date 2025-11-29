package p063c.p118i.p119a.p120a;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import p063c.p118i.p119a.p120a.C1756f0;
import p063c.p118i.p119a.p120a.p122c2.C1696n;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.f0 */
/* loaded from: classes.dex */
public final class C1756f0 {

    /* renamed from: a */
    private final AudioManager f7753a;

    /* renamed from: b */
    private final C1757a f7754b;

    /* renamed from: c */
    private AbstractC1758b f7755c;

    /* renamed from: d */
    private C1696n f7756d;

    /* renamed from: f */
    private int f7758f;

    /* renamed from: h */
    private AudioFocusRequest f7760h;

    /* renamed from: i */
    private boolean f7761i;

    /* renamed from: g */
    private float f7759g = 1.0f;

    /* renamed from: e */
    private int f7757e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.f0$a */
    /* loaded from: classes.dex */
    public class C1757a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a */
        private final Handler f7762a;

        public C1757a(Handler handler) {
            this.f7762a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void mo7418b(int i) {
            C1756f0.this.m8502h(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f7762a.post(new Runnable() { // from class: c.i.a.a.b
                @Override // java.lang.Runnable
                public final void run() {
                    C1756f0.C1757a.this.mo7418b(i);
                }
            });
        }
    }

    /* renamed from: c.i.a.a.f0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1758b {
        /* renamed from: c */
        void mo7420c(float f);

        /* renamed from: d */
        void mo7421d(int i);
    }

    public C1756f0(Context context, Handler handler, AbstractC1758b abstractC1758b) {
        this.f7753a = (AudioManager) C2427f.m11766e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f7755c = abstractC1758b;
        this.f7754b = new C1757a(handler);
    }

    /* renamed from: a */
    private void m8496a() {
        if (this.f7757e == 0) {
            return;
        }
        if (C2458p0.f10466a >= 26) {
            m8498c();
        } else {
            m8497b();
        }
        m8506n(0);
    }

    /* renamed from: b */
    private void m8497b() {
        this.f7753a.abandonAudioFocus(this.f7754b);
    }

    /* renamed from: c */
    private void m8498c() {
        AudioFocusRequest audioFocusRequest = this.f7760h;
        if (audioFocusRequest != null) {
            this.f7753a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    private static int m8500e(C1696n c1696n) {
        if (c1696n == null) {
            return 0;
        }
        int i = c1696n.f7506d;
        switch (i) {
            case 0:
                C2467u.m12054h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (c1696n.f7504b == 1) {
                    return 2;
                }
                break;
            case 15:
            default:
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unidentified audio usage: ");
                sb.append(i);
                C2467u.m12054h("AudioFocusManager", sb.toString());
                return 0;
            case 16:
                return C2458p0.f10466a >= 19 ? 4 : 2;
        }
        return 3;
    }

    /* renamed from: f */
    private void m8501f(int i) {
        AbstractC1758b abstractC1758b = this.f7755c;
        if (abstractC1758b != null) {
            abstractC1758b.mo7421d(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m8502h(int i) {
        int i2;
        if (i == -3 || i == -2) {
            if (i == -2 || m8508q()) {
                m8501f(0);
                i2 = 2;
            } else {
                i2 = 3;
            }
            m8506n(i2);
        } else if (i == -1) {
            m8501f(-1);
            m8496a();
        } else if (i == 1) {
            m8506n(1);
            m8501f(1);
        } else {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown focus change type: ");
            sb.append(i);
            C2467u.m12054h("AudioFocusManager", sb.toString());
        }
    }

    /* renamed from: j */
    private int m8503j() {
        if (this.f7757e == 1) {
            return 1;
        }
        if ((C2458p0.f10466a >= 26 ? m8505l() : m8504k()) == 1) {
            m8506n(1);
            return 1;
        }
        m8506n(0);
        return -1;
    }

    /* renamed from: k */
    private int m8504k() {
        return this.f7753a.requestAudioFocus(this.f7754b, C2458p0.m11951c0(((C1696n) C2427f.m11766e(this.f7756d)).f7506d), this.f7758f);
    }

    /* renamed from: l */
    private int m8505l() {
        AudioFocusRequest audioFocusRequest = this.f7760h;
        if (audioFocusRequest == null || this.f7761i) {
            this.f7760h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f7758f) : new AudioFocusRequest.Builder(this.f7760h)).setAudioAttributes(((C1696n) C2427f.m11766e(this.f7756d)).mo7226a()).setWillPauseWhenDucked(m8508q()).setOnAudioFocusChangeListener(this.f7754b).build();
            this.f7761i = false;
        }
        return this.f7753a.requestAudioFocus(this.f7760h);
    }

    /* renamed from: n */
    private void m8506n(int i) {
        if (this.f7757e == i) {
            return;
        }
        this.f7757e = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.f7759g == f) {
            return;
        }
        this.f7759g = f;
        AbstractC1758b abstractC1758b = this.f7755c;
        if (abstractC1758b == null) {
            return;
        }
        abstractC1758b.mo7420c(f);
    }

    /* renamed from: o */
    private boolean m8507o(int i) {
        return i == 1 || this.f7758f != 1;
    }

    /* renamed from: q */
    private boolean m8508q() {
        C1696n c1696n = this.f7756d;
        return c1696n != null && c1696n.f7504b == 1;
    }

    /* renamed from: g */
    public float mo7414g() {
        return this.f7759g;
    }

    /* renamed from: i */
    public void mo7415i() {
        this.f7755c = null;
        m8496a();
    }

    /* renamed from: m */
    public void mo7416m(C1696n c1696n) {
        if (!C2458p0.m11948b(this.f7756d, c1696n)) {
            this.f7756d = c1696n;
            int m8500e = m8500e(c1696n);
            this.f7758f = m8500e;
            boolean z = true;
            if (m8500e != 1 && m8500e != 0) {
                z = false;
            }
            C2427f.m11763b(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        }
    }

    /* renamed from: p */
    public int mo7417p(boolean z, int i) {
        if (m8507o(i)) {
            m8496a();
            return z ? 1 : -1;
        } else if (!z) {
            return -1;
        } else {
            return m8503j();
        }
    }
}
