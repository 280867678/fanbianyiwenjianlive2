package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.p */
/* loaded from: classes4.dex */
public class C2714p {

    /* renamed from: a */
    public C2716b f2129a = null;

    /* renamed from: b */
    public C2716b f2130b = null;

    /* renamed from: com.tencent.smtt.utils.p$a */
    /* loaded from: classes4.dex */
    public class C2715a {

        /* renamed from: b */
        public String f2132b;

        /* renamed from: c */
        public long f2133c;

        /* renamed from: d */
        public long f2134d;

        public C2715a(String str, long j, long j2) {
            this.f2132b = str;
            this.f2133c = j;
            this.f2134d = j2;
        }

        /* renamed from: a */
        public long m58a() {
            return this.f2133c;
        }

        /* renamed from: b */
        public long m57b() {
            return this.f2134d;
        }
    }

    /* renamed from: com.tencent.smtt.utils.p$b */
    /* loaded from: classes4.dex */
    public class C2716b {

        /* renamed from: b */
        public Map<String, C2715a> f2136b;

        public C2716b(File file) {
            HashMap hashMap = new HashMap();
            this.f2136b = hashMap;
            hashMap.clear();
            m55a(file);
        }

        /* renamed from: a */
        private void m55a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        m55a(file2);
                    }
                }
            } else if (file.isFile()) {
                m54a(file.getName(), file.length(), file.lastModified());
            }
        }

        /* renamed from: a */
        private void m54a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                C2715a aVar = new C2715a(str, j, j2);
                if (!this.f2136b.containsKey(str)) {
                    this.f2136b.put(str, aVar);
                }
            }
        }

        /* renamed from: a */
        public Map<String, C2715a> m56a() {
            return this.f2136b;
        }
    }

    /* renamed from: a */
    private boolean m61a(C2716b bVar, C2716b bVar2) {
        if (bVar == null || bVar.m56a() == null || bVar2 == null || bVar2.m56a() == null) {
            return false;
        }
        Map<String, C2715a> a = bVar.m56a();
        Map<String, C2715a> a2 = bVar2.m56a();
        for (Map.Entry<String, C2715a> entry : a.entrySet()) {
            String key = entry.getKey();
            C2715a value = entry.getValue();
            if (a2.containsKey(key)) {
                C2715a aVar = a2.get(key);
                if (value.m58a() == aVar.m58a()) {
                    if (value.m57b() != aVar.m57b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m60a(File file) {
        this.f2129a = new C2716b(file);
    }

    /* renamed from: a */
    public boolean m62a() {
        C2716b bVar = this.f2130b;
        return bVar != null && this.f2129a != null && bVar.m56a().size() == this.f2129a.m56a().size() && m61a(this.f2129a, this.f2130b);
    }

    /* renamed from: b */
    public void m59b(File file) {
        this.f2130b = new C2716b(file);
    }
}
