package c.f.a.g;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.lzy.okgo.cookie.SerializableCookie;

/* compiled from: CookieManager.java */
/* loaded from: classes2.dex */
public class d extends a<SerializableCookie> {
    private static Context e;
    private static volatile d f;

    private d() {
        super(new e(e));
    }

    public static d g() {
        if (f == null) {
            synchronized (d.class) {
                if (f == null) {
                    f = new d();
                }
            }
        }
        return f;
    }

    @Override // c.f.a.g.a
    public String b() {
        return SerializableCookie.COOKIE;
    }

    @Override // c.f.a.g.a
    public void f() {
    }

    public static void a(Context context) {
        e = context;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // c.f.a.g.a
    public SerializableCookie a(Cursor cursor) {
        return SerializableCookie.parseCursorToBean(cursor);
    }

    public ContentValues a(SerializableCookie serializableCookie) {
        return SerializableCookie.getContentValues(serializableCookie);
    }
}
