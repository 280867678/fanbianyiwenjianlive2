package defpackage;

import android.text.TextUtils;
import defpackage.vw;
import java.io.File;

/* compiled from: BaseFileStrategy.java */
/* renamed from: u4  reason: default package */
/* loaded from: classes.dex */
public abstract class u4 implements w4 {
    protected long a = 524288000;
    protected long b = 524288000;
    protected long c = this.a + this.b;
    protected i5 d;
    protected j5 e;

    public u4(i5 i5Var, j5 j5Var) {
        this.d = i5Var;
        this.e = j5Var;
        b();
        c();
        vw.b a = vw.a("TTT");
        a.i("playCache:" + this.a + " localCache:" + this.b + " runPlayCache:" + this.c, new Object[0]);
    }

    private void b(String str) {
        this.d.a(this.e.a(new File(str)));
    }

    private void d() {
        long c = this.d.c();
        vw.b a = vw.a("TTT");
        a.i("checkCacheTs remain size:" + c, new Object[0]);
        if (c > this.c) {
            e();
        }
    }

    private void e() {
        j5 last = this.d.d().getLast();
        if (last.d()) {
            vw.b a = vw.a("TTT");
            a.i("play video before size:" + last.a(), new Object[0]);
            this.d.b(last.e());
            vw.b a2 = vw.a("TTT");
            a2.i("play video after size:" + last.a() + " videoCacheStorage size:" + this.d.c(), new Object[0]);
            d();
            return;
        }
        this.d.d().removeLast();
        v4.a(last.b().getAbsolutePath());
        e();
    }

    @Override // defpackage.w4
    public void a() {
        i5 i5Var = this.d;
        if (i5Var != null) {
            if (this.b == 0) {
                i5Var.b();
                return;
            }
            long c = i5Var.c() - this.b;
            vw.b a = vw.a("TTT");
            a.i("doPrepared remainCacheSize:" + c, new Object[0]);
        }
    }

    protected abstract void b();

    protected void c() {
        this.c = this.a + this.b;
    }

    @Override // defpackage.w4
    public void a(String str) {
        if (this.d != null && this.e != null && !TextUtils.isEmpty(str) && str.trim().toLowerCase().endsWith("ts")) {
            vw.a("TTT").i("runningCacheTs", new Object[0]);
            b(str);
            d();
        }
    }
}
