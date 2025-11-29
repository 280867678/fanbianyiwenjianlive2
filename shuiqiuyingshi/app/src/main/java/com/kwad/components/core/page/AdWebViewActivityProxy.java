package com.kwad.components.core.page;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import com.kwad.components.ad.a.h;
import com.kwad.components.core.page.c;
import com.kwad.components.core.page.widget.a;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.core.ResContext;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.api.proxy.app.AdWebViewActivity;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.t;
import com.kwad.sdk.utils.u;
import org.json.JSONObject;

@KsAdSdkDynamicImpl(AdWebViewActivity.class)
/* loaded from: classes6.dex */
public class AdWebViewActivityProxy extends com.kwad.components.core.h.a implements c.a {
    public static final String KEY_LANDING_PAGE_TYPE = "key_landing_page_type";
    public static final String KEY_MINI_WINDOW = "key_mini_window";
    private static final String KEY_PAGE_TITLE = "key_page_title";
    private static final String KEY_PAGE_URL = "key_page_url";
    public static final String KEY_TEMPLATE = "key_template_json";
    private static final String TAG = "AdWebViewActivityProxy";
    public static boolean showingAdWebViewActivity;
    private c landingPageViewHelper;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private Dialog mKsExitInterceptDialog;
    private Dialog mKsExitInterceptDialogV2;
    private boolean mNormalMode;
    private boolean mIsVPlusShown = false;
    private volatile boolean destroyed = false;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private String f2645a;

        /* renamed from: b */
        private String f2646b;
        private AdTemplate c;

        /* renamed from: com.kwad.components.core.page.AdWebViewActivityProxy$a$a */
        /* loaded from: classes6.dex */
        public static class C0285a {

            /* renamed from: a */
            private String f2647a;

            /* renamed from: b */
            private String f2648b;
            private AdTemplate c;

            public final C0285a a(AdTemplate adTemplate) {
                this.c = adTemplate;
                return this;
            }

            public final C0285a a(String str) {
                this.f2647a = str;
                return this;
            }

            public final a a() {
                return new a(this.f2647a, this.f2648b, this.c, (byte) 0);
            }

            public final C0285a b(String str) {
                this.f2648b = str;
                return this;
            }
        }

        private a(String str, String str2, AdTemplate adTemplate) {
            this.f2645a = str;
            this.f2646b = str2;
            this.c = adTemplate;
        }

        /* synthetic */ a(String str, String str2, AdTemplate adTemplate, byte b2) {
            this(str, str2, adTemplate);
        }
    }

    private com.kwad.components.core.page.widget.a buildDialog() {
        return new com.kwad.components.core.page.widget.a(getActivity(), new a.AbstractC0287a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.3
            {
                AdWebViewActivityProxy.this = this;
            }

            @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
            public final void a(DialogInterface dialogInterface) {
                com.kwad.sdk.core.report.a.k(AdWebViewActivityProxy.this.mAdTemplate, 104);
                dialogInterface.dismiss();
            }

            @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
            public final void b(DialogInterface dialogInterface) {
                try {
                    AdWebViewActivityProxy.super.onBackPressed();
                } catch (Throwable unused) {
                }
                com.kwad.sdk.core.report.a.k(AdWebViewActivityProxy.this.mAdTemplate, 105);
            }

            @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
            public final void c(DialogInterface dialogInterface) {
                com.kwad.sdk.core.report.a.k(AdWebViewActivityProxy.this.mAdTemplate, 106);
                dialogInterface.dismiss();
            }
        });
    }

    private boolean isFormAdExitInterceptEnable() {
        AdTemplate adTemplate;
        if (!this.mNormalMode && (adTemplate = this.mAdTemplate) != null && !com.kwad.sdk.core.response.a.d.q(adTemplate)) {
            if (com.kwad.sdk.core.config.d.H() && this.mAdTemplate.mIsFromContent) {
                return true;
            }
            return com.kwad.sdk.core.config.d.I() && !this.mAdTemplate.mIsFromContent;
        }
        return false;
    }

    public static void launch(Context context, a aVar) {
        if (context == null || TextUtils.isEmpty(aVar.f2645a) || TextUtils.isEmpty(aVar.f2646b)) {
            return;
        }
        KsAdSDKImpl.putComponentProxy(AdWebViewActivity.class, AdWebViewActivityProxy.class);
        Intent intent = new Intent(context, AdWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(KEY_PAGE_TITLE, aVar.f2645a);
        intent.putExtra(KEY_PAGE_URL, aVar.f2646b);
        intent.putExtra("key_template_json", aVar.c.toJson().toString());
        context.startActivity(intent);
    }

    public static void launch(Context context, AdTemplate adTemplate) {
        if (ac.b(context)) {
            launch(context, adTemplate, 0);
            return;
        }
        Context wrapContextIfNeed = Wrapper.wrapContextIfNeed(context);
        t.a(wrapContextIfNeed, u.b(wrapContextIfNeed));
    }

    public static void launch(Context context, AdTemplate adTemplate, int i) {
        if (context == null || adTemplate == null) {
            return;
        }
        KsAdSDKImpl.putComponentProxy(AdWebViewActivity.class, AdWebViewActivityProxy.class);
        Intent intent = new Intent(context, AdWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("key_template_json", adTemplate.toJson().toString());
        intent.putExtra(KEY_LANDING_PAGE_TYPE, i);
        if (adTemplate.mMiniWindowId != null) {
            intent.putExtra(KEY_MINI_WINDOW, adTemplate.mMiniWindowId);
        }
        context.startActivity(intent);
        if (context instanceof ResContext) {
            context = ((ResContext) context).getDelegatedContext();
        }
        if (!(context instanceof Activity)) {
            return;
        }
        ((Activity) context).overridePendingTransition(0, 0);
    }

    private void showDialog() {
        if (this.mKsExitInterceptDialog == null) {
            this.mKsExitInterceptDialog = buildDialog();
        }
        com.kwad.sdk.core.report.a.c(this.mAdTemplate, 103, (JSONObject) null);
        this.mKsExitInterceptDialog.show();
    }

    private void showMiniWindowIfNeeded() {
        final String stringExtra = getIntent().getStringExtra(KEY_MINI_WINDOW);
        if (!TextUtils.isEmpty(stringExtra)) {
            new Handler().post(new Runnable() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.1
                {
                    AdWebViewActivityProxy.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    DisplayMetrics displayMetrics = AdWebViewActivityProxy.this.getActivity().getResources().getDisplayMetrics();
                    rect.right = displayMetrics.widthPixels;
                    rect.left = rect.right - (displayMetrics.widthPixels / 4);
                    rect.bottom = (int) (displayMetrics.heightPixels * 0.83f);
                    rect.top = rect.bottom - (((displayMetrics.widthPixels / 4) * 16) / 9);
                    h hVar = (h) com.kwad.sdk.components.c.a(h.class);
                    if (hVar != null) {
                        hVar.a(AdWebViewActivityProxy.this.getActivity(), stringExtra, false, rect);
                    }
                }
            });
        }
    }

    @Override // com.kwad.components.core.h.a
    public String getPageName() {
        return TAG;
    }

    @Override // com.kwad.components.core.page.c.a
    public void onBackBtnClicked(View view) {
        onBackPressed();
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        if (isFormAdExitInterceptEnable()) {
            try {
                if (this.mKsExitInterceptDialogV2 == null) {
                    this.mKsExitInterceptDialogV2 = new com.kwad.components.core.page.widget.a(getActivity(), new a.AbstractC0287a() { // from class: com.kwad.components.core.page.AdWebViewActivityProxy.2
                        {
                            AdWebViewActivityProxy.this = this;
                        }

                        @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
                        public final void a(DialogInterface dialogInterface) {
                            com.kwad.sdk.core.report.a.k(AdWebViewActivityProxy.this.mAdTemplate, 104);
                            dialogInterface.dismiss();
                        }

                        @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
                        public final void b(DialogInterface dialogInterface) {
                            if (!AdWebViewActivityProxy.this.destroyed) {
                                try {
                                    AdWebViewActivityProxy.super.onBackPressed();
                                } catch (Throwable th) {
                                    com.kwad.sdk.core.d.b.a(th);
                                }
                            }
                            com.kwad.sdk.core.report.a.k(AdWebViewActivityProxy.this.mAdTemplate, 105);
                        }

                        @Override // com.kwad.components.core.page.widget.a.AbstractC0287a
                        public final void c(DialogInterface dialogInterface) {
                            com.kwad.sdk.core.report.a.k(AdWebViewActivityProxy.this.mAdTemplate, 106);
                            dialogInterface.dismiss();
                        }
                    });
                }
                com.kwad.sdk.core.report.a.c(this.mAdTemplate, 103, (JSONObject) null);
                this.mKsExitInterceptDialogV2.show();
                return;
            } catch (Throwable th) {
                com.kwad.sdk.core.d.b.b(th);
            }
        }
        super.onBackPressed();
    }

    @Override // com.kwad.components.core.page.c.a
    public void onCloseBtnClicked(View view) {
        if (isFormAdExitInterceptEnable()) {
            showDialog();
        } else {
            finish();
        }
    }

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(Bundle bundle) {
        try {
            getIntent().removeExtra(AdWebViewVideoActivityProxy.KEY_TEMPLATE);
        } catch (Throwable unused) {
        }
        super.onCreate(bundle);
        this.destroyed = false;
        this.mContext = Wrapper.wrapContextIfNeed(getActivity());
        String stringExtra = getIntent().getStringExtra("key_template_json");
        String stringExtra2 = getIntent().getStringExtra(KEY_PAGE_TITLE);
        String stringExtra3 = getIntent().getStringExtra(KEY_PAGE_URL);
        int intExtra = getIntent().getIntExtra(KEY_LANDING_PAGE_TYPE, 0);
        showingAdWebViewActivity = true;
        try {
            AdTemplate adTemplate = new AdTemplate();
            adTemplate.parseJson(new JSONObject(stringExtra));
            this.mAdTemplate = adTemplate;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a(th);
        }
        if (TextUtils.isEmpty(stringExtra2) || TextUtils.isEmpty(stringExtra3)) {
            AdTemplate adTemplate2 = this.mAdTemplate;
            if (adTemplate2 == null) {
                finish();
                return;
            }
            AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate2);
            c cVar = new c(this.mContext, this.mAdTemplate, intExtra, true);
            this.landingPageViewHelper = cVar;
            cVar.a(this);
            this.landingPageViewHelper.a(new c.C0286c().b(com.kwad.sdk.core.response.a.b.o(this.mAdTemplate) ? com.kwad.sdk.core.response.a.b.n(this.mAdTemplate) : com.kwad.sdk.core.response.a.a.N(i)).a());
        } else {
            this.mNormalMode = true;
            c.b a2 = new c.C0286c().a(true).b(false).a(stringExtra2).b(stringExtra3).a();
            c cVar2 = new c(this.mContext, this.mAdTemplate, 1, false);
            this.landingPageViewHelper = cVar2;
            cVar2.a(this);
            this.landingPageViewHelper.a(a2);
        }
        setContentView(this.landingPageViewHelper.a());
    }

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        this.destroyed = true;
        showingAdWebViewActivity = false;
        c cVar = this.landingPageViewHelper;
        if (cVar != null) {
            cVar.e();
        }
        Dialog dialog = this.mKsExitInterceptDialog;
        if (dialog != null && dialog.isShowing()) {
            this.mKsExitInterceptDialog.dismiss();
        }
        Dialog dialog2 = this.mKsExitInterceptDialogV2;
        if (dialog2 != null && dialog2.isShowing()) {
            this.mKsExitInterceptDialogV2.dismiss();
        }
        super.onDestroy();
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null || !adTemplate.interactLandingPageShowing) {
            return;
        }
        this.mAdTemplate.interactLandingPageShowing = false;
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        showingAdWebViewActivity = false;
        c cVar = this.landingPageViewHelper;
        if (cVar != null) {
            cVar.d();
        }
        overridePendingTransition(0, 0);
    }

    @Override // com.kwad.components.core.h.a, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
        showingAdWebViewActivity = true;
        c cVar = this.landingPageViewHelper;
        if (cVar != null) {
            cVar.c();
        }
        if (!this.mIsVPlusShown) {
            showMiniWindowIfNeeded();
            this.mIsVPlusShown = true;
        }
    }
}
