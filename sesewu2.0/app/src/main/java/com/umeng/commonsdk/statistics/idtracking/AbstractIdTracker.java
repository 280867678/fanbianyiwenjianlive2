package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.proto.IdJournal;
import com.umeng.commonsdk.statistics.proto.IdSnapshot;
import com.umeng.commonsdk.statistics.proto.IdTracking;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.a */
/* loaded from: classes.dex */
public abstract class AbstractIdTracker {

    /* renamed from: a */
    private final int f4634a = 10;

    /* renamed from: b */
    private final int f4635b = 20;

    /* renamed from: c */
    private final String f4636c;

    /* renamed from: d */
    private List<IdJournal> f4637d;

    /* renamed from: e */
    private IdSnapshot f4638e;

    public AbstractIdTracker(String str) {
        this.f4636c = str;
    }

    /* renamed from: g */
    private boolean m10248g() {
        IdSnapshot bVar = this.f4638e;
        String b = bVar == null ? null : bVar.m10146b();
        int h = bVar == null ? 0 : bVar.m10137h();
        String a = m10254a(mo10218f());
        if (a == null || a.equals(b)) {
            return false;
        }
        if (bVar == null) {
            bVar = new IdSnapshot();
        }
        bVar.m10148a(a);
        bVar.m10151a(System.currentTimeMillis());
        bVar.m10152a(h + 1);
        IdJournal aVar = new IdJournal();
        aVar.m10187a(this.f4636c);
        aVar.m10181c(a);
        aVar.m10184b(b);
        aVar.m10190a(bVar.m10140e());
        if (this.f4637d == null) {
            this.f4637d = new ArrayList(2);
        }
        this.f4637d.add(aVar);
        if (this.f4637d.size() > 10) {
            this.f4637d.remove(0);
        }
        this.f4638e = bVar;
        return true;
    }

    /* renamed from: a */
    public boolean m10257a() {
        return m10248g();
    }

    /* renamed from: b */
    public String m10252b() {
        return this.f4636c;
    }

    /* renamed from: c */
    public boolean m10251c() {
        IdSnapshot bVar = this.f4638e;
        return bVar == null || bVar.m10137h() <= 20;
    }

    /* renamed from: d */
    public IdSnapshot m10250d() {
        return this.f4638e;
    }

    /* renamed from: e */
    public List<IdJournal> m10249e() {
        return this.f4637d;
    }

    /* renamed from: f */
    public abstract String mo10218f();

    /* renamed from: a */
    public void m10256a(IdSnapshot bVar) {
        this.f4638e = bVar;
    }

    /* renamed from: a */
    public void m10253a(List<IdJournal> list) {
        this.f4637d = list;
    }

    /* renamed from: a */
    public String m10254a(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() != 0 && !"0".equals(trim) && !IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN.equals(trim.toLowerCase(Locale.US))) {
            return trim;
        }
        return null;
    }

    /* renamed from: a */
    public void m10255a(IdTracking cVar) {
        this.f4638e = cVar.m10108c().get(this.f4636c);
        List<IdJournal> h = cVar.m10102h();
        if (h != null && h.size() > 0) {
            if (this.f4637d == null) {
                this.f4637d = new ArrayList();
            }
            for (IdJournal aVar : h) {
                if (this.f4636c.equals(aVar.f4720a)) {
                    this.f4637d.add(aVar);
                }
            }
        }
    }
}
