package p067e.p170j.p171a.p172a.p174i0;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;

/* renamed from: e.j.a.a.i0.j */
/* loaded from: classes.dex */
public final class AudioFocusManager {
    @Nullable

    /* renamed from: a */
    public final AudioManager f13486a;

    /* renamed from: b */
    public final C4371b f13487b;

    /* renamed from: c */
    public final AbstractC4372c f13488c;
    @Nullable

    /* renamed from: d */
    public AudioAttributes f13489d;

    /* renamed from: e */
    public int f13490e;

    /* renamed from: f */
    public int f13491f;

    /* renamed from: g */
    public float f13492g = 1.0f;

    /* renamed from: h */
    public AudioFocusRequest f13493h;

    /* renamed from: i */
    public boolean f13494i;

    /* compiled from: AudioFocusManager.java */
    /* renamed from: e.j.a.a.i0.j$b */
    /* loaded from: classes.dex */
    public class C4371b implements AudioManager.OnAudioFocusChangeListener {
        public C4371b() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            if (i != -3) {
                if (i == -2) {
                    AudioFocusManager.this.f13490e = 2;
                } else if (i == -1) {
                    AudioFocusManager.this.f13490e = -1;
                } else if (i != 1) {
                    C4646o.m6182d("AudioFocusManager", "Unknown focus change type: " + i);
                    return;
                } else {
                    AudioFocusManager.this.f13490e = 1;
                }
            } else if (AudioFocusManager.this.m8651i()) {
                AudioFocusManager.this.f13490e = 2;
            } else {
                AudioFocusManager.this.f13490e = 3;
            }
            int i2 = AudioFocusManager.this.f13490e;
            if (i2 == -1) {
                AudioFocusManager.this.f13488c.mo8649a(-1);
                AudioFocusManager.this.m8665a(true);
            } else if (i2 != 0) {
                if (i2 == 1) {
                    AudioFocusManager.this.f13488c.mo8649a(1);
                } else if (i2 == 2) {
                    AudioFocusManager.this.f13488c.mo8649a(0);
                } else if (i2 != 3) {
                    throw new IllegalStateException("Unknown audio focus state: " + AudioFocusManager.this.f13490e);
                }
            }
            float f = AudioFocusManager.this.f13490e == 3 ? 0.2f : 1.0f;
            if (AudioFocusManager.this.f13492g != f) {
                AudioFocusManager.this.f13492g = f;
                AudioFocusManager.this.f13488c.mo8650a(f);
            }
        }
    }

    /* compiled from: AudioFocusManager.java */
    /* renamed from: e.j.a.a.i0.j$c */
    /* loaded from: classes.dex */
    public interface AbstractC4372c {
        /* renamed from: a */
        void mo8650a(float f);

        /* renamed from: a */
        void mo8649a(int i);
    }

    public AudioFocusManager(@Nullable Context context, AbstractC4372c cVar) {
        this.f13486a = context == null ? null : (AudioManager) context.getApplicationContext().getSystemService("audio");
        this.f13488c = cVar;
        this.f13487b = new C4371b();
        this.f13490e = 0;
    }

    /* renamed from: b */
    public final int m8661b(boolean z) {
        return z ? 1 : -1;
    }

    /* renamed from: e */
    public void m8655e() {
        if (this.f13486a != null) {
            m8665a(true);
        }
    }

    /* renamed from: f */
    public final int m8654f() {
        int i;
        if (this.f13491f == 0) {
            if (this.f13490e != 0) {
                m8665a(true);
            }
            return 1;
        }
        if (this.f13490e == 0) {
            if (C4643i0.f16423a >= 26) {
                i = m8652h();
            } else {
                i = m8653g();
            }
            this.f13490e = i == 1 ? 1 : 0;
        }
        int i2 = this.f13490e;
        if (i2 == 0) {
            return -1;
        }
        return i2 == 2 ? 0 : 1;
    }

    /* renamed from: g */
    public final int m8653g() {
        AudioManager audioManager = this.f13486a;
        Assertions.m6345a(audioManager);
        C4371b bVar = this.f13487b;
        AudioAttributes hVar = this.f13489d;
        Assertions.m6345a(hVar);
        return audioManager.requestAudioFocus(bVar, C4643i0.m6230d(hVar.f13478c), this.f13491f);
    }

    @RequiresApi(26)
    /* renamed from: h */
    public final int m8652h() {
        if (this.f13493h == null || this.f13494i) {
            AudioFocusRequest audioFocusRequest = this.f13493h;
            AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f13491f) : new AudioFocusRequest.Builder(audioFocusRequest);
            boolean i = m8651i();
            AudioAttributes hVar = this.f13489d;
            Assertions.m6345a(hVar);
            this.f13493h = builder.setAudioAttributes(hVar.m8676a()).setWillPauseWhenDucked(i).setOnAudioFocusChangeListener(this.f13487b).build();
            this.f13494i = false;
        }
        AudioManager audioManager = this.f13486a;
        Assertions.m6345a(audioManager);
        return audioManager.requestAudioFocus(this.f13493h);
    }

    /* renamed from: i */
    public final boolean m8651i() {
        AudioAttributes hVar = this.f13489d;
        return hVar != null && hVar.f13476a == 1;
    }

    /* renamed from: b */
    public final void m8663b() {
        AudioManager audioManager = this.f13486a;
        Assertions.m6345a(audioManager);
        audioManager.abandonAudioFocus(this.f13487b);
    }

    /* renamed from: c */
    public int m8658c(boolean z) {
        if (this.f13486a == null) {
            return 1;
        }
        if (z) {
            return m8654f();
        }
        return -1;
    }

    /* renamed from: d */
    public float m8657d() {
        return this.f13492g;
    }

    @RequiresApi(26)
    /* renamed from: c */
    public final void m8660c() {
        if (this.f13493h != null) {
            AudioManager audioManager = this.f13486a;
            Assertions.m6345a(audioManager);
            audioManager.abandonAudioFocusRequest(this.f13493h);
        }
    }

    /* renamed from: a */
    public int m8664a(boolean z, int i) {
        if (this.f13486a == null) {
            return 1;
        }
        if (z) {
            return i == 1 ? m8661b(z) : m8654f();
        }
        m8670a();
        return -1;
    }

    /* renamed from: a */
    public final void m8670a() {
        m8665a(false);
    }

    /* renamed from: a */
    public final void m8665a(boolean z) {
        if (this.f13491f != 0 || this.f13490e != 0) {
            if (this.f13491f != 1 || this.f13490e == -1 || z) {
                if (C4643i0.f16423a >= 26) {
                    m8660c();
                } else {
                    m8663b();
                }
                this.f13490e = 0;
            }
        }
    }
}
