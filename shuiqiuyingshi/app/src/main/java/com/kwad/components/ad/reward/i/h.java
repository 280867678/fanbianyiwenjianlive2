package com.kwad.components.ad.reward.i;

import android.content.Context;
import android.text.SpannableString;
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
public final class h extends d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f1975a;

    /* renamed from: b  reason: collision with root package name */
    private ViewGroup f1976b;
    private KSCornerImageView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private KSCornerImageView g;
    private View h;
    private b i;
    private boolean j;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f1977a;

        /* renamed from: b  reason: collision with root package name */
        private String f1978b;
        private String c;
        private String d;
        private SpannableString e;

        a() {
        }

        static a a(AdTemplate adTemplate) {
            if (adTemplate == null) {
                return null;
            }
            AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
            a aVar = new a();
            aVar.d = com.kwad.components.ad.c.b.d();
            aVar.f1978b = com.kwad.sdk.core.response.a.a.aX(i);
            aVar.f1977a = com.kwad.sdk.core.response.a.a.aY(i);
            aVar.c = com.kwad.sdk.core.response.a.a.aZ(i);
            aVar.e = com.kwad.sdk.core.response.a.a.a(i, com.kwad.components.core.widget.f.f3012a);
            return aVar;
        }

        public final CharSequence a(boolean z) {
            SpannableString spannableString;
            return (!z && (spannableString = this.e) != null) ? spannableString : this.f1978b;
        }

        public final String a() {
            return this.f1977a;
        }
    }

    public h(ViewGroup viewGroup, boolean z, b bVar) {
        this.f1975a = viewGroup;
        this.j = z;
        this.i = bVar;
        c();
    }

    private void c() {
        this.f1976b = (ViewGroup) this.f1975a.findViewById(R.id.ksad_reward_follow_root);
        this.c = (KSCornerImageView) this.f1975a.findViewById(R.id.ksad_reward_follow_icon);
        this.d = (TextView) this.f1975a.findViewById(R.id.ksad_reward_follow_name);
        this.e = (TextView) this.f1975a.findViewById(R.id.ksad_reward_follow_desc);
        this.f = (TextView) this.f1975a.findViewById(R.id.ksad_reward_follow_btn_follow);
        this.g = (KSCornerImageView) this.f1975a.findViewById(R.id.ksad_reward_follow_kwai_logo);
        this.h = this.f1975a.findViewById(R.id.ksad_reward_text_aera);
        this.f.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.h.setOnClickListener(this);
        Context context = this.f1975a.getContext();
        if (!ae.e(context)) {
            ViewGroup.LayoutParams layoutParams = this.f1975a.getLayoutParams();
            if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_follow_card_width_horizontal);
            this.f1975a.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.f1976b;
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        super.a(wVar);
        AdTemplate a2 = wVar.a();
        a a3 = a.a(a2);
        if (a3 == null) {
            return;
        }
        this.c.setVisibility(this.j ? 8 : 0);
        KSImageLoader.loadImage(this.c, a3.c, a2);
        String c = com.kwad.components.ad.c.b.c();
        if (!at.a(c)) {
            KSImageLoader.loadImage(this.g, c, a2);
        }
        this.d.setText(a3.a());
        this.e.setText(a3.a(this.j));
        this.f.setText(a3.d);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.i == null) {
            return;
        }
        if (view.equals(this.f)) {
            this.i.d();
        } else if (view.equals(this.c)) {
            this.i.e();
        } else if (!view.equals(this.h)) {
        } else {
            this.i.g();
        }
    }
}
