package e.j.a.a.i0;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;

/* compiled from: AudioFocusManager.java */
/* loaded from: classes.dex */
public final class j {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final AudioManager f8979a;

    /* renamed from: b  reason: collision with root package name */
    public final b f8980b;

    /* renamed from: c  reason: collision with root package name */
    public final c f8981c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public h f8982d;

    /* renamed from: e  reason: collision with root package name */
    public int f8983e;

    /* renamed from: f  reason: collision with root package name */
    public int f8984f;

    /* renamed from: g  reason: collision with root package name */
    public float f8985g = 1.0f;

    /* renamed from: h  reason: collision with root package name */
    public AudioFocusRequest f8986h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f8987i;

    /* compiled from: AudioFocusManager.java */
    /* loaded from: classes.dex */
    public class b implements AudioManager.OnAudioFocusChangeListener {
        public b() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i2) {
            if (i2 != -3) {
                if (i2 == -2) {
                    j.this.f8983e = 2;
                } else if (i2 == -1) {
                    j.this.f8983e = -1;
                } else if (i2 != 1) {
                    o.d("AudioFocusManager", "Unknown focus change type: " + i2);
                    return;
                } else {
                    j.this.f8983e = 1;
                }
            } else if (j.this.i()) {
                j.this.f8983e = 2;
            } else {
                j.this.f8983e = 3;
            }
            int i3 = j.this.f8983e;
            if (i3 == -1) {
                j.this.f8981c.a(-1);
                j.this.a(true);
            } else if (i3 != 0) {
                if (i3 == 1) {
                    j.this.f8981c.a(1);
                } else if (i3 == 2) {
                    j.this.f8981c.a(0);
                } else if (i3 != 3) {
                    throw new IllegalStateException("Unknown audio focus state: " + j.this.f8983e);
                }
            }
            float f2 = j.this.f8983e == 3 ? 0.2f : 1.0f;
            if (j.this.f8985g != f2) {
                j.this.f8985g = f2;
                j.this.f8981c.a(f2);
            }
        }
    }

    /* compiled from: AudioFocusManager.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(float f2);

        void a(int i2);
    }

    public j(@Nullable Context context, c cVar) {
        this.f8979a = context == null ? null : (AudioManager) context.getApplicationContext().getSystemService("audio");
        this.f8981c = cVar;
        this.f8980b = new b();
        this.f8983e = 0;
    }

    public final int b(boolean z) {
        return z ? 1 : -1;
    }

    public void e() {
        if (this.f8979a != null) {
            a(true);
        }
    }

    public final int f() {
        int i2;
        if (this.f8984f == 0) {
            if (this.f8983e != 0) {
                a(true);
            }
            return 1;
        }
        if (this.f8983e == 0) {
            if (i0.f10860a >= 26) {
                i2 = h();
            } else {
                i2 = g();
            }
            this.f8983e = i2 == 1 ? 1 : 0;
        }
        int i3 = this.f8983e;
        if (i3 == 0) {
            return -1;
        }
        return i3 == 2 ? 0 : 1;
    }

    public final int g() {
        AudioManager audioManager = this.f8979a;
        e.a(audioManager);
        b bVar = this.f8980b;
        h hVar = this.f8982d;
        e.a(hVar);
        return audioManager.requestAudioFocus(bVar, i0.d(hVar.f8971c), this.f8984f);
    }

    @RequiresApi(26)
    public final int h() {
        if (this.f8986h == null || this.f8987i) {
            AudioFocusRequest audioFocusRequest = this.f8986h;
            AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f8984f) : new AudioFocusRequest.Builder(audioFocusRequest);
            boolean i2 = i();
            h hVar = this.f8982d;
            e.a(hVar);
            this.f8986h = builder.setAudioAttributes(hVar.a()).setWillPauseWhenDucked(i2).setOnAudioFocusChangeListener(this.f8980b).build();
            this.f8987i = false;
        }
        AudioManager audioManager = this.f8979a;
        e.a(audioManager);
        return audioManager.requestAudioFocus(this.f8986h);
    }

    public final boolean i() {
        h hVar = this.f8982d;
        return hVar != null && hVar.f8969a == 1;
    }

    public final void b() {
        AudioManager audioManager = this.f8979a;
        e.a(audioManager);
        audioManager.abandonAudioFocus(this.f8980b);
    }

    public int c(boolean z) {
        if (this.f8979a == null) {
            return 1;
        }
        if (z) {
            return f();
        }
        return -1;
    }

    public float d() {
        return this.f8985g;
    }

    @RequiresApi(26)
    public final void c() {
        if (this.f8986h != null) {
            AudioManager audioManager = this.f8979a;
            e.a(audioManager);
            audioManager.abandonAudioFocusRequest(this.f8986h);
        }
    }

    public int a(boolean z, int i2) {
        if (this.f8979a == null) {
            return 1;
        }
        if (z) {
            return i2 == 1 ? b(z) : f();
        }
        a();
        return -1;
    }

    public final void a() {
        a(false);
    }

    public final void a(boolean z) {
        if (this.f8984f != 0 || this.f8983e != 0) {
            if (this.f8984f != 1 || this.f8983e == -1 || z) {
                if (i0.f10860a >= 26) {
                    c();
                } else {
                    b();
                }
                this.f8983e = 0;
            }
        }
    }
}
