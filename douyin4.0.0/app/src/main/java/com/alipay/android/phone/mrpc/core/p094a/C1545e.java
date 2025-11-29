package com.alipay.android.phone.mrpc.core.p094a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p091a.p092a.C1530f;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: classes.dex */
public final class C1545e extends AbstractC1542b {

    /* renamed from: c */
    private int f10909c;

    /* renamed from: d */
    private Object f10910d;

    public C1545e(int i, String str, Object obj) {
        super(str, obj);
        this.f10909c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p094a.AbstractC1546f
    /* renamed from: a */
    public final void mo33137a(Object obj) {
        this.f10910d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p094a.AbstractC1546f
    /* renamed from: a */
    public final byte[] mo33138a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f10910d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C1530f.m33150a(this.f10910d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f10907a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f10909c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            new StringBuilder("mParams is:").append(this.f10908b);
            arrayList.add(new BasicNameValuePair("requestData", this.f10908b == null ? "[]" : C1530f.m33150a(this.f10908b)));
            return URLEncodedUtils.format(arrayList, "utf-8").getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f10908b);
            sb2.append(":");
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
