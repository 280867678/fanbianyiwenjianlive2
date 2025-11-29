package com.tencent.liteav.p379j;

import com.tencent.liteav.p372c.C12571g;
import com.tencent.liteav.p373d.C12586e;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.tencent.liteav.j.e */
/* loaded from: classes5.dex */
public class C12783e {

    /* renamed from: a */
    private static C12783e f44421a;

    /* renamed from: b */
    private AtomicLong f44422b = new AtomicLong(0);

    /* renamed from: c */
    private AtomicLong f44423c = new AtomicLong(0);

    /* renamed from: d */
    private AtomicLong f44424d = new AtomicLong(0);

    /* renamed from: e */
    private AtomicLong f44425e = new AtomicLong(0);

    /* renamed from: f */
    private AtomicLong f44426f = new AtomicLong(0);

    /* renamed from: g */
    private AtomicLong f44427g = new AtomicLong(0);

    /* renamed from: a */
    public static C12783e m28431a() {
        if (f44421a == null) {
            f44421a = new C12783e();
        }
        return f44421a;
    }

    private C12783e() {
    }

    /* renamed from: a */
    public static long m28429a(C12586e eVar) {
        if (C12571g.m29480a().m29478b()) {
            return eVar.m29306u();
        }
        return eVar.m29307t();
    }

    /* renamed from: a */
    public void m28430a(long j) {
        this.f44422b.set(j);
    }

    /* renamed from: b */
    public void m28427b(long j) {
        this.f44423c.set(j);
    }

    /* renamed from: c */
    public void m28426c(long j) {
        this.f44424d.set(j);
    }

    /* renamed from: d */
    public void m28425d(long j) {
        this.f44425e.set(j);
    }

    /* renamed from: e */
    public void m28424e(long j) {
        this.f44426f.set(j);
    }

    /* renamed from: f */
    public void m28423f(long j) {
        this.f44427g.set(j);
    }

    /* renamed from: b */
    public void m28428b() {
        this.f44422b.set(0L);
        this.f44423c.set(0L);
        this.f44424d.set(0L);
        this.f44425e.set(0L);
        this.f44426f.set(0L);
        this.f44427g.set(0L);
    }
}
