package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.o */
/* loaded from: classes12.dex */
public class C8654o {

    /* renamed from: a */
    private C8656b f4130a = null;

    /* renamed from: b */
    private C8656b f4131b = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$a */
    /* loaded from: classes12.dex */
    public class C8655a {

        /* renamed from: b */
        private String f4133b;

        /* renamed from: c */
        private long f4134c;

        /* renamed from: d */
        private long f4135d;

        C8655a(String str, long j, long j2) {
            this.f4133b = str;
            this.f4134c = j;
            this.f4135d = j2;
        }

        /* renamed from: a */
        long m383a() {
            return this.f4134c;
        }

        /* renamed from: b */
        long m382b() {
            return this.f4135d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$b */
    /* loaded from: classes12.dex */
    public class C8656b {

        /* renamed from: b */
        private Map<String, C8655a> f4137b = new HashMap();

        C8656b(File file) {
            this.f4137b.clear();
            m380a(file);
        }

        /* renamed from: a */
        private void m380a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        m380a(file2);
                    }
                }
            } else if (file.isFile()) {
                m379a(file.getName(), file.length(), file.lastModified());
            }
        }

        /* renamed from: a */
        private void m379a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                C8655a aVar = new C8655a(str, j, j2);
                if (!this.f4137b.containsKey(str)) {
                    this.f4137b.put(str, aVar);
                }
            }
        }

        /* renamed from: a */
        Map<String, C8655a> m381a() {
            return this.f4137b;
        }
    }

    /* renamed from: a */
    private boolean m386a(C8656b bVar, C8656b bVar2) {
        if (bVar == null || bVar.m381a() == null || bVar2 == null || bVar2.m381a() == null) {
            return false;
        }
        Map<String, C8655a> a = bVar.m381a();
        Map<String, C8655a> a2 = bVar2.m381a();
        for (Map.Entry<String, C8655a> entry : a.entrySet()) {
            String key = entry.getKey();
            C8655a value = entry.getValue();
            if (a2.containsKey(key)) {
                C8655a aVar = a2.get(key);
                if (value.m383a() == aVar.m383a()) {
                    if (value.m382b() != aVar.m382b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m385a(File file) {
        this.f4130a = new C8656b(file);
    }

    /* renamed from: a */
    public boolean m387a() {
        C8656b bVar = this.f4131b;
        return bVar != null && this.f4130a != null && bVar.m381a().size() == this.f4130a.m381a().size() && m386a(this.f4130a, this.f4131b);
    }

    /* renamed from: b */
    public void m384b(File file) {
        this.f4131b = new C8656b(file);
    }
}
