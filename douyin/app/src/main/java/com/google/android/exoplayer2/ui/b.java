package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.decoder.d;
import com.google.android.exoplayer2.z;
import java.util.Locale;

/* compiled from: DebugTextViewHelper.java */
/* loaded from: classes.dex */
public class b extends Player.a implements Runnable {
    private static final int r0 = 1000;
    private final z o0;
    private final TextView p0;
    private boolean q0;

    public b(z zVar, TextView textView) {
        this.o0 = zVar;
        this.p0 = textView;
    }

    @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
    public final void a(boolean z, int i) {
        i();
    }

    @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
    public final void b(int i) {
        i();
    }

    protected String c() {
        return d() + f() + b();
    }

    protected String d() {
        int playbackState = this.o0.getPlaybackState();
        return String.format("playWhenReady:%s playbackState:%s window:%s", Boolean.valueOf(this.o0.e()), playbackState != 1 ? playbackState != 2 ? playbackState != 3 ? playbackState != 4 ? "unknown" : "ended" : "ready" : "buffering" : "idle", Integer.valueOf(this.o0.n()));
    }

    protected String f() {
        Format K = this.o0.K();
        if (K == null) {
            return "";
        }
        return "\n" + K.t0 + "(id:" + K.o0 + " r:" + K.y0 + "x" + K.z0 + a(K.C0) + a(this.o0.J()) + ")";
    }

    public final void g() {
        if (!this.q0) {
            this.q0 = true;
            this.o0.a(this);
            i();
        }
    }

    public final void h() {
        if (this.q0) {
            this.q0 = false;
            this.o0.b(this);
            this.p0.removeCallbacks(this);
        }
    }

    @SuppressLint({"SetTextI18n"})
    protected final void i() {
        this.p0.setText(c());
        this.p0.removeCallbacks(this);
        this.p0.postDelayed(this, 1000L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        i();
    }

    private static String a(d dVar) {
        if (dVar == null) {
            return "";
        }
        dVar.a();
        return " sib:" + dVar.f4564d + " sb:" + dVar.f + " rb:" + dVar.e + " db:" + dVar.g + " mcdb:" + dVar.h + " dk:" + dVar.i;
    }

    protected String b() {
        Format G = this.o0.G();
        if (G == null) {
            return "";
        }
        return "\n" + G.t0 + "(id:" + G.o0 + " hz:" + G.H0 + " ch:" + G.G0 + a(this.o0.F()) + ")";
    }

    private static String a(float f) {
        if (f == -1.0f || f == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f));
    }
}
