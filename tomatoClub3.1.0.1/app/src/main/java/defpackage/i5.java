package defpackage;

import java.io.File;
import java.util.Deque;
import java.util.LinkedList;

/* compiled from: VideoCacheStorage.java */
/* renamed from: i5  reason: default package */
/* loaded from: classes.dex */
public class i5 {
    private long a;
    private File b;
    private String c;
    private Deque<j5> d = new LinkedList();
    private boolean e;

    public i5(File file, String str) {
        this.b = file;
        this.c = str;
        f();
    }

    private void f() {
        File file = this.b;
        if (file != null) {
            File[] listFiles = file.listFiles();
            String d = o4.d(this.c.trim());
            if (listFiles != null) {
                for (File file2 : new v4().a(listFiles)) {
                    if (file2.isDirectory()) {
                        j5 j5Var = new j5(new File(file2.getAbsolutePath()));
                        this.a += j5Var.a();
                        if (j5Var.c().trim().equals(d.trim())) {
                            this.e = true;
                            this.d.addFirst(j5Var);
                        } else {
                            this.d.addLast(j5Var);
                        }
                        vw.a("TTT").i("single video size:" + j5Var.a(), new Object[0]);
                    }
                }
                vw.a("TTT").i("totalCacheSize:" + this.a, new Object[0]);
            }
        }
    }

    public void a() {
        if (this.b != null) {
            String d = o4.d(this.c.trim());
            try {
                File file = new File(this.b.getAbsolutePath() + File.separator + d);
                if (!file.exists()) {
                    file.mkdir();
                }
                this.d.addFirst(new j5(file));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void b() {
        File file = this.b;
        if (file != null) {
            v4.a(file.getAbsolutePath());
        }
    }

    public long c() {
        return this.a;
    }

    public Deque<j5> d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public void b(long j) {
        this.a -= j;
    }

    public void a(long j) {
        this.a += j;
    }
}
