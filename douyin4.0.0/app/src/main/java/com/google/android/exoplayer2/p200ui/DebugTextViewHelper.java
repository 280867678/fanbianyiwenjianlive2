package com.google.android.exoplayer2.p200ui;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.b */
/* loaded from: classes.dex */
public class DebugTextViewHelper extends Player.AbstractC2425a implements Runnable {

    /* renamed from: a */
    private static final int f19967a = 1000;

    /* renamed from: b */
    private final SimpleExoPlayer f19968b;

    /* renamed from: c */
    private final TextView f19969c;

    /* renamed from: d */
    private boolean f19970d;

    public DebugTextViewHelper(SimpleExoPlayer abVar, TextView textView) {
        this.f19968b = abVar;
        this.f19969c = textView;
    }

    /* renamed from: b */
    public final void m23280b() {
        if (!this.f19970d) {
            this.f19970d = true;
            this.f19968b.mo25328a(this);
            m23278d();
        }
    }

    /* renamed from: c */
    public final void m23279c() {
        if (this.f19970d) {
            this.f19970d = false;
            this.f19968b.mo25314b(this);
            this.f19969c.removeCallbacks(this);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: a */
    public final void mo324a(boolean z, int i) {
        m23278d();
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
    /* renamed from: b */
    public final void mo323b(int i) {
        m23278d();
    }

    @Override // java.lang.Runnable
    public final void run() {
        m23278d();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    protected final void m23278d() {
        this.f19969c.setText(m23277e());
        this.f19969c.removeCallbacks(this);
        this.f19969c.postDelayed(this, 1000L);
    }

    /* renamed from: e */
    protected String m23277e() {
        return m23276f() + m23275g() + m23274h();
    }

    /* renamed from: f */
    protected String m23276f() {
        String str;
        switch (this.f19968b.mo25308d()) {
            case 1:
                str = "idle";
                break;
            case 2:
                str = "buffering";
                break;
            case 3:
                str = "ready";
                break;
            case 4:
                str = "ended";
                break;
            default:
                str = "unknown";
                break;
        }
        return String.format("playWhenReady:%s playbackState:%s window:%s", Boolean.valueOf(this.f19968b.mo25306f()), str, Integer.valueOf(this.f19968b.mo25296p()));
    }

    /* renamed from: g */
    protected String m23275g() {
        Format N = this.f19968b.m26304N();
        if (N == null) {
            return "";
        }
        return "\n" + N.f15213h + "(id:" + N.f15208c + " r:" + N.f15218m + "x" + N.f15219n + m23282a(N.f15222q) + m23281a(this.f19968b.m26301Q()) + ")";
    }

    /* renamed from: h */
    protected String m23274h() {
        Format O = this.f19968b.m26303O();
        if (O == null) {
            return "";
        }
        return "\n" + O.f15213h + "(id:" + O.f15208c + " hz:" + O.f15227v + " ch:" + O.f15226u + m23281a(this.f19968b.m26300R()) + ")";
    }

    /* renamed from: a */
    private static String m23281a(DecoderCounters dVar) {
        if (dVar == null) {
            return "";
        }
        dVar.m25983a();
        return " sib:" + dVar.f15714d + " sb:" + dVar.f15716f + " rb:" + dVar.f15715e + " db:" + dVar.f15717g + " mcdb:" + dVar.f15718h + " dk:" + dVar.f15719i;
    }

    /* renamed from: a */
    private static String m23282a(float f) {
        if (f == -1.0f || f == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f));
    }
}
