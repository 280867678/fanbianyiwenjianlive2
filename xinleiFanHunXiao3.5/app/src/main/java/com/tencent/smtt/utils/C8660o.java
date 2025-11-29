package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.o */
/* loaded from: classes9.dex */
public class C8660o {

    /* renamed from: a */
    private C8662b f4128a = null;

    /* renamed from: b */
    private C8662b f4129b = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$a */
    /* loaded from: classes9.dex */
    public class C8661a {

        /* renamed from: b */
        private String f4131b;

        /* renamed from: c */
        private long f4132c;

        /* renamed from: d */
        private long f4133d;

        C8661a(String str, long j, long j2) {
            this.f4131b = str;
            this.f4132c = j;
            this.f4133d = j2;
        }

        /* renamed from: a */
        long m256a() {
            return this.f4132c;
        }

        /* renamed from: b */
        long m255b() {
            return this.f4133d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$b */
    /* loaded from: classes9.dex */
    public class C8662b {

        /* renamed from: b */
        private Map<String, C8661a> f4135b = new HashMap();

        C8662b(File file) {
            this.f4135b.clear();
            m253a(file);
        }

        /* renamed from: a */
        private void m253a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        m253a(file2);
                    }
                }
            } else if (file.isFile()) {
                m252a(file.getName(), file.length(), file.lastModified());
            }
        }

        /* renamed from: a */
        private void m252a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                C8661a aVar = new C8661a(str, j, j2);
                if (!this.f4135b.containsKey(str)) {
                    this.f4135b.put(str, aVar);
                }
            }
        }

        /* renamed from: a */
        Map<String, C8661a> m254a() {
            return this.f4135b;
        }
    }

    /* renamed from: a */
    private boolean m259a(C8662b bVar, C8662b bVar2) {
        if (bVar == null || bVar.m254a() == null || bVar2 == null || bVar2.m254a() == null) {
            return false;
        }
        Map<String, C8661a> a = bVar.m254a();
        Map<String, C8661a> a2 = bVar2.m254a();
        for (Map.Entry<String, C8661a> entry : a.entrySet()) {
            String key = entry.getKey();
            C8661a value = entry.getValue();
            if (a2.containsKey(key)) {
                C8661a aVar = a2.get(key);
                if (value.m256a() == aVar.m256a()) {
                    if (value.m255b() != aVar.m255b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m258a(File file) {
        this.f4128a = new C8662b(file);
    }

    /* renamed from: a */
    public boolean m260a() {
        C8662b bVar = this.f4129b;
        return bVar != null && this.f4128a != null && bVar.m254a().size() == this.f4128a.m254a().size() && m259a(this.f4128a, this.f4129b);
    }

    /* renamed from: b */
    public void m257b(File file) {
        this.f4129b = new C8662b(file);
    }
}
