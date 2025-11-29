package com.kwad.components.core.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.assist.FailReason;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class KsLogoView extends LinearLayout {

    /* renamed from: a */
    TextView f2987a;

    /* renamed from: b */
    ImageView f2988b;
    private boolean c;
    private SimpleImageLoadingListener d = new SimpleImageLoadingListener() { // from class: com.kwad.components.core.widget.KsLogoView.1
        {
            KsLogoView.this = this;
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingComplete(String str, View view, DecodedResult decodedResult) {
            if (KsLogoView.this.e != null) {
                a unused = KsLogoView.this.e;
            }
        }

        @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
        public final void onLoadingFailed(String str, View view, FailReason failReason) {
            KsLogoView.this.a();
            if (KsLogoView.this.e != null) {
                a unused = KsLogoView.this.e;
            }
        }
    };
    private a e;

    /* loaded from: classes6.dex */
    public interface a {
    }

    public KsLogoView(Context context) {
        super(context);
        a(context);
    }

    public KsLogoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public KsLogoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public KsLogoView(Context context, boolean z) {
        super(context);
        if (z) {
            setBackgroundResource(R.drawable.ksad_splash_logo_bg);
        }
        a(context);
    }

    public void a() {
        this.f2988b.setImageDrawable(getContext().getResources().getDrawable(this.c ? R.drawable.ksad_logo_gray : R.drawable.ksad_logo_white));
    }

    private void a(Context context) {
        TextView textView;
        int i;
        inflate(context, R.layout.ksad_logo_layout, this);
        this.f2987a = (TextView) findViewById(R.id.ksad_logo_text);
        this.f2988b = (ImageView) findViewById(R.id.ksad_logo_icon);
        boolean z = getBackground() == null;
        this.c = z;
        if (z) {
            this.f2988b.setImageDrawable(context.getResources().getDrawable(R.drawable.ksad_logo_gray));
            textView = this.f2987a;
            i = -6513508;
        } else {
            this.f2988b.setImageDrawable(context.getResources().getDrawable(R.drawable.ksad_logo_white));
            textView = this.f2987a;
            i = -1711276033;
        }
        textView.setTextColor(i);
    }

    public final void a(AdTemplate adTemplate) {
        View findViewById = findViewById(R.id.ksad_logo_container);
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        String str = this.c ? i.adBaseInfo.adGrayMarkIcon : i.adBaseInfo.adMarkIcon;
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(i.adBaseInfo.adSourceDescription)) {
            if (!TextUtils.isEmpty(i.adBaseInfo.adSourceDescription)) {
                this.f2987a.setText(com.kwad.sdk.core.response.a.a.G(i));
                this.f2987a.setVisibility(0);
            } else {
                this.f2987a.setVisibility(8);
                this.f2987a.setText("");
            }
            if (!TextUtils.isEmpty(str)) {
                KSImageLoader.loadFeeImage(this.f2988b, str, adTemplate, this.d);
                this.f2988b.setVisibility(0);
            } else {
                this.f2988b.setVisibility(8);
                this.f2988b.setImageDrawable(null);
            }
        } else {
            this.f2987a.setVisibility(0);
            this.f2987a.setText(com.kwad.sdk.core.response.a.a.G(i));
            this.f2988b.setVisibility(0);
            a();
            a aVar = this.e;
        }
        findViewById.setVisibility(0);
    }

    public ImageView getIcon() {
        return this.f2988b;
    }

    public TextView getTextView() {
        return this.f2987a;
    }

    public void setLogoLoadFinishListener(a aVar) {
        this.e = aVar;
    }
}
