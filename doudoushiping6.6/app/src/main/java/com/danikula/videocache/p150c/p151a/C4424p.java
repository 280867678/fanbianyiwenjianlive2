package com.danikula.videocache.p150c.p151a;

import android.text.TextUtils;
import com.danikula.videocache.p150c.C4428d;
import java.io.File;
import java.util.Deque;
import java.util.LinkedList;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.c.a.p */
/* loaded from: classes2.dex */
public class C4424p {

    /* renamed from: a */
    private long f12927a;

    /* renamed from: b */
    private File f12928b;

    /* renamed from: c */
    private String f12929c;

    /* renamed from: d */
    private Deque<C4425q> f12930d = new LinkedList();

    /* renamed from: e */
    private boolean f12931e;

    public C4424p(File file, String str) {
        this.f12928b = file;
        this.f12929c = str;
        m55851f();
    }

    /* renamed from: f */
    private void m55851f() {
        File file = this.f12928b;
        if (file != null) {
            File[] listFiles = file.listFiles();
            String e = C4428d.m55823e(this.f12929c.trim());
            if (listFiles != null) {
                for (File file2 : new C4407b().m55907a(listFiles)) {
                    if (file2.isDirectory()) {
                        C4425q qVar = new C4425q(new File(file2.getAbsolutePath()));
                        this.f12927a += qVar.m55833i();
                        if (qVar.m55842c().trim().equals(e.trim())) {
                            this.f12931e = true;
                            this.f12930d.addFirst(qVar);
                        } else {
                            this.f12930d.addLast(qVar);
                        }
                        C1002b.m70391a("TTT").mo70352c("single video size:" + qVar.m55833i(), new Object[0]);
                    }
                }
                C1002b.m70391a("TTT").mo70352c("totalCacheSize:" + this.f12927a, new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public void m55860a() {
        if (this.f12928b != null) {
            String e = C4428d.m55823e(this.f12929c.trim());
            try {
                File file = new File(this.f12928b.getAbsolutePath() + File.separator + e);
                if (!file.exists()) {
                    file.mkdir();
                }
                this.f12930d.addFirst(new C4425q(file));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public void m55857b() {
        File file = this.f12928b;
        if (file != null) {
            C4407b.m55906b(file.getAbsolutePath());
        }
    }

    /* renamed from: a */
    public void m55858a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f12927a -= new File(str).length();
            C4407b.m55908a(str);
        }
    }

    /* renamed from: a */
    public void m55859a(long j) {
        C4425q last;
        long j2;
        if (j > 0 && (last = this.f12930d.getLast()) != null) {
            long i = last.m55833i();
            if (i <= j) {
                j2 = j - i;
                C4407b.m55906b(last.m55838e().getAbsolutePath());
                m55854c(last.m55833i());
                this.f12930d.removeLast();
            } else {
                long a = last.m55850a();
                if (a == 0) {
                    m55857b();
                    return;
                } else {
                    m55854c(a);
                    j2 = j - a;
                }
            }
            m55859a(j2);
        }
    }

    /* renamed from: c */
    public long m55855c() {
        return this.f12927a;
    }

    /* renamed from: b */
    public void m55856b(long j) {
        this.f12927a += j;
    }

    /* renamed from: c */
    public void m55854c(long j) {
        this.f12927a -= j;
    }

    /* renamed from: d */
    public boolean m55853d() {
        return this.f12931e;
    }

    /* renamed from: e */
    public Deque<C4425q> m55852e() {
        return this.f12930d;
    }
}
