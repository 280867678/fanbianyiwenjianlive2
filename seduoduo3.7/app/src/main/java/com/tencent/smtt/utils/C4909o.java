package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.o */
/* loaded from: classes2.dex */
public class C4909o {

    /* renamed from: a */
    public C4911b f33894a = null;

    /* renamed from: b */
    public C4911b f33895b = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$a */
    /* loaded from: classes2.dex */
    public class C4910a {

        /* renamed from: b */
        public String f33897b;

        /* renamed from: c */
        public long f33898c;

        /* renamed from: d */
        public long f33899d;

        public C4910a(String str, long j, long j2) {
            this.f33897b = str;
            this.f33898c = j;
            this.f33899d = j2;
        }

        /* renamed from: a */
        public long m7478a() {
            return this.f33898c;
        }

        /* renamed from: b */
        public long m7477b() {
            return this.f33899d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$b */
    /* loaded from: classes2.dex */
    public class C4911b {

        /* renamed from: b */
        public Map<String, C4910a> f33901b = new HashMap();

        public C4911b(File file) {
            this.f33901b.clear();
            m7475a(file);
        }

        /* renamed from: a */
        private void m7475a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        m7475a(file2);
                    }
                }
            } else if (file.isFile()) {
                m7474a(file.getName(), file.length(), file.lastModified());
            }
        }

        /* renamed from: a */
        private void m7474a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                C4910a aVar = new C4910a(str, j, j2);
                if (!this.f33901b.containsKey(str)) {
                    this.f33901b.put(str, aVar);
                }
            }
        }

        /* renamed from: a */
        public Map<String, C4910a> m7476a() {
            return this.f33901b;
        }
    }

    /* renamed from: a */
    private boolean m7481a(C4911b bVar, C4911b bVar2) {
        if (bVar == null || bVar.m7476a() == null || bVar2 == null || bVar2.m7476a() == null) {
            return false;
        }
        Map<String, C4910a> a = bVar.m7476a();
        Map<String, C4910a> a2 = bVar2.m7476a();
        for (Map.Entry<String, C4910a> entry : a.entrySet()) {
            String key = entry.getKey();
            C4910a value = entry.getValue();
            if (a2.containsKey(key)) {
                C4910a aVar = a2.get(key);
                if (value.m7478a() == aVar.m7478a()) {
                    if (value.m7477b() != aVar.m7477b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m7480a(File file) {
        this.f33894a = new C4911b(file);
    }

    /* renamed from: a */
    public boolean m7482a() {
        C4911b bVar = this.f33895b;
        return bVar != null && this.f33894a != null && bVar.m7476a().size() == this.f33894a.m7476a().size() && m7481a(this.f33894a, this.f33895b);
    }

    /* renamed from: b */
    public void m7479b(File file) {
        this.f33895b = new C4911b(file);
    }
}
