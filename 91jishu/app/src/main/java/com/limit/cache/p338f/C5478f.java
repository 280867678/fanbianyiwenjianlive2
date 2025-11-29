package com.limit.cache.p338f;

import com.limit.cache.p340h.C5551x;
import org.json.JSONObject;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p118i.p187c.AbstractC2807v;
import p063c.p118i.p187c.C2783f;
import p446h.AbstractC7323f0;
import p469k.AbstractC7696h;

/* renamed from: com.limit.cache.f.f */
/* loaded from: classes.dex */
class C5478f<T> implements AbstractC7696h<AbstractC7323f0, T> {

    /* renamed from: a */
    private final C2783f f23108a;

    /* renamed from: b */
    private final AbstractC2807v<T> f23109b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5478f(C2783f c2783f, AbstractC2807v<T> abstractC2807v) {
        this.f23108a = c2783f;
        this.f23109b = abstractC2807v;
    }

    @Override // p469k.AbstractC7696h
    /* renamed from: b */
    public T mo318a(AbstractC7323f0 abstractC7323f0) {
        try {
            try {
                String string = abstractC7323f0.string();
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.optInt("newcode") == 1) {
                    string = C5551x.m6938a(jSONObject.optString("newdata"));
                    C1459g.m20686b("json解密", string);
                }
                return this.f23109b.m15985b(string);
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
        } finally {
            abstractC7323f0.close();
        }
    }
}
