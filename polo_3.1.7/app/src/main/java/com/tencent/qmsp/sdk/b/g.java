package com.tencent.qmsp.sdk.b;

import android.text.TextUtils;
import com.tencent.qmsp.sdk.a.e;
import com.tencent.qmsp.sdk.b.a;
import com.tencent.qmsp.sdk.c.f;
import com.tencent.qmsp.sdk.f.k;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class g {

    /* renamed from: c  reason: collision with root package name */
    public static g f6450c;

    /* renamed from: a  reason: collision with root package name */
    public String f6451a = "Qp.netImp";

    /* renamed from: b  reason: collision with root package name */
    public f f6452b = null;

    /* loaded from: classes2.dex */
    public class a implements f {
        public a() {
        }

        @Override // com.tencent.qmsp.sdk.b.f
        public void a(int i2, String str, int i3, JSONObject jSONObject, e eVar) {
            try {
                JSONObject b2 = g.this.b(8, jSONObject);
                if (b2 != null) {
                    a.d a2 = com.tencent.qmsp.sdk.b.a.a(i2, str, i3, b2);
                    if (a2.f6441b == 0) {
                        eVar.a(161, (a2.f6440a == null || !(a2.f6440a instanceof JSONObject)) ? null : g.this.b(9, a2.f6440a));
                    } else {
                        eVar.a(162, a2.f6440a);
                    }
                } else {
                    eVar.a(163, null);
                }
            } catch (Exception e2) {
                com.tencent.qmsp.sdk.f.g.b(g.this.f6451a, 0, "send fail！");
                eVar.a(162, null);
                e2.printStackTrace();
            }
        }
    }

    private JSONObject a(int i2, JSONObject jSONObject) {
        String a2;
        if ((jSONObject instanceof JSONObject) && jSONObject != null) {
            try {
                if (i2 == 8) {
                    String a3 = f.a(i2, 0, 0, 0, jSONObject.toString(), "");
                    if (a3 != null && !TextUtils.isEmpty(a3)) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(e.a(17), a3);
                        return jSONObject2;
                    }
                    return null;
                }
                if (i2 == 9 && (a2 = f.a(i2, 0, 0, 0, a(jSONObject), "")) != null && !TextUtils.isEmpty(a2)) {
                    return new JSONObject(a2);
                }
                return null;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static g b() {
        if (f6450c == null) {
            synchronized (g.class) {
                if (f6450c == null) {
                    f6450c = new g();
                }
            }
        }
        return f6450c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject b(int i2, JSONObject jSONObject) {
        if (!(jSONObject instanceof JSONObject) || jSONObject == null) {
            return null;
        }
        return a(i2, jSONObject);
    }

    public String a(JSONObject jSONObject) {
        try {
            return jSONObject.optString(e.a(17));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void a() {
        this.f6452b = new a();
    }

    public void a(int i2, String str, int i3, JSONObject jSONObject, e eVar) {
        f fVar;
        if (!(jSONObject instanceof JSONObject) || jSONObject == null || eVar == null || (fVar = this.f6452b) == null) {
            com.tencent.qmsp.sdk.f.g.d(this.f6451a, 0, k.a(k.f6621a));
        } else {
            fVar.a(i2, str, i3, jSONObject, eVar);
        }
    }

    public void a(f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            com.tencent.qmsp.sdk.f.g.d(this.f6451a, 0, k.a(k.f6621a));
        } else {
            this.f6452b = fVar;
        }
    }
}
