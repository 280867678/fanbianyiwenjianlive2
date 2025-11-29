package com.kwad.components.ad.interstitial.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d extends com.kwad.components.core.h.e implements View.OnClickListener {
    private static boolean i;

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.components.ad.interstitial.b.c f1805a;

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f1806b;
    private KSCornerImageView c;
    private TextView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private TextView h;

    private void a() {
        AdInfo i2 = com.kwad.sdk.core.response.a.d.i(this.f1806b);
        KSImageLoader.loadAppIcon(this.c, com.kwad.sdk.core.response.a.a.aE(i2), this.f1806b, 12);
        this.d.setText(com.kwad.sdk.core.response.a.a.aC(i2));
        this.e.setText(com.kwad.sdk.core.response.a.a.z(i2));
    }

    private void a(View view) {
        this.c = (KSCornerImageView) view.findViewById(R.id.ksad_interstitial_intercept_app_icon);
        this.d = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_app_title);
        this.e = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_desc);
        this.f = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_detail);
        this.g = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_btn_continue);
        TextView textView = (TextView) view.findViewById(R.id.ksad_interstitial_intercept_dialog_btn_deny);
        this.h = textView;
        com.kwad.sdk.b.kwai.a.a(this, this.c, this.d, this.e, this.f, this.g, textView);
    }

    public static void a(com.kwad.components.ad.interstitial.b.c cVar) {
        if (i) {
            return;
        }
        i = true;
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_TEMPLATE", cVar.f1682a.toJson().toString());
        dVar.setArguments(bundle);
        dVar.b(cVar);
        dVar.show(cVar.c.getOwnerActivity().getFragmentManager(), "interstitialCloseDialog");
    }

    private void b(com.kwad.components.ad.interstitial.b.c cVar) {
        this.f1805a = cVar;
    }

    @Override // com.kwad.components.core.h.e
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        getDialog().requestWindowFeature(1);
        String string = getArguments().getString("KEY_TEMPLATE");
        try {
            AdTemplate adTemplate = new AdTemplate();
            this.f1806b = adTemplate;
            adTemplate.parseJson(new JSONObject(string));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        View inflate = layoutInflater.inflate(R.layout.ksad_interstitial_exit_intercept_dialog, viewGroup, false);
        a(inflate);
        a();
        return inflate;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        getDialog().setCanceledOnTouchOutside(false);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
        com.kwad.components.ad.interstitial.b.c cVar = this.f1805a;
        if (cVar == null) {
            return;
        }
        com.kwad.sdk.core.report.a.c(cVar.f1682a, new JSONObject(), new com.kwad.sdk.core.report.f().c(149).e(9));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.kwad.components.ad.interstitial.b.c cVar;
        Context context;
        int i2;
        if (this.f1805a != null) {
            if (view.equals(this.c)) {
                cVar = this.f1805a;
                context = cVar.c.getContext();
                i2 = 127;
            } else if (view.equals(this.d)) {
                cVar = this.f1805a;
                context = cVar.c.getContext();
                i2 = 128;
            } else if (view.equals(this.e)) {
                cVar = this.f1805a;
                context = cVar.c.getContext();
                i2 = TsExtractor.TS_STREAM_TYPE_AC3;
            } else if (view.equals(this.f)) {
                cVar = this.f1805a;
                context = cVar.c.getContext();
                i2 = 131;
            } else if (view.equals(this.g)) {
                com.kwad.sdk.core.report.a.b(this.f1805a.f1682a, (JSONObject) null, new com.kwad.sdk.core.report.f().e(9));
            } else if (view.equals(this.h)) {
                this.f1805a.c.dismiss();
                com.kwad.sdk.core.report.a.a(this.f1805a.f1682a, new com.kwad.sdk.core.report.f().c(151).e(9));
            }
            cVar.a(context, i2, 2, 9);
        }
        dismiss();
        i = false;
    }
}
