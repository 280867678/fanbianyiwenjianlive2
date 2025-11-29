package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ad implements com.kwad.sdk.core.webview.kwai.a {
    private static Handler c;

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.b f2848a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.core.c.a.b f2849b;
    private b d;

    /* loaded from: classes6.dex */
    public static class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f2852a;
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(int i);
    }

    public ad(com.kwad.sdk.core.webview.b bVar, com.kwad.components.core.c.a.b bVar2, b bVar3) {
        this.f2848a = bVar;
        this.f2849b = bVar2;
        this.d = bVar3;
        if (c == null) {
            c = new Handler(Looper.getMainLooper());
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "playableConvert";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            final int i = aVar.f2852a;
            c.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.ad.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (ad.this.d != null) {
                        ad.this.d.a(i);
                    }
                }
            });
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
    }
}
