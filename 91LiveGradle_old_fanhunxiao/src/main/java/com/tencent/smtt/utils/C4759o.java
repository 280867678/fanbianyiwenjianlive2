package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.o */
public class C4759o {

    /* renamed from: a */
    private C4761b f2878a = null;

    /* renamed from: b */
    private C4761b f2879b = null;

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$a */
    public class C4760a {

        /* renamed from: b */
        private String f2881b;

        /* renamed from: c */
        private long f2882c;

        /* renamed from: d */
        private long f2883d;

        C4760a(String str, long j, long j2) {
            this.f2881b = str;
            this.f2882c = j;
            this.f2883d = j2;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: a */
        public long mo52650a() {
            return this.f2882c;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: b */
        public long mo52651b() {
            return this.f2883d;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$b */
    public class C4761b {

        /* renamed from: b */
        private Map<String, C4760a> f2885b = new HashMap();

        C4761b(File file) {
            this.f2885b.clear();
            m3126a(file);
        }

        /* renamed from: a */
        private void m3126a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        m3126a(file2);
                    }
                }
            } else if (file.isFile()) {
                m3127a(file.getName(), file.length(), file.lastModified());
            }
        }

        /* renamed from: a */
        private void m3127a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                C4760a aVar = new C4760a(str, j, j2);
                if (!this.f2885b.containsKey(str)) {
                    this.f2885b.put(str, aVar);
                }
            }
        }

        /* access modifiers changed from: package-private */
        /* renamed from: a */
        public Map<String, C4760a> mo52652a() {
            return this.f2885b;
        }
    }

    /* renamed from: a */
    private boolean m3120a(C4761b bVar, C4761b bVar2) {
        if (bVar == null || bVar.mo52652a() == null || bVar2 == null || bVar2.mo52652a() == null) {
            return false;
        }
        Map<String, C4760a> a = bVar.mo52652a();
        Map<String, C4760a> a2 = bVar2.mo52652a();
        for (Map.Entry<String, C4760a> entry : a.entrySet()) {
            String key = entry.getKey();
            C4760a value = entry.getValue();
            if (a2.containsKey(key)) {
                C4760a aVar = a2.get(key);
                if (value.mo52650a() == aVar.mo52650a()) {
                    if (value.mo52651b() != aVar.mo52651b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void mo52647a(File file) {
        this.f2878a = new C4761b(file);
    }

    /* renamed from: a */
    public boolean mo52648a() {
        C4761b bVar = this.f2879b;
        return bVar != null && this.f2878a != null && bVar.mo52652a().size() == this.f2878a.mo52652a().size() && m3120a(this.f2878a, this.f2879b);
    }

    /* renamed from: b */
    public void mo52649b(File file) {
        this.f2879b = new C4761b(file);
    }
}
