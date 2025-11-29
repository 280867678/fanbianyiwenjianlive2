package com.kwad.components.ad.reward.widget.actionbar;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.widget.AppScoreView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.c.a.b;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.c;
import com.kwad.sdk.widget.f;

/* loaded from: classes6.dex */
public class ActionBarAppPortrait extends LinearLayout implements c {

    /* renamed from: a  reason: collision with root package name */
    private ImageView f2303a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f2304b;
    private TextView c;
    private AppScoreView d;
    private TextView e;
    private TextProgressBar f;
    private View g;
    private AdTemplate h;
    private AdInfo i;
    private a j;
    private b k;
    private KsAppDownloadListener l;

    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    public ActionBarAppPortrait(Context context) {
        this(context, null);
    }

    public ActionBarAppPortrait(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionBarAppPortrait(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    private void a() {
        inflate(getContext(), R.layout.ksad_video_actionbar_app_portrait, this);
        this.f2303a = (ImageView) findViewById(R.id.ksad_app_icon);
        this.f2304b = (TextView) findViewById(R.id.ksad_app_title);
        this.c = (TextView) findViewById(R.id.ksad_app_desc);
        this.d = (AppScoreView) findViewById(R.id.ksad_app_score);
        this.e = (TextView) findViewById(R.id.ksad_app_download_count);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(R.id.ksad_app_download_btn);
        this.f = textProgressBar;
        textProgressBar.setTextDimen(com.kwad.sdk.b.kwai.a.a(getContext(), 16.0f));
        this.f.setTextColor(-1);
        this.g = findViewById(R.id.ksad_download_bar_cover);
    }

    private void a(View view, final boolean z) {
        boolean z2 = true;
        int i = view == this.g ? 1 : 2;
        a.C0278a a2 = new a.C0278a(view.getContext()).a(this.h).a(this.k);
        if (view != this.f) {
            z2 = false;
        }
        com.kwad.components.core.c.a.a.a(a2.a(z2).a(i).a(new a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortrait.2
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                if (ActionBarAppPortrait.this.j != null) {
                    ActionBarAppPortrait.this.j.a(z);
                }
            }
        }));
    }

    private void b() {
        String D = com.kwad.sdk.core.response.a.a.D(this.i);
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(D);
        float E = com.kwad.sdk.core.response.a.a.E(this.i);
        if (E < 3.0f) {
            z = false;
        }
        if (z2 && z) {
            ((LinearLayout.LayoutParams) this.f2304b.getLayoutParams()).bottomMargin = com.kwad.sdk.b.kwai.a.a(getContext(), 1.0f);
            ((LinearLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = com.kwad.sdk.b.kwai.a.a(getContext(), 1.0f);
            this.e.setText(D);
            this.e.setVisibility(0);
            this.d.setVisibility(0);
            this.d.setScore(E);
            this.c.setVisibility(8);
        } else if (z2) {
            this.e.setText(D);
            this.e.setVisibility(0);
            this.d.setVisibility(8);
            this.c.setVisibility(8);
        } else if (z) {
            this.e.setVisibility(8);
            this.d.setScore(E);
            this.d.setVisibility(0);
            this.c.setVisibility(8);
        } else {
            this.c.setText(com.kwad.sdk.core.response.a.a.z(this.i));
            this.e.setVisibility(8);
            this.d.setVisibility(8);
            this.c.setVisibility(0);
        }
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.l == null) {
            this.l = new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortrait.1
                @Override // com.kwad.sdk.core.download.kwai.a
                public final void a(int i) {
                    ActionBarAppPortrait.this.f.a(com.kwad.sdk.core.response.a.a.b(i), i);
                    ActionBarAppPortrait.this.g.setVisibility(8);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    ActionBarAppPortrait.this.f.a(com.kwad.sdk.core.response.a.a.H(ActionBarAppPortrait.this.i), 0);
                    ActionBarAppPortrait.this.g.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    ActionBarAppPortrait.this.f.a(com.kwad.sdk.core.response.a.a.a(ActionBarAppPortrait.this.h), 0);
                    ActionBarAppPortrait.this.g.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    ActionBarAppPortrait.this.f.a(com.kwad.sdk.core.response.a.a.H(ActionBarAppPortrait.this.i), 0);
                    ActionBarAppPortrait.this.g.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    ActionBarAppPortrait.this.f.a(com.kwad.sdk.core.response.a.a.n(ActionBarAppPortrait.this.i), 0);
                    ActionBarAppPortrait.this.g.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    ActionBarAppPortrait.this.f.a(com.kwad.sdk.core.response.a.a.a(i), i);
                    ActionBarAppPortrait.this.g.setVisibility(8);
                }
            };
        }
        return this.l;
    }

    public final void a(AdTemplate adTemplate, b bVar, a aVar) {
        this.h = adTemplate;
        AdInfo i = d.i(adTemplate);
        this.i = i;
        this.j = aVar;
        this.k = bVar;
        KSImageLoader.loadAppIcon(this.f2303a, com.kwad.sdk.core.response.a.a.aE(i), adTemplate, 12);
        this.f2304b.setText(com.kwad.sdk.core.response.a.a.aC(this.i));
        b();
        this.f.a(com.kwad.sdk.core.response.a.a.H(this.i), 0);
        b bVar2 = this.k;
        if (bVar2 != null) {
            bVar2.a(getAppDownloadListener());
        }
        setClickable(true);
        new f(this, this);
        new f(this.g, this);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.h)) {
            a(view, false);
        }
    }
}
