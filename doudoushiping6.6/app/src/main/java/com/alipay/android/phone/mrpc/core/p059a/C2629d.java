package com.alipay.android.phone.mrpc.core.p059a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p056a.p057a.C2614e;
import com.alipay.sdk.util.C2797m;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: classes2.dex */
public final class C2629d extends AbstractC2626a {
    public C2629d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p059a.AbstractC2628c
    /* renamed from: a */
    public final Object mo67185a() {
        try {
            String str = new String(this.f5148b);
            StringBuilder sb = new StringBuilder("threadid = ");
            sb.append(Thread.currentThread().getId());
            sb.append("; rpc response:  ");
            sb.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(C2797m.f5774a);
            if (i == 1000) {
                return this.f5147a == String.class ? jSONObject.optString("result") : C2614e.m67197a(jSONObject.optString("result"), this.f5147a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f5148b));
            sb2.append(C16737c.f52579I);
            sb2.append(e);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e.getMessage());
        }
    }
}
