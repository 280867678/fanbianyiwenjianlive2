package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.ConstantUtils;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGADrawable;

/* renamed from: com.slzhibo.library.ui.view.custom.LYThermometerView */
/* loaded from: classes2.dex */
public class LYThermometerView extends RelativeLayout {

    /* renamed from: b */
    public ImageView f6051b;

    /* renamed from: c */
    public ImageView f6052c;

    /* renamed from: d */
    public ProgressBar f6053d;

    /* renamed from: e */
    public View f6054e;

    /* renamed from: f */
    public SVGAImageView f6055f;

    /* renamed from: g */
    public SVGAParser f6056g;

    /* renamed from: com.slzhibo.library.ui.view.custom.LYThermometerView$a */
    /* loaded from: classes2.dex */
    public class C2318a extends SimpleSVGACallBack {
        public C2318a() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleSVGACallBack, p067e.p304t.p305a.p316h.p328f.p352k.p357b0.SVGACallback
        /* renamed from: a */
        public void mo2833a() {
            super.mo2833a();
            LYThermometerView.this.m16460c();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.custom.LYThermometerView$b */
    /* loaded from: classes2.dex */
    public class C2319b implements SVGAParser.AbstractC3036c {
        public C2319b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1607a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.svga.SVGAParser.AbstractC3036c
        /* renamed from: a */
        public void mo1606a(SVGAVideoEntity sVGAVideoEntity) {
            if (LYThermometerView.this.f6055f != null) {
                LYThermometerView.this.f6055f.setClearsAfterDetached(false);
                LYThermometerView.this.f6055f.setVisibility(0);
                LYThermometerView.this.f6055f.setImageDrawable(new SVGADrawable(sVGAVideoEntity));
                LYThermometerView.this.f6055f.m13368e();
            }
        }
    }

    public LYThermometerView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final void m16460c() {
        this.f6054e.setVisibility(4);
        if (this.f6056g != null && this.f6055f.m13371c()) {
            this.f6055f.m13367f();
        }
    }

    public LYThermometerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m16464a(Context context) {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_ly_thermometer_view, this);
        this.f6051b = (ImageView) findViewById(R$id.iv_thermometer_top);
        this.f6052c = (ImageView) findViewById(R$id.iv_thermometer_bottom);
        this.f6055f = (SVGAImageView) findViewById(R$id.iv_explosion);
        this.f6054e = findViewById(R$id.rl_explosion_bg);
        this.f6053d = (ProgressBar) findViewById(R$id.pb_progress);
        this.f6055f.setCallback(new C2318a());
    }

    /* renamed from: b */
    public final void m16462b() {
        this.f6054e.setVisibility(0);
        m16466a();
        if (!this.f6055f.m13371c()) {
            this.f6055f.m13368e();
        }
    }

    public LYThermometerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m16464a(context);
    }

    /* renamed from: a */
    public void m16465a(int i, int i2, boolean z) {
        this.f6053d.setMax(i2);
        if (i > 0) {
            this.f6053d.setVisibility(0);
            this.f6052c.setVisibility(0);
            this.f6053d.setProgress(i);
            if (i >= i2) {
                this.f6051b.setVisibility(0);
                if (z) {
                    m16462b();
                    return;
                }
                return;
            }
            this.f6051b.setVisibility(4);
            return;
        }
        this.f6053d.setVisibility(4);
        this.f6052c.setVisibility(4);
        this.f6051b.setVisibility(4);
    }

    /* renamed from: a */
    public final void m16466a() {
        if (this.f6056g == null) {
            this.f6055f.setLoops(1);
            this.f6056g = new SVGAParser(getContext());
            this.f6056g.m13346b(ConstantUtils.LY_THERMOMETER_PATH, new C2319b());
        }
    }
}
