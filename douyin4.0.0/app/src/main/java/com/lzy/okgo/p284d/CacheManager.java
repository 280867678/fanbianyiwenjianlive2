package com.lzy.okgo.p284d;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.cache.CacheEntity;
import java.util.List;

/* renamed from: com.lzy.okgo.d.b */
/* loaded from: classes2.dex */
public class CacheManager extends BaseDao<CacheEntity<?>> {
    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: e */
    public String mo12642e() {
        return "cache";
    }

    @Override // com.lzy.okgo.p284d.BaseDao
    /* renamed from: f */
    public void mo12641f() {
    }

    /* renamed from: g */
    public static CacheManager m12678g() {
        return C5014a.f28325a;
    }

    /* compiled from: CacheManager.java */
    /* renamed from: com.lzy.okgo.d.b$a */
    /* loaded from: classes2.dex */
    private static class C5014a {

        /* renamed from: a */
        private static final CacheManager f28325a = new CacheManager();

        private C5014a() {
        }
    }

    private CacheManager() {
        super(new DBHelper());
    }

    /* renamed from: b */
    public CacheEntity<?> mo12649a(Cursor cursor) {
        return CacheEntity.parseCursorToBean(cursor);
    }

    /* renamed from: a */
    public ContentValues mo12643c(CacheEntity<?> cacheEntity) {
        return CacheEntity.getContentValues(cacheEntity);
    }

    /* renamed from: a */
    public CacheEntity<?> m12683a(String str) {
        if (str == null) {
            return null;
        }
        List<CacheEntity<?>> b = m12692b("key=?", new String[]{str});
        if (b.size() > 0) {
            return b.get(0);
        }
        return null;
    }

    /* renamed from: b */
    public boolean m12679b(String str) {
        if (str == null) {
            return false;
        }
        return m12701a("key=?", new String[]{str});
    }

    /* renamed from: a */
    public <T> CacheEntity<T> m12681a(String str, Class<T> cls) {
        return (CacheEntity<T>) m12683a(str);
    }

    /* renamed from: h */
    public List<CacheEntity<?>> m12677h() {
        return m12686d();
    }

    /* renamed from: a */
    public <T> CacheEntity<T> m12682a(String str, CacheEntity<T> cacheEntity) {
        cacheEntity.setKey(str);
        m12693b((CacheManager) cacheEntity);
        return cacheEntity;
    }

    /* renamed from: i */
    public boolean m12676i() {
        return m12690c();
    }
}
