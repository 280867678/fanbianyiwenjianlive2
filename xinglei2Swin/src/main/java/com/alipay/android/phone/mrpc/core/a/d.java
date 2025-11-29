package com.alipay.android.phone.mrpc.core.a;

import com.alipay.a.a.e;
import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.sdk.util.l;
import java.lang.reflect.Type;
import org.json.JSONObject;

public final class d extends a {
    public d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    public final Object a() {
        try {
            String str = new String(this.b);
            StringBuilder stringBuilder = new StringBuilder("threadid = ");
            stringBuilder.append(Thread.currentThread().getId());
            stringBuilder.append("; rpc response:  ");
            stringBuilder.append(str);
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(l.a);
            if (i == 1000) {
                Type type = this.a;
                Type type2 = String.class;
                String str2 = l.c;
                return type == type2 ? jSONObject.optString(str2) : e.a(jSONObject.optString(str2), this.a);
            } else {
                throw new RpcException(Integer.valueOf(i), jSONObject.optString("tips"));
            }
        } catch (Exception e) {
            Integer valueOf = Integer.valueOf(10);
            StringBuilder stringBuilder2 = new StringBuilder("response  =");
            stringBuilder2.append(new String(this.b));
            stringBuilder2.append(":");
            stringBuilder2.append(e);
            throw new RpcException(valueOf, stringBuilder2.toString() == null ? "" : e.getMessage());
        }
    }
}
