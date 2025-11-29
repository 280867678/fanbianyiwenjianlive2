package com.google.android.exoplayer2.p180ui;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.b */
/* loaded from: classes.dex */
public class DebugTextViewHelper extends Player.AbstractC2063a implements Runnable {

    /* renamed from: a */
    private static final int f17941a = 1000;

    /* renamed from: b */
    private final SimpleExoPlayer f17942b;

    /* renamed from: c */
    private final TextView f17943c;

    /* renamed from: d */
    private boolean f17944d;

    public DebugTextViewHelper(SimpleExoPlayer abVar, TextView textView) {
        this.f17942b = abVar;
        this.f17943c = textView;
    }

    /* renamed from: b */
    public final void m20695b() {
        if (!this.f17944d) {
            this.f17944d = true;
            this.f17942b.mo22743a(this);
            m20693d();
        }
    }

    /* renamed from: c */
    public final void m20694c() {
        if (this.f17944d) {
            this.f17944d = false;
            this.f17942b.mo22729b(this);
            this.f17943c.removeCallbacks(this);
        }
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: a */
    public final void mo324a(boolean z, int i) {
        m20693d();
    }

    @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
    /* renamed from: b */
    public final void mo322b(int i) {
        m20693d();
    }

    @Override // java.lang.Runnable
    public final void run() {
        m20693d();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    protected final void m20693d() {
        this.f17943c.setText(m20692e());
        this.f17943c.removeCallbacks(this);
        this.f17943c.postDelayed(this, 1000L);
    }

    /* renamed from: e */
    protected String m20692e() {
        return m20691f() + m20690g() + m20689h();
    }

    /* renamed from: f */
    protected String m20691f() {
        String str;
        switch (this.f17942b.mo22723d()) {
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
        return String.format("playWhenReady:%s playbackState:%s window:%s", Boolean.valueOf(this.f17942b.mo22721f()), str, Integer.valueOf(this.f17942b.mo22711p()));
    }

    /* renamed from: g */
    protected String m20690g() {
        Format N = this.f17942b.m23719N();
        if (N == null) {
            return "";
        }
        return "\n" + N.f13187h + "(id:" + N.f13182c + " r:" + N.f13192m + "x" + N.f13193n + m20697a(N.f13196q) + m20696a(this.f17942b.m23716Q()) + ")";
    }

    /* renamed from: h */
    protected String m20689h() {
        Format O = this.f17942b.m23718O();
        if (O == null) {
            return "";
        }
        return "\n" + O.f13187h + "(id:" + O.f13182c + " hz:" + O.f13201v + " ch:" + O.f13200u + m20696a(this.f17942b.m23715R()) + ")";
    }

    /* renamed from: a */
    private static String m20696a(DecoderCounters dVar) {
        if (dVar == null) {
            return "";
        }
        dVar.m23398a();
        return " sib:" + dVar.f13688d + " sb:" + dVar.f13690f + " rb:" + dVar.f13689e + " db:" + dVar.f13691g + " mcdb:" + dVar.f13692h + " dk:" + dVar.f13693i;
    }

    /* renamed from: a */
    private static String m20697a(float f) {
        if (f == -1.0f || f == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f));
    }
}
