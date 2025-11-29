package com.alipay.android.phone.mrpc.core.p318a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p315a.p316a.C2480e;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: classes.dex */
public final class C2495d extends AbstractC2492a {
    public C2495d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p318a.AbstractC2494c
    /* renamed from: a */
    public final Object mo35902a() {
        try {
            String str = new String(this.f8619b);
            StringBuilder sb = new StringBuilder("threadid = ");
            sb.append(Thread.currentThread().getId());
            sb.append("; rpc response:  ");
            sb.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("resultStatus");
            if (i == 1000) {
                return this.f8618a == String.class ? jSONObject.optString("result") : C2480e.m35912a(jSONObject.optString("result"), this.f8618a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f8619b));
            sb2.append(":");
            sb2.append(e);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e.getMessage());
        }
    }
}
