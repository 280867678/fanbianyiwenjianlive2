package com.tencent.wxop.stat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import com.tencent.wxop.stat.common.C13393a;
import com.tencent.wxop.stat.common.C13397e;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13410r;
import com.tencent.wxop.stat.common.StatLogger;
import com.tencent.wxop.stat.event.AbstractC13417e;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.au */
/* loaded from: classes5.dex */
public class C13381au {

    /* renamed from: h */
    private static StatLogger f46800h = C13404l.m26245b();

    /* renamed from: i */
    private static Context f46801i = null;

    /* renamed from: j */
    private static C13381au f46802j = null;

    /* renamed from: c */
    private C13390bc f46805c;

    /* renamed from: d */
    private C13390bc f46806d;

    /* renamed from: e */
    private C13397e f46807e;

    /* renamed from: f */
    private String f46808f;

    /* renamed from: g */
    private String f46809g;

    /* renamed from: l */
    private ConcurrentHashMap<AbstractC13417e, String> f46811l;

    /* renamed from: a */
    volatile int f46803a = 0;

    /* renamed from: b */
    C13393a f46804b = null;

    /* renamed from: k */
    private int f46810k = 0;

    /* renamed from: m */
    private boolean f46812m = false;

    /* renamed from: n */
    private HashMap<String, String> f46813n = new HashMap<>();

    private C13381au(Context context) {
        this.f46805c = null;
        this.f46806d = null;
        this.f46807e = null;
        this.f46808f = "";
        this.f46809g = "";
        this.f46811l = null;
        try {
            this.f46807e = new C13397e();
            f46801i = context.getApplicationContext();
            this.f46811l = new ConcurrentHashMap<>();
            this.f46808f = C13404l.m26222p(context);
            this.f46809g = "pri_" + C13404l.m26222p(context);
            this.f46805c = new C13390bc(f46801i, this.f46808f);
            this.f46806d = new C13390bc(f46801i, this.f46809g);
            m26309a(true);
            m26309a(false);
            m26296f();
            m26306b(f46801i);
            m26299d();
            m26292j();
        } catch (Throwable th) {
            f46800h.m26286e(th);
        }
    }

    /* renamed from: a */
    public static C13381au m26324a(Context context) {
        if (f46802j == null) {
            synchronized (C13381au.class) {
                if (f46802j == null) {
                    f46802j = new C13381au(context);
                }
            }
        }
        return f46802j;
    }

    /* renamed from: a */
    private String m26314a(List<C13391bd> list) {
        StringBuilder sb = new StringBuilder(list.size() * 3);
        sb.append("event_id in (");
        int size = list.size();
        int i = 0;
        for (C13391bd bdVar : list) {
            sb.append(bdVar.f46839a);
            if (i != size - 1) {
                sb.append(C16737c.f52602r);
            }
            i++;
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    private synchronized void m26325a(int i, boolean z) {
        try {
            if (this.f46803a > 0 && i > 0 && !StatServiceImpl.m26381a()) {
                if (StatConfig.isDebugEnable()) {
                    StatLogger statLogger = f46800h;
                    statLogger.m26285i("Load " + this.f46803a + " unsent events");
                }
                ArrayList arrayList = new ArrayList(i);
                m26303b(arrayList, i, z);
                if (arrayList.size() > 0) {
                    if (StatConfig.isDebugEnable()) {
                        StatLogger statLogger2 = f46800h;
                        statLogger2.m26285i("Peek " + arrayList.size() + " unsent events.");
                    }
                    m26313a(arrayList, 2, z);
                    C13427i.m26159b(f46801i).m26158b(arrayList, new C13388ba(this, arrayList, z));
                }
            }
        } catch (Throwable th) {
            f46800h.m26286e(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m26317a(com.tencent.wxop.stat.event.AbstractC13417e r9, com.tencent.wxop.stat.AbstractC13426h r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wxop.stat.C13381au.m26317a(com.tencent.wxop.stat.event.e, com.tencent.wxop.stat.h, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m26313a(List<C13391bd> list, int i, boolean z) {
        Throwable th;
        String str;
        if (list.size() != 0) {
            int b = m26302b(z);
            SQLiteDatabase sQLiteDatabase = null;
            r1 = null;
            String str2 = null;
            try {
                SQLiteDatabase c = m26300c(z);
                try {
                    if (i == 2) {
                        str = "update events set status=" + i + ", send_count=send_count+1  where " + m26314a(list);
                    } else {
                        str = "update events set status=" + i + " where " + m26314a(list);
                        if (this.f46810k % 3 == 0) {
                            str2 = "delete from events where send_count>" + b;
                        }
                        this.f46810k++;
                    }
                    if (StatConfig.isDebugEnable()) {
                        f46800h.m26285i("update sql:" + str);
                    }
                    c.beginTransaction();
                    c.execSQL(str);
                    if (str2 != null) {
                        f46800h.m26285i("update for delete sql:" + str2);
                        c.execSQL(str2);
                        m26296f();
                    }
                    c.setTransactionSuccessful();
                    if (c != null) {
                        c.endTransaction();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase = c;
                    f46800h.m26286e(th);
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.endTransaction();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m26311a(List<C13391bd> list, boolean z) {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        if (list.size() != 0) {
            if (StatConfig.isDebugEnable()) {
                f46800h.m26285i("Delete " + list.size() + " events, important:" + z);
            }
            StringBuilder sb = new StringBuilder(list.size() * 3);
            sb.append("event_id in (");
            int i = 0;
            int size = list.size();
            for (C13391bd bdVar : list) {
                sb.append(bdVar.f46839a);
                if (i != size - 1) {
                    sb.append(C16737c.f52602r);
                }
                i++;
            }
            sb.append(")");
            try {
                sQLiteDatabase = m26300c(z);
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = null;
            }
            try {
                sQLiteDatabase.beginTransaction();
                int delete = sQLiteDatabase.delete("events", sb.toString(), null);
                if (StatConfig.isDebugEnable()) {
                    f46800h.m26285i("delete " + size + " event " + sb.toString() + ", success delete:" + delete);
                }
                this.f46803a -= delete;
                sQLiteDatabase.setTransactionSuccessful();
                m26296f();
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th3) {
                th = th3;
                f46800h.m26286e(th);
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:12:0x0058
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private void m26309a(boolean r8) {
        /*
            r7 = this;
            r0 = 0
            android.database.sqlite.SQLiteDatabase r0 = r7.m26300c(r8)     // Catch: java.lang.Throwable -> L5a
            r0.beginTransaction()     // Catch: java.lang.Throwable -> L5a
            android.content.ContentValues r8 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L5a
            r8.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = "status"
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L5a
            r8.put(r1, r3)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = "events"
            java.lang.String r3 = "status=?"
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> L5a
            r4 = 0
            r5 = 2
            java.lang.String r5 = java.lang.Long.toString(r5)     // Catch: java.lang.Throwable -> L5a
            r2[r4] = r5     // Catch: java.lang.Throwable -> L5a
            int r8 = r0.update(r1, r8, r3, r2)     // Catch: java.lang.Throwable -> L5a
            boolean r1 = com.tencent.wxop.stat.StatConfig.isDebugEnable()     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L48
            com.tencent.wxop.stat.common.StatLogger r1 = com.tencent.wxop.stat.C13381au.f46800h     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "update "
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L5a
            r2.append(r8)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r8 = " unsent events."
            r2.append(r8)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Throwable -> L5a
            r1.m26285i(r8)     // Catch: java.lang.Throwable -> L5a
        L48:
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L57
            r0.endTransaction()     // Catch: java.lang.Throwable -> L51
            goto L57
        L51:
            r8 = move-exception
            com.tencent.wxop.stat.common.StatLogger r0 = com.tencent.wxop.stat.C13381au.f46800h
            r0.m26286e(r8)
        L57:
            return
        L58:
            r8 = move-exception
            goto L66
        L5a:
            r8 = move-exception
            com.tencent.wxop.stat.common.StatLogger r1 = com.tencent.wxop.stat.C13381au.f46800h     // Catch: java.lang.Throwable -> L58
            r1.m26286e(r8)     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L65
            r0.endTransaction()     // Catch: java.lang.Throwable -> L51
        L65:
            return
        L66:
            if (r0 == 0) goto L72
            r0.endTransaction()     // Catch: java.lang.Throwable -> L6c
            goto L72
        L6c:
            r0 = move-exception
            com.tencent.wxop.stat.common.StatLogger r1 = com.tencent.wxop.stat.C13381au.f46800h
            r1.m26286e(r0)
        L72:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wxop.stat.C13381au.m26309a(boolean):void");
    }

    /* renamed from: b */
    private int m26302b(boolean z) {
        return !z ? StatConfig.getMaxSendRetryCount() : StatConfig.getMaxImportantDataSendRetryCount();
    }

    /* renamed from: b */
    public static C13381au m26308b() {
        return f46802j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26307b(int i, boolean z) {
        if (i == -1) {
            i = !z ? m26295g() : m26294h();
        }
        if (i > 0) {
            int sendPeriodMinutes = StatConfig.getSendPeriodMinutes() * 60 * StatConfig.getNumEventsCommitPerSec();
            if (i > sendPeriodMinutes && sendPeriodMinutes > 0) {
                i = sendPeriodMinutes;
            }
            int a = StatConfig.m26397a();
            int i2 = i / a;
            int i3 = i % a;
            if (StatConfig.isDebugEnable()) {
                StatLogger statLogger = f46800h;
                statLogger.m26285i("sentStoreEventsByDb sendNumbers=" + i + ",important=" + z + ",maxSendNumPerFor1Period=" + sendPeriodMinutes + ",maxCount=" + i2 + ",restNumbers=" + i3);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                m26325a(a, z);
            }
            if (i3 > 0) {
                m26325a(i3, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m26305b(AbstractC13417e eVar, AbstractC13426h hVar, boolean z, boolean z2) {
        if (StatConfig.getMaxStoreEventCount() > 0) {
            if (StatConfig.f46703m > 0 && !z && !z2) {
                if (StatConfig.f46703m > 0) {
                    if (StatConfig.isDebugEnable()) {
                        StatLogger statLogger = f46800h;
                        statLogger.m26285i("cacheEventsInMemory.size():" + this.f46811l.size() + ",numEventsCachedInMemory:" + StatConfig.f46703m + ",numStoredEvents:" + this.f46803a);
                        StatLogger statLogger2 = f46800h;
                        StringBuilder sb = new StringBuilder("cache event:");
                        sb.append(eVar.m26174g());
                        statLogger2.m26285i(sb.toString());
                    }
                    this.f46811l.put(eVar, "");
                    if (this.f46811l.size() >= StatConfig.f46703m) {
                        m26293i();
                    }
                    if (hVar != null) {
                        if (this.f46811l.size() > 0) {
                            m26293i();
                        }
                        hVar.mo26157a();
                    }
                }
            }
            m26317a(eVar, hVar, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m26304b(C13424f fVar) {
        Throwable th;
        boolean z;
        long j;
        Cursor cursor = null;
        try {
            String a = fVar.m26170a();
            String a2 = C13404l.m26248a(a);
            ContentValues contentValues = new ContentValues();
            contentValues.put(C16398a.f51310e, fVar.f46971b.toString());
            contentValues.put("md5sum", a2);
            fVar.f46972c = a2;
            contentValues.put("version", Integer.valueOf(fVar.f46973d));
            Cursor query = this.f46805c.getReadableDatabase().query("config", null, null, null, null, null, null);
            while (true) {
                try {
                    if (query.moveToNext()) {
                        if (query.getInt(0) == fVar.f46970a) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    f46800h.m26286e(th);
                    if (cursor != null) {
                        cursor.close();
                    }
                    try {
                        this.f46805c.getWritableDatabase().endTransaction();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            this.f46805c.getWritableDatabase().beginTransaction();
            if (true == z) {
                j = this.f46805c.getWritableDatabase().update("config", contentValues, "type=?", new String[]{Integer.toString(fVar.f46970a)});
            } else {
                contentValues.put("type", Integer.valueOf(fVar.f46970a));
                j = this.f46805c.getWritableDatabase().insert("config", null, contentValues);
            }
            if (j == -1) {
                f46800h.m26287e("Failed to store cfg:" + a);
            } else {
                f46800h.m26288d("Sucessed to store cfg:" + a);
            }
            this.f46805c.getWritableDatabase().setTransactionSuccessful();
            if (query != null) {
                query.close();
            }
            try {
                this.f46805c.getWritableDatabase().endTransaction();
            } catch (Exception unused2) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    private void m26303b(List<C13391bd> list, int i, boolean z) {
        Cursor cursor = null;
        try {
            cursor = m26298d(z).query("events", null, "status=?", new String[]{Integer.toString(1)}, null, null, null, Integer.toString(i));
            while (cursor.moveToNext()) {
                long j = cursor.getLong(0);
                String string = cursor.getString(1);
                if (!StatConfig.f46697g) {
                    string = C13410r.m26196a(string);
                }
                String str = string;
                int i2 = cursor.getInt(2);
                int i3 = cursor.getInt(3);
                C13391bd bdVar = new C13391bd(j, str, i2, i3);
                if (StatConfig.isDebugEnable()) {
                    StatLogger statLogger = f46800h;
                    statLogger.m26285i("peek event, id=" + j + ",send_count=" + i3 + ",timestamp=" + cursor.getLong(4));
                }
                list.add(bdVar);
            }
        } catch (Throwable th) {
            try {
                f46800h.m26286e(th);
                if (cursor != null) {
                    cursor.close();
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    /* renamed from: c */
    private SQLiteDatabase m26300c(boolean z) {
        return (!z ? this.f46805c : this.f46806d).getWritableDatabase();
    }

    /* renamed from: d */
    private SQLiteDatabase m26298d(boolean z) {
        return (!z ? this.f46805c : this.f46806d).getReadableDatabase();
    }

    /* renamed from: f */
    private void m26296f() {
        this.f46803a = m26295g() + m26294h();
    }

    /* renamed from: g */
    private int m26295g() {
        return (int) DatabaseUtils.queryNumEntries(this.f46805c.getReadableDatabase(), "events");
    }

    /* renamed from: h */
    private int m26294h() {
        return (int) DatabaseUtils.queryNumEntries(this.f46806d.getReadableDatabase(), "events");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:28:0x00ce
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m26293i() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wxop.stat.C13381au.m26293i():void");
    }

    /* renamed from: j */
    private void m26292j() {
        Cursor cursor = null;
        try {
            cursor = this.f46805c.getReadableDatabase().query("keyvalues", null, null, null, null, null, null);
            while (cursor.moveToNext()) {
                this.f46813n.put(cursor.getString(0), cursor.getString(1));
            }
        } catch (Throwable th) {
            try {
                f46800h.m26286e(th);
                if (cursor != null) {
                    cursor.close();
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    /* renamed from: a */
    public int m26327a() {
        return this.f46803a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26326a(int i) {
        this.f46807e.m26273a(new RunnableC13389bb(this, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26316a(AbstractC13417e eVar, AbstractC13426h hVar, boolean z, boolean z2) {
        C13397e eVar2 = this.f46807e;
        if (eVar2 != null) {
            eVar2.m26273a(new RunnableC13385ay(this, eVar, hVar, z, z2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26315a(C13424f fVar) {
        if (fVar != null) {
            this.f46807e.m26273a(new RunnableC13386az(this, fVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26312a(List<C13391bd> list, int i, boolean z, boolean z2) {
        C13397e eVar = this.f46807e;
        if (eVar != null) {
            eVar.m26273a(new RunnableC13382av(this, list, i, z, z2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26310a(List<C13391bd> list, boolean z, boolean z2) {
        C13397e eVar = this.f46807e;
        if (eVar != null) {
            eVar.m26273a(new RunnableC13383aw(this, list, z, z2));
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:12:0x0022
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public synchronized com.tencent.wxop.stat.common.C13393a m26306b(android.content.Context r19) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wxop.stat.C13381au.m26306b(android.content.Context):com.tencent.wxop.stat.common.a");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m26301c() {
        if (StatConfig.isEnableStatService()) {
            try {
                this.f46807e.m26273a(new RunnableC13384ax(this));
            } catch (Throwable th) {
                f46800h.m26286e(th);
            }
        }
    }

    /* renamed from: d */
    void m26299d() {
        Cursor cursor = null;
        try {
            cursor = this.f46805c.getReadableDatabase().query("config", null, null, null, null, null, null);
            while (cursor.moveToNext()) {
                int i = cursor.getInt(0);
                String string = cursor.getString(1);
                String string2 = cursor.getString(2);
                int i2 = cursor.getInt(3);
                C13424f fVar = new C13424f(i);
                fVar.f46970a = i;
                fVar.f46971b = new JSONObject(string);
                fVar.f46972c = string2;
                fVar.f46973d = i2;
                StatConfig.m26393a(f46801i, fVar);
            }
        } catch (Throwable th) {
            try {
                f46800h.m26286e(th);
                if (cursor != null) {
                    cursor.close();
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }
}
