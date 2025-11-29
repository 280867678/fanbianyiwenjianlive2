package com.one.cucumber.retrofit;

import com.amazonaws.services.p092s3.internal.Constants;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.success.wtsecret.base.C11993a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Random;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.C20156v;

/* renamed from: com.one.cucumber.retrofit.k */
/* loaded from: classes4.dex */
public class C9313k implements AbstractC20158w {
    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab a = aVar.mo7636a();
        C19971ab d = m40429a(a).m8556a(a.m8569b(), a.m8566d()).m8544d();
        C19971ab.C19972a f = d.m8564f();
        C20156v a2 = d.m8572a();
        String a3 = C8915i.m41417a(1003);
        if (!a3.endsWith("/")) {
            a3 = a3 + "/";
        }
        C20156v g = C20156v.m7695g(a3);
        return aVar.mo7634a(f.m8551a(a2.m7679v().m7674a(C8915i.f29131a ? "http" : d.m8572a().m7704c()).m7652f(g.m7692i()).m7676a(g.m7691j()).m7662c()).m8544d());
    }

    /* renamed from: a */
    private C19971ab.C19972a m40429a(C19971ab abVar) {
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
        m40430a(hashMap, abVar);
        return abVar.m8564f().m8552a(C20154u.m7746a(hashMap));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        if (r5.equals(com.one.cucumber.constants.C8911g.f29074j) != false) goto L31;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m40430a(java.util.HashMap<java.lang.String, java.lang.String> r9, okhttp3.C19971ab r10) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.retrofit.C9313k.m40430a(java.util.HashMap, okhttp3.ab):void");
    }

    /* renamed from: a */
    public String m40431a(String str) {
        Mac mac;
        SecretKeySpec secretKeySpec;
        byte[] bArr = null;
        try {
            mac = Mac.getInstance(Constants.f8359l);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            mac = null;
        }
        try {
            secretKeySpec = new SecretKeySpec(C8911g.f29013W.getBytes("UTF-8"), mac.getAlgorithm());
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            secretKeySpec = null;
        }
        try {
            mac.init(secretKeySpec);
        } catch (InvalidKeyException e3) {
            e3.printStackTrace();
        }
        try {
            bArr = mac.doFinal(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e4) {
            e4.printStackTrace();
        }
        return C11993a.m31848b(bArr, 0);
    }
}
