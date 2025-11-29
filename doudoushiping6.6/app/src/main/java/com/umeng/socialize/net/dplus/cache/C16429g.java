package com.umeng.socialize.net.dplus.cache;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.dplus.cache.g */
/* loaded from: classes5.dex */
public class C16429g extends AbstractC16428f<JSONObject> {
    public C16429g(String str) {
        super(str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [org.json.JSONObject, T] */
    @Override // com.umeng.socialize.net.dplus.cache.AbstractC16428f
    /* renamed from: a */
    public void mo22836a(String str) {
        try {
            this.f51440a = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
