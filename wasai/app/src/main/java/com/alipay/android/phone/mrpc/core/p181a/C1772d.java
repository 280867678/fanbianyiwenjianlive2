package com.alipay.android.phone.mrpc.core.p181a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p178a.p179a.C1757e;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: classes.dex */
public final class C1772d extends AbstractC1769a {
    public C1772d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p181a.AbstractC1771c
    /* renamed from: a */
    public final Object mo16810a() {
        try {
            String str = new String(this.f7970b);
            StringBuilder sb = new StringBuilder("threadid = ");
            sb.append(Thread.currentThread().getId());
            sb.append("; rpc response:  ");
            sb.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("resultStatus");
            if (i == 1000) {
                return this.f7969a == String.class ? jSONObject.optString("result") : C1757e.m16820a(jSONObject.optString("result"), this.f7969a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f7970b));
            sb2.append(":");
            sb2.append(e);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e.getMessage());
        }
    }
}
