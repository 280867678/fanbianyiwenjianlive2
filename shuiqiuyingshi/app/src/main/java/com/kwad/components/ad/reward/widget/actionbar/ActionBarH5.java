package com.kwad.components.ad.reward.widget.actionbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.c;
import com.kwad.sdk.widget.f;

/* loaded from: classes6.dex */
public class ActionBarH5 extends FrameLayout implements c {

    /* renamed from: a  reason: collision with root package name */
    private TextView f2313a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f2314b;
    private AdTemplate c;
    private a d;
    private View e;

    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    public ActionBarH5(Context context) {
        super(context);
        a(context);
    }

    public ActionBarH5(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public ActionBarH5(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    private void a(Context context) {
        inflate(context, R.layout.ksad_video_actionbar_h5, this);
        this.f2313a = (TextView) findViewById(R.id.ksad_h5_ad_desc);
        this.f2314b = (TextView) findViewById(R.id.ksad_h5_open_btn);
        this.e = findViewById(R.id.ksad_download_bar_cover);
    }

    private void a(View view, final boolean z) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(view.getContext()).a(this.c).a(view == this.e ? 1 : 2).a(new a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarH5.1
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                if (ActionBarH5.this.d != null) {
                    ActionBarH5.this.d.a(z);
                }
            }
        }));
    }

    public final void a(AdTemplate adTemplate, a aVar) {
        this.c = adTemplate;
        this.d = aVar;
        AdInfo i = d.i(adTemplate);
        this.f2313a.setText(com.kwad.sdk.core.response.a.a.z(i));
        this.f2314b.setText(com.kwad.sdk.core.response.a.a.H(i));
        setClickable(true);
        this.e.setClickable(true);
        new f(this.e, this);
        new f(this, this);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.c)) {
            a(view, false);
        }
    }
}
