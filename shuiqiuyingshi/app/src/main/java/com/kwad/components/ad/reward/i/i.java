package com.kwad.components.ad.reward.i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.at;

/* loaded from: classes6.dex */
public final class i extends d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f1979a;

    /* renamed from: b  reason: collision with root package name */
    private ViewGroup f1980b;
    private KSCornerImageView c;
    private TextView d;
    private KSCornerImageView e;
    private b f;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f1981a;

        /* renamed from: b  reason: collision with root package name */
        private String f1982b;

        a() {
        }

        static a a(AdTemplate adTemplate) {
            if (adTemplate == null) {
                return null;
            }
            AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
            a aVar = new a();
            aVar.f1982b = com.kwad.components.ad.c.b.a();
            aVar.f1981a = com.kwad.sdk.core.response.a.a.aZ(i);
            return aVar;
        }
    }

    public i(ViewGroup viewGroup, b bVar) {
        this.f1979a = viewGroup;
        this.f = bVar;
        c();
    }

    private void c() {
        this.c = (KSCornerImageView) this.f1979a.findViewById(R.id.ksad_reward_followed_icon);
        this.d = (TextView) this.f1979a.findViewById(R.id.ksad_reward_followed_btn_follow);
        this.e = (KSCornerImageView) this.f1979a.findViewById(R.id.ksad_reward_followed_kwai_logo);
        this.f1980b = (ViewGroup) this.f1979a.findViewById(R.id.ksad_reward_followed_root);
        this.d.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.f1980b.setOnClickListener(this);
        if (!ae.e(this.f1979a.getContext())) {
            ViewGroup.LayoutParams layoutParams = this.f1979a.getLayoutParams();
            if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                return;
            }
            this.f1979a.setLayoutParams((FrameLayout.LayoutParams) layoutParams);
        }
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.f1980b;
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        super.a(wVar);
        AdTemplate a2 = wVar.a();
        a a3 = a.a(a2);
        if (a3 == null) {
            return;
        }
        this.d.setText(a3.f1982b);
        KSImageLoader.loadImage(this.c, a3.f1981a, a2);
        String c = com.kwad.components.ad.c.b.c();
        if (at.a(c)) {
            return;
        }
        KSImageLoader.loadImage(this.e, c, a2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f == null) {
            return;
        }
        if (view.equals(this.d)) {
            this.f.d();
        } else if (view.equals(this.c)) {
            this.f.e();
        } else if (!view.equals(this.f1980b)) {
        } else {
            this.f.g();
        }
    }
}
