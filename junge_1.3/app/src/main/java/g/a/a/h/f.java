package g.a.a.h;

import g.a.a.h.b;
import net.sqlcipher.database.SQLiteOpenHelper;

/* loaded from: classes.dex */
public class f extends SQLiteOpenHelper implements b.a {
    @Override // g.a.a.h.b.a
    public a a(String str) {
        return new d(getReadableDatabase(str));
    }

    @Override // g.a.a.h.b.a
    public a b(char[] cArr) {
        return new d(getReadableDatabase(cArr));
    }

    @Override // g.a.a.h.b.a
    public a c(char[] cArr) {
        return new d(getWritableDatabase(cArr));
    }

    @Override // g.a.a.h.b.a
    public a d(String str) {
        return new d(getWritableDatabase(str));
    }
}
