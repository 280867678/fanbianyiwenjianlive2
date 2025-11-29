package com.alipay.android.phone.mrpc.core.p059a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p056a.p057a.C2615f;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: classes2.dex */
public final class C2630e extends AbstractC2627b {

    /* renamed from: c */
    private int f5151c;

    /* renamed from: d */
    private Object f5152d;

    public C2630e(int i, String str, Object obj) {
        super(str, obj);
        this.f5151c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p059a.AbstractC2631f
    /* renamed from: a */
    public final void mo67183a(Object obj) {
        this.f5152d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p059a.AbstractC2631f
    /* renamed from: a */
    public final byte[] mo67184a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f5152d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C2615f.m67196a(this.f5152d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f5149a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f5151c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            new StringBuilder("mParams is:").append(this.f5150b);
            arrayList.add(new BasicNameValuePair("requestData", this.f5150b == null ? "[]" : C2615f.m67196a(this.f5150b)));
            return URLEncodedUtils.format(arrayList, "utf-8").getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f5150b);
            sb2.append(C16737c.f52579I);
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
