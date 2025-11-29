package com.tencent.beacon.event.a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.support.annotation.NonNull;
import com.tencent.beacon.a.d.c;
import com.tencent.beacon.a.d.d;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.c.b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EventDAO.java */
/* loaded from: classes2.dex */
public class a implements d<EventBean> {

    /* renamed from: b  reason: collision with root package name */
    public SQLiteDatabase f6122b;

    /* renamed from: c  reason: collision with root package name */
    public SQLiteDatabase f6123c;

    /* renamed from: d  reason: collision with root package name */
    public final SQLiteStatement f6124d;

    /* renamed from: e  reason: collision with root package name */
    public final SQLiteStatement f6125e;

    /* renamed from: a  reason: collision with root package name */
    public b f6121a = b.a();

    /* renamed from: h  reason: collision with root package name */
    public final Object f6128h = new Object();

    /* renamed from: i  reason: collision with root package name */
    public final Object f6129i = new Object();

    /* renamed from: f  reason: collision with root package name */
    public long f6126f = a("t_r_e");

    /* renamed from: g  reason: collision with root package name */
    public long f6127g = a("t_n_e");

    public a() {
        c cVar = new c(com.tencent.beacon.a.c.b.c(com.tencent.beacon.a.c.c.d().c()));
        this.f6122b = cVar.getWritableDatabase();
        this.f6123c = cVar.getReadableDatabase();
        this.f6124d = this.f6123c.compileStatement("INSERT INTO t_r_e (_appKey,_time,_length,_data )VALUES(?,?,?,?)");
        this.f6125e = this.f6123c.compileStatement("INSERT INTO t_n_e (_appKey,_time,_length,_data )VALUES(?,?,?,?)");
        if (this.f6126f != 0 || this.f6127g != 0) {
            String str = " realtime: " + this.f6126f + ", normal: " + this.f6127g;
            com.tencent.beacon.a.e.c.a("[EventDAO]", str, new Object[0]);
            com.tencent.beacon.a.b.d.b().a("607", "[EventDAO]" + str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
        if (r12.f6125e.executeInsert() >= 0) goto L_0x0080;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.tencent.beacon.event.EventBean r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.event.a.a.a(com.tencent.beacon.event.EventBean):boolean");
    }

    public List<EventBean> a(@NonNull String str, String str2, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        List<EventBean> list = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(" SELECT * FROM ");
            sb.append(str);
            sb.append(" WHERE ");
            sb.append("_id");
            sb.append(" NOT IN (");
            sb.append(str2);
            sb.append(") ORDER BY ");
            sb.append("_time");
            sb.append(" DESC LIMIT ");
            sb.append(i2);
            list = a(this.f6123c.rawQuery(sb.toString(), null));
        } catch (Exception e2) {
            com.tencent.beacon.a.e.c.a(e2);
            com.tencent.beacon.a.b.d b2 = com.tencent.beacon.a.b.d.b();
            b2.a("605", "type: " + str + " query err: " + e2.getMessage(), e2);
        }
        com.tencent.beacon.a.e.c.a("[EventDAO]", "query tableName: %s, args: %s", str, str2);
        com.tencent.beacon.a.e.c.a("[EventDAO]", "query cost time: %s", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return list;
    }

    public long a(String str) {
        Cursor cursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT count(?) FROM ");
                sb.append(str);
                String sb2 = sb.toString();
                cursor = this.f6123c.rawQuery(sb2, new String[]{"_id"});
                cursor.moveToFirst();
                long j = cursor.getLong(0);
                if (cursor == null || cursor.isClosed()) {
                    return j;
                }
                cursor.close();
                return j;
            } catch (Exception e2) {
                com.tencent.beacon.a.b.d b2 = com.tencent.beacon.a.b.d.b();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("type: ");
                sb3.append(str);
                sb3.append(" query err: ");
                sb3.append(e2.getMessage());
                b2.a("605", sb3.toString(), e2);
                com.tencent.beacon.a.e.c.a(e2);
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }
    }

    public boolean a(@NonNull String str, String str2) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("_id IN (");
            sb.append(str2);
            sb.append(")");
            int delete = this.f6122b.delete(str, sb.toString(), null);
            a(str.equals("t_r_e"), false, delete);
            return delete >= 0;
        } catch (Exception e2) {
            com.tencent.beacon.a.b.d b2 = com.tencent.beacon.a.b.d.b();
            b2.a("606", "type: " + str + " delete err: " + e2.getMessage() + " target: " + str2, e2);
            com.tencent.beacon.a.e.c.a(e2);
            return false;
        }
    }

    private List<EventBean> a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            b bVar = new b();
            bVar.f6130a = cursor.getLong(0);
            bVar.f6133d = cursor.getString(1);
            bVar.f6131b = cursor.getInt(2);
            bVar.f6132c = cursor.getLong(3);
            bVar.f6134e = cursor.getBlob(4);
            arrayList.add(this.f6121a.c().a(bVar));
        }
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return arrayList;
    }

    private void a(boolean z, boolean z2, long j) {
        if (z) {
            synchronized (this.f6128h) {
                if (z2) {
                    this.f6126f += j;
                } else {
                    this.f6126f -= j;
                }
                com.tencent.beacon.a.e.c.a("[EventDAO]", "current db realtime:%s", Long.valueOf(this.f6126f));
            }
            return;
        }
        synchronized (this.f6129i) {
            if (z2) {
                this.f6127g += j;
            } else {
                this.f6127g -= j;
            }
            com.tencent.beacon.a.e.c.a("[EventDAO]", "current db normal:%s", Long.valueOf(this.f6127g));
        }
    }

    public boolean a(int i2) {
        boolean z = false;
        if (i2 == 1) {
            synchronized (this.f6128h) {
                if (this.f6126f >= com.tencent.beacon.c.b.a().b()) {
                    z = true;
                }
            }
            return z;
        }
        synchronized (this.f6129i) {
            if (this.f6127g >= com.tencent.beacon.c.b.a().b()) {
                z = true;
            }
        }
        return z;
    }
}
