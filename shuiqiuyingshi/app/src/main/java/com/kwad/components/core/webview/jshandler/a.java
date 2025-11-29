package com.kwad.components.core.webview.jshandler;

import com.kwad.components.core.playable.PlayableSource;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a implements com.kwad.sdk.core.webview.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.sdk.core.webview.kwai.c f2836a;

    /* renamed from: b  reason: collision with root package name */
    private c f2837b;

    /* renamed from: com.kwad.components.core.webview.jshandler.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0292a extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public String f2838a;

        public final String a() {
            return this.f2838a;
        }
    }

    /* loaded from: classes6.dex */
    public static class b extends com.kwad.sdk.core.response.kwai.a {

        /* renamed from: a  reason: collision with root package name */
        public int f2839a;

        /* renamed from: b  reason: collision with root package name */
        public int f2840b;
        public int c;
    }

    /* loaded from: classes6.dex */
    public interface c {
        void a(a aVar, String str);
    }

    public a(c cVar) {
        this.f2837b = cVar;
    }

    private void a(b bVar) {
        com.kwad.sdk.core.webview.kwai.c cVar = this.f2836a;
        if (cVar == null) {
            return;
        }
        cVar.a(bVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final String a() {
        return "getNativeData";
    }

    public final void a(PlayableSource playableSource) {
        if (playableSource == null) {
            return;
        }
        b bVar = new b();
        bVar.f2839a = playableSource.getCode();
        a(bVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void a(String str, com.kwad.sdk.core.webview.kwai.c cVar) {
        this.f2836a = cVar;
        try {
            C0292a c0292a = new C0292a();
            c0292a.parseJson(new JSONObject(str));
            String a2 = c0292a.a();
            c cVar2 = this.f2837b;
            if (cVar2 == null) {
                return;
            }
            cVar2.a(this, a2);
        } catch (Exception unused) {
        }
    }

    public final void a(boolean z, boolean z2) {
        b bVar = new b();
        bVar.f2840b = z ? 1 : 0;
        bVar.c = z2 ? 1 : 0;
        a(bVar);
    }

    @Override // com.kwad.sdk.core.webview.kwai.a
    public final void b() {
        this.f2836a = null;
    }
}
