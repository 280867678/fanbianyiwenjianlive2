package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f2909a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private b f2910b;
    private com.kwad.sdk.core.webview.kwai.c c;

    /* loaded from: classes6.dex */
    public static class a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f2913a;
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(int i);
    }

    public n(b bVar) {
        this.f2910b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        b bVar = this.f2910b;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "hide";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        try {
            this.c = cVar;
            final a aVar = new a();
            if (!TextUtils.isEmpty(str)) {
                aVar.parseJson(new JSONObject(str));
            }
            this.f2909a.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.n.1
                @Override // java.lang.Runnable
                public final void run() {
                    n.this.a(aVar.f2913a);
                    if (n.this.c != null) {
                        n.this.c.a(null);
                    }
                }
            });
        } catch (Exception e) {
            this.c.a(-1, e.getMessage());
            com.kwad.sdk.core.d.b.b(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2910b = null;
        this.c = null;
        this.f2909a.removeCallbacksAndMessages(null);
    }
}
