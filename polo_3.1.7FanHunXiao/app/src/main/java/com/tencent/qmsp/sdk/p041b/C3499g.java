package com.tencent.qmsp.sdk.p041b;

import android.text.TextUtils;
import com.tencent.qmsp.sdk.p040a.C3483e;
import com.tencent.qmsp.sdk.p041b.C3489a;
import com.tencent.qmsp.sdk.p042c.C3517f;
import com.tencent.qmsp.sdk.p045f.C3569g;
import com.tencent.qmsp.sdk.p045f.C3573k;
import org.json.JSONObject;

/* renamed from: com.tencent.qmsp.sdk.b.g */
/* loaded from: classes2.dex */
public class C3499g {

    /* renamed from: c */
    public static C3499g f10432c;

    /* renamed from: a */
    public String f10433a = "Qp.netImp";

    /* renamed from: b */
    public AbstractC3498f f10434b = null;

    /* renamed from: com.tencent.qmsp.sdk.b.g$a */
    /* loaded from: classes2.dex */
    public class C3500a implements AbstractC3498f {
        public C3500a() {
        }

        @Override // com.tencent.qmsp.sdk.p041b.AbstractC3498f
        /* renamed from: a */
        public void mo12338a(int i, String str, int i2, JSONObject jSONObject, AbstractC3497e eVar) {
            try {
                JSONObject b = C3499g.this.m12339b(8, jSONObject);
                if (b != null) {
                    C3489a.C3493d a = C3489a.m12361a(i, str, i2, b);
                    if (a.f10423b == 0) {
                        eVar.mo12146a(161, (a.f10422a == null || !(a.f10422a instanceof JSONObject)) ? null : C3499g.this.m12339b(9, a.f10422a));
                    } else {
                        eVar.mo12146a(162, a.f10422a);
                    }
                } else {
                    eVar.mo12146a(163, null);
                }
            } catch (Exception e) {
                C3569g.m12121b(C3499g.this.f10433a, 0, "send fail！");
                eVar.mo12146a(162, null);
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private JSONObject m12345a(int i, JSONObject jSONObject) {
        String a;
        if ((jSONObject instanceof JSONObject) && jSONObject != null) {
            try {
                if (i == 8) {
                    String a2 = C3517f.m12297a(i, 0, 0, 0, jSONObject.toString(), "");
                    if (a2 != null && !TextUtils.isEmpty(a2)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(C3483e.m12379a(17), a2);
                        return jSONObject2;
                    }
                    return null;
                }
                if (i == 9 && (a = C3517f.m12297a(i, 0, 0, 0, m12341a(jSONObject), "")) != null && !TextUtils.isEmpty(a)) {
                    return new JSONObject(a);
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static C3499g m12340b() {
        if (f10432c == null) {
            synchronized (C3499g.class) {
                if (f10432c == null) {
                    f10432c = new C3499g();
                }
            }
        }
        return f10432c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public JSONObject m12339b(int i, JSONObject jSONObject) {
        if (!(jSONObject instanceof JSONObject) || jSONObject == null) {
            return null;
        }
        return m12345a(i, jSONObject);
    }

    /* renamed from: a */
    public String m12341a(JSONObject jSONObject) {
        try {
            return jSONObject.optString(C3483e.m12379a(17));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public void m12347a() {
        this.f10434b = new C3500a();
    }

    /* renamed from: a */
    public void m12346a(int i, String str, int i2, JSONObject jSONObject, AbstractC3497e eVar) {
        AbstractC3498f fVar;
        if (!(jSONObject instanceof JSONObject) || jSONObject == null || eVar == null || (fVar = this.f10434b) == null) {
            C3569g.m12119d(this.f10433a, 0, C3573k.m12111a(C3573k.f10638a));
        } else {
            fVar.mo12338a(i, str, i2, jSONObject, eVar);
        }
    }

    /* renamed from: a */
    public void m12344a(AbstractC3498f fVar) {
        if (fVar == null || !(fVar instanceof AbstractC3498f)) {
            C3569g.m12119d(this.f10433a, 0, C3573k.m12111a(C3573k.f10638a));
        } else {
            this.f10434b = fVar;
        }
    }
}
