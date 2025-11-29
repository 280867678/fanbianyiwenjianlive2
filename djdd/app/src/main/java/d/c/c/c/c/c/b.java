package d.c.c.c.c.c;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import d.c.c.c.c.a.a;
import d.c.c.c.m.j;
import java.util.HashMap;

/* compiled from: DuplicateLogDAO.java */
/* loaded from: classes.dex */
public class b extends a<a> {
    public b() {
        super("duplicatelog");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(android.database.sqlite.SQLiteDatabase r11, java.lang.String r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L_0x002e
            boolean r1 = android.text.TextUtils.isEmpty(r12)
            if (r1 == 0) goto L_0x000a
            goto L_0x002e
        L_0x000a:
            r1 = 1
            java.lang.String r3 = r10.f7534b     // Catch: Exception -> 0x0026
            r4 = 0
            java.lang.String r5 = "path=?"
            java.lang.String[] r6 = new java.lang.String[r1]     // Catch: Exception -> 0x0026
            r6[r0] = r12     // Catch: Exception -> 0x0026
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: Exception -> 0x0026
            int r12 = r11.getCount()     // Catch: Exception -> 0x0026
            r11.close()     // Catch: Exception -> 0x0024
            goto L_0x002b
        L_0x0024:
            r11 = move-exception
            goto L_0x0028
        L_0x0026:
            r11 = move-exception
            r12 = 0
        L_0x0028:
            d.c.c.c.m.j.b(r11)
        L_0x002b:
            if (r12 <= 0) goto L_0x002e
            r0 = 1
        L_0x002e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d.c.c.c.c.c.b.a(android.database.sqlite.SQLiteDatabase, java.lang.String):boolean");
    }

    public void a(SQLiteDatabase sQLiteDatabase, a aVar) {
        if (aVar != null && !a(sQLiteDatabase, aVar.f7528a)) {
            super.a(sQLiteDatabase, (SQLiteDatabase) aVar);
            try {
                sQLiteDatabase.execSQL("delete from " + this.f7534b + " where _id in (select _id from " + this.f7534b + " order by insert_time desc limit 1000 offset 500)");
            } catch (Exception e2) {
                j.b(e2);
            }
        }
    }

    @Override // d.c.c.c.c.c.a
    protected HashMap<String, String> a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("path", "TEXT");
        hashMap.put("insert_time", "INTEGER");
        hashMap.put("ext1", "TEXT");
        hashMap.put("ext2", "TEXT");
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ContentValues a(a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", aVar.f7528a);
        contentValues.put("insert_time", Long.valueOf(aVar.f7529b));
        return contentValues;
    }
}
