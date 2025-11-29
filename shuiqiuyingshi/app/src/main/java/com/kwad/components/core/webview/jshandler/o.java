package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private Handler f2914a;

    /* renamed from: b  reason: collision with root package name */
    private final WebView f2915b;
    private com.kwad.sdk.core.webview.kwai.c c;
    private b d;
    private boolean e;

    /* loaded from: classes6.dex */
    public static final class a implements com.kwad.sdk.core.b {

        /* renamed from: a  reason: collision with root package name */
        public int f2919a;

        /* renamed from: b  reason: collision with root package name */
        public int f2920b;
        public int c;
        public int d;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f2919a = jSONObject.optInt("height");
            this.f2920b = jSONObject.optInt("leftMargin");
            this.c = jSONObject.optInt("rightMargin");
            this.d = jSONObject.optInt("bottomMargin");
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.r.a(jSONObject, "height", this.f2919a);
            com.kwad.sdk.utils.r.a(jSONObject, "leftMargin", this.f2920b);
            com.kwad.sdk.utils.r.a(jSONObject, "rightMargin", this.c);
            com.kwad.sdk.utils.r.a(jSONObject, "bottomMargin", this.d);
            return jSONObject;
        }
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(a aVar);
    }

    public o(com.kwad.sdk.core.webview.b bVar, b bVar2) {
        this(bVar, bVar2, true);
    }

    private o(com.kwad.sdk.core.webview.b bVar, b bVar2, boolean z) {
        this.e = true;
        this.f2914a = new Handler(Looper.getMainLooper());
        this.f2915b = bVar.e;
        this.d = bVar2;
        this.e = true;
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "initKsAdFrame";
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.c = cVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            final a aVar = new a();
            aVar.parseJson(jSONObject);
            this.f2914a.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (o.this.f2915b != null && o.this.e) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) o.this.f2915b.getLayoutParams();
                        marginLayoutParams.width = -1;
                        marginLayoutParams.height = aVar.f2919a;
                        marginLayoutParams.leftMargin = aVar.f2920b;
                        marginLayoutParams.rightMargin = aVar.c;
                        marginLayoutParams.bottomMargin = aVar.d;
                        o.this.f2915b.setLayoutParams(marginLayoutParams);
                    }
                    if (o.this.d != null) {
                        o.this.d.a(aVar);
                    }
                }
            });
            this.f2914a.post(new Runnable() { // from class: com.kwad.components.core.webview.jshandler.o.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (o.this.c != null) {
                        o.this.c.a(null);
                    }
                }
            });
        } catch (JSONException e) {
            com.kwad.sdk.core.d.b.a(e);
            cVar.a(-1, e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.c = null;
        this.d = null;
        this.f2914a.removeCallbacksAndMessages(null);
    }
}
