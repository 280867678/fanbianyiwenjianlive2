package com.zhy.p455a.p456a;

import com.zhy.p455a.p456a.p457a.GetBuilder;
import com.zhy.p455a.p456a.p457a.PostFormBuilder;
import com.zhy.p455a.p456a.p458b.AbstractC6804a;
import com.zhy.p455a.p456a.p460d.RequestCall;
import com.zhy.p455a.p456a.p461e.C6816c;
import java.io.IOException;
import java.util.concurrent.Executor;
import p054c.Call;
import p054c.Callback;
import p054c.OkHttpClient;
import p054c.Response;

/* renamed from: com.zhy.a.a.a */
/* loaded from: classes2.dex */
public class OkHttpUtils {

    /* renamed from: a */
    private static volatile OkHttpUtils f26134a;

    /* renamed from: b */
    private OkHttpClient f26135b;

    /* renamed from: c */
    private C6816c f26136c;

    public OkHttpUtils(OkHttpClient xVar) {
        if (xVar == null) {
            this.f26135b = new OkHttpClient();
        } else {
            this.f26135b = xVar;
        }
        this.f26136c = C6816c.m345a();
    }

    /* renamed from: a */
    public static OkHttpUtils m394a(OkHttpClient xVar) {
        if (f26134a == null) {
            synchronized (OkHttpUtils.class) {
                if (f26134a == null) {
                    f26134a = new OkHttpUtils(xVar);
                }
            }
        }
        return f26134a;
    }

    /* renamed from: a */
    public static OkHttpUtils m396a() {
        return m394a((OkHttpClient) null);
    }

    /* renamed from: b */
    public Executor m390b() {
        return this.f26136c.mo342b();
    }

    /* renamed from: c */
    public OkHttpClient m389c() {
        return this.f26135b;
    }

    /* renamed from: d */
    public static GetBuilder m388d() {
        return new GetBuilder();
    }

    /* renamed from: e */
    public static PostFormBuilder m387e() {
        return new PostFormBuilder();
    }

    /* renamed from: a */
    public void m393a(RequestCall eVar, final AbstractC6804a aVar) {
        if (aVar == null) {
            aVar = AbstractC6804a.CALLBACK_DEFAULT;
        }
        final int d = eVar.m352b().m364d();
        eVar.m355a().mo20905a(new Callback() { // from class: com.zhy.a.a.a.1
            @Override // p054c.Callback
            /* renamed from: a */
            public void mo385a(Call eVar2, IOException iOException) {
                OkHttpUtils.this.m395a(eVar2, iOException, aVar, d);
            }

            @Override // p054c.Callback
            /* renamed from: a */
            public void mo386a(Call eVar2, Response acVar) {
                try {
                    try {
                    } catch (Exception e) {
                        OkHttpUtils.this.m395a(eVar2, e, aVar, d);
                        if (acVar.m21167g() == null) {
                            return;
                        }
                    }
                    if (eVar2.mo20902d()) {
                        OkHttpUtils.this.m395a(eVar2, new IOException("Canceled!"), aVar, d);
                        if (acVar.m21167g() != null) {
                            acVar.m21167g().close();
                        }
                    } else if (!aVar.validateReponse(acVar, d)) {
                        OkHttpUtils aVar2 = OkHttpUtils.this;
                        aVar2.m395a(eVar2, new IOException("request failed , reponse's code is : " + acVar.m21172b()), aVar, d);
                        if (acVar.m21167g() != null) {
                            acVar.m21167g().close();
                        }
                    } else {
                        OkHttpUtils.this.m391a(aVar.parseNetworkResponse(acVar, d), aVar, d);
                        if (acVar.m21167g() == null) {
                            return;
                        }
                        acVar.m21167g().close();
                    }
                } catch (Throwable th) {
                    if (acVar.m21167g() != null) {
                        acVar.m21167g().close();
                    }
                    throw th;
                }
            }
        });
    }

    /* renamed from: a */
    public void m395a(final Call eVar, final Exception exc, final AbstractC6804a aVar, final int i) {
        if (aVar != null) {
            this.f26136c.m344a(new Runnable() { // from class: com.zhy.a.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    aVar.onError(eVar, exc, i);
                    aVar.onAfter(i);
                }
            });
        }
    }

    /* renamed from: a */
    public void m391a(final Object obj, final AbstractC6804a aVar, final int i) {
        if (aVar != null) {
            this.f26136c.m344a(new Runnable() { // from class: com.zhy.a.a.a.3
                @Override // java.lang.Runnable
                public void run() {
                    aVar.onResponse(obj, i);
                    aVar.onAfter(i);
                }
            });
        }
    }

    /* renamed from: a */
    public void m392a(Object obj) {
        for (Call eVar : this.f26135b.m20935s().m21062c()) {
            if (obj.equals(eVar.mo20906a().m21191e())) {
                eVar.mo20903c();
            }
        }
        for (Call eVar2 : this.f26135b.m20935s().m21060d()) {
            if (obj.equals(eVar2.mo20906a().m21191e())) {
                eVar2.mo20903c();
            }
        }
    }
}
