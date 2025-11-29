package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public b f7391a = null;

    /* renamed from: b  reason: collision with root package name */
    public b f7392b = null;

    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: b  reason: collision with root package name */
        public String f7394b;

        /* renamed from: c  reason: collision with root package name */
        public long f7395c;

        /* renamed from: d  reason: collision with root package name */
        public long f7396d;

        public a(String str, long j, long j2) {
            this.f7394b = str;
            this.f7395c = j;
            this.f7396d = j2;
        }

        public long a() {
            return this.f7395c;
        }

        public long b() {
            return this.f7396d;
        }
    }

    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: b  reason: collision with root package name */
        public Map<String, a> f7398b = new HashMap();

        public b(File file) {
            this.f7398b.clear();
            a(file);
        }

        private void a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || Build.VERSION.SDK_INT < 26) {
                    for (File file2 : listFiles) {
                        a(file2);
                    }
                }
            } else if (file.isFile()) {
                a(file.getName(), file.length(), file.lastModified());
            }
        }

        private void a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                a aVar = new a(str, j, j2);
                if (!this.f7398b.containsKey(str)) {
                    this.f7398b.put(str, aVar);
                }
            }
        }

        public Map<String, a> a() {
            return this.f7398b;
        }
    }

    private boolean a(b bVar, b bVar2) {
        if (bVar == null || bVar.a() == null || bVar2 == null || bVar2.a() == null) {
            return false;
        }
        Map<String, a> a2 = bVar.a();
        Map<String, a> a3 = bVar2.a();
        for (Map.Entry<String, a> entry : a2.entrySet()) {
            String key = entry.getKey();
            a value = entry.getValue();
            if (a3.containsKey(key)) {
                a aVar = a3.get(key);
                if (value.a() == aVar.a()) {
                    if (value.b() != aVar.b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public void a(File file) {
        this.f7391a = new b(file);
    }

    public boolean a() {
        b bVar = this.f7392b;
        return bVar != null && this.f7391a != null && bVar.a().size() == this.f7391a.a().size() && a(this.f7391a, this.f7392b);
    }

    public void b(File file) {
        this.f7392b = new b(file);
    }
}
