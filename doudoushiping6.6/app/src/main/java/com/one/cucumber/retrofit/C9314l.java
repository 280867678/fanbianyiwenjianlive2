package com.one.cucumber.retrofit;

import android.content.Context;
import android.text.TextUtils;
import com.blankj.utilcode.util.NetworkUtils;
import com.google.gson.Gson;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.net.NetLog;
import com.one.cucumber.net.NetLogImpl;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17774h;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import okhttp3.AbstractC19979ae;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.retrofit.l */
/* loaded from: classes3.dex */
public class C9314l {

    /* renamed from: com.one.cucumber.retrofit.l$a */
    /* loaded from: classes3.dex */
    public interface AbstractC9318a<T> {
        /* renamed from: a */
        void mo35062a();

        /* renamed from: a */
        void mo35061a(HttpResult<T> httpResult);

        /* renamed from: a */
        void mo35060a(RetrofitException.ResponseThrowable responseThrowable);

        /* renamed from: b */
        void mo35059b(HttpResult<T> httpResult);
    }

    /* renamed from: a */
    public static <T> void m40423a(Context context, String str, Type type, boolean z, AbstractC9318a<T> aVar) {
        m40425a(context, str, type, (Map<String, Object>) null, z, aVar);
    }

    /* renamed from: a */
    public static <T> void m40428a(Context context, String str, Type type, AbstractC9318a<T> aVar) {
        m40425a(context, str, type, (Map<String, Object>) null, false, (AbstractC9318a) aVar);
    }

    /* renamed from: a */
    public static <T> void m40427a(Context context, String str, Type type, Map<String, Object> map, AbstractC9318a<T> aVar) {
        m40425a(context, str, type, map, false, (AbstractC9318a) aVar);
    }

    /* renamed from: a */
    public static <T> void m40422a(Context context, String str, Type type, boolean z, Map<String, Object> map, AbstractC9318a<T> aVar) {
        m40421a(context, str, type, z, map, false, (AbstractC9318a) aVar);
    }

    /* renamed from: a */
    public static <T> void m40421a(Context context, String str, final Type type, final boolean z, Map<String, Object> map, final boolean z2, final AbstractC9318a<T> aVar) {
        AbstractC18590z<AbstractC19979ae> zVar;
        HttpResult<T> httpResult;
        final NetLogImpl netLogImpl = new NetLogImpl();
        StringBuilder sb = new StringBuilder();
        sb.append("接口: ");
        sb.append(C10680c.m36272p(C8915i.m41417a(1001) + "/" + str));
        netLogImpl.mo40651i(sb.toString());
        if (map != null) {
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                sb2.append(str2);
                sb2.append(" = ");
                sb2.append(obj);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(sb2.toString())) {
                netLogImpl.mo40651i("参数：\n" + ((Object) sb2));
            }
        }
        final C9298a a = C9298a.m40518a(context);
        final String str3 = map == null ? str : str + map.toString();
        if (!NetworkUtils.m60040b()) {
            if (z) {
                C10650ay.m36472a(C8607R.string.network_disconnnect);
            }
            z2 = true;
        }
        T t = (T) a.m40494e(str3);
        if (z2 && t != null) {
            if (t instanceof ArrayList) {
                httpResult = new HttpResult<>();
                httpResult.data = t;
            } else {
                httpResult = (HttpResult) t;
            }
            aVar.mo35059b(httpResult);
            if (!NetworkUtils.m60040b()) {
                return;
            }
        } else if (!NetworkUtils.m60040b()) {
            aVar.mo35062a();
            return;
        } else {
            z2 = false;
        }
        AbstractC9303b b = C9326o.m40402a(1001).m40401b();
        if (map == null) {
            zVar = b.m40447a(str);
        } else {
            zVar = b.m40445a(str, map);
        }
        zVar.m15073u(new AbstractC17774h() { // from class: com.one.cucumber.retrofit.-$$Lambda$l$7tQM7mBSh5DY992KMoGVQAyo_xw
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj2) {
                HttpResult b2;
                b2 = C9314l.m40415b(type, netLogImpl, a, str3, (AbstractC19979ae) obj2);
                return b2;
            }
        }).m15426a(C9330p.m40389a()).subscribe(new AbstractC9304c<HttpResult<T>>() { // from class: com.one.cucumber.retrofit.l.1
            /* renamed from: a */
            public void mo40411a(HttpResult<T> httpResult2) {
                AbstractC9318a aVar2 = AbstractC9318a.this;
                if (aVar2 != null && !z2) {
                    aVar2.mo35061a(httpResult2);
                }
            }

            @Override // com.one.cucumber.retrofit.AbstractC9304c
            /* renamed from: a */
            public void mo40410a(Throwable th) {
                netLogImpl.mo40652e(th);
                RetrofitException.ResponseThrowable responseThrowable = (RetrofitException.ResponseThrowable) th;
                if (z) {
                    C10650ay.m36467a(responseThrowable.message);
                }
                AbstractC9318a aVar2 = AbstractC9318a.this;
                if (aVar2 != null && !z2) {
                    aVar2.mo35060a(responseThrowable);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ HttpResult m40415b(Type type, NetLog netLog, C9298a aVar, String str, AbstractC19979ae aeVar) throws Exception {
        IOException e;
        String g;
        HttpResult httpResult;
        Gson gson = new Gson();
        HttpResult httpResult2 = null;
        try {
            g = C8915i.f29131a ? aeVar.m8496g() : C10680c.m36280l(aeVar.m8496g());
            httpResult = (HttpResult) gson.fromJson(g, type);
        } catch (IOException e2) {
            e = e2;
        }
        try {
            netLog.json(g);
            if (httpResult.code != 0) {
                return httpResult;
            }
            aVar.m40507a(str, httpResult, 86400);
            return httpResult;
        } catch (IOException e3) {
            e = e3;
            httpResult2 = httpResult;
            e.printStackTrace();
            netLog.mo40652e(e);
            return httpResult2;
        }
    }

    /* renamed from: a */
    public static <T> void m40425a(Context context, String str, Type type, Map<String, Object> map, boolean z, AbstractC9318a<T> aVar) {
        m40421a(context, str, type, false, map, z, (AbstractC9318a) aVar);
    }

    /* renamed from: a */
    public static <T> AbstractC18590z<HttpResult<T>> m40426a(Context context, String str, final Type type, Map<String, Object> map, boolean z) {
        final String str2;
        AbstractC18590z<AbstractC19979ae> zVar;
        final C9298a a = C9298a.m40518a(context);
        if (map == null) {
            str2 = str;
        } else {
            str2 = str + map.toString();
        }
        AbstractC18590z<HttpResult<T>> zVar2 = null;
        if (a.m40494e(str2) != null && z) {
            zVar2 = AbstractC18590z.m15369a((HttpResult) a.m40494e(str2));
        }
        AbstractC9303b b = C9326o.m40402a(1001).m40401b();
        if (map == null) {
            zVar = b.m40447a(str);
        } else {
            zVar = b.m40445a(str, map);
        }
        AbstractC18590z<HttpResult<T>> a2 = zVar.m15073u(new AbstractC17774h() { // from class: com.one.cucumber.retrofit.-$$Lambda$l$JLZ8fBcaBPtG0oFIZKkWmoIqH60
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                HttpResult a3;
                a3 = C9314l.m40417a(type, a, str2, (AbstractC19979ae) obj);
                return a3;
            }
        }).m15426a(C9330p.m40389a());
        if (zVar2 == null) {
            return a2;
        }
        a2.subscribe(new AbstractC9304c<HttpResult<T>>() { // from class: com.one.cucumber.retrofit.l.2
            /* renamed from: a */
            public void mo40411a(HttpResult<T> httpResult) {
            }

            @Override // com.one.cucumber.retrofit.AbstractC9304c
            /* renamed from: a */
            public void mo40410a(Throwable th) {
            }
        });
        return zVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ HttpResult m40417a(Type type, C9298a aVar, String str, AbstractC19979ae aeVar) throws Exception {
        IOException e;
        Gson gson = new Gson();
        HttpResult httpResult = null;
        try {
            String g = C8915i.f29131a ? aeVar.m8496g() : C10680c.m36280l(aeVar.m8496g());
            C10624ag.m36660a("HttpUtil", "httpresulr:" + g);
            HttpResult httpResult2 = (HttpResult) gson.fromJson(g, type);
            try {
                aVar.m40507a(str, httpResult2, 86400);
                return httpResult2;
            } catch (IOException e2) {
                e = e2;
                httpResult = httpResult2;
                e.printStackTrace();
                return httpResult;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    /* renamed from: a */
    public static <T> void m40419a(Context context, String str, final Type type, final boolean z, final boolean z2, JSONObject jSONObject, final AbstractC9318a<T> aVar) {
        final String str2;
        AbstractC18590z<AbstractC19979ae> zVar;
        final NetLogImpl netLogImpl = new NetLogImpl();
        StringBuilder sb = new StringBuilder();
        sb.append("接口: ");
        sb.append(C10680c.m36272p(C8915i.m41417a(1001) + "/" + str));
        netLogImpl.mo40651i(sb.toString());
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            StringBuilder sb2 = new StringBuilder();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    Object obj = jSONObject.get(next);
                    sb2.append(next);
                    sb2.append(" = ");
                    sb2.append(obj);
                    sb2.append("\n");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (!TextUtils.isEmpty(sb2.toString())) {
                netLogImpl.mo40651i("参数：\n" + ((Object) sb2));
            }
        }
        final C9298a a = C9298a.m40518a(context);
        if (jSONObject == null) {
            str2 = str;
        } else {
            str2 = str + jSONObject.toString();
        }
        if (!NetworkUtils.m60040b()) {
            z = true;
        }
        if (z && a.m40494e(str2) != null) {
            aVar.mo35059b((HttpResult) a.m40494e(str2));
            if (!NetworkUtils.m60040b()) {
                return;
            }
        } else if (!NetworkUtils.m60040b()) {
            aVar.mo35062a();
            return;
        } else {
            z = false;
        }
        AbstractC9303b b = C9326o.m40402a(1001).m40401b();
        if (jSONObject == null) {
            zVar = b.m40446a(str, "");
        } else {
            zVar = b.m40446a(str, jSONObject.toString());
        }
        zVar.m15073u(new AbstractC17774h() { // from class: com.one.cucumber.retrofit.-$$Lambda$l$FvjE5x3d9oljNo85MZJmfnM2P5U
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj2) {
                HttpResult a2;
                a2 = C9314l.m40418a(type, netLogImpl, a, str2, (AbstractC19979ae) obj2);
                return a2;
            }
        }).m15426a(C9330p.m40389a()).subscribe(new AbstractC9304c<HttpResult<T>>() { // from class: com.one.cucumber.retrofit.l.3
            /* renamed from: a */
            public void mo40411a(HttpResult<T> httpResult) {
                AbstractC9318a aVar2 = AbstractC9318a.this;
                if (aVar2 != null && !z) {
                    aVar2.mo35061a(httpResult);
                }
            }

            @Override // com.one.cucumber.retrofit.AbstractC9304c
            /* renamed from: a */
            public void mo40410a(Throwable th) {
                netLogImpl.mo40652e(th);
                RetrofitException.ResponseThrowable responseThrowable = (RetrofitException.ResponseThrowable) th;
                if (z2) {
                    C10650ay.m36467a(responseThrowable.message);
                }
                AbstractC9318a aVar2 = AbstractC9318a.this;
                if (aVar2 != null && !z) {
                    aVar2.mo35060a(responseThrowable);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ com.one.cucumber.entity.main.HttpResult m40418a(java.lang.reflect.Type r3, com.one.cucumber.net.NetLog r4, com.one.cucumber.retrofit.C9298a r5, java.lang.String r6, okhttp3.AbstractC19979ae r7) throws java.lang.Exception {
        /*
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            r1 = 0
            boolean r2 = com.one.cucumber.constants.C8915i.f29131a     // Catch: java.io.IOException -> L25
            if (r2 == 0) goto Lf
            java.lang.String r7 = r7.m8496g()     // Catch: java.io.IOException -> L25
            goto L17
        Lf:
            java.lang.String r7 = r7.m8496g()     // Catch: java.io.IOException -> L25
            java.lang.String r7 = com.one.cucumber.utils.C10680c.m36280l(r7)     // Catch: java.io.IOException -> L25
        L17:
            java.lang.Object r3 = r0.fromJson(r7, r3)     // Catch: java.io.IOException -> L25
            com.one.cucumber.entity.main.HttpResult r3 = (com.one.cucumber.entity.main.HttpResult) r3     // Catch: java.io.IOException -> L25
            r4.json(r7)     // Catch: java.io.IOException -> L21
            goto L33
        L21:
            r7 = move-exception
            r1 = r3
            r3 = r7
            goto L26
        L25:
            r3 = move-exception
        L26:
            r3.printStackTrace()
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r0 = 0
            r7[r0] = r3
            r4.mo40652e(r7)
            r3 = r1
        L33:
            int r4 = r3.code
            if (r4 != 0) goto L3d
            r4 = 86400(0x15180, float:1.21072E-40)
            r5.m40507a(r6, r3, r4)
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.retrofit.C9314l.m40418a(java.lang.reflect.Type, com.one.cucumber.net.NetLog, com.one.cucumber.retrofit.a, java.lang.String, okhttp3.ae):com.one.cucumber.entity.main.HttpResult");
    }

    /* renamed from: a */
    public static <T> void m40424a(Context context, String str, Type type, JSONObject jSONObject, AbstractC9318a<T> aVar) {
        m40419a(context, str, type, false, false, jSONObject, (AbstractC9318a) aVar);
    }

    /* renamed from: a */
    public static <T> void m40420a(Context context, String str, Type type, boolean z, JSONObject jSONObject, AbstractC9318a<T> aVar) {
        m40419a(context, str, type, z, false, jSONObject, (AbstractC9318a) aVar);
    }

    /* renamed from: b */
    public static <T> void m40416b(Context context, String str, Type type, boolean z, Map<String, Object> map, AbstractC9318a<T> aVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        m40419a(context, str, type, z, false, jSONObject, (AbstractC9318a) aVar);
    }
}
