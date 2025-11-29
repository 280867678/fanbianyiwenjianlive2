package com.one.cucumber.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.one.cucumber.utils.h */
/* loaded from: classes4.dex */
public class C10700h {

    /* renamed from: a */
    public static final int f36340a = 1;

    /* renamed from: b */
    public static final int f36341b = 2;

    /* renamed from: c */
    private static final String f36342c = "BucketDomainHelper";

    /* renamed from: d */
    private static volatile C10700h f36343d = null;

    /* renamed from: g */
    private static final String f36344g = "snbdh";

    /* renamed from: h */
    private static final String f36345h = "skbdm";

    /* renamed from: e */
    private HashMap<String, Integer> f36346e;

    /* renamed from: f */
    private List<String> f36347f;

    /* renamed from: a */
    public int m36194a(int i) {
        return 2 == i ? 1022 : 1004;
    }

    /* renamed from: b */
    public int m36186b(int i) {
        return 2 == i ? 1023 : 1005;
    }

    private C10700h() {
        HashMap<String, Integer> d;
        if (this.f36346e == null) {
            String c = m36184c();
            C10624ag.m36658b("BucketDomainHelper construct getBucketMapKeyJsonString " + c);
            if (!TextUtils.isEmpty(c) && (d = m36182d(c)) != null) {
                m36188a(d);
            }
        }
    }

    /* renamed from: a */
    public static C10700h m36195a() {
        if (f36343d == null) {
            synchronized (C10700h.class) {
                if (f36343d == null) {
                    f36343d = new C10700h();
                }
            }
        }
        return f36343d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36188a(HashMap<String, Integer> hashMap) {
        this.f36346e = hashMap;
        C10624ag.m36657b(f36342c, "setBucketHashMap mBucketHashMap " + this.f36346e);
        HashMap<String, Integer> hashMap2 = this.f36346e;
        if (hashMap2 != null) {
            this.f36347f = new ArrayList(hashMap2.keySet());
            C10624ag.m36657b(f36342c, "setBucketHashMap mBucketPrefixList " + this.f36347f);
        }
    }

    /* renamed from: b */
    public void m36187b() {
        C8940b.m41306a(C8915i.f29345eb, String.class).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.utils.h.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                HashMap d;
                C10624ag.m36657b(C10700h.f36342c, "requestDomainBucketRelation onSuccess data : " + baseModel2.data);
                if (!TextUtils.isEmpty(baseModel2.data) && (d = C10700h.this.m36182d(baseModel2.data)) != null) {
                    C10700h.this.m36185b(baseModel2.data);
                    C10700h.this.m36188a(d);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public HashMap<String, Integer> m36182d(String str) {
        try {
            return (HashMap) new Gson().fromJson(str, new TypeToken<HashMap<String, Integer>>() { // from class: com.one.cucumber.utils.h.2
            }.getType());
        } catch (Exception e) {
            C10624ag.m36653d("BucketDomainHelper parseJsonToBucketMap Exception", e);
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0017 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m36192a(com.one.cucumber.entity.AddressBean r3) {
        /*
            r2 = this;
            r0 = 1
            if (r3 == 0) goto L12
            java.lang.String r3 = r3.getShareUrl()
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L12
            int r3 = r2.m36189a(r3)
            goto L13
        L12:
            r3 = 1
        L13:
            r1 = 2
            if (r1 != r3) goto L17
            return r1
        L17:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.utils.C10700h.m36192a(com.one.cucumber.entity.AddressBean):int");
    }

    /* renamed from: a */
    public int m36189a(String str) {
        Integer num;
        if (this.f36346e == null) {
            return 1;
        }
        String e = m36181e(str);
        if (TextUtils.isEmpty(e) || (num = this.f36346e.get(e)) == null) {
            return 1;
        }
        return num.intValue();
    }

    /* renamed from: e */
    private String m36181e(String str) {
        List<String> list = this.f36347f;
        if (list == null || str == null) {
            return "";
        }
        for (String str2 : list) {
            if (str.startsWith(str2)) {
                return str2;
            }
        }
        return "";
    }

    /* renamed from: a */
    private SharedPreferences m36193a(Context context) {
        return context.getSharedPreferences(f36344g, 0);
    }

    /* renamed from: b */
    public void m36185b(String str) {
        SharedPreferences.Editor edit = m36193a(BaseApplication.getInstance().getApplication()).edit();
        edit.putString(f36345h, str);
        edit.apply();
        C10624ag.m36658b("BucketDomainHelper setBucketMapKeyJsonString jsonString " + str);
    }

    /* renamed from: c */
    public String m36184c() {
        return m36193a(BaseApplication.getInstance().getApplication()).getString(f36345h, "");
    }

    /* renamed from: c */
    public String m36183c(String str) {
        return C8915i.m41417a(m36195a().m36186b(m36195a().m36189a(str)));
    }
}
