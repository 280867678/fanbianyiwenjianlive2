package com.kwad.components.ad.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class DownloadProgressView extends FrameLayout {

    /* renamed from: a */
    protected TextProgressBar f2476a;

    /* renamed from: b */
    protected TextView f2477b;
    protected AdTemplate c;
    protected AdInfo d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Drawable i;
    private Drawable j;
    private String k;
    private final KsAppDownloadListener l;

    public DownloadProgressView(Context context) {
        this(context, null);
    }

    public DownloadProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DownloadProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.ad.widget.DownloadProgressView.2
            {
                DownloadProgressView.this = this;
            }

            @Override // com.kwad.sdk.core.download.kwai.a
            public final void a(int i2) {
                DownloadProgressView.this.f2477b.setVisibility(8);
                DownloadProgressView.this.f2476a.setVisibility(0);
                DownloadProgressView.this.f2476a.a(com.kwad.sdk.core.response.a.a.a(), i2);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                DownloadProgressView.this.f2477b.setText(com.kwad.sdk.core.response.a.a.H(DownloadProgressView.this.d));
                DownloadProgressView.this.f2477b.setVisibility(0);
                DownloadProgressView.this.f2476a.setVisibility(8);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                DownloadProgressView.this.f2477b.setVisibility(8);
                DownloadProgressView.this.f2476a.setVisibility(0);
                DownloadProgressView.this.f2476a.a(com.kwad.sdk.core.response.a.a.a(DownloadProgressView.this.c), DownloadProgressView.this.f2476a.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                DownloadProgressView.this.f2477b.setText(com.kwad.sdk.core.response.a.a.H(DownloadProgressView.this.d));
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                DownloadProgressView.this.f2477b.setVisibility(8);
                DownloadProgressView.this.f2476a.setVisibility(0);
                DownloadProgressView.this.f2476a.a(com.kwad.sdk.core.response.a.a.n(DownloadProgressView.this.d), DownloadProgressView.this.f2476a.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i2) {
                DownloadProgressView.this.f2477b.setVisibility(8);
                DownloadProgressView.this.f2476a.setVisibility(0);
                DownloadProgressView.this.f2476a.a(com.kwad.sdk.core.response.a.a.a(i2, DownloadProgressView.this.k), i2);
            }
        };
        a(context, attributeSet);
        a(context);
    }

    private void a(Context context) {
        inflate(context, R.layout.ksad_download_progress_layout, this);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(R.id.ksad_progress_bar);
        this.f2476a = textProgressBar;
        textProgressBar.setTextDimen(this.h);
        this.f2476a.a(this.f, this.g);
        this.f2476a.setProgressDrawable(this.i);
        TextView textView = (TextView) findViewById(R.id.ksad_normal_text);
        this.f2477b = textView;
        textView.setTextColor(this.e);
        this.f2477b.setTextSize(0, this.h);
        this.f2477b.setVisibility(0);
        this.f2477b.setBackground(this.j);
        findViewById(R.id.ksad_foreground_cover).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.widget.DownloadProgressView.1
            {
                DownloadProgressView.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DownloadProgressView.this.performClick();
            }
        });
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ksad_DownloadProgressView);
        this.e = obtainStyledAttributes.getColor(R.styleable.ksad_DownloadProgressView_ksad_downloadTextColor, -117146);
        this.f = obtainStyledAttributes.getColor(R.styleable.ksad_DownloadProgressView_ksad_downloadLeftTextColor, -1);
        this.g = obtainStyledAttributes.getColor(R.styleable.ksad_DownloadProgressView_ksad_downloadRightTextColor, -117146);
        this.h = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ksad_DownloadProgressView_ksad_downloadTextSize, com.kwad.sdk.b.kwai.a.a(getContext(), 11.0f));
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.ksad_DownloadProgressView_ksad_progressDrawable);
        this.i = drawable;
        if (drawable == null) {
            this.i = getResources().getDrawable(R.drawable.ksad_feed_download_progress);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R.styleable.ksad_DownloadProgressView_ksad_backgroundDrawable);
        this.j = drawable2;
        if (drawable2 == null) {
            this.j = getResources().getDrawable(R.drawable.ksad_feed_app_download_before_bg);
        }
        String string = obtainStyledAttributes.getString(R.styleable.ksad_DownloadProgressView_ksad_downloadingFormat);
        this.k = string;
        if (string == null) {
            this.k = "下载中  %s%%";
        }
        obtainStyledAttributes.recycle();
    }

    public final void a(AdInfo adInfo, int i, int i2) {
        if (i == 0) {
            this.f2477b.setText(com.kwad.sdk.core.response.a.a.H(adInfo));
        } else if (i == 2) {
            this.f2477b.setVisibility(8);
            this.f2476a.setVisibility(0);
            this.f2476a.a(com.kwad.sdk.core.response.a.a.a(i2, this.k), i2);
        } else {
            if (i != 7) {
                if (i == 8) {
                    this.f2477b.setVisibility(8);
                    this.f2476a.setVisibility(0);
                    this.f2476a.a(com.kwad.sdk.core.response.a.a.a(this.c), this.f2476a.getMax());
                    return;
                } else if (i != 11) {
                    if (i != 12) {
                        return;
                    }
                    this.f2477b.setVisibility(8);
                    this.f2476a.setVisibility(0);
                    this.f2476a.a(com.kwad.sdk.core.response.a.a.n(adInfo), this.f2476a.getMax());
                    return;
                }
            }
            this.f2477b.setText(com.kwad.sdk.core.response.a.a.H(adInfo));
            this.f2477b.setVisibility(0);
            this.f2476a.setVisibility(8);
        }
    }

    public final void a(AdTemplate adTemplate) {
        this.c = adTemplate;
        AdInfo i = d.i(adTemplate);
        this.d = i;
        this.f2477b.setText(com.kwad.sdk.core.response.a.a.H(i));
        this.f2476a.setVisibility(8);
        this.f2477b.setVisibility(0);
    }

    public KsAppDownloadListener getAppDownloadListener() {
        return this.l;
    }
}
