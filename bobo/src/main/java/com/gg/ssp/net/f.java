package com.gg.ssp.net;

import android.content.Context;
import android.text.TextUtils;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.net.x.a.a.a;
import org.json.JSONObject;

/* access modifiers changed from: package-private */
/* compiled from: SspNetUtils */
public final class f extends a<g> {
    final /* synthetic */ String a;
    final /* synthetic */ SspEntity.BidsBean b;
    final /* synthetic */ String c;
    final /* synthetic */ Context d;

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onError(Throwable th, boolean z) {
    }

    f(String str, SspEntity.BidsBean bidsBean, String str2, Context context) {
        this.a = str;
        this.b = bidsBean;
        this.c = str2;
        this.d = context;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public g doBackground() {
        JSONObject optJSONObject;
        JSONObject b2 = e.b(this.a);
        if (!(b2 == null || (optJSONObject = b2.optJSONObject("data")) == null)) {
            String optString = optJSONObject.optString("dstlink");
            String optString2 = optJSONObject.optString("clickid");
            if (!TextUtils.isEmpty(optString2)) {
                try {
                    return new g(optString, this.c, com.gg.ssp.a.a.b(new JSONObject(com.gg.ssp.a.a.a(this.b).replaceAll("__CLICK_ID__", optString2))));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void onSuccess(g gVar) {
        if (gVar != null) {
            a.a().a(this.d, gVar.a(), gVar.b(), gVar.c());
        }
    }
}
