package com.tomatolive.library.http.interceptor;

import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.tomatolive.library.utils.SignRequestUtils;
import java.io.IOException;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20156v;
import okhttp3.C20161y;
import okio.C20173c;

/* loaded from: classes5.dex */
public class SignRequestInterceptor implements AbstractC20158w {
    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(@AbstractC0208af AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab a = aVar.mo7636a();
        String b = a.m8569b();
        if (TextUtils.equals(b, "GET") || TextUtils.equals(b, "PUT")) {
            C20156v a2 = a.m8572a();
            Set<String> r = a2.m7683r();
            TreeMap treeMap = new TreeMap();
            for (String str : r) {
                treeMap.put(str, a2.m7703c(str));
            }
            return aVar.mo7634a(a.m8564f().m8551a(a2.m7679v().m7671a("sign", SignRequestUtils.signRequest(a, treeMap, "utf-8")).m7662c()).m8544d());
        } else if (!TextUtils.equals(b, "POST")) {
            return aVar.mo7634a(a);
        } else {
            AbstractC19973ac d = a.m8566d();
            if (d instanceof C20161y) {
                return aVar.mo7634a(a);
            }
            Gson gson = new Gson();
            C20173c cVar = new C20173c();
            ((AbstractC19973ac) Objects.requireNonNull(d)).writeTo(cVar);
            return aVar.mo7634a(a.m8564f().m8557a("sign", SignRequestUtils.signRequest(a, (TreeMap) gson.fromJson(cVar.mo7328s(), (Class<Object>) TreeMap.class), "utf-8")).m8544d());
        }
    }
}
