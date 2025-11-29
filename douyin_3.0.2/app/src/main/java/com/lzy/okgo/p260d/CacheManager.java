package com.lzy.okgo.p260d;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.cache.CacheEntity;
import java.util.List;

/* renamed from: com.lzy.okgo.d.b */
/* loaded from: classes2.dex */
public class CacheManager extends BaseDao<CacheEntity<?>> {
    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: e */
    public String mo10229e() {
        return "cache";
    }

    @Override // com.lzy.okgo.p260d.BaseDao
    /* renamed from: f */
    public void mo10228f() {
    }

    /* renamed from: g */
    public static CacheManager m10265g() {
        return C4625a.f26141a;
    }

    /* compiled from: CacheManager.java */
    /* renamed from: com.lzy.okgo.d.b$a */
    /* loaded from: classes2.dex */
    private static class C4625a {

        /* renamed from: a */
        private static final CacheManager f26141a = new CacheManager();

        private C4625a() {
        }
    }

    private CacheManager() {
        super(new DBHelper());
    }

    /* renamed from: b */
    public CacheEntity<?> mo10236a(Cursor cursor) {
        return CacheEntity.parseCursorToBean(cursor);
    }

    /* renamed from: a */
    public ContentValues mo10230c(CacheEntity<?> cacheEntity) {
        return CacheEntity.getContentValues(cacheEntity);
    }

    /* renamed from: a */
    public CacheEntity<?> m10270a(String str) {
        if (str == null) {
            return null;
        }
        List<CacheEntity<?>> b = m10279b("key=?", new String[]{str});
        if (b.size() > 0) {
            return b.get(0);
        }
        return null;
    }

    /* renamed from: b */
    public boolean m10266b(String str) {
        if (str == null) {
            return false;
        }
        return m10288a("key=?", new String[]{str});
    }

    /* renamed from: a */
    public <T> CacheEntity<T> m10268a(String str, Class<T> cls) {
        return (CacheEntity<T>) m10270a(str);
    }

    /* renamed from: h */
    public List<CacheEntity<?>> m10264h() {
        return m10273d();
    }

    /* renamed from: a */
    public <T> CacheEntity<T> m10269a(String str, CacheEntity<T> cacheEntity) {
        cacheEntity.setKey(str);
        m10280b((CacheManager) cacheEntity);
        return cacheEntity;
    }

    /* renamed from: i */
    public boolean m10263i() {
        return m10277c();
    }
}
