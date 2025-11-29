package p063c.p118i.p119a.p120a;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import p063c.p118i.p119a.p120a.C1774f0;
import p063c.p118i.p119a.p120a.p122c2.C1714n;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.f0 */
/* loaded from: classes.dex */
public final class C1774f0 {

    /* renamed from: a */
    private final AudioManager f7759a;

    /* renamed from: b */
    private final C1775a f7760b;

    /* renamed from: c */
    private AbstractC1776b f7761c;

    /* renamed from: d */
    private C1714n f7762d;

    /* renamed from: f */
    private int f7764f;

    /* renamed from: h */
    private AudioFocusRequest f7766h;

    /* renamed from: i */
    private boolean f7767i;

    /* renamed from: g */
    private float f7765g = 1.0f;

    /* renamed from: e */
    private int f7763e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.f0$a */
    /* loaded from: classes.dex */
    public class C1775a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a */
        private final Handler f7768a;

        public C1775a(Handler handler) {
            this.f7768a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m19794b(int i) {
            C1774f0.this.m19805h(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f7768a.post(new Runnable() { // from class: c.i.a.a.b
                @Override // java.lang.Runnable
                public final void run() {
                    C1774f0.C1775a.this.m19794b(i);
                }
            });
        }
    }

    /* renamed from: c.i.a.a.f0$b */
    /* loaded from: classes.dex */
    public interface AbstractC1776b {
        /* renamed from: c */
        void mo16851c(float f);

        /* renamed from: d */
        void mo16850d(int i);
    }

    public C1774f0(Context context, Handler handler, AbstractC1776b abstractC1776b) {
        this.f7759a = (AudioManager) C2445f.m17560e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f7761c = abstractC1776b;
        this.f7760b = new C1775a(handler);
    }

    /* renamed from: a */
    private void m19812a() {
        if (this.f7763e == 0) {
            return;
        }
        if (C2476p0.f10472a >= 26) {
            m19810c();
        } else {
            m19811b();
        }
        m19799n(0);
    }

    /* renamed from: b */
    private void m19811b() {
        this.f7759a.abandonAudioFocus(this.f7760b);
    }

    /* renamed from: c */
    private void m19810c() {
        AudioFocusRequest audioFocusRequest = this.f7766h;
        if (audioFocusRequest != null) {
            this.f7759a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    private static int m19808e(C1714n c1714n) {
        if (c1714n == null) {
            return 0;
        }
        int i = c1714n.f7512d;
        switch (i) {
            case 0:
                C2485u.m17296h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                if (c1714n.f7510b == 1) {
                    return 2;
                }
                break;
            case 15:
            default:
                StringBuilder sb = new StringBuilder(37);
                sb.append("Unidentified audio usage: ");
                sb.append(i);
                C2485u.m17296h("AudioFocusManager", sb.toString());
                return 0;
            case 16:
                return C2476p0.f10472a >= 19 ? 4 : 2;
        }
        return 3;
    }

    /* renamed from: f */
    private void m19807f(int i) {
        AbstractC1776b abstractC1776b = this.f7761c;
        if (abstractC1776b != null) {
            abstractC1776b.mo16850d(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m19805h(int i) {
        int i2;
        if (i == -3 || i == -2) {
            if (i == -2 || m19796q()) {
                m19807f(0);
                i2 = 2;
            } else {
                i2 = 3;
            }
            m19799n(i2);
        } else if (i == -1) {
            m19807f(-1);
            m19812a();
        } else if (i == 1) {
            m19799n(1);
            m19807f(1);
        } else {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Unknown focus change type: ");
            sb.append(i);
            C2485u.m17296h("AudioFocusManager", sb.toString());
        }
    }

    /* renamed from: j */
    private int m19803j() {
        if (this.f7763e == 1) {
            return 1;
        }
        if ((C2476p0.f10472a >= 26 ? m19801l() : m19802k()) == 1) {
            m19799n(1);
            return 1;
        }
        m19799n(0);
        return -1;
    }

    /* renamed from: k */
    private int m19802k() {
        return this.f7759a.requestAudioFocus(this.f7760b, C2476p0.m17398c0(((C1714n) C2445f.m17560e(this.f7762d)).f7512d), this.f7764f);
    }

    /* renamed from: l */
    private int m19801l() {
        AudioFocusRequest audioFocusRequest = this.f7766h;
        if (audioFocusRequest == null || this.f7767i) {
            this.f7766h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f7764f) : new AudioFocusRequest.Builder(this.f7766h)).setAudioAttributes(((C1714n) C2445f.m17560e(this.f7762d)).m20088a()).setWillPauseWhenDucked(m19796q()).setOnAudioFocusChangeListener(this.f7760b).build();
            this.f7767i = false;
        }
        return this.f7759a.requestAudioFocus(this.f7766h);
    }

    /* renamed from: n */
    private void m19799n(int i) {
        if (this.f7763e == i) {
            return;
        }
        this.f7763e = i;
        float f = i == 3 ? 0.2f : 1.0f;
        if (this.f7765g == f) {
            return;
        }
        this.f7765g = f;
        AbstractC1776b abstractC1776b = this.f7761c;
        if (abstractC1776b == null) {
            return;
        }
        abstractC1776b.mo16851c(f);
    }

    /* renamed from: o */
    private boolean m19798o(int i) {
        return i == 1 || this.f7764f != 1;
    }

    /* renamed from: q */
    private boolean m19796q() {
        C1714n c1714n = this.f7762d;
        return c1714n != null && c1714n.f7510b == 1;
    }

    /* renamed from: g */
    public float m19806g() {
        return this.f7765g;
    }

    /* renamed from: i */
    public void m19804i() {
        this.f7761c = null;
        m19812a();
    }

    /* renamed from: m */
    public void m19800m(C1714n c1714n) {
        if (!C2476p0.m17401b(this.f7762d, c1714n)) {
            this.f7762d = c1714n;
            int m19808e = m19808e(c1714n);
            this.f7764f = m19808e;
            boolean z = true;
            if (m19808e != 1 && m19808e != 0) {
                z = false;
            }
            C2445f.m17563b(z, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        }
    }

    /* renamed from: p */
    public int m19797p(boolean z, int i) {
        if (m19798o(i)) {
            m19812a();
            return z ? 1 : -1;
        } else if (!z) {
            return -1;
        } else {
            return m19803j();
        }
    }
}
