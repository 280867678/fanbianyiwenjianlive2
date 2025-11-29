package com.huawei.hms.p329g;

import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.hms.g.d */
/* loaded from: classes.dex */
public class C3381d {
    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static C3342an m8441a(String str, String str2) {
        C3342an anVar = new C3342an();
        anVar.m8481g(C3335ai.m8702a().m8696d(str, str2));
        return anVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static C3343ao m8439a(String str, String str2, String str3, String str4) {
        C3343ao aoVar = new C3343ao();
        aoVar.m8475g(str);
        aoVar.m8480b(AbstractC3328ab.m8729e());
        aoVar.m8478d(str2);
        aoVar.m8476f(str4);
        StringBuffer stringBuffer = new StringBuffer("hmshi");
        stringBuffer.append(str3);
        stringBuffer.append("qrt");
        aoVar.m8477e(stringBuffer.toString());
        return aoVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static C3344ap m8440a(String str, String str2, String str3) {
        C3344ap apVar = new C3344ap();
        apVar.m8474d(AbstractC3328ab.m8734b());
        apVar.m8473e(AbstractC3328ab.m8730d());
        apVar.m8472f(str3);
        apVar.m8471g(C3335ai.m8702a().m8695e(str2, str));
        return apVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static C3377br m8442a() {
        C3385g.m8415b("hmsSdk", "generate UploadData");
        C3383f.m8430a().m8428b();
        if (!TextUtils.isEmpty(C3383f.m8430a().m8426d())) {
            return new C3377br(C3383f.m8430a().m8427c());
        }
        C3385g.m8413c("hmsSdk", "event chifer is empty");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static Map<String, String> m8438b(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("App-Id", AbstractC3328ab.m8729e());
        hashMap.put("App-Ver", AbstractC3328ab.m8728f());
        hashMap.put("Sdk-Name", "hianalytics");
        hashMap.put("Sdk-Ver", "2.2.0.305");
        hashMap.put("Device-Type", Build.MODEL);
        hashMap.put("servicetag", str);
        C3385g.m8417a("hmsSdk", "sendData RequestId : %s", str2);
        hashMap.put("Request-Id", str2);
        return hashMap;
    }
}
