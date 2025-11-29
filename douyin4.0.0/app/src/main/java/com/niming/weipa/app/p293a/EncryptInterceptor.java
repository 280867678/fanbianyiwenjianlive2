package com.niming.weipa.app.p293a;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.blankj.utilcode.util.LogUtils;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.AESUtils;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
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
    private static final String f29109a = "GET";

    /* renamed from: b */
    private static final String f29110b = "POST";

    /* renamed from: c */
    private MediaType f29111c = MediaType.m937b("application/json; charset=utf-8");

    /* renamed from: b */
    private C7478ab m11533b(C7478ab abVar) {
        return abVar;
    }

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        RequestBody d;
        C7478ab a = aVar.mo951a();
        if (a != null) {
            String path = a.m1892a().m1023b().getPath();
            if (!path.endsWith("/video/user/upload") && path.endsWith("/upload")) {
                return aVar.mo949a(a);
            }
            if (path.endsWith(".ts")) {
                return aVar.mo949a(a);
            }
            if (TextUtils.equals(a.m1889b(), f29110b) && (d = a.m1886d()) != null) {
                if (d instanceof FormBody) {
                    a = m11532c(a);
                } else if (d instanceof ProgressRequestBody) {
                    a = m11534a(a);
                } else if (d instanceof MultipartBody) {
                    a = m11533b(a);
                }
            }
        }
        return aVar.mo949a(a);
    }

    /* renamed from: a */
    private C7478ab m11534a(C7478ab abVar) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ProgressRequestBody bVar = (ProgressRequestBody) abVar.m1886d();
        if (bVar.f28393a instanceof MultipartBody) {
            return abVar;
        }
        FormBody sVar = (FormBody) bVar.f28393a;
        for (int i = 0; i < sVar.m1079c(); i++) {
            hashMap2.put(sVar.m1080b(i), sVar.m1077d(i));
        }
        if (sVar.m1079c() != 0) {
            String a = JSONUtil.m12170a(new JSONObject(hashMap2));
            LogUtils.m31413b("===ParamsString: " + a);
            hashMap.put("data", AESUtils.m6658b(a));
        }
        hashMap.put(AbstractC5211a.f29089g, "v20200429");
        String a2 = JSONUtil.m12170a(hashMap);
        LogUtils.m31413b("===realParamsJson: " + a2);
        return abVar.m1884f().m1871a(abVar.m1892a()).m1876a(f29110b, RequestBody.m1861a(this.f29111c, String.valueOf(a2))).m1864d();
    }

    /* renamed from: c */
    private C7478ab m11532c(C7478ab abVar) {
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
        return abVar.m1884f().m1871a(abVar.m1892a()).m1876a(f29110b, RequestBody.m1861a(this.f29111c, String.valueOf(new JSONObject(hashMap)))).m1864d();
    }

    /* renamed from: d */
    private C7478ab m11531d(C7478ab abVar) {
        HttpUrl a = abVar.m1892a();
        URI b = a.m1023b();
        a.m1007i();
        a.m1006j();
        String path = b.getPath();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        FormBody sVar = (FormBody) abVar.m1886d();
        LogUtils.m31413b("===本身的 formBody: " + JSONUtil.m12170a(sVar));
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
        String a2 = JSONUtil.m12170a(hashMap);
        LogUtils.m31413b("===realParamsString: " + a2);
        String encode = URLEncoder.encode(AESUtils.m6658b(a2));
        LogUtils.m31413b("===encrypt realParamsString: " + encode);
        new FormBody.C7579a().m1074b("data", encode);
        return abVar;
    }
}
