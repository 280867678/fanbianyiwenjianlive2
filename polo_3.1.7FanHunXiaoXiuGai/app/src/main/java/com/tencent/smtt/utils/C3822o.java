package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.o */
/* loaded from: classes2.dex */
public class C3822o {

    /* renamed from: a */
    public C3824b f11533a = null;

    /* renamed from: b */
    public C3824b f11534b = null;

    /* renamed from: com.tencent.smtt.utils.o$a */
    /* loaded from: classes2.dex */
    public class C3823a {

        /* renamed from: b */
        public String f11536b;

        /* renamed from: c */
        public long f11537c;

        /* renamed from: d */
        public long f11538d;

        public C3823a(String str, long j, long j2) {
            this.f11536b = str;
            this.f11537c = j;
            this.f11538d = j2;
        }

        /* renamed from: a */
        public long m11196a() {
            return this.f11537c;
        }

        /* renamed from: b */
        public long m11195b() {
            return this.f11538d;
        }
    }

    /* renamed from: com.tencent.smtt.utils.o$b */
    /* loaded from: classes2.dex */
    public class C3824b {

        /* renamed from: b */
        public Map<String, C3823a> f11540b = new HashMap();

        public C3824b(File file) {
            this.f11540b.clear();
            m11193a(file);
        }

        /* renamed from: a */
        private void m11193a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        m11193a(file2);
                    }
                }
            } else if (file.isFile()) {
                m11192a(file.getName(), file.length(), file.lastModified());
            }
        }

        /* renamed from: a */
        private void m11192a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                C3823a aVar = new C3823a(str, j, j2);
                if (!this.f11540b.containsKey(str)) {
                    this.f11540b.put(str, aVar);
                }
            }
        }

        /* renamed from: a */
        public Map<String, C3823a> m11194a() {
            return this.f11540b;
        }
    }

    /* renamed from: a */
    private boolean m11199a(C3824b bVar, C3824b bVar2) {
        if (bVar == null || bVar.m11194a() == null || bVar2 == null || bVar2.m11194a() == null) {
            return false;
        }
        Map<String, C3823a> a = bVar.m11194a();
        Map<String, C3823a> a2 = bVar2.m11194a();
        for (Map.Entry<String, C3823a> entry : a.entrySet()) {
            String key = entry.getKey();
            C3823a value = entry.getValue();
            if (a2.containsKey(key)) {
                C3823a aVar = a2.get(key);
                if (value.m11196a() == aVar.m11196a()) {
                    if (value.m11195b() != aVar.m11195b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m11198a(File file) {
        this.f11533a = new C3824b(file);
    }

    /* renamed from: a */
    public boolean m11200a() {
        C3824b bVar = this.f11534b;
        return bVar != null && this.f11533a != null && bVar.m11194a().size() == this.f11533a.m11194a().size() && m11199a(this.f11533a, this.f11534b);
    }

    /* renamed from: b */
    public void m11197b(File file) {
        this.f11534b = new C3824b(file);
    }
}
