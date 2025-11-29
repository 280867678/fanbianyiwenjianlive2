package com.alipay.android.phone.mrpc.core.p039a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p036a.p037a.C0857e;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
public final class C0872d extends AbstractC0869a {
    public C0872d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p039a.AbstractC0871c
    /* renamed from: a */
    public final Object mo12520a() {
        try {
            String str = new String(this.f768b);
            StringBuilder sb = new StringBuilder("threadid = ");
            sb.append(Thread.currentThread().getId());
            sb.append("; rpc response:  ");
            sb.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("resultStatus");
            if (i == 1000) {
                return this.f767a == String.class ? jSONObject.optString("result") : C0857e.m829a(jSONObject.optString("result"), this.f767a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f768b));
            sb2.append(":");
            sb2.append(e);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e.getMessage());
        }
    }
}
