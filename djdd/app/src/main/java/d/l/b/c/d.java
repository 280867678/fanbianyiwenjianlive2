package d.l.b.c;

import android.content.Context;
import android.text.TextUtils;
import d.l.a.a.a.c;
import d.l.c.g0;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    protected Context f10033a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, HashMap<String, d.l.b.a.d>> f10034b;

    public d(Context context) {
        this.f10033a = context;
    }

    public static String a(d.l.b.a.d dVar) {
        return String.valueOf(dVar.f10010a) + "#" + dVar.f10011b;
    }

    private String b(d.l.b.a.d dVar) {
        String str;
        int i2 = dVar.f10010a;
        String str2 = dVar.f10011b;
        if (i2 <= 0 || TextUtils.isEmpty(str2)) {
            str = "";
        } else {
            str = String.valueOf(i2) + "#" + str2;
        }
        File externalFilesDir = this.f10033a.getExternalFilesDir("perf");
        if (externalFilesDir == null) {
            c.d("cannot get folder when to write perf");
            return null;
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return new File(externalFilesDir, str).getAbsolutePath();
    }

    private String c(d.l.b.a.d dVar) {
        String b2 = b(dVar);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        for (int i2 = 0; i2 < 20; i2++) {
            String str = b2 + i2;
            if (g0.m5702a(this.f10033a, str)) {
                return str;
            }
        }
        return null;
    }

    @Override // d.l.b.c.e
    public void a() {
        g0.a(this.f10033a, "perf", "perfUploading");
        File[] a2 = g0.m5703a(this.f10033a, "perfUploading");
        if (a2 != null && a2.length > 0) {
            for (File file : a2) {
                if (file != null) {
                    List<String> a3 = g.a(this.f10033a, file.getAbsolutePath());
                    file.delete();
                    a(a3);
                }
            }
        }
    }

    @Override // d.l.b.c.f
    /* renamed from: a */
    public void mo5606a(d.l.b.a.d dVar) {
        if ((dVar instanceof d.l.b.a.c) && this.f10034b != null) {
            d.l.b.a.c cVar = (d.l.b.a.c) dVar;
            String a2 = a((d.l.b.a.d) cVar);
            String a3 = g.a(cVar);
            HashMap<String, d.l.b.a.d> hashMap = this.f10034b.get(a2);
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            d.l.b.a.c cVar2 = (d.l.b.a.c) hashMap.get(a3);
            if (cVar2 != null) {
                cVar.f10008i += cVar2.f10008i;
                cVar.f10009j += cVar2.f10009j;
            }
            hashMap.put(a3, cVar);
            this.f10034b.put(a2, hashMap);
        }
    }

    public void a(List<String> list) {
        g0.a(this.f10033a, list);
    }

    public void a(d.l.b.a.d[] dVarArr) {
        String c2 = c(dVarArr[0]);
        if (!TextUtils.isEmpty(c2)) {
            g.a(c2, dVarArr);
        }
    }

    @Override // d.l.b.c.f
    public void b() {
        HashMap<String, HashMap<String, d.l.b.a.d>> hashMap = this.f10034b;
        if (hashMap != null) {
            if (hashMap.size() > 0) {
                for (String str : this.f10034b.keySet()) {
                    HashMap<String, d.l.b.a.d> hashMap2 = this.f10034b.get(str);
                    if (hashMap2 != null && hashMap2.size() > 0) {
                        d.l.b.a.d[] dVarArr = new d.l.b.a.d[hashMap2.size()];
                        hashMap2.values().toArray(dVarArr);
                        a(dVarArr);
                    }
                }
            }
            this.f10034b.clear();
        }
    }

    @Override // d.l.b.c.b
    public void b(HashMap<String, HashMap<String, d.l.b.a.d>> hashMap) {
        this.f10034b = hashMap;
    }
}
