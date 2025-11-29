package com.alipay.android.phone.mrpc.core.p318a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p315a.p316a.C2481f;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: classes.dex */
public final class C2496e extends AbstractC2493b {

    /* renamed from: c */
    public int f8622c;

    /* renamed from: d */
    public Object f8623d;

    public C2496e(int i, String str, Object obj) {
        super(str, obj);
        this.f8622c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p318a.AbstractC2497f
    /* renamed from: a */
    public final void mo35900a(Object obj) {
        this.f8623d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p318a.AbstractC2497f
    /* renamed from: a */
    public final byte[] mo35901a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f8623d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C2481f.m35911a(this.f8623d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f8620a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f8622c);
            arrayList.add(new BasicNameValuePair(VUserManagerService.ATTR_ID, sb.toString()));
            new StringBuilder("mParams is:").append(this.f8621b);
            arrayList.add(new BasicNameValuePair("requestData", this.f8621b == null ? "[]" : C2481f.m35911a(this.f8621b)));
            return URLEncodedUtils.m1903a(arrayList, "utf-8").getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f8621b);
            sb2.append(":");
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
