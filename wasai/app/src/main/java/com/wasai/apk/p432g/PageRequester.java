package com.wasai.apk.p432g;

import android.text.TextUtils;
import android.util.Log;
import com.p168a.p169a.JSON;
import com.p168a.p169a.TypeReference;
import com.p168a.p169a.p172c.Feature;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.AbstractC6804a;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p054c.Call;
import p054c.Response;

/* renamed from: com.wasai.apk.g.f */
/* loaded from: classes2.dex */
public abstract class PageRequester<T> extends AbstractC6804a<BaseResponse> {

    /* renamed from: c */
    private String f22948c;

    /* renamed from: e */
    private boolean f22950e;

    /* renamed from: g */
    private AbstractC6007b f22952g;

    /* renamed from: h */
    private boolean f22953h;

    /* renamed from: a */
    private int f22946a = 0;

    /* renamed from: b */
    private int f22947b = 10;

    /* renamed from: d */
    private Map<String, Object> f22949d = new HashMap();

    /* renamed from: f */
    private Type f22951f = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];

    /* compiled from: PageRequester.java */
    /* renamed from: com.wasai.apk.g.f$a */
    /* loaded from: classes2.dex */
    public static class C6006a implements AbstractC6007b {
        @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
        /* renamed from: a */
        public void mo4009a() {
        }

        @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
        /* renamed from: b */
        public void mo4008b() {
        }

        @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
        /* renamed from: c */
        public void mo4007c() {
        }

        @Override // com.wasai.apk.p432g.PageRequester.AbstractC6007b
        /* renamed from: d */
        public void mo4006d() {
        }
    }

    /* compiled from: PageRequester.java */
    /* renamed from: com.wasai.apk.g.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6007b {
        /* renamed from: a */
        void mo4009a();

        /* renamed from: b */
        void mo4008b();

        /* renamed from: c */
        void mo4007c();

        /* renamed from: d */
        void mo4006d();
    }

    /* renamed from: a */
    public void onResponse(BaseResponse baseResponse, int i) {
    }

    /* renamed from: a */
    public void m4022a(String str) {
    }

    /* renamed from: a */
    public abstract void mo4020a(List<T> list, boolean z);

    /* renamed from: a */
    public void m4029a(int i) {
        this.f22946a = i;
    }

    /* renamed from: b */
    public void m4018b(int i) {
        this.f22947b = i;
    }

    /* renamed from: a */
    public void m4030a() {
        this.f22946a = 0;
        m4015c();
    }

    /* renamed from: b */
    public void m4019b() {
        m4015c();
    }

    /* renamed from: a */
    public BaseResponse parseNetworkResponse(Response acVar, int i) throws Exception {
        final BaseResponse baseResponse = (BaseResponse) JSON.m17441a(acVar.m21167g().m21142f().replace("(null)", ""), new TypeReference<BaseResponse<String>>() { // from class: com.wasai.apk.g.f.1
        }, new Feature[0]);
        if (m4026a(baseResponse)) {
            OkHttpUtils.m396a().m390b().execute(new Runnable() { // from class: com.wasai.apk.g.f.2
                @Override // java.lang.Runnable
                public void run() {
                    BaseResponse baseResponse2 = baseResponse;
                    if (baseResponse2 != null) {
                        PageRequester.this.m4028a(baseResponse2.m_istatus, baseResponse.m_strMessage);
                    } else {
                        PageRequester.this.m4028a(0, "数据出错");
                    }
                }
            });
        } else {
            final ArrayList arrayList = new ArrayList();
            if (((String) baseResponse.m_object).startsWith("[")) {
                Iterator<Object> it2 = JSON.m17433c((String) baseResponse.m_object).iterator();
                while (it2.hasNext()) {
                    Object a = JSON.m17436a(it2.next().toString(), this.f22951f, new Feature[0]);
                    if (a != null) {
                        arrayList.add(a);
                    }
                }
            } else {
                Iterator<Object> it3 = JSON.m17434b((String) baseResponse.m_object).m16962e("data").iterator();
                while (it3.hasNext()) {
                    Object a2 = JSON.m17436a(it3.next().toString(), this.f22951f, new Feature[0]);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
            }
            if (arrayList.size() > 0) {
                this.f22946a++;
            }
            OkHttpUtils.m396a().m390b().execute(new Runnable() { // from class: com.wasai.apk.g.f.3
                @Override // java.lang.Runnable
                public void run() {
                    PageRequester fVar = PageRequester.this;
                    fVar.mo4020a(arrayList, fVar.f22950e);
                    int size = arrayList.size();
                    if (size < PageRequester.this.f22947b) {
                        if (PageRequester.this.f22952g != null) {
                            PageRequester.this.f22952g.mo4008b();
                        }
                    } else if (size >= PageRequester.this.f22947b && PageRequester.this.f22952g != null) {
                        PageRequester.this.f22952g.mo4006d();
                    }
                }
            });
        }
        return baseResponse;
    }

    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
    public void onAfter(int i) {
        m4012e();
    }

    /* renamed from: e */
    private void m4012e() {
        if (this.f22950e) {
            AbstractC6007b bVar = this.f22952g;
            if (bVar != null) {
                bVar.mo4009a();
            }
        } else {
            AbstractC6007b bVar2 = this.f22952g;
            if (bVar2 != null) {
                bVar2.mo4007c();
            }
        }
        this.f22953h = false;
    }

    /* renamed from: a */
    protected boolean m4026a(BaseResponse baseResponse) {
        return baseResponse == null || baseResponse.m_istatus != 1 || baseResponse.m_object == null;
    }

    @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
    public void onError(Call eVar, final Exception exc, int i) {
        exc.printStackTrace();
        OkHttpUtils.m396a().m390b().execute(new Runnable() { // from class: com.wasai.apk.g.f.4
            @Override // java.lang.Runnable
            public void run() {
                PageRequester.this.m4022a(exc.getMessage());
            }
        });
    }

    /* renamed from: a */
    public void m4028a(int i, String str) {
        m4022a(str);
    }

    /* renamed from: b */
    public PageRequester m4016b(String str) {
        this.f22948c = str;
        return this;
    }

    /* renamed from: a */
    public PageRequester m4021a(String str, Object obj) {
        this.f22949d.put(str, obj);
        return this;
    }

    /* renamed from: c */
    protected void m4015c() {
        this.f22950e = this.f22946a == 0;
        if (!TextUtils.isEmpty(this.f22948c)) {
            this.f22953h = true;
            this.f22949d.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            this.f22949d.put("size", Integer.valueOf(this.f22947b));
            this.f22949d.put("page", Integer.valueOf(this.f22946a + 1));
            Log.d("pp", "post: " + this.f22949d.toString());
            OkHttpUtils.m387e().m380a(this.f22948c).m377a("param", ParamUtil.m3839a(this.f22949d)).m378a().m350b(this);
            return;
        }
        throw new NullPointerException("api is null, please set api first!");
    }

    /* renamed from: d */
    public boolean m4013d() {
        return this.f22953h;
    }

    /* renamed from: a */
    public void m4024a(AbstractC6007b bVar) {
        this.f22952g = bVar;
    }
}
