package com.kwad.components.ad.reward.e;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.kwad.components.ad.reward.i.q;
import com.kwad.components.core.h.e;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a extends e implements DialogInterface.OnKeyListener, DialogInterface.OnShowListener, b {

    /* renamed from: b  reason: collision with root package name */
    private static a f1891b;

    /* renamed from: a  reason: collision with root package name */
    private q f1892a;
    private AdTemplate c;
    private b d;

    private void a() {
        try {
            String string = getArguments().getString("key_template_json", null);
            AdTemplate adTemplate = new AdTemplate();
            adTemplate.parseJson(new JSONObject(string));
            this.c = adTemplate;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
        }
    }

    public static void a(Activity activity, b bVar, AdTemplate adTemplate) {
        f1891b = new a();
        Bundle bundle = new Bundle();
        bundle.putString("key_template_json", adTemplate.toJson().toString());
        f1891b.setArguments(bundle);
        f1891b.a(bVar);
        f1891b.show(activity.getFragmentManager(), "playAgainDialog");
    }

    private void a(b bVar) {
        this.d = bVar;
    }

    @Override // com.kwad.components.core.h.e
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        getDialog().requestWindowFeature(1);
        getDialog().setOnKeyListener(this);
        a();
        if (this.f1892a == null) {
            q qVar = new q(layoutInflater, viewGroup);
            this.f1892a = qVar;
            qVar.a(this);
        }
        return this.f1892a.a();
    }

    @Override // com.kwad.components.ad.reward.e.b
    public final void h() {
        dismiss();
        b bVar = this.d;
        if (bVar != null) {
            bVar.h();
        }
        com.kwad.sdk.core.report.a.k(this.c, 163);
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
        getDialog().setOnShowListener(this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            dismiss();
            b bVar = this.d;
            if (bVar != null) {
                bVar.h();
            }
            return true;
        }
        return false;
    }

    @Override // com.kwad.components.ad.reward.e.c
    public final void onPlayAgainClick() {
        dismiss();
        b bVar = this.d;
        if (bVar != null) {
            bVar.onPlayAgainClick();
        }
        com.kwad.sdk.core.report.a.k(this.c, 162);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        u.b bVar = new u.b();
        bVar.I = 205;
        com.kwad.sdk.core.report.a.a(this.c, 162, bVar, (JSONObject) null);
    }
}
