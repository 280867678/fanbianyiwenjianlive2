package com.alipay.android.phone.mrpc.core.p087a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p084a.p085a.C1318f;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: classes.dex */
public final class C1333e extends AbstractC1330b {

    /* renamed from: c */
    private int f9379c;

    /* renamed from: d */
    private Object f9380d;

    public C1333e(int i, String str, Object obj) {
        super(str, obj);
        this.f9379c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p087a.AbstractC1334f
    /* renamed from: a */
    public final void mo29293a(Object obj) {
        this.f9380d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p087a.AbstractC1334f
    /* renamed from: a */
    public final byte[] mo29294a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f9380d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C1318f.m29306a(this.f9380d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f9377a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f9379c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            new StringBuilder("mParams is:").append(this.f9378b);
            arrayList.add(new BasicNameValuePair("requestData", this.f9378b == null ? "[]" : C1318f.m29306a(this.f9378b)));
            return URLEncodedUtils.format(arrayList, "utf-8").getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f9378b);
            sb2.append(":");
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
