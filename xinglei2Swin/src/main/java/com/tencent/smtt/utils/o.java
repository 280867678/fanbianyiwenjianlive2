package com.tencent.smtt.utils;

import android.os.Build.VERSION;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class o {
    private b a = null;
    private b b = null;

    class a {
        final /* synthetic */ o a;
        private String b;
        private long c;
        private long d;

        a(o oVar, String str, long j, long j2) {
            this.a = oVar;
            this.b = str;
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

    class b {
        final /* synthetic */ o a;
        private Map<String, a> b = new HashMap();

        b(o oVar, File file) {
            this.a = oVar;
            this.b.clear();
            a(file);
        }

        private void a(File file) {
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null || VERSION.SDK_INT < 26) {
                    for (File a : listFiles) {
                        a(a);
                    }
                }
            } else if (file.isFile()) {
                a(file.getName(), file.length(), file.lastModified());
            }
        }

        private void a(String str, long j, long j2) {
            if (str != null && str.length() > 0 && j > 0 && j2 > 0) {
                a aVar = new a(this.a, str, j, j2);
                if (!this.b.containsKey(str)) {
                    this.b.put(str, aVar);
                }
            }
        }

        Map<String, a> a() {
            return this.b;
        }
    }

    private boolean a(b bVar, b bVar2) {
        if (bVar == null || bVar.a() == null || bVar2 == null || bVar2.a() == null) {
            return false;
        }
        Map a = bVar.a();
        Map a2 = bVar2.a();
        for (Entry entry : a.entrySet()) {
            String str = (String) entry.getKey();
            a aVar = (a) entry.getValue();
            if (a2.containsKey(str)) {
                a aVar2 = (a) a2.get(str);
                if (aVar.a() == aVar2.a()) {
                    if (aVar.b() != aVar2.b()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public void a(File file) {
        this.a = new b(this, file);
    }

    public boolean a() {
        b bVar = this.b;
        if (bVar != null) {
            if (this.a != null) {
                if (bVar.a().size() == this.a.a().size() && a(this.a, this.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void b(File file) {
        this.b = new b(this, file);
    }
}
