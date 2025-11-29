package tencent.p679v4;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Objects;
import tencent.p583s1.outline;
import tencent.p679v4.AudioFocusManager;
import tencent.p679v4.SimpleExoPlayer;
import tencent.p681v6.C5817h0;
import tencent.p741x4.AudioAttributes;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v4.g0 */
/* loaded from: classes.dex */
public final class AudioFocusManager {

    /* renamed from: a */
    public final AudioManager f21844a;

    /* renamed from: b */
    public final C5733a f21845b;

    /* renamed from: c */
    public AbstractC5734b f21846c;

    /* renamed from: d */
    public AudioAttributes f21847d;

    /* renamed from: f */
    public int f21849f;

    /* renamed from: h */
    public AudioFocusRequest f21851h;

    /* renamed from: g */
    public float f21850g = 1.0f;

    /* renamed from: e */
    public int f21848e = 0;

    /* compiled from: AudioFocusManager.java */
    /* renamed from: tencent.v4.g0$a */
    /* loaded from: classes.dex */
    public class C5733a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: a */
        public final Handler f21852a;

        public C5733a(Handler handler) {
            this.f21852a = handler;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            this.f21852a.post(new Runnable() { // from class: tencent.v4.b
                @Override // java.lang.Runnable
                public final void run() {
                    AudioFocusManager.C5733a aVar = AudioFocusManager.C5733a.this;
                    int i2 = i;
                    AudioFocusManager g0Var = AudioFocusManager.this;
                    Objects.requireNonNull(g0Var);
                    boolean z = true;
                    if (i2 == -3 || i2 == -2) {
                        if (i2 != -2) {
                            AudioAttributes oVar = g0Var.f21847d;
                            if (oVar == null || oVar.f25039a != 1) {
                                z = false;
                            }
                            if (!z) {
                                g0Var.m2826d(3);
                                return;
                            }
                        }
                        g0Var.m2828b(0);
                        g0Var.m2826d(2);
                    } else if (i2 == -1) {
                        g0Var.m2828b(-1);
                        g0Var.m2829a();
                    } else if (i2 != 1) {
                        outline.m3624h0(38, "Unknown focus change type: ", i2, "AudioFocusManager");
                    } else {
                        g0Var.m2826d(1);
                        g0Var.m2828b(1);
                    }
                }
            });
        }
    }

    /* compiled from: AudioFocusManager.java */
    /* renamed from: tencent.v4.g0$b */
    /* loaded from: classes.dex */
    public interface AbstractC5734b {
    }

    public AudioFocusManager(Context context, Handler handler, AbstractC5734b bVar) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        Objects.requireNonNull(audioManager);
        this.f21844a = audioManager;
        this.f21846c = bVar;
        this.f21845b = new C5733a(handler);
    }

    /* renamed from: a */
    public final void m2829a() {
        if (this.f21848e != 0) {
            if (C6958m0.f26345a >= 26) {
                AudioFocusRequest audioFocusRequest = this.f21851h;
                if (audioFocusRequest != null) {
                    this.f21844a.abandonAudioFocusRequest(audioFocusRequest);
                }
            } else {
                this.f21844a.abandonAudioFocus(this.f21845b);
            }
            m2826d(0);
        }
    }

    /* renamed from: b */
    public final void m2828b(int i) {
        AbstractC5734b bVar = this.f21846c;
        if (bVar != null) {
            SimpleExoPlayer.SurfaceHolder$CallbackC5780c cVar = (SimpleExoPlayer.SurfaceHolder$CallbackC5780c) bVar;
            boolean p = SimpleExoPlayer.this.mo2598p();
            SimpleExoPlayer.this.m2606h0(p, i, SimpleExoPlayer.m2625V(p, i));
        }
    }

    /* renamed from: c */
    public void m2827c(AudioAttributes oVar) {
        if (!C6958m0.m628a(this.f21847d, null)) {
            this.f21847d = null;
            this.f21849f = 0;
            C5817h0.m2457g(true, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        }
    }

    /* renamed from: d */
    public final void m2826d(int i) {
        if (this.f21848e != i) {
            this.f21848e = i;
            float f = i == 3 ? 0.2f : 1.0f;
            if (this.f21850g != f) {
                this.f21850g = f;
                AbstractC5734b bVar = this.f21846c;
                if (bVar != null) {
                    SimpleExoPlayer x1Var = SimpleExoPlayer.this;
                    x1Var.m2619a0(1, 2, Float.valueOf(x1Var.f22133F * x1Var.f22153o.f21850g));
                }
            }
        }
    }

    /* renamed from: e */
    public int m2825e(boolean z, int i) {
        int i2;
        AudioFocusRequest.Builder builder;
        int i3 = 1;
        if (i == 1 || this.f21849f != 1) {
            m2829a();
            return z ? 1 : -1;
        } else if (!z) {
            return -1;
        } else {
            if (this.f21848e != 1) {
                if (C6958m0.f26345a >= 26) {
                    AudioFocusRequest audioFocusRequest = this.f21851h;
                    if (audioFocusRequest == null) {
                        if (audioFocusRequest == null) {
                            builder = new AudioFocusRequest.Builder(this.f21849f);
                        } else {
                            builder = new AudioFocusRequest.Builder(this.f21851h);
                        }
                        AudioAttributes oVar = this.f21847d;
                        boolean z2 = oVar != null && oVar.f25039a == 1;
                        Objects.requireNonNull(oVar);
                        this.f21851h = builder.setAudioAttributes(oVar.m1428a()).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(this.f21845b).build();
                    }
                    i2 = this.f21844a.requestAudioFocus(this.f21851h);
                } else {
                    AudioManager audioManager = this.f21844a;
                    C5733a aVar = this.f21845b;
                    AudioAttributes oVar2 = this.f21847d;
                    Objects.requireNonNull(oVar2);
                    i2 = audioManager.requestAudioFocus(aVar, C6958m0.m603z(oVar2.f25041c), this.f21849f);
                }
                if (i2 == 1) {
                    m2826d(1);
                } else {
                    m2826d(0);
                    i3 = -1;
                }
            }
            return i3;
        }
    }
}
