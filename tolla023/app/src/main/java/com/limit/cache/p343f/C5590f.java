package com.limit.cache.p343f;

import com.limit.cache.p346h.C5653c0;
import org.json.JSONObject;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p120j.p189c.AbstractC2831v;
import p063c.p120j.p189c.C2807f;
import p451h.AbstractC7666f0;
import p475k.AbstractC8062h;

/* renamed from: com.limit.cache.f.f */
/* loaded from: classes.dex */
class C5590f<T> implements AbstractC8062h<AbstractC7666f0, T> {

    /* renamed from: a */
    private final C2807f f23412a;

    /* renamed from: b */
    private final AbstractC2831v<T> f23413b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5590f(C2807f c2807f, AbstractC2831v<T> abstractC2831v) {
        this.f23412a = c2807f;
        this.f23413b = abstractC2831v;
    }

    @Override // p475k.AbstractC8062h
    /* renamed from: b */
    public T mo350a(AbstractC7666f0 abstractC7666f0) {
        try {
            try {
                String string = abstractC7666f0.string();
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.optInt("newcode") == 1) {
                    string = C5653c0.m7692a(jSONObject.optString("newdata"));
                    C1474g.m21707b("json解密", string);
                }
                return this.f23413b.m16992b(string);
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        } finally {
            abstractC7666f0.close();
        }
    }
}
