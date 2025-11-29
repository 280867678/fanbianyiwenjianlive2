package com.alipay.android.phone.mrpc.core.p039a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p036a.p037a.C0858f;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.util.ArrayList;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
public final class C0873e extends AbstractC0870b {

    /* renamed from: c */
    private int f771c;

    /* renamed from: d */
    private Object f772d;

    public C0873e(int i, String str, Object obj) {
        super(str, obj);
        this.f771c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p039a.AbstractC0874f
    /* renamed from: a */
    public final void mo12521a(Object obj) {
        this.f772d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p039a.AbstractC0874f
    /* renamed from: a */
    public final byte[] mo12522a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f772d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C0858f.m830a(this.f772d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f769a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f771c);
            arrayList.add(new BasicNameValuePair(DatabaseFieldConfigLoader.FIELD_NAME_ID, sb.toString()));
            new StringBuilder("mParams is:").append(this.f770b);
            arrayList.add(new BasicNameValuePair("requestData", this.f770b == null ? "[]" : C0858f.m830a(this.f770b)));
            return URLEncodedUtils.format(arrayList, EncryptUtil.CHARSET).getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f770b);
            sb2.append(":");
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
