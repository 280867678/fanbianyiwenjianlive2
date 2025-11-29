package com.kwad.components.ad.reward.widget.tailframe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.kwad.components.ad.reward.l;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSFrameLayout;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class TailFrameView extends KSFrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.components.ad.reward.widget.tailframe.a f2320a;

    /* renamed from: b  reason: collision with root package name */
    private l f2321b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a extends com.kwad.components.ad.reward.widget.tailframe.a implements com.kwad.sdk.widget.c {
        public a() {
            super(R.layout.ksad_video_tf_view_landscape_horizontal);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            KSImageLoader.loadImage(this.d, com.kwad.sdk.core.response.a.a.k(this.f2323b), this.f2322a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b extends com.kwad.components.ad.reward.widget.tailframe.a implements com.kwad.sdk.widget.c {
        private ImageView f;
        private ImageView g;
        private ImageView h;

        public b() {
            super(R.layout.ksad_video_tf_view_landscape_vertical);
        }

        private void d() {
            KSImageLoader.loadImage(this.f, com.kwad.sdk.core.response.a.a.k(this.f2323b), this.f2322a);
            KSImageLoader.loadImage(this.g, com.kwad.sdk.core.response.a.a.k(this.f2323b), this.f2322a);
            KSImageLoader.loadImage(this.h, com.kwad.sdk.core.response.a.a.k(this.f2323b), this.f2322a);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(Context context) {
            super.a(context);
            this.f = (ImageView) this.c.findViewById(R.id.ksad_video_thumb_left);
            this.g = (ImageView) this.c.findViewById(R.id.ksad_video_thumb_mid);
            this.h = (ImageView) this.c.findViewById(R.id.ksad_video_thumb_right);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class c extends com.kwad.components.ad.reward.widget.tailframe.a implements com.kwad.sdk.widget.c {
        private View f;

        public c() {
            super(R.layout.ksad_video_tf_view_portrait_horizontal);
        }

        private void d() {
            AdInfo.AdMaterialInfo.MaterialFeature Q = com.kwad.sdk.core.response.a.a.Q(this.f2323b);
            int i = Q.width;
            int i2 = Q.height;
            int c = com.kwad.sdk.b.kwai.a.c(this.c.getContext());
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            layoutParams.width = c;
            layoutParams.height = (int) (c * (i2 / i));
            KSImageLoader.loadImage(this.d, Q.coverUrl, this.f2322a);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(Context context) {
            super.a(context);
            this.f = this.c.findViewById(R.id.video_cover);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            if (com.kwad.sdk.core.response.a.d.q(this.f2322a)) {
                this.f.setVisibility(8);
                this.e.setVisibility(8);
                this.c.setBackgroundColor(ContextCompat.getColor(this.c.getContext(), R.color.ksad_translucent));
            }
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class d extends com.kwad.components.ad.reward.widget.tailframe.a {
        public d() {
            super(R.layout.ksad_video_tf_view_portrait_vertical);
        }

        @Override // com.kwad.components.ad.reward.widget.tailframe.a
        public final void a(AdTemplate adTemplate, JSONObject jSONObject, com.kwad.components.ad.reward.widget.tailframe.b bVar) {
            super.a(adTemplate, jSONObject, bVar);
            if (com.kwad.sdk.core.response.a.d.q(this.f2322a)) {
                this.c.setBackgroundColor(ContextCompat.getColor(this.c.getContext(), R.color.ksad_translucent));
                this.d.setVisibility(8);
                this.e.setVisibility(8);
            }
            KSImageLoader.loadImage(this.d, com.kwad.sdk.core.response.a.a.k(this.f2323b), this.f2322a);
        }
    }

    public TailFrameView(Context context) {
        super(context);
    }

    public TailFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TailFrameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TailFrameView(Context context, View view) {
        super(context, view);
    }

    private void a(boolean z, boolean z2) {
        if (this.f2320a != null) {
            return;
        }
        this.f2320a = z ? z2 ? new d() : new c() : z2 ? new b() : new a();
    }

    public final void a(Context context, boolean z, boolean z2) {
        a(z, z2);
        this.f2320a.a(context);
        this.f2320a.a(z, z2);
        addView(this.f2320a.a(), -1, -1);
    }

    public final void a(com.kwad.components.ad.reward.widget.tailframe.b bVar) {
        this.f2320a.a(this.f2321b);
        this.f2320a.a(this.f2321b.g, this.f2321b.e, bVar);
    }

    public final void c() {
        this.f2320a.c();
    }

    public final void d() {
        com.kwad.components.ad.reward.widget.tailframe.a aVar = this.f2320a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void setCallerContext(l lVar) {
        this.f2321b = lVar;
    }
}
