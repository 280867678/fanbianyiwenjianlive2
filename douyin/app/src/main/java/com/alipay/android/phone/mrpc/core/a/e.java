package com.alipay.android.phone.mrpc.core.a;

import c.a.a.a.f;
import com.alipay.android.phone.mrpc.core.RpcException;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes.dex */
public final class e extends b {

    /* renamed from: c  reason: collision with root package name */
    private int f3033c;

    /* renamed from: d  reason: collision with root package name */
    private Object f3034d;

    public e(int i, String str, Object obj) {
        super(str, obj);
        this.f3033c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.a.f
    public final void a(Object obj) {
        this.f3034d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.a.f
    public final byte[] a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f3034d != null) {
                arrayList.add(new BasicNameValuePair("extParam", f.a(this.f3034d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f3031a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f3033c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            new StringBuilder("mParams is:").append(this.f3032b);
            arrayList.add(new BasicNameValuePair("requestData", this.f3032b == null ? "[]" : f.a(this.f3032b)));
            return URLEncodedUtils.format(arrayList, "utf-8").getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f3032b);
            sb2.append(":");
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
