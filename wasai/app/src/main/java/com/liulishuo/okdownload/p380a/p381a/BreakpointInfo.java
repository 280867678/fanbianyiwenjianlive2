package com.liulishuo.okdownload.p380a.p381a;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p385e.DownloadStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.okdownload.a.a.b */
/* loaded from: classes.dex */
public class BreakpointInfo {

    /* renamed from: a */
    final int f16699a;

    /* renamed from: b */
    final File f16700b;

    /* renamed from: c */
    private final String f16701c;

    /* renamed from: d */
    private String f16702d;

    /* renamed from: e */
    private File f16703e;

    /* renamed from: f */
    private final DownloadStrategy.C3632a f16704f;

    /* renamed from: g */
    private final List<BlockInfo> f16705g = new ArrayList();

    /* renamed from: h */
    private final boolean f16706h;

    /* renamed from: i */
    private boolean f16707i;

    public BreakpointInfo(int i, String str, File file, String str2) {
        this.f16699a = i;
        this.f16701c = str;
        this.f16700b = file;
        if (C3609c.m7267a((CharSequence) str2)) {
            this.f16704f = new DownloadStrategy.C3632a();
            this.f16706h = true;
            return;
        }
        this.f16704f = new DownloadStrategy.C3632a(str2);
        this.f16706h = false;
        this.f16703e = new File(file, str2);
    }

    BreakpointInfo(int i, String str, File file, String str2, boolean z) {
        this.f16699a = i;
        this.f16701c = str;
        this.f16700b = file;
        if (C3609c.m7267a((CharSequence) str2)) {
            this.f16704f = new DownloadStrategy.C3632a();
        } else {
            this.f16704f = new DownloadStrategy.C3632a(str2);
        }
        this.f16706h = z;
    }

    /* renamed from: a */
    public int m7317a() {
        return this.f16699a;
    }

    /* renamed from: a */
    public void m7311a(boolean z) {
        this.f16707i = z;
    }

    /* renamed from: a */
    public void m7315a(BlockInfo aVar) {
        this.f16705g.add(aVar);
    }

    /* renamed from: b */
    public boolean m7310b() {
        return this.f16707i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m7309c() {
        return this.f16706h;
    }

    /* renamed from: a */
    public BlockInfo m7316a(int i) {
        return this.f16705g.get(i);
    }

    /* renamed from: d */
    public void m7308d() {
        this.f16705g.clear();
    }

    /* renamed from: e */
    public int m7307e() {
        return this.f16705g.size();
    }

    /* renamed from: a */
    public void m7312a(String str) {
        this.f16702d = str;
    }

    /* renamed from: f */
    public long m7306f() {
        ArrayList arrayList = (ArrayList) ((ArrayList) this.f16705g).clone();
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j += ((BlockInfo) arrayList.get(i)).m7324a();
        }
        return j;
    }

    /* renamed from: g */
    public long m7305g() {
        if (m7310b()) {
            return m7306f();
        }
        long j = 0;
        Iterator it2 = ((ArrayList) ((ArrayList) this.f16705g).clone()).iterator();
        while (it2.hasNext()) {
            j += ((BlockInfo) it2.next()).m7321c();
        }
        return j;
    }

    /* renamed from: h */
    public String m7304h() {
        return this.f16702d;
    }

    /* renamed from: i */
    public String m7303i() {
        return this.f16701c;
    }

    /* renamed from: j */
    public String m7302j() {
        return this.f16704f.m7116a();
    }

    /* renamed from: k */
    public DownloadStrategy.C3632a m7301k() {
        return this.f16704f;
    }

    /* renamed from: l */
    public File m7300l() {
        String a = this.f16704f.m7116a();
        if (a == null) {
            return null;
        }
        if (this.f16703e == null) {
            this.f16703e = new File(this.f16700b, a);
        }
        return this.f16703e;
    }

    /* renamed from: m */
    public BreakpointInfo m7299m() {
        BreakpointInfo bVar = new BreakpointInfo(this.f16699a, this.f16701c, this.f16700b, this.f16704f.m7116a(), this.f16706h);
        bVar.f16707i = this.f16707i;
        for (BlockInfo aVar : this.f16705g) {
            bVar.f16705g.add(aVar.m7318f());
        }
        return bVar;
    }

    /* renamed from: a */
    public void m7314a(BreakpointInfo bVar) {
        this.f16705g.clear();
        this.f16705g.addAll(bVar.f16705g);
    }

    /* renamed from: a */
    public boolean m7313a(DownloadTask cVar) {
        if (!this.f16700b.equals(cVar.mo7033l()) || !this.f16701c.equals(cVar.mo7035i())) {
            return false;
        }
        String d = cVar.mo7036d();
        if (d != null && d.equals(this.f16704f.m7116a())) {
            return true;
        }
        if (!this.f16706h || !cVar.m7067a()) {
            return false;
        }
        return d == null || d.equals(this.f16704f.m7116a());
    }

    public String toString() {
        return "id[" + this.f16699a + "] url[" + this.f16701c + "] etag[" + this.f16702d + "] taskOnlyProvidedParentPath[" + this.f16706h + "] parent path[" + this.f16700b + "] filename[" + this.f16704f.m7116a() + "] block(s):" + this.f16705g.toString();
    }
}
