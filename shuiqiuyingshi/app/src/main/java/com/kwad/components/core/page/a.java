package com.kwad.components.core.page;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.kwad.components.core.kwai.a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.KsAdWebView;
import com.kwad.components.core.webview.jshandler.u;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.R;
import com.kwad.sdk.api.proxy.app.BaseFragmentActivity;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a extends com.kwad.components.core.h.b implements a.AbstractC0284a, u.b {

    /* renamed from: a */
    private AdBaseFrameLayout f2665a;

    /* renamed from: b */
    private com.kwad.components.core.playable.a f2666b;
    private AdTemplate c;
    private com.kwad.components.core.c.a.b d;
    private boolean e = true;
    private com.kwad.components.core.kwai.a f;

    public static void a() {
        KsAdSDKImpl.putComponentProxy(BaseFragmentActivity.FragmentActivity8.class, a.class);
    }

    public static void a(Context context, AdTemplate adTemplate) {
        KsAdSDKImpl.putComponentProxy(BaseFragmentActivity.FragmentActivity8.class, a.class);
        Intent intent = new Intent(context, BaseFragmentActivity.FragmentActivity8.class);
        intent.putExtra("key_template_json", adTemplate.toJson().toString());
        context.startActivity(intent);
    }

    private void a(Intent intent) {
        String stringExtra = intent.getStringExtra("key_template_json");
        if (!TextUtils.isEmpty(stringExtra)) {
            try {
                this.c = new AdTemplate();
                this.c.parseJson(new JSONObject(stringExtra));
                this.d = new com.kwad.components.core.c.a.b(this.c);
            } catch (Exception e) {
                com.kwad.sdk.core.d.b.b(e);
            }
        }
    }

    private void b() {
        com.kwad.components.core.kwai.a aVar = new com.kwad.components.core.kwai.a(this.f2665a);
        this.f = aVar;
        aVar.a(this);
        this.f.a(new com.kwad.components.core.kwai.b(""));
    }

    @Override // com.kwad.components.core.kwai.a.AbstractC0284a
    public final void a(View view) {
        onBackPressed();
    }

    @Override // com.kwad.components.core.webview.jshandler.u.b
    public final void a(u.a aVar) {
        com.kwad.components.core.playable.a aVar2;
        com.kwad.sdk.core.d.b.a("AdPlayableActivityProxy", "updatePageStatus status: " + aVar);
        if (aVar.f2948a != 1 || (aVar2 = this.f2666b) == null) {
            return;
        }
        aVar2.a(PlayableSource.UNKNOWN_TRYPLAY_ENTRY_SOURCE);
    }

    @Override // com.kwad.components.core.kwai.a.AbstractC0284a
    public final void b(View view) {
        finish();
    }

    @Override // com.kwad.components.core.h.b
    public String getPageName() {
        return "AdPlayableActivityProxy";
    }

    @Override // com.kwad.components.core.h.b, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getActivity().setTheme(R.style.Theme_AppCompat_Light_NoActionBar);
        setContentView(R.layout.ksad_activity_playable);
        a(getIntent());
        this.f2665a = (AdBaseFrameLayout) findViewById(R.id.ksad_playable_activity_root);
        b();
        com.kwad.components.core.playable.a aVar = new com.kwad.components.core.playable.a((KsAdWebView) findViewById(R.id.ksad_playable_webview));
        this.f2666b = aVar;
        aVar.a(this.c, this.f2665a, this.d);
        this.f2666b.a(this);
        this.f2666b.b();
    }

    @Override // com.kwad.components.core.h.b, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        super.onDestroy();
        this.f2666b.b(this);
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        super.onPause();
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onRestart() {
        super.onRestart();
    }

    @Override // com.kwad.components.core.h.b, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
    }
}
