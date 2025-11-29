package com.tencent.beacon.event.p035a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.support.annotation.NonNull;
import com.tencent.beacon.event.EventBean;
import com.tencent.beacon.event.p037c.EventConverterFactory;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.AppInfo;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p027d.DBOpenHelper;
import com.tencent.beacon.p023a.p027d.IDAO;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p034c.DefaultStrategy;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.beacon.event.a.a */
/* loaded from: classes2.dex */
public class EventDAO implements IDAO<EventBean> {

    /* renamed from: b */
    public SQLiteDatabase f10053b;

    /* renamed from: c */
    public SQLiteDatabase f10054c;

    /* renamed from: d */
    public final SQLiteStatement f10055d;

    /* renamed from: e */
    public final SQLiteStatement f10056e;

    /* renamed from: a */
    public EventConverterFactory f10052a = EventConverterFactory.m12676a();

    /* renamed from: h */
    public final Object f10059h = new Object();

    /* renamed from: i */
    public final Object f10060i = new Object();

    /* renamed from: f */
    public long f10057f = m12685a("t_r_e");

    /* renamed from: g */
    public long f10058g = m12685a("t_n_e");

    public EventDAO() {
        DBOpenHelper cVar = new DBOpenHelper(AppInfo.m13025c(BeaconInfo.m13006d().m13008c()));
        this.f10053b = cVar.getWritableDatabase();
        this.f10054c = cVar.getReadableDatabase();
        this.f10055d = this.f10054c.compileStatement("INSERT INTO t_r_e (_appKey,_time,_length,_data )VALUES(?,?,?,?)");
        this.f10056e = this.f10054c.compileStatement("INSERT INTO t_n_e (_appKey,_time,_length,_data )VALUES(?,?,?,?)");
        if (this.f10057f != 0 || this.f10058g != 0) {
            String str = " realtime: " + this.f10057f + ", normal: " + this.f10058g;
            ELog.m12910a("[EventDAO]", str, new Object[0]);
            AttaReport.m13056b().m13060a("607", "[EventDAO]" + str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
        if (r12.f10056e.executeInsert() >= 0) goto L_0x0080;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m12686a(com.tencent.beacon.event.EventBean r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.beacon.event.p035a.EventDAO.m12686a(com.tencent.beacon.event.EventBean):boolean");
    }

    /* renamed from: a */
    public List<EventBean> m12683a(@NonNull String str, String str2, int i) {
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
            sb.append(i);
            list = m12687a(this.f10054c.rawQuery(sb.toString(), null));
        } catch (Exception e) {
            ELog.m12908a(e);
            AttaReport b = AttaReport.m13056b();
            b.m13059a("605", "type: " + str + " query err: " + e.getMessage(), e);
        }
        ELog.m12910a("[EventDAO]", "query tableName: %s, args: %s", str, str2);
        ELog.m12910a("[EventDAO]", "query cost time: %s", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return list;
    }

    /* renamed from: a */
    public long m12685a(String str) {
        Cursor cursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT count(?) FROM ");
                sb.append(str);
                String sb2 = sb.toString();
                cursor = this.f10054c.rawQuery(sb2, new String[]{"_id"});
                cursor.moveToFirst();
                long j = cursor.getLong(0);
                if (cursor == null || cursor.isClosed()) {
                    return j;
                }
                cursor.close();
                return j;
            } catch (Exception e) {
                AttaReport b = AttaReport.m13056b();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("type: ");
                sb3.append(str);
                sb3.append(" query err: ");
                sb3.append(e.getMessage());
                b.m13059a("605", sb3.toString(), e);
                ELog.m12908a(e);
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

    /* renamed from: a */
    public boolean m12684a(@NonNull String str, String str2) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("_id IN (");
            sb.append(str2);
            sb.append(")");
            int delete = this.f10053b.delete(str, sb.toString(), null);
            m12682a(str.equals("t_r_e"), false, delete);
            return delete >= 0;
        } catch (Exception e) {
            AttaReport b = AttaReport.m13056b();
            b.m13059a("606", "type: " + str + " delete err: " + e.getMessage() + " target: " + str2, e);
            ELog.m12908a(e);
            return false;
        }
    }

    /* renamed from: a */
    private List<EventBean> m12687a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            EventStoreBean bVar = new EventStoreBean();
            bVar.f10061a = cursor.getLong(0);
            bVar.f10064d = cursor.getString(1);
            bVar.f10062b = cursor.getInt(2);
            bVar.f10063c = cursor.getLong(3);
            bVar.f10065e = cursor.getBlob(4);
            arrayList.add(this.f10052a.m12674c().mo12671a(bVar));
        }
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m12682a(boolean z, boolean z2, long j) {
        if (z) {
            synchronized (this.f10059h) {
                if (z2) {
                    this.f10057f += j;
                } else {
                    this.f10057f -= j;
                }
                ELog.m12910a("[EventDAO]", "current db realtime:%s", Long.valueOf(this.f10057f));
            }
            return;
        }
        synchronized (this.f10060i) {
            if (z2) {
                this.f10058g += j;
            } else {
                this.f10058g -= j;
            }
            ELog.m12910a("[EventDAO]", "current db normal:%s", Long.valueOf(this.f10058g));
        }
    }

    /* renamed from: a */
    public boolean m12688a(int i) {
        boolean z = false;
        if (i == 1) {
            synchronized (this.f10059h) {
                if (this.f10057f >= DefaultStrategy.m12744a().m12740b()) {
                    z = true;
                }
            }
            return z;
        }
        synchronized (this.f10060i) {
            if (this.f10058g >= DefaultStrategy.m12744a().m12740b()) {
                z = true;
            }
        }
        return z;
    }
}
