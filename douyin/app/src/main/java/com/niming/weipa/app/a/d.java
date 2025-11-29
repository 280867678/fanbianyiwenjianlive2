package com.niming.weipa.app.a;

import com.alibaba.fastjson.JSONObject;
import com.niming.framework.b.g;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.weipa.b.a;
import com.niming.weipa.e.c;
import com.niming.weipa.model.AuthLoginDeviceModel;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.w;
import okio.e;

/* compiled from: TokenInterceptor.java */
/* loaded from: classes2.dex */
public class d implements w {

    /* renamed from: c  reason: collision with root package name */
    private static final String f8372c = "TokenInterceptor";

    /* renamed from: d  reason: collision with root package name */
    static final /* synthetic */ boolean f8373d = false;

    /* renamed from: a  reason: collision with root package name */
    StringBuilder f8374a = new StringBuilder();

    /* renamed from: b  reason: collision with root package name */
    Charset f8375b = Charset.forName("UTF-8");

    private boolean b(d0 d0Var) {
        try {
            Result result = (Result) g.b(a(d0Var), Result.class);
            if (result == null) {
                return false;
            }
            return result.getCode() == 401;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        d0 a2 = aVar.a(aVar.x());
        if (!b(a2)) {
            return a2;
        }
        String a3 = a();
        HashMap hashMap = new HashMap();
        hashMap.put("token", a3);
        hashMap.put("device_no", h.a().c(a.f8376a));
        hashMap.put("device_type", "A");
        hashMap.put("version", com.niming.weipa.a.f);
        return aVar.a(aVar.x().f().a(a.A).b(a.A, com.niming.weipa.utils.a.b(String.valueOf(new JSONObject(hashMap)))).a());
    }

    private String a(d0 d0Var) throws IOException {
        if (d0Var == null) {
            return "";
        }
        try {
            this.f8374a.delete(0, this.f8374a.length());
            e0 Q = d0Var.Q();
            if (!(Q == null || Q.U() == null || Q.T() <= 0)) {
                e V = Q.V();
                V.g(Long.MAX_VALUE);
                this.f8374a.append(V.c().clone().a(this.f8375b));
                return this.f8374a.toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    private String a() throws IOException {
        Result result = (Result) g.b(c.b().a(h.a().c(a.f8376a), h.a().c(a.f)).Q().W(), Result.class);
        if (!result.isOk()) {
            return "";
        }
        String token = ((AuthLoginDeviceModel.AuthBean) g.b(com.niming.weipa.utils.a.a(result.getData()), AuthLoginDeviceModel.AuthBean.class)).getToken();
        h.a().a(a.f, token);
        return token;
    }
}
