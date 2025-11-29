package com.kwad.components.ad.reflux.kwai;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.widget.DownloadProgressView;
import com.kwad.components.core.widget.ComplianceTextView;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class c extends a {
    public c(Context context) {
        super(context);
    }

    @Override // com.kwad.components.ad.reflux.kwai.a
    protected final void a(Context context) {
        inflate(context, R.layout.ksad_reflux_card_top, this);
        this.f1834a = (TextView) findViewById(R.id.ksad_reflux_card_title);
        this.e = (ImageView) findViewById(R.id.ksad_reflux_card_img);
        this.f = (KsLogoView) findViewById(R.id.ksad_reflux_card_logo);
        this.d = (ImageView) findViewById(R.id.ksad_reflux_app_icon);
        this.f1835b = (TextView) findViewById(R.id.ksad_reflux_app_name);
        this.c = (TextView) findViewById(R.id.ksad_reflux_app_desc);
        this.g = (ComplianceTextView) findViewById(R.id.ksad_reflux_card_title_compliance);
        this.h = (DownloadProgressView) findViewById(R.id.ksad_reflux_app_download_btn);
    }
}
