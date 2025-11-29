package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.proto.IdJournal;
import com.umeng.commonsdk.statistics.proto.IdSnapshot;
import com.umeng.commonsdk.statistics.proto.IdTracking;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.a */
/* loaded from: classes2.dex */
public abstract class AbstractIdTracker {

    /* renamed from: a */
    public final int f34817a = 10;

    /* renamed from: b */
    public final int f34818b = 20;

    /* renamed from: c */
    public final String f34819c;

    /* renamed from: d */
    public List<IdJournal> f34820d;

    /* renamed from: e */
    public IdSnapshot f34821e;

    public AbstractIdTracker(String str) {
        this.f34819c = str;
    }

    /* renamed from: g */
    private boolean m6547g() {
        IdSnapshot bVar = this.f34821e;
        String c = bVar == null ? null : bVar.m6428c();
        int f = bVar == null ? 0 : bVar.m6424f();
        String a = m6553a(mo6520f());
        if (a == null || a.equals(c)) {
            return false;
        }
        if (bVar == null) {
            bVar = new IdSnapshot();
        }
        bVar.m6431a(a);
        bVar.m6432a(System.currentTimeMillis());
        bVar.m6433a(f + 1);
        IdJournal aVar = new IdJournal();
        aVar.m6455a(this.f34819c);
        aVar.m6450c(a);
        aVar.m6453b(c);
        aVar.m6456a(bVar.m6426d());
        if (this.f34820d == null) {
            this.f34820d = new ArrayList(2);
        }
        this.f34820d.add(aVar);
        if (this.f34820d.size() > 10) {
            this.f34820d.remove(0);
        }
        this.f34821e = bVar;
        return true;
    }

    /* renamed from: a */
    public boolean m6555a() {
        return m6547g();
    }

    /* renamed from: b */
    public String m6551b() {
        return this.f34819c;
    }

    /* renamed from: c */
    public boolean m6550c() {
        IdSnapshot bVar = this.f34821e;
        return bVar == null || bVar.m6424f() <= 20;
    }

    /* renamed from: d */
    public IdSnapshot m6549d() {
        return this.f34821e;
    }

    /* renamed from: e */
    public List<IdJournal> m6548e() {
        return this.f34820d;
    }

    /* renamed from: f */
    public abstract String mo6520f();

    /* renamed from: a */
    public void m6552a(List<IdJournal> list) {
        this.f34820d = list;
    }

    /* renamed from: a */
    public String m6553a(String str) {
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
    public void m6554a(IdTracking cVar) {
        this.f34821e = cVar.m6406c().get(this.f34819c);
        List<IdJournal> d = cVar.m6404d();
        if (d != null && d.size() > 0) {
            if (this.f34820d == null) {
                this.f34820d = new ArrayList();
            }
            for (IdJournal aVar : d) {
                if (this.f34819c.equals(aVar.f34916h)) {
                    this.f34820d.add(aVar);
                }
            }
        }
    }
}
