package com.tencent.smtt.utils;

import android.os.Build;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private b f1958a = null;

    /* renamed from: b  reason: collision with root package name */
    private b f1959b = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a {

        /* renamed from: b  reason: collision with root package name */
        private String f1961b;
        private long c;
        private long d;

        a(String str, long j, long j2) {
            this.f1961b = str;
            this.c = j;
            this.d = j2;
        }

        long a() {
            return this.c;
        }

        long b() {
            return this.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class b {

        /* renamed from: b  reason: collision with root package name */
        private Map<String, a> f1963b = new HashMap();

        b(File file) {
            this.f1963b.clear();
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
                if (!this.f1963b.containsKey(str)) {
                    this.f1963b.put(str, aVar);
                }
            }
        }

        Map<String, a> a() {
            return this.f1963b;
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
        this.f1958a = new b(file);
    }

    public boolean a() {
        b bVar = this.f1959b;
        return bVar != null && this.f1958a != null && bVar.a().size() == this.f1958a.a().size() && a(this.f1958a, this.f1959b);
    }

    public void b(File file) {
        this.f1959b = new b(file);
    }
}
