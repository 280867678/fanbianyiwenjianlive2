package com.alipay.android.phone.mrpc.core.p181a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p178a.p179a.C1758f;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: classes.dex */
public final class C1773e extends AbstractC1770b {

    /* renamed from: c */
    private int f7973c;

    /* renamed from: d */
    private Object f7974d;

    public C1773e(int i, String str, Object obj) {
        super(str, obj);
        this.f7973c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p181a.AbstractC1774f
    /* renamed from: a */
    public final void mo16808a(Object obj) {
        this.f7974d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p181a.AbstractC1774f
    /* renamed from: a */
    public final byte[] mo16809a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f7974d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C1758f.m16819a(this.f7974d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f7971a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f7973c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            new StringBuilder("mParams is:").append(this.f7972b);
            arrayList.add(new BasicNameValuePair("requestData", this.f7972b == null ? "[]" : C1758f.m16819a(this.f7972b)));
            return URLEncodedUtils.format(arrayList, "utf-8").getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f7972b);
            sb2.append(":");
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
