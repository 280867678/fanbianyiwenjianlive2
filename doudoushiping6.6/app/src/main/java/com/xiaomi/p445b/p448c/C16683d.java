package com.xiaomi.p445b.p448c;

import android.content.Context;
import android.text.TextUtils;
import com.p117c.p118a.p119a.C3825am;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p446a.C16667c;
import com.xiaomi.p445b.p446a.C16668d;
import com.xiaomi.push.C16804aw;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.xiaomi.b.c.d */
/* loaded from: classes3.dex */
public class C16683d implements AbstractC16681b {

    /* renamed from: a */
    protected Context f52442a;

    /* renamed from: b */
    private HashMap<String, HashMap<String, C16668d>> f52443b;

    public C16683d(Context context) {
        this.f52442a = context;
    }

    /* renamed from: a */
    public static String m21935a(C16668d dVar) {
        return String.valueOf(dVar.f52415e) + "#" + dVar.f52416f;
    }

    /* renamed from: c */
    private String m21932c(C16668d dVar) {
        String str;
        int i = dVar.f52415e;
        String str2 = dVar.f52416f;
        if (i <= 0 || TextUtils.isEmpty(str2)) {
            str = "";
        } else {
            str = String.valueOf(i) + "#" + str2;
        }
        File externalFilesDir = this.f52442a.getExternalFilesDir(C3825am.f11251a);
        if (externalFilesDir == null) {
            AbstractC16662c.m22013d("cannot get folder when to write perf");
            return null;
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return new File(externalFilesDir, str).getAbsolutePath();
    }

    /* renamed from: d */
    private String m21931d(C16668d dVar) {
        String c = m21932c(dVar);
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        for (int i = 0; i < 20; i++) {
            String str = c + i;
            if (C16804aw.m21331b(this.f52442a, str)) {
                return str;
            }
        }
        return null;
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16684e
    /* renamed from: a */
    public void mo21930a() {
        C16804aw.m21335a(this.f52442a, C3825am.f11251a, "perfUploading");
        File[] c = C16804aw.m21330c(this.f52442a, "perfUploading");
        if (c != null && c.length > 0) {
            for (File file : c) {
                if (file != null) {
                    List<String> a = C16686g.m21927a(this.f52442a, file.getAbsolutePath());
                    file.delete();
                    mo20816a(a);
                }
            }
        }
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16681b
    /* renamed from: a */
    public void mo21934a(HashMap<String, HashMap<String, C16668d>> hashMap) {
        this.f52443b = hashMap;
    }

    /* renamed from: a */
    public void mo20816a(List<String> list) {
        C16804aw.m21334a(this.f52442a, list);
    }

    /* renamed from: a */
    public void m21933a(C16668d[] dVarArr) {
        String d = m21931d(dVarArr[0]);
        if (!TextUtils.isEmpty(d)) {
            C16686g.m21922a(d, dVarArr);
        }
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16685f
    /* renamed from: b */
    public void mo21929b() {
        HashMap<String, HashMap<String, C16668d>> hashMap = this.f52443b;
        if (hashMap != null) {
            if (hashMap.size() > 0) {
                for (String str : this.f52443b.keySet()) {
                    HashMap<String, C16668d> hashMap2 = this.f52443b.get(str);
                    if (hashMap2 != null && hashMap2.size() > 0) {
                        C16668d[] dVarArr = new C16668d[hashMap2.size()];
                        hashMap2.values().toArray(dVarArr);
                        m21933a(dVarArr);
                    }
                }
            }
            this.f52443b.clear();
        }
    }

    @Override // com.xiaomi.p445b.p448c.AbstractC16685f
    /* renamed from: b */
    public void mo21928b(C16668d dVar) {
        if ((dVar instanceof C16667c) && this.f52443b != null) {
            C16667c cVar = (C16667c) dVar;
            String a = m21935a(cVar);
            String a2 = C16686g.m21926a(cVar);
            HashMap<String, C16668d> hashMap = this.f52443b.get(a);
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            C16667c cVar2 = (C16667c) hashMap.get(a2);
            if (cVar2 != null) {
                cVar.f52409b += cVar2.f52409b;
                cVar.f52410c += cVar2.f52410c;
            }
            hashMap.put(a2, cVar);
            this.f52443b.put(a, hashMap);
        }
    }
}
