package com.google.android.exoplayer2.p217ui;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C5955ae;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.p194c.C6032d;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.ui.b */
/* loaded from: classes4.dex */
public class RunnableC6716b extends AbstractC6873x.AbstractC6874a implements Runnable {

    /* renamed from: a */
    private static final int f22038a = 1000;

    /* renamed from: b */
    private final C5955ae f22039b;

    /* renamed from: c */
    private final TextView f22040c;

    /* renamed from: d */
    private boolean f22041d;

    public RunnableC6716b(C5955ae aeVar, TextView textView) {
        this.f22039b = aeVar;
        this.f22040c = textView;
    }

    /* renamed from: a */
    public final void m48175a() {
        if (!this.f22041d) {
            this.f22041d = true;
            this.f22039b.mo47427a(this);
            m48171c();
        }
    }

    /* renamed from: b */
    public final void m48172b() {
        if (this.f22041d) {
            this.f22041d = false;
            this.f22039b.mo47423b(this);
            this.f22040c.removeCallbacks(this);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onPlayerStateChanged(boolean z, int i) {
        m48171c();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public final void onPositionDiscontinuity(int i) {
        m48171c();
    }

    @Override // java.lang.Runnable
    public final void run() {
        m48171c();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    protected final void m48171c() {
        this.f22040c.setText(m48170d());
        this.f22040c.removeCallbacks(this);
        this.f22040c.postDelayed(this, 1000L);
    }

    /* renamed from: d */
    protected String m48170d() {
        return m48169e() + m48168f() + m48167g();
    }

    /* renamed from: e */
    protected String m48169e() {
        int d = this.f22039b.mo47418d();
        return String.format("playWhenReady:%s playbackState:%s window:%s", Boolean.valueOf(this.f22039b.mo47416f()), d != 1 ? d != 2 ? d != 3 ? d != 4 ? "unknown" : "ended" : "ready" : "buffering" : "idle", Integer.valueOf(this.f22039b.mo47406p()));
    }

    /* renamed from: f */
    protected String m48168f() {
        Format N = this.f22039b.m51072N();
        if (N == null) {
            return "";
        }
        return "\n" + N.f17199h + "(id:" + N.f17194c + " r:" + N.f17204m + "x" + N.f17205n + m48174a(N.f17208q) + m48173a(this.f22039b.m51069Q()) + ")";
    }

    /* renamed from: g */
    protected String m48167g() {
        Format O = this.f22039b.m51071O();
        if (O == null) {
            return "";
        }
        return "\n" + O.f17199h + "(id:" + O.f17194c + " hz:" + O.f17213v + " ch:" + O.f17212u + m48173a(this.f22039b.m51068R()) + ")";
    }

    /* renamed from: a */
    private static String m48173a(C6032d dVar) {
        if (dVar == null) {
            return "";
        }
        dVar.m50767a();
        return " sib:" + dVar.f17815d + " sb:" + dVar.f17817f + " rb:" + dVar.f17816e + " db:" + dVar.f17818g + " mcdb:" + dVar.f17819h + " dk:" + dVar.f17820i;
    }

    /* renamed from: a */
    private static String m48174a(float f) {
        if (f == -1.0f || f == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f));
    }
}
