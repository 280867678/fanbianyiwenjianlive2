package com.limit.cache.p339f;

import com.limit.cache.p341h.C5525x;
import org.json.JSONObject;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p118i.p187c.AbstractC2789v;
import p063c.p118i.p187c.C2765f;
import p448h.AbstractC7296f0;
import p472k.AbstractC7669h;

/* renamed from: com.limit.cache.f.f */
/* loaded from: classes.dex */
class C5452f<T> implements AbstractC7669h<AbstractC7296f0, T> {

    /* renamed from: a */
    private final C2765f f20956a;

    /* renamed from: b */
    private final AbstractC2789v<T> f20957b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5452f(C2765f c2765f, AbstractC2789v<T> abstractC2789v) {
        this.f20956a = c2765f;
        this.f20957b = abstractC2789v;
    }

    @Override // p472k.AbstractC7669h
    /* renamed from: b */
    public T mo21084a(AbstractC7296f0 abstractC7296f0) {
        try {
            try {
                String string = abstractC7296f0.string();
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.optInt("newcode") == 1) {
                    string = C5525x.m24506a(jSONObject.optString("newdata"));
                    C1441g.m7354b("json解密", string);
                }
                return this.f20957b.mo9934b(string);
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        } finally {
            abstractC7296f0.close();
        }
    }
}
