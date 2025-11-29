package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.smtt.utils.o */
/* loaded from: classes2.dex */
public class C13298o {

    /* renamed from: a */
    private C13300b f46585a = null;

    /* renamed from: b */
    private C13300b f46586b = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$a */
    /* loaded from: classes3.dex */
    public class C13299a {

        /* renamed from: b */
        private String f46588b;

        /* renamed from: c */
        private long f46589c;

        /* renamed from: d */
        private long f46590d;

        C13299a(String str, long j, long j2) {
            this.f46588b = str;
            this.f46589c = j;
            this.f46590d = j2;
        }

        /* renamed from: a */
        long m26457a() {
            return this.f46589c;
        }

        /* renamed from: b */
        long m26456b() {
            return this.f46590d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.o$b */
    /* loaded from: classes3.dex */
    public class C13300b {

        /* renamed from: b */
        private Map<String, C13299a> f46592b = new HashMap();

        C13300b(File file) {
            this.f46592b.clear();
            m26454a(file);
        }

        /* renamed from: a */
        private void m26454a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        m26454a(file2);
                    }
                }
            } else if (file.isFile()) {
                m26453a(file.getName(), file.length(), file.lastModified());
            }
        }

        /* renamed from: a */
        private void m26453a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                C13299a aVar = new C13299a(str, j, j2);
                if (!this.f46592b.containsKey(str)) {
                    this.f46592b.put(str, aVar);
                }
            }
        }

        /* renamed from: a */
        Map<String, C13299a> m26455a() {
            return this.f46592b;
        }
    }

    /* renamed from: a */
    private boolean m26460a(C13300b bVar, C13300b bVar2) {
        if (bVar == null || bVar.m26455a() == null || bVar2 == null || bVar2.m26455a() == null) {
            return false;
        }
        Map<String, C13299a> a = bVar.m26455a();
        Map<String, C13299a> a2 = bVar2.m26455a();
        for (Map.Entry<String, C13299a> entry : a.entrySet()) {
            String key = entry.getKey();
            C13299a value = entry.getValue();
            if (a2.containsKey(key)) {
                C13299a aVar = a2.get(key);
                if (value.m26457a() == aVar.m26457a()) {
                    if (value.m26456b() != aVar.m26456b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m26459a(File file) {
        this.f46585a = new C13300b(file);
    }

    /* renamed from: a */
    public boolean m26461a() {
        C13300b bVar = this.f46586b;
        return bVar != null && this.f46585a != null && bVar.m26455a().size() == this.f46585a.m26455a().size() && m26460a(this.f46585a, this.f46586b);
    }

    /* renamed from: b */
    public void m26458b(File file) {
        this.f46586b = new C13300b(file);
    }
}
