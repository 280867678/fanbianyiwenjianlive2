package com.kwad.sdk.kwai.kwai;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import com.kwad.components.core.h.d;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.af;

/* loaded from: classes6.dex */
public final class a extends d {

    /* renamed from: b */
    private static a f3639b;
    private final AdTemplate c;
    private final DialogInterface.OnDismissListener d;
    private final DialogInterface.OnClickListener e;

    private a(Activity activity, AdTemplate adTemplate, DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnClickListener onClickListener) {
        super(activity);
        this.c = adTemplate;
        this.d = onDismissListener;
        this.e = onClickListener;
    }

    public static boolean a(Activity activity, DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnClickListener onClickListener) {
        AdTemplate b2;
        if (activity == null || activity.isFinishing() || (b2 = b.a().b()) == null) {
            return false;
        }
        return a(activity, b2, onDismissListener, onClickListener);
    }

    public static boolean a(Activity activity, AdTemplate adTemplate, DialogInterface.OnDismissListener onDismissListener, DialogInterface.OnClickListener onClickListener) {
        if (activity != null && !activity.isFinishing() && adTemplate != null) {
            a aVar = f3639b;
            if (aVar != null && aVar.isShowing()) {
                f3639b.dismiss();
            }
            try {
                new a(activity, adTemplate, onDismissListener, onClickListener).show();
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean b() {
        a aVar = f3639b;
        return aVar != null && aVar.isShowing();
    }

    public static void c() {
        a aVar = f3639b;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        f3639b.dismiss();
    }

    @Override // com.kwad.components.core.h.d
    public final int a() {
        return R.layout.ksad_install_dialog;
    }

    @Override // com.kwad.components.core.h.d
    public final void a(View view) {
        ((TextView) view.findViewById(R.id.ksad_install_tips_content)).setText(this.f2568a.getString(R.string.ksad_install_tips, com.kwad.sdk.core.response.a.a.A(com.kwad.sdk.core.response.a.d.i(this.c))));
        ((TextView) view.findViewById(R.id.ksad_install_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.kwai.kwai.a.1
            {
                a.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.this.dismiss();
                if (a.this.e != null) {
                    a.this.e.onClick(a.this, -2);
                }
            }
        });
        ((TextView) view.findViewById(R.id.ksad_install_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.sdk.kwai.kwai.a.2
            {
                a.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (a.this.e != null) {
                    a.this.e.onClick(a.this, -1);
                }
                if (af.d(((com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class)).a(), com.kwad.sdk.core.download.a.a(com.kwad.sdk.core.response.a.d.i(a.this.c)))) {
                    com.kwad.sdk.core.report.a.b(a.this.c, 1);
                }
            }
        });
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        DialogInterface.OnDismissListener onDismissListener = this.d;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        f3639b = null;
    }
}
