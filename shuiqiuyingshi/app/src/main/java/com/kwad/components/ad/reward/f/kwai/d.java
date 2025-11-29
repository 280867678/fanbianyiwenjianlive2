package com.kwad.components.ad.reward.f.kwai;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.kwad.components.core.h.e;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: classes6.dex */
public final class d extends e {

    /* renamed from: a  reason: collision with root package name */
    private Presenter f1935a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.ad.reward.f.kwai.b f1936b;
    private KSFrameLayout c;
    private AdTemplate d;
    private String e;
    private long f;
    private boolean g;
    private com.kwad.components.ad.reward.e h;
    private a i;
    private boolean j = false;

    /* loaded from: classes6.dex */
    public interface a {
        boolean a();
    }

    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private AdTemplate f1938a;

        /* renamed from: b  reason: collision with root package name */
        private String f1939b;
        private boolean c;
        private boolean d;

        public final AdTemplate a() {
            return this.f1938a;
        }

        public final void a(AdTemplate adTemplate) {
            this.f1938a = adTemplate;
        }

        public final void a(String str) {
            this.f1939b = str;
        }

        public final void a(boolean z) {
            this.c = z;
        }

        public final String b() {
            return this.f1939b;
        }

        public final void b(boolean z) {
            this.d = true;
        }
    }

    public static d a(b bVar) {
        d dVar = new d();
        dVar.d = bVar.a();
        dVar.e = bVar.b();
        dVar.g = bVar.c;
        dVar.j = bVar.d;
        Bundle bundle = new Bundle();
        bundle.putString("templateId", bVar.b());
        dVar.setArguments(bundle);
        return dVar;
    }

    public static d a(d dVar, Activity activity, long j, com.kwad.components.ad.reward.e eVar, a aVar) {
        dVar.h = eVar;
        dVar.i = aVar;
        dVar.show(activity.getFragmentManager(), "tkCloseDialog");
        if (j > 0) {
            dVar.a(j);
        }
        return dVar;
    }

    private Presenter a() {
        Presenter presenter = new Presenter();
        this.f1935a = presenter;
        presenter.a((Presenter) new c());
        return this.f1935a;
    }

    private void a(long j) {
        this.f = j;
        com.kwad.components.ad.reward.f.kwai.b bVar = this.f1936b;
        if (bVar != null) {
            bVar.f = j;
        }
    }

    private void a(View view) {
        if (this.f1935a == null) {
            Presenter a2 = a();
            this.f1935a = a2;
            a2.c(view);
            this.f1936b = new com.kwad.components.ad.reward.f.kwai.b();
        }
        b();
        this.f1935a.a(this.f1936b);
    }

    private void b() {
        this.f1936b.e = getActivity2();
        this.f1936b.f1932a = this;
        this.f1936b.f1933b = this.c;
        this.f1936b.c = this.d;
        this.f1936b.d = this.e;
        this.f1936b.f = this.f;
        this.f1936b.g = this.g;
        this.f1936b.i = this.i;
        this.f1936b.h = this.h;
    }

    @Override // com.kwad.components.core.h.e
    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        getDialog().requestWindowFeature(1);
        if (this.c == null) {
            this.c = (KSFrameLayout) layoutInflater.inflate(R.layout.ksad_video_tk_dialog_layout, viewGroup, false);
        }
        return this.c;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
        getDialog().setCanceledOnTouchOutside(false);
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        window.setSoftInputMode(16);
        window.setFlags(1024, 1024);
        if (!this.j) {
            return;
        }
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.kwad.components.ad.reward.f.kwai.d.1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4 && keyEvent.getAction() == 0;
            }
        });
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = getArguments().getString("templateId");
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Presenter presenter = this.f1935a;
        if (presenter != null) {
            presenter.p();
            this.f1935a = null;
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        KSFrameLayout kSFrameLayout = this.c;
        if (kSFrameLayout == null || !(kSFrameLayout.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) this.c.getParent()).removeView(this.c);
        this.c = null;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        a(view);
        com.kwad.components.ad.reward.e eVar = this.h;
        if (eVar != null) {
            eVar.a();
        }
    }
}
