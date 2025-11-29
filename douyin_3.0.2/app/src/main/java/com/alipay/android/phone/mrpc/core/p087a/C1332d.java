package com.alipay.android.phone.mrpc.core.p087a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p084a.p085a.C1317e;
import com.alipay.sdk.util.C1496j;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: classes.dex */
public final class C1332d extends AbstractC1329a {
    public C1332d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p087a.AbstractC1331c
    /* renamed from: a */
    public final Object mo29295a() {
        try {
            String str = new String(this.f9376b);
            StringBuilder sb = new StringBuilder("threadid = ");
            sb.append(Thread.currentThread().getId());
            sb.append("; rpc response:  ");
            sb.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(C1496j.f10016a);
            if (i == 1000) {
                return this.f9375a == String.class ? jSONObject.optString(C1496j.f10018c) : C1317e.m29307a(jSONObject.optString(C1496j.f10018c), this.f9375a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f9376b));
            sb2.append(":");
            sb2.append(e);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e.getMessage());
        }
    }
}
