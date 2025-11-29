package com.niming.weipa.app.p269a;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.blankj.utilcode.util.LogUtils;
import com.google.gson.Gson;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.utils.AESUtils;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* renamed from: com.niming.weipa.app.a.a */
/* loaded from: classes2.dex */
public class EncryptInterceptor implements Interceptor {

    /* renamed from: a */
    private static final String f26871a = "GET";

    /* renamed from: b */
    private static final String f26872b = "POST";

    /* renamed from: c */
    private MediaType f26873c = MediaType.m937b("application/json; charset=utf-8");

    /* renamed from: d */
    private String f26874d = HttpHelper.f27012a + "/accept";

    /* renamed from: c */
    private C6410ab m9176c(C6410ab abVar) {
        return abVar;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        RequestBody d;
        C6410ab a = aVar.mo951a();
        if (a != null) {
            String path = a.m1892a().m1023b().getPath();
            if (path.endsWith("/upload")) {
                return aVar.mo949a(a);
            }
            if (path.endsWith(".ts")) {
                return aVar.mo949a(a);
            }
            if (TextUtils.equals(a.m1889b(), f26872b) && (d = a.m1886d()) != null) {
                if (d instanceof FormBody) {
                    a = m9175d(a);
                } else if (d instanceof ProgressRequestBody) {
                    a = m9178a(a);
                } else if (d instanceof MultipartBody) {
                    a = m9176c(a);
                }
            }
        }
        return aVar.mo949a(a);
    }

    /* renamed from: a */
    private C6410ab m9178a(C6410ab abVar) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ProgressRequestBody bVar = (ProgressRequestBody) abVar.m1886d();
        if (bVar.f26209a instanceof MultipartBody) {
            return abVar;
        }
        FormBody sVar = (FormBody) bVar.f26209a;
        for (int i = 0; i < sVar.m1079c(); i++) {
            hashMap2.put(sVar.m1080b(i), sVar.m1077d(i));
        }
        if (sVar.m1079c() != 0) {
            String a = JSONUtil.m9780a(new JSONObject(hashMap2));
            LogUtils.m27671b("===ParamsString: " + a);
            hashMap.put("data", AESUtils.m6496b(a));
        }
        hashMap.put(AbstractC4806a.f26851g, "v20200429");
        String a2 = JSONUtil.m9780a(hashMap);
        LogUtils.m27671b("===realParamsJson: " + a2);
        return abVar.m1884f().m1871a(abVar.m1892a()).m1876a(f26872b, RequestBody.m1861a(this.f26873c, String.valueOf(a2))).m1864d();
    }

    /* renamed from: b */
    private C6410ab m9177b(C6410ab abVar) {
        HttpUrl a = abVar.m1892a();
        URI b = a.m1023b();
        String i = a.m1007i();
        int j = a.m1006j();
        String path = b.getPath();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        FormBody sVar = (FormBody) abVar.m1886d();
        ProgressRequestBody bVar = (ProgressRequestBody) abVar.m1886d();
        JSONObject jSONObject = new JSONObject();
        LogUtils.m27671b("===本身的 formBody: " + JSONUtil.m9780a(sVar));
        if (TextUtils.equals(path, "/api/video/user/collect/cancel") || TextUtils.equals(path, "/api/video/user/history/cancel")) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < sVar.m1079c(); i2++) {
                arrayList.add(sVar.m1077d(i2));
            }
            hashMap2.put("video_id", arrayList);
        } else {
            for (int i3 = 0; i3 < sVar.m1079c(); i3++) {
                jSONObject.put(sVar.m1080b(i3), (Object) sVar.m1077d(i3));
            }
        }
        bVar.f26209a = RequestBody.m1861a(this.f26873c, String.valueOf(jSONObject));
        hashMap.put("data", hashMap2);
        String a2 = JSONUtil.m9780a(hashMap);
        LogUtils.m27671b("===realParamsString: " + a2);
        String encode = URLEncoder.encode(AESUtils.m6496b(a2));
        String encode2 = URLEncoder.encode(a2);
        LogUtils.m27671b("===encrypt realParamsString: " + encode);
        new HttpUrl.C6514a().m967f(i).m991a(j).m989a(a.m1019c()).m961k(this.f26874d);
        HttpUrl a3 = abVar.m1892a();
        FormBody.C6511a aVar = new FormBody.C6511a();
        aVar.m1074b("data", encode2);
        C6410ab.C6411a f = abVar.m1884f();
        f.m1872a(new C6512u.C6513a().m1048a(HttpHeaders.HEAD_KEY_ACCEPT, "application/json").m1050a());
        f.m1871a(a3).m1876a(f26872b, aVar.m1076a()).m1864d();
        return abVar;
    }

    /* renamed from: d */
    private C6410ab m9175d(C6410ab abVar) {
        FormBody sVar = (FormBody) abVar.m1886d();
        if (sVar == null) {
            return abVar;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (sVar.m1079c() == 0) {
            hashMap.put("data", "");
        } else {
            for (int i = 0; i < sVar.m1079c(); i++) {
                hashMap2.put(sVar.m1080b(i), sVar.m1077d(i));
            }
            hashMap.put("data", new JSONObject(hashMap2));
        }
        return abVar.m1884f().m1871a(abVar.m1892a()).m1876a(f26872b, RequestBody.m1861a(this.f26873c, String.valueOf(new JSONObject(hashMap)))).m1864d();
    }

    /* renamed from: e */
    private C6410ab m9174e(C6410ab abVar) {
        HttpUrl a = abVar.m1892a();
        URI b = a.m1023b();
        a.m1007i();
        a.m1006j();
        String path = b.getPath();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        FormBody sVar = (FormBody) abVar.m1886d();
        LogUtils.m27671b("===本身的 formBody: " + JSONUtil.m9780a(sVar));
        if (TextUtils.equals(path, "/api/video/user/collect/cancel") || TextUtils.equals(path, "/api/video/user/history/cancel")) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < sVar.m1079c(); i++) {
                arrayList.add(sVar.m1077d(i));
            }
            hashMap2.put("video_id", arrayList);
        } else {
            for (int i2 = 0; i2 < sVar.m1079c(); i2++) {
                hashMap2.put(sVar.m1080b(i2), sVar.m1077d(i2));
            }
        }
        hashMap.put("data", hashMap2);
        String a2 = JSONUtil.m9780a(hashMap);
        LogUtils.m27671b("===realParamsString: " + a2);
        String encode = URLEncoder.encode(AESUtils.m6496b(a2));
        LogUtils.m27671b("===encrypt realParamsString: " + encode);
        new FormBody.C6511a().m1074b("data", encode);
        return abVar;
    }

    /* renamed from: f */
    private C6410ab m9173f(C6410ab abVar) {
        HttpUrl a = abVar.m1892a();
        String i = a.m1007i();
        String l = a.m1004l();
        int j = a.m1006j();
        String p = a.m1000p();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (int i2 = 0; i2 < a.m999q(); i2++) {
            hashMap2.put(a.m1037a(i2), a.m1022b(i2));
        }
        LogUtils.m27671b("===host: " + i + "port:" + j + "path:" + l + " query:" + p + "  tempParams: " + new Gson().m13824b(hashMap2));
        hashMap.put("data", hashMap2);
        String a2 = JSONUtil.m9780a(hashMap);
        StringBuilder sb = new StringBuilder();
        sb.append("===realParamsString: ");
        sb.append(a2);
        LogUtils.m27671b(sb.toString());
        String encode = URLEncoder.encode(AESUtils.m6496b(a2));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("===encrypt realParamsString: ");
        sb2.append(encode);
        LogUtils.m27671b(sb2.toString());
        new HttpUrl.C6514a().m991a(j).m967f(i).m989a(a.m1019c()).m961k(this.f26874d);
        HttpUrl a3 = abVar.m1892a();
        new FormBody.C6511a().m1074b("data", a2);
        C6410ab.C6411a f = abVar.m1884f();
        f.m1872a(new C6512u.C6513a().m1048a(HttpHeaders.HEAD_KEY_ACCEPT, "application/json").m1050a());
        return f.m1871a(a3).m1876a(f26871a, (RequestBody) null).m1864d();
    }

    /* renamed from: g */
    private HashMap m9172g(C6410ab abVar) {
        HashMap hashMap = new HashMap();
        C6512u c = abVar.m1887c();
        int a = c.m1065a();
        for (int i = 0; i < a; i++) {
            hashMap.put(c.m1064a(i), c.m1057b(i));
        }
        LogUtils.m27671b("===getHeadersss: " + hashMap);
        return hashMap;
    }
}
