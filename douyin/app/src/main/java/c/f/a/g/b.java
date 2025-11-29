package c.f.a.g;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.cache.CacheEntity;
import java.util.List;

/* compiled from: CacheManager.java */
/* loaded from: classes2.dex */
public class b extends c.f.a.g.a<CacheEntity<?>> {

    /* compiled from: CacheManager.java */
    /* renamed from: c.f.a.g.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static class C0101b {

        /* renamed from: a  reason: collision with root package name */
        private static final b f2809a = new b();

        private C0101b() {
        }
    }

    public static b i() {
        return C0101b.f2809a;
    }

    @Override // c.f.a.g.a
    public String b() {
        return "cache";
    }

    public boolean b(String str) {
        if (str == null) {
            return false;
        }
        return a("key=?", new String[]{str});
    }

    @Override // c.f.a.g.a
    public void f() {
    }

    public boolean g() {
        return a();
    }

    public List<CacheEntity<?>> h() {
        return e();
    }

    private b() {
        super(new e());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // c.f.a.g.a
    public CacheEntity<?> a(Cursor cursor) {
        return CacheEntity.parseCursorToBean(cursor);
    }

    public ContentValues a(CacheEntity<?> cacheEntity) {
        return CacheEntity.getContentValues(cacheEntity);
    }

    public CacheEntity<?> a(String str) {
        if (str == null) {
            return null;
        }
        List<CacheEntity<?>> b2 = b("key=?", new String[]{str});
        if (b2.size() > 0) {
            return b2.get(0);
        }
        return null;
    }

    public <T> CacheEntity<T> a(String str, Class<T> cls) {
        return (CacheEntity<T>) a(str);
    }

    public <T> CacheEntity<T> a(String str, CacheEntity<T> cacheEntity) {
        cacheEntity.setKey(str);
        c((b) cacheEntity);
        return cacheEntity;
    }
}
