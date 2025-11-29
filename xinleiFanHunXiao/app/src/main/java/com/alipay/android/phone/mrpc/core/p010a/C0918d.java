package com.alipay.android.phone.mrpc.core.p010a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p007a.p008a.C0903e;
import com.alipay.sdk.util.C1050l;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: classes.dex */
public final class C0918d extends AbstractC0915a {
    public C0918d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p010a.AbstractC0917c
    /* renamed from: a */
    public final Object mo2618a() {
        try {
            String str = new String(this.f101b);
            StringBuilder sb = new StringBuilder("threadid = ");
            sb.append(Thread.currentThread().getId());
            sb.append("; rpc response:  ");
            sb.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(C1050l.f659a);
            if (i == 1000) {
                return this.f100a == String.class ? jSONObject.optString(C1050l.f661c) : C0903e.m2630a(jSONObject.optString(C1050l.f661c), this.f100a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f101b));
            sb2.append(":");
            sb2.append(e);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e.getMessage());
        }
    }
}
