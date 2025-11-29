package com.alipay.android.phone.mrpc.core.p010a;

import com.alipay.android.phone.mrpc.core.RpcException;
import com.alipay.p007a.p008a.C0904f;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.util.ArrayList;
import okhttp3.HttpUrl;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.alipay.android.phone.mrpc.core.a.e */
/* loaded from: classes.dex */
public final class C0919e extends AbstractC0916b {

    /* renamed from: c */
    private int f104c;

    /* renamed from: d */
    private Object f105d;

    public C0919e(int i, String str, Object obj) {
        super(str, obj);
        this.f104c = i;
    }

    @Override // com.alipay.android.phone.mrpc.core.p010a.AbstractC0920f
    /* renamed from: a */
    public final void mo2616a(Object obj) {
        this.f105d = obj;
    }

    @Override // com.alipay.android.phone.mrpc.core.p010a.AbstractC0920f
    /* renamed from: a */
    public final byte[] mo2617a() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.f105d != null) {
                arrayList.add(new BasicNameValuePair("extParam", C0904f.m2629a(this.f105d)));
            }
            arrayList.add(new BasicNameValuePair("operationType", this.f102a));
            StringBuilder sb = new StringBuilder();
            sb.append(this.f104c);
            arrayList.add(new BasicNameValuePair("id", sb.toString()));
            new StringBuilder("mParams is:").append(this.f103b);
            arrayList.add(new BasicNameValuePair("requestData", this.f103b == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : C0904f.m2629a(this.f103b)));
            return URLEncodedUtils.format(arrayList, EncryptUtil.CHARSET).getBytes();
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("request  =");
            sb2.append(this.f103b);
            sb2.append(":");
            sb2.append(e);
            throw new RpcException(9, sb2.toString() == null ? "" : e.getMessage(), e);
        }
    }
}
