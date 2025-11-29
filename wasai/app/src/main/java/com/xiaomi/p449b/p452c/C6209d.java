package com.xiaomi.p449b.p452c;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p450a.C6193c;
import com.xiaomi.p449b.p450a.C6194d;
import com.xiaomi.push.C6351bq;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.xiaomi.b.c.d */
/* loaded from: classes2.dex */
public class C6209d implements AbstractC6207b {

    /* renamed from: a */
    protected Context f23796a;

    /* renamed from: a */
    private HashMap<String, HashMap<String, C6194d>> f23797a;

    public C6209d(Context context) {
        this.f23796a = context;
    }

    /* renamed from: a */
    public static String m3092a(C6194d dVar) {
        return String.valueOf(dVar.f23769e) + "#" + dVar.f23770f;
    }

    /* renamed from: b */
    private String m3090b(C6194d dVar) {
        String str = "";
        int i = dVar.f23769e;
        String str2 = dVar.f23770f;
        if (i > 0 && !TextUtils.isEmpty(str2)) {
            str = String.valueOf(i) + "#" + str2;
        }
        File externalFilesDir = this.f23796a.getExternalFilesDir("perf");
        if (externalFilesDir == null) {
            AbstractC6188c.m3163d("cannot get folder when to write perf");
            return null;
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return new File(externalFilesDir, str).getAbsolutePath();
    }

    /* renamed from: c */
    private String m3089c(C6194d dVar) {
        String b = m3090b(dVar);
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        for (int i = 0; i < 20; i++) {
            String str = b + i;
            if (C6351bq.m2501a(this.f23796a, str)) {
                return str;
            }
        }
        return null;
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6210e
    /* renamed from: a */
    public void mo3088a() {
        C6351bq.m2499a(this.f23796a, "perf", "perfUploading");
        File[] a = C6351bq.m2500a(this.f23796a, "perfUploading");
        if (a != null && a.length > 0) {
            for (File file : a) {
                if (file != null) {
                    List<String> a2 = C6212g.m3085a(this.f23796a, file.getAbsolutePath());
                    file.delete();
                    mo2055a(a2);
                }
            }
        }
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6211f
    /* renamed from: a */
    public void mo3087a(C6194d dVar) {
        if ((dVar instanceof C6193c) && this.f23797a != null) {
            C6193c cVar = (C6193c) dVar;
            String a = m3092a((C6194d) cVar);
            String a2 = C6212g.m3084a(cVar);
            HashMap<String, C6194d> hashMap = this.f23797a.get(a);
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            C6193c cVar2 = (C6193c) hashMap.get(a2);
            if (cVar2 != null) {
                cVar.f23763b += cVar2.f23763b;
                cVar.f23764c += cVar2.f23764c;
            }
            hashMap.put(a2, cVar);
            this.f23797a.put(a, hashMap);
        }
    }

    /* renamed from: a */
    public void mo2055a(List<String> list) {
        C6351bq.m2498a(this.f23796a, list);
    }

    /* renamed from: a */
    public void m3091a(C6194d[] dVarArr) {
        String c = m3089c(dVarArr[0]);
        if (!TextUtils.isEmpty(c)) {
            C6212g.m3080a(c, dVarArr);
        }
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6211f
    /* renamed from: b */
    public void mo3086b() {
        HashMap<String, HashMap<String, C6194d>> hashMap = this.f23797a;
        if (hashMap != null) {
            if (hashMap.size() > 0) {
                for (String str : this.f23797a.keySet()) {
                    HashMap<String, C6194d> hashMap2 = this.f23797a.get(str);
                    if (hashMap2 != null && hashMap2.size() > 0) {
                        C6194d[] dVarArr = new C6194d[hashMap2.size()];
                        hashMap2.values().toArray(dVarArr);
                        m3091a(dVarArr);
                    }
                }
            }
            this.f23797a.clear();
        }
    }

    @Override // com.xiaomi.p449b.p452c.AbstractC6207b
    public void setPerfMap(HashMap<String, HashMap<String, C6194d>> hashMap) {
        this.f23797a = hashMap;
    }
}
