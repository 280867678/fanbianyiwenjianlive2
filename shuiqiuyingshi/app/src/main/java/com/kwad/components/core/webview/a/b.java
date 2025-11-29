package com.kwad.components.core.webview.a;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b extends com.kwad.sdk.core.response.kwai.a implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    public String f2787a;

    /* renamed from: b  reason: collision with root package name */
    public String f2788b;
    public String c;

    public final long a() {
        try {
            return new JSONObject(this.c).optLong("creativeId", -1L);
        } catch (Exception unused) {
            return -1L;
        }
    }
}
