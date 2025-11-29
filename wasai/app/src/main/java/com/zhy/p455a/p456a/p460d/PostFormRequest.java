package com.zhy.p455a.p456a.p460d;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p457a.PostFormBuilder;
import com.zhy.p455a.p456a.p458b.AbstractC6804a;
import com.zhy.p455a.p456a.p460d.CountingRequestBody;
import java.io.UnsupportedEncodingException;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import p054c.FormBody;
import p054c.Headers;
import p054c.MediaType;
import p054c.MultipartBody;
import p054c.Request;
import p054c.RequestBody;

/* renamed from: com.zhy.a.a.d.d */
/* loaded from: classes2.dex */
public class PostFormRequest extends OkHttpRequest {

    /* renamed from: g */
    private List<PostFormBuilder.C6803a> f26179g;

    public PostFormRequest(String str, Object obj, Map<String, String> map, Map<String, String> map2, List<PostFormBuilder.C6803a> list, int i) {
        super(str, obj, map, map2, i);
        this.f26179g = list;
    }

    @Override // com.zhy.p455a.p456a.p460d.OkHttpRequest
    /* renamed from: a */
    protected RequestBody mo362a() {
        List<PostFormBuilder.C6803a> list = this.f26179g;
        if (list == null || list.isEmpty()) {
            FormBody.C0891a aVar = new FormBody.C0891a();
            m359a(aVar);
            return aVar.m21053a();
        }
        MultipartBody.C0896a a = new MultipartBody.C0896a().m20962a(MultipartBody.f5101e);
        m358a(a);
        for (int i = 0; i < this.f26179g.size(); i++) {
            PostFormBuilder.C6803a aVar2 = this.f26179g.get(i);
            a.m20959a(aVar2.f26155a, aVar2.f26156b, RequestBody.create(MediaType.m20969a(m357a(aVar2.f26156b)), aVar2.f26157c));
        }
        return a.m20964a();
    }

    @Override // com.zhy.p455a.p456a.p460d.OkHttpRequest
    /* renamed from: a */
    protected RequestBody mo360a(RequestBody abVar, final AbstractC6804a aVar) {
        return aVar == null ? abVar : new CountingRequestBody(abVar, new CountingRequestBody.AbstractC6813b() { // from class: com.zhy.a.a.d.d.1
            @Override // com.zhy.p455a.p456a.p460d.CountingRequestBody.AbstractC6813b
            /* renamed from: a */
            public void mo356a(final long j, final long j2) {
                OkHttpUtils.m396a().m390b().execute(new Runnable() { // from class: com.zhy.a.a.d.d.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC6804a aVar2 = aVar;
                        long j3 = j2;
                        aVar2.inProgress((((float) j) * 1.0f) / ((float) j3), j3, PostFormRequest.this.f26177e);
                    }
                });
            }
        });
    }

    @Override // com.zhy.p455a.p456a.p460d.OkHttpRequest
    /* renamed from: a */
    protected Request mo361a(RequestBody abVar) {
        return this.f26178f.m21186a(abVar).m21178b();
    }

    /* renamed from: a */
    private String m357a(String str) {
        String str2;
        try {
            str2 = URLConnection.getFileNameMap().getContentTypeFor(URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            str2 = null;
        }
        return str2 == null ? COSRequestHeaderKey.APPLICATION_OCTET_STREAM : str2;
    }

    /* renamed from: a */
    private void m358a(MultipartBody.C0896a aVar) {
        if (!(this.f26175c == null || this.f26175c.isEmpty())) {
            for (String str : this.f26175c.keySet()) {
                aVar.m20963a(Headers.m21045a(COSRequestHeaderKey.CONTENT_DISPOSITION, "form-data; name=\"" + str + "\""), RequestBody.create((MediaType) null, this.f26175c.get(str)));
            }
        }
    }

    /* renamed from: a */
    private void m359a(FormBody.C0891a aVar) {
        if (this.f26175c != null) {
            for (String str : this.f26175c.keySet()) {
                aVar.m21052a(str, this.f26175c.get(str));
            }
        }
    }
}
