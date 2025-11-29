package com.alipay.android.phone.mrpc.core.p094a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p091a.p092a.C1529e;
import com.alipay.sdk.util.C1708j;
import java.lang.reflect.Type;
import org.json.JSONObject;

/* renamed from: com.alipay.android.phone.mrpc.core.a.d */
/* loaded from: classes.dex */
public final class C1544d extends AbstractC1541a {
    public C1544d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // com.alipay.android.phone.mrpc.core.p094a.AbstractC1543c
    /* renamed from: a */
    public final Object mo33139a() {
        try {
            String str = new String(this.f10906b);
            StringBuilder sb = new StringBuilder("threadid = ");
            sb.append(Thread.currentThread().getId());
            sb.append("; rpc response:  ");
            sb.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(C1708j.f11546a);
            if (i == 1000) {
                return this.f10905a == String.class ? jSONObject.optString(C1708j.f11548c) : C1529e.m33151a(jSONObject.optString(C1708j.f11548c), this.f10905a);
            }
            throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f10906b));
            sb2.append(":");
            sb2.append(e);
            throw new RpcException((Integer) 10, sb2.toString() == null ? "" : e.getMessage());
        }
    }
}
