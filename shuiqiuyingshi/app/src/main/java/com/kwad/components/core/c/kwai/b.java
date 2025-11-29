package com.kwad.components.core.c.kwai;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.kwad.components.core.c.kwai.a;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bf;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b extends AlertDialog {

    /* renamed from: a */
    private static b f2539a;

    /* renamed from: b */
    private final C0280b f2540b;
    private com.kwad.components.core.c.kwai.a c;
    private boolean d = false;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private Context f2542a;

        /* renamed from: b */
        private AdTemplate f2543b;
        private String c;
        private DialogInterface.OnShowListener d;
        private DialogInterface.OnDismissListener e;

        public final a a(Context context) {
            this.f2542a = context;
            return this;
        }

        public final a a(DialogInterface.OnDismissListener onDismissListener) {
            this.e = onDismissListener;
            return this;
        }

        public final a a(DialogInterface.OnShowListener onShowListener) {
            this.d = onShowListener;
            return this;
        }

        public final a a(AdTemplate adTemplate) {
            this.f2543b = adTemplate;
            return this;
        }

        public final a a(String str) {
            this.c = str;
            return this;
        }

        public final C0280b a() {
            if (!com.kwad.components.core.a.c.booleanValue() || !(this.f2542a == null || this.f2543b == null || TextUtils.isEmpty(this.c))) {
                return new C0280b(this, (byte) 0);
            }
            throw new IllegalArgumentException("param is error, please check it");
        }
    }

    /* renamed from: com.kwad.components.core.c.kwai.b$b */
    /* loaded from: classes6.dex */
    public static class C0280b {

        /* renamed from: a */
        protected Context f2544a;

        /* renamed from: b */
        protected final AdTemplate f2545b;
        protected String c;
        protected DialogInterface.OnShowListener d;
        protected DialogInterface.OnDismissListener e;

        private C0280b(a aVar) {
            this.f2544a = aVar.f2542a;
            this.f2545b = aVar.f2543b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
        }

        /* synthetic */ C0280b(a aVar, byte b2) {
            this(aVar);
        }
    }

    private b(Activity activity, C0280b c0280b) {
        super(activity);
        setOwnerActivity(activity);
        this.f2540b = c0280b;
        c0280b.f2544a = Wrapper.wrapContextIfNeed(c0280b.f2544a);
        if (com.kwad.sdk.b.kwai.a.a(activity)) {
            getWindow().addFlags(1024);
        }
        setOnShowListener(c0280b.d);
        setOnDismissListener(c0280b.e);
    }

    public static boolean a() {
        b bVar = f2539a;
        if (bVar != null) {
            return bVar.isShowing();
        }
        return false;
    }

    public static boolean a(C0280b c0280b) {
        Activity b2;
        b bVar = f2539a;
        if ((bVar == null || !bVar.isShowing()) && (b2 = bf.b(c0280b.f2544a)) != null && !b2.isFinishing()) {
            com.kwad.sdk.kwai.kwai.b.a().d();
            try {
                b bVar2 = new b(b2, c0280b);
                f2539a = bVar2;
                bVar2.show();
                com.kwad.sdk.core.report.a.c(c0280b.f2545b, 86, (JSONObject) null);
                return true;
            } catch (Throwable th) {
                com.kwad.sdk.core.d.b.a(th);
                return false;
            }
        }
        return false;
    }

    public final void a(boolean z) {
        this.d = z;
        dismiss();
    }

    public final boolean b() {
        return this.d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        f2539a = null;
    }

    @Override // android.app.Dialog
    public final boolean isShowing() {
        return super.isShowing();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        com.kwad.sdk.core.report.a.m(this.f2540b.f2545b);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.c == null) {
            com.kwad.components.core.c.kwai.a aVar = new com.kwad.components.core.c.kwai.a(this, this.f2540b);
            this.c = aVar;
            aVar.setChangeListener(new a.AbstractC0279a() { // from class: com.kwad.components.core.c.kwai.b.1
                {
                    b.this = this;
                }

                @Override // com.kwad.components.core.c.kwai.a.AbstractC0279a
                public final void a() {
                    b.this.dismiss();
                }
            });
        }
        setContentView(this.c);
        setCanceledOnTouchOutside(true);
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f2539a = null;
    }

    @Override // android.app.Dialog
    protected final void onStart() {
        super.onStart();
        b bVar = f2539a;
        if (bVar != null) {
            bVar.setTitle((CharSequence) null);
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        try {
            super.show();
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
        }
    }
}
