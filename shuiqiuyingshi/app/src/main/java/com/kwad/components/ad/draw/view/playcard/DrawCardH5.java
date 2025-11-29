package com.kwad.components.ad.draw.view.playcard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.l.n;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.j;

/* loaded from: classes6.dex */
public class DrawCardH5 extends FrameLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private Context f1449a;

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f1450b;
    private a c;
    private int d;
    private ImageView e;
    private TextView f;
    private TextView g;
    private KsLogoView h;
    private ValueAnimator i;

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b();
    }

    public DrawCardH5(Context context) {
        super(context);
        a(context);
    }

    public DrawCardH5(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public DrawCardH5(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    private void a(int i, int i2) {
        d();
        ValueAnimator a2 = n.a(this, i, i2);
        this.i = a2;
        a2.setInterpolator(new DecelerateInterpolator(2.0f));
        this.i.setDuration(300L);
        this.i.start();
    }

    private void a(Context context) {
        this.f1449a = context;
        inflate(context, R.layout.ksad_draw_card_h5, this);
        this.e = (ImageView) findViewById(R.id.ksad_card_close);
        this.f = (TextView) findViewById(R.id.ksad_card_ad_desc);
        this.g = (TextView) findViewById(R.id.ksad_card_h5_open_btn);
        this.h = (KsLogoView) findViewById(R.id.ksad_draw_h5_logo);
    }

    private void c() {
        a(this.d, 0);
    }

    private void d() {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.i.cancel();
        }
    }

    public final void a() {
        d();
    }

    public final void a(AdTemplate adTemplate, a aVar) {
        this.f1450b = adTemplate;
        AdInfo i = d.i(adTemplate);
        this.c = aVar;
        this.f.setText(com.kwad.sdk.core.response.a.a.z(i));
        this.g.setText(com.kwad.sdk.core.response.a.a.H(i));
        this.e.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.h.a(adTemplate);
        setOnClickListener(this);
        this.f.measure(View.MeasureSpec.makeMeasureSpec((j.b(this.f1449a) - (com.kwad.sdk.b.kwai.a.a(this.f1449a, 16.0f) * 2)) - (com.kwad.sdk.b.kwai.a.a(this.f1449a, 10.0f) * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.d = com.kwad.sdk.b.kwai.a.a(this.f1449a, 100.0f) + this.f.getMeasuredHeight();
    }

    public final void b() {
        a(0, this.d);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != this.e) {
            com.kwad.components.core.c.a.a.a(new a.C0278a(getContext()).a(this.f1450b).a(new a.b() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardH5.1
                @Override // com.kwad.components.core.c.a.a.b
                public final void a() {
                    if (DrawCardH5.this.c != null) {
                        DrawCardH5.this.c.b();
                    }
                }
            }));
            return;
        }
        c();
        a aVar = this.c;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }
}
