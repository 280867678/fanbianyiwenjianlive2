package com.one.cucumber.retrofit;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.C4781d;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.success.wtsecret.base.C11993a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20151s;
import okhttp3.C20154u;
import okhttp3.C20156v;
import okio.C20173c;

/* renamed from: com.one.cucumber.retrofit.j */
/* loaded from: classes4.dex */
public class C9311j implements AbstractC20158w {

    /* renamed from: a */
    private int f30952a;

    public C9311j(int i) {
        this.f30952a = i;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab a = aVar.mo7636a();
        C19971ab d = m40432a(a).m8556a(a.m8569b(), a.m8566d()).m8544d();
        C19971ab.C19972a f = d.m8564f();
        C20156v a2 = d.m8572a();
        String a3 = C8915i.m41417a(this.f30952a);
        if (!a3.endsWith("/")) {
            a3 = a3 + "/";
        }
        C20156v g = C20156v.m7695g(a3);
        if (C8915i.f29131a) {
            return aVar.mo7634a(f.m8551a(a2.m7679v().m7674a("http").m7652f(g.m7692i()).m7676a(g.m7691j()).m7662c()).m8544d());
        }
        List<String> n = a2.m7687n();
        StringBuilder sb = new StringBuilder();
        int size = n.size();
        for (int i = 0; i < size; i++) {
            sb.append(C4781d.f14060a);
            sb.append(n.get(i));
        }
        C20156v.C20157a v = a2.m7679v();
        int size2 = n.size();
        for (int i2 = 0; i2 < size2; i2++) {
            v.m7667b(0);
        }
        return aVar.mo7634a(f.m8551a(v.m7674a(d.m8572a().m7704c()).m7652f(g.m7692i()).m7676a(g.m7691j()).m7675a(0, C10680c.m36282k(sb.toString())).m7662c()).m8544d());
    }

    /* renamed from: a */
    private C19971ab.C19972a m40432a(C19971ab abVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("Content-Type", "application/json");
        hashMap.put("Authorization", C10633an.m36595a().m36569e());
        hashMap.put(C8911g.f29067c, C10680c.m36289h());
        hashMap.put(C8911g.f29071g, C10680c.m36281l());
        hashMap.put(C8911g.f29072h, "");
        hashMap.put(C8911g.f29073i, UUID.randomUUID().toString() + System.currentTimeMillis());
        hashMap.put(C8911g.f29074j, C8911g.f29012V);
        hashMap.put(C8911g.f29075k, System.currentTimeMillis() + "");
        hashMap.put(C8911g.f29076l, ((new Random().nextInt(100000000) % 90000001) + 10000000) + "");
        hashMap.put(C8911g.f29090z, "2");
        hashMap.put("release", C10680c.m36267s() + "");
        hashMap.put(C8911g.f28991A, C8915i.f29237c);
        if (C8915i.f29131a) {
            hashMap.put("wearefamily", "ten");
        }
        if (C10680c.m36258z()) {
            hashMap.put("what", "1");
        }
        m40433a(hashMap, abVar);
        return abVar.m8564f().m8552a(C20154u.m7746a(hashMap));
    }

    /* renamed from: a */
    public void m40433a(HashMap<String, String> hashMap, C19971ab abVar) {
        HashMap hashMap2 = new HashMap();
        Iterator<Map.Entry<String, String>> it2 = hashMap.entrySet().iterator();
        while (true) {
            char c = 65535;
            if (it2.hasNext()) {
                Map.Entry<String, String> next = it2.next();
                String key = next.getKey();
                String value = next.getValue();
                switch (key.hashCode()) {
                    case -1181248900:
                        if (key.equals(C8911g.f29090z)) {
                            c = 7;
                            break;
                        }
                        break;
                    case -586608551:
                        if (key.equals("Authorization")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 83007:
                        if (key.equals(C8911g.f29067c)) {
                            c = 4;
                            break;
                        }
                        break;
                    case 111052:
                        if (key.equals(C8911g.f28991A)) {
                            c = 5;
                            break;
                        }
                        break;
                    case 338748710:
                        if (key.equals(C8911g.f29075k)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1090594823:
                        if (key.equals("release")) {
                            c = 6;
                            break;
                        }
                        break;
                    case 1651322511:
                        if (key.equals(C8911g.f29074j)) {
                            c = 0;
                            break;
                        }
                        break;
                    case 2081061919:
                        if (key.equals(C8911g.f29076l)) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        hashMap2.put(key, value);
                        break;
                }
            } else {
                String b = abVar.m8569b();
                int hashCode = b.hashCode();
                if (hashCode != 70454) {
                    if (hashCode == 2461856 && b.equals("POST")) {
                        c = 1;
                    }
                } else if (b.equals("GET")) {
                    c = 0;
                }
                if (c == 0) {
                    C20156v a = abVar.m8572a();
                    for (int i = 0; i < a.m7684q(); i++) {
                        hashMap2.put(a.m7722a(i), a.m7707b(i));
                    }
                } else if (c == 1) {
                    if (abVar.m8566d() instanceof C20151s) {
                        C20151s sVar = (C20151s) abVar.m8566d();
                        for (int i2 = 0; i2 < sVar.m7767a(); i2++) {
                            hashMap2.put(sVar.m7766a(i2), sVar.m7763c(i2));
                        }
                    } else if (abVar.m8566d() instanceof AbstractC19973ac) {
                        AbstractC19973ac d = abVar.m8566d();
                        C20173c cVar = new C20173c();
                        try {
                            d.writeTo(cVar);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        String s = cVar.mo7328s();
                        Gson create = new GsonBuilder().disableHtmlEscaping().create();
                        if (!C8915i.f29131a) {
                            s = C10680c.m36280l(s);
                        }
                        for (Map.Entry entry : ((Map) create.fromJson(s, new TypeToken<Map<String, String>>() { // from class: com.one.cucumber.retrofit.j.1
                        }.getType())).entrySet()) {
                            hashMap2.put((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(hashMap2.keySet());
                Collections.sort(arrayList);
                String str = "";
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    str = str + arrayList.get(i3) + "=" + hashMap2.get(arrayList.get(i3));
                    if (i3 != arrayList.size() - 1) {
                        str = str + C2773a.f5664b;
                    }
                }
                String str2 = "" + b;
                List<String> n = abVar.m8572a().m7687n();
                StringBuilder sb = new StringBuilder();
                int size = n.size();
                for (int i4 = 0; i4 < size; i4++) {
                    sb.append(C4781d.f14060a);
                    sb.append(n.get(i4));
                }
                String replaceAll = m40434a((str2 + ((Object) sb) + "?") + str).replaceAll("\r|\n", "");
                try {
                    replaceAll = URLEncoder.encode(replaceAll, "UTF-8");
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                }
                hashMap.put(C8911g.f29077m, replaceAll);
                return;
            }
        }
    }

    /* renamed from: a */
    public String m40434a(String str) {
        Mac mac;
        try {
            mac = Mac.getInstance(Constants.f8359l);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            mac = null;
        }
        try {
            mac.init(new SecretKeySpec(C8911g.f29013W.getBytes(StandardCharsets.UTF_8), mac.getAlgorithm()));
        } catch (InvalidKeyException e2) {
            e2.printStackTrace();
        }
        return C11993a.m31848b(mac.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
    }
}
