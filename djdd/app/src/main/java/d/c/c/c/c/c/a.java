package d.c.c.c.c.c;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import d.c.c.c.m.j;
import java.util.HashMap;

/* compiled from: AbsDAO.java */
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final String f7533a = "_id";

    /* renamed from: b  reason: collision with root package name */
    protected final String f7534b;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(String str) {
        this.f7534b = str;
    }

    protected abstract ContentValues a(T t);

    protected abstract HashMap<String, String> a();

    public void a(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.f7534b);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> a2 = a();
            if (a2 != null) {
                for (String str : a2.keySet()) {
                    sb.append(str);
                    sb.append(" ");
                    sb.append(a2.get(str));
                    sb.append(",");
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase != null && t != null) {
            try {
                sQLiteDatabase.insert(this.f7534b, null, a((a<T>) t));
            } catch (Exception e2) {
                j.b(e2);
            }
        }
    }
}
