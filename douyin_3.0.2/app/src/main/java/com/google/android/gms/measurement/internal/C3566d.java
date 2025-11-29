package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.alipay.sdk.app.p107a.C1442b;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3187ed;
import com.google.android.gms.internal.measurement.C3351jw;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.measurement.p199a.C3476a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.scheduling.C6359n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.d */
/* loaded from: classes.dex */
public final class C3566d extends AbstractC3736jh {

    /* renamed from: b */
    private static final String[] f20734b = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: c */
    private static final String[] f20735c = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: d */
    private static final String[] f20736d = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};

    /* renamed from: e */
    private static final String[] f20737e = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: f */
    private static final String[] f20738f = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: g */
    private static final String[] f20739g = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: h */
    private static final String[] f20740h = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: i */
    private static final String[] f20741i = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: k */
    private final C3732jd f20743k = new C3732jd(mo15663l());

    /* renamed from: j */
    private final C3593e f20742j = new C3593e(this, mo15686H_(), "google_app_measurement.db");

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3566d(C3740jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3736jh
    /* renamed from: a */
    protected final boolean mo15861a() {
        return false;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16525b() {
        m16022w();
        m16513e().beginTransaction();
    }

    @WorkerThread
    /* renamed from: c */
    public final void m16519c() {
        m16022w();
        m16513e().setTransactionSuccessful();
    }

    @WorkerThread
    /* renamed from: q_ */
    public final void m16499q_() {
        m16022w();
        m16513e().endTransaction();
    }

    @WorkerThread
    /* renamed from: b */
    private final long m16520b(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = m16513e().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                mo15690D_().m16450J_().m16427a("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final long m16527a(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = m16513e().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                mo15690D_().m16450J_().m16427a("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: e */
    public final SQLiteDatabase m16513e() {
        mo15665j();
        try {
            return this.f20742j.getWritableDatabase();
        } catch (SQLiteException e) {
            mo15690D_().m16436e().m16428a("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x015b  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C3756k m16531a(java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16531a(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.k");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16540a(C3756k kVar) {
        C2793aa.m19050a(kVar);
        mo15665j();
        m16022w();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, kVar.f21354a);
        contentValues.put("name", kVar.f21355b);
        contentValues.put("lifetime_count", Long.valueOf(kVar.f21356c));
        contentValues.put("current_bundle_count", Long.valueOf(kVar.f21357d));
        contentValues.put("last_fire_timestamp", Long.valueOf(kVar.f21359f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(kVar.f21360g));
        contentValues.put("last_bundled_day", kVar.f21361h);
        contentValues.put("last_sampled_complex_event_id", kVar.f21362i);
        contentValues.put("last_sampling_rate", kVar.f21363j);
        if (mo15692B_().m15818e(kVar.f21354a, C3769o.f21463at)) {
            contentValues.put("current_session_count", Long.valueOf(kVar.f21358e));
        }
        contentValues.put("last_exempt_from_sampling", (kVar.f21364k == null || !kVar.f21364k.booleanValue()) ? null : 1L);
        try {
            if (m16513e().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                mo15690D_().m16450J_().m16428a("Failed to insert/update event aggregates (got -1). appId", C3589dw.m16443a(kVar.f21354a));
            }
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16427a("Error storing event aggregates. appId", C3589dw.m16443a(kVar.f21354a), e);
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16523b(String str, String str2) {
        C2793aa.m19048a(str);
        C2793aa.m19048a(str2);
        mo15665j();
        m16022w();
        try {
            mo15690D_().m16431x().m16428a("Deleted user attribute rows", Integer.valueOf(m16513e().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2})));
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16426a("Error deleting user attribute. appId", C3589dw.m16443a(str), mo15687G_().m16452c(str2), e);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m16541a(C3749jt jtVar) {
        C2793aa.m19050a(jtVar);
        mo15665j();
        m16022w();
        if (m16517c(jtVar.f21338a, jtVar.f21340c) == null) {
            if (C3748js.m15900a(jtVar.f21340c)) {
                if (m16520b("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{jtVar.f21338a}) >= 25) {
                    return false;
                }
            } else if (mo15692B_().m15818e(jtVar.f21338a, C3769o.f21450ag)) {
                if (!"_npa".equals(jtVar.f21340c) && m16520b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{jtVar.f21338a, jtVar.f21339b}) >= 25) {
                    return false;
                }
            } else if (m16520b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{jtVar.f21338a, jtVar.f21339b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, jtVar.f21338a);
        contentValues.put("origin", jtVar.f21339b);
        contentValues.put("name", jtVar.f21340c);
        contentValues.put("set_timestamp", Long.valueOf(jtVar.f21341d));
        m16547a(contentValues, "value", jtVar.f21342e);
        try {
            if (m16513e().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                mo15690D_().m16450J_().m16428a("Failed to insert/update user property (got -1). appId", C3589dw.m16443a(jtVar.f21338a));
            }
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16427a("Error storing user property. appId", C3589dw.m16443a(jtVar.f21338a), e);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    @androidx.annotation.WorkerThread
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C3749jt m16517c(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            r8 = r20
            com.google.android.gms.common.internal.C2793aa.m19048a(r19)
            com.google.android.gms.common.internal.C2793aa.m19048a(r20)
            r18.mo15665j()
            r18.m16022w()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r18.m16513e()     // Catch: all -> 0x007e, SQLiteException -> 0x0083
            java.lang.String r11 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r1 = "value"
            java.lang.String r2 = "origin"
            java.lang.String[] r12 = new java.lang.String[]{r0, r1, r2}     // Catch: all -> 0x007e, SQLiteException -> 0x0083
            java.lang.String r13 = "app_id=? and name=?"
            r0 = 2
            java.lang.String[] r14 = new java.lang.String[r0]     // Catch: all -> 0x007e, SQLiteException -> 0x0083
            r1 = 0
            r14[r1] = r19     // Catch: all -> 0x007e, SQLiteException -> 0x0083
            r2 = 1
            r14[r2] = r8     // Catch: all -> 0x007e, SQLiteException -> 0x0083
            r15 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r10 = r10.query(r11, r12, r13, r14, r15, r16, r17)     // Catch: all -> 0x007e, SQLiteException -> 0x0083
            boolean r3 = r10.moveToFirst()     // Catch: all -> 0x0076, SQLiteException -> 0x007a
            if (r3 != 0) goto L_0x003f
            if (r10 == 0) goto L_0x003e
            r10.close()
        L_0x003e:
            return r9
        L_0x003f:
            long r5 = r10.getLong(r1)     // Catch: all -> 0x0076, SQLiteException -> 0x007a
            r11 = r18
            java.lang.Object r7 = r11.m16546a(r10, r2)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            java.lang.String r3 = r10.getString(r0)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            com.google.android.gms.measurement.internal.jt r0 = new com.google.android.gms.measurement.internal.jt     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            r1 = r0
            r2 = r19
            r4 = r20
            r1.<init>(r2, r3, r4, r5, r7)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            boolean r1 = r10.moveToNext()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            if (r1 == 0) goto L_0x006e
            com.google.android.gms.measurement.internal.dw r1 = r18.mo15690D_()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            com.google.android.gms.measurement.internal.dy r1 = r1.m16450J_()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            java.lang.String r2 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r19)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            r1.m16428a(r2, r3)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
        L_0x006e:
            if (r10 == 0) goto L_0x0073
            r10.close()
        L_0x0073:
            return r0
        L_0x0074:
            r0 = move-exception
            goto L_0x0087
        L_0x0076:
            r0 = move-exception
            r11 = r18
            goto L_0x00a7
        L_0x007a:
            r0 = move-exception
            r11 = r18
            goto L_0x0087
        L_0x007e:
            r0 = move-exception
            r11 = r18
            r10 = r9
            goto L_0x00a7
        L_0x0083:
            r0 = move-exception
            r11 = r18
            r10 = r9
        L_0x0087:
            com.google.android.gms.measurement.internal.dw r1 = r18.mo15690D_()     // Catch: all -> 0x00a6
            com.google.android.gms.measurement.internal.dy r1 = r1.m16450J_()     // Catch: all -> 0x00a6
            java.lang.String r2 = "Error querying user property. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r19)     // Catch: all -> 0x00a6
            com.google.android.gms.measurement.internal.du r4 = r18.mo15687G_()     // Catch: all -> 0x00a6
            java.lang.String r4 = r4.m16452c(r8)     // Catch: all -> 0x00a6
            r1.m16426a(r2, r3, r4, r0)     // Catch: all -> 0x00a6
            if (r10 == 0) goto L_0x00a5
            r10.close()
        L_0x00a5:
            return r9
        L_0x00a6:
            r0 = move-exception
        L_0x00a7:
            if (r10 == 0) goto L_0x00ac
            r10.close()
        L_0x00ac:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16517c(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.jt");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.C3749jt> m16537a(java.lang.String r14) {
        /*
            r13 = this;
            com.google.android.gms.common.internal.C2793aa.m19048a(r14)
            r13.mo15665j()
            r13.m16022w()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r13.m16513e()     // Catch: all -> 0x0084, SQLiteException -> 0x0087
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: all -> 0x0084, SQLiteException -> 0x0087
            java.lang.String r5 = "app_id=?"
            r11 = 1
            java.lang.String[] r6 = new java.lang.String[r11]     // Catch: all -> 0x0084, SQLiteException -> 0x0087
            r12 = 0
            r6[r12] = r14     // Catch: all -> 0x0084, SQLiteException -> 0x0087
            r7 = 0
            r8 = 0
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0084, SQLiteException -> 0x0087
            boolean r3 = r2.moveToFirst()     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            if (r3 != 0) goto L_0x003f
            if (r2 == 0) goto L_0x003e
            r2.close()
        L_0x003e:
            return r0
        L_0x003f:
            java.lang.String r7 = r2.getString(r12)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            java.lang.String r3 = r2.getString(r11)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            if (r3 != 0) goto L_0x004d
            java.lang.String r3 = ""
            r6 = r3
            goto L_0x004e
        L_0x004d:
            r6 = r3
        L_0x004e:
            r3 = 2
            long r8 = r2.getLong(r3)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            r3 = 3
            java.lang.Object r10 = r13.m16546a(r2, r3)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            if (r10 != 0) goto L_0x006c
            com.google.android.gms.measurement.internal.dw r3 = r13.mo15690D_()     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            com.google.android.gms.measurement.internal.dy r3 = r3.m16450J_()     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            java.lang.String r4 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r14)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            r3.m16428a(r4, r5)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            goto L_0x0076
        L_0x006c:
            com.google.android.gms.measurement.internal.jt r3 = new com.google.android.gms.measurement.internal.jt     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            r4 = r3
            r5 = r14
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            r0.add(r3)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
        L_0x0076:
            boolean r3 = r2.moveToNext()     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            if (r3 != 0) goto L_0x003f
            if (r2 == 0) goto L_0x0081
            r2.close()
        L_0x0081:
            return r0
        L_0x0082:
            r0 = move-exception
            goto L_0x0089
        L_0x0084:
            r14 = move-exception
            r2 = r1
            goto L_0x00a1
        L_0x0087:
            r0 = move-exception
            r2 = r1
        L_0x0089:
            com.google.android.gms.measurement.internal.dw r3 = r13.mo15690D_()     // Catch: all -> 0x00a0
            com.google.android.gms.measurement.internal.dy r3 = r3.m16450J_()     // Catch: all -> 0x00a0
            java.lang.String r4 = "Error querying user properties. appId"
            java.lang.Object r14 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r14)     // Catch: all -> 0x00a0
            r3.m16427a(r4, r14, r0)     // Catch: all -> 0x00a0
            if (r2 == 0) goto L_0x009f
            r2.close()
        L_0x009f:
            return r1
        L_0x00a0:
            r14 = move-exception
        L_0x00a1:
            if (r2 == 0) goto L_0x00a6
            r2.close()
        L_0x00a6:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16537a(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0090, code lost:
        mo15690D_().m16450J_().m16428a("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.C3749jt> m16530a(java.lang.String r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16530a(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m16538a(zzv zzvVar) {
        C2793aa.m19050a(zzvVar);
        mo15665j();
        m16022w();
        if (m16517c(zzvVar.f21542a, zzvVar.f21544c.f21512a) == null && m16520b("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzvVar.f21542a}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, zzvVar.f21542a);
        contentValues.put("origin", zzvVar.f21543b);
        contentValues.put("name", zzvVar.f21544c.f21512a);
        m16547a(contentValues, "value", zzvVar.f21544c.m15654a());
        contentValues.put(C3476a.C3477a.f20636n, Boolean.valueOf(zzvVar.f21546e));
        contentValues.put(C3476a.C3477a.f20626d, zzvVar.f21547f);
        contentValues.put(C3476a.C3477a.f20627e, Long.valueOf(zzvVar.f21549h));
        mo15688F_();
        contentValues.put("timed_out_event", C3748js.m15910a((Parcelable) zzvVar.f21548g));
        contentValues.put(C3476a.C3477a.f20635m, Long.valueOf(zzvVar.f21545d));
        mo15688F_();
        contentValues.put("triggered_event", C3748js.m15910a((Parcelable) zzvVar.f21550i));
        contentValues.put(C3476a.C3477a.f20637o, Long.valueOf(zzvVar.f21544c.f21513b));
        contentValues.put(C3476a.C3477a.f20632j, Long.valueOf(zzvVar.f21551j));
        mo15688F_();
        contentValues.put("expired_event", C3748js.m15910a((Parcelable) zzvVar.f21552k));
        try {
            if (m16513e().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                mo15690D_().m16450J_().m16428a("Failed to insert/update conditional user property (got -1)", C3589dw.m16443a(zzvVar.f21542a));
            }
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16427a("Error storing conditional user property", C3589dw.m16443a(zzvVar.f21542a), e);
        }
        return true;
    }

    @WorkerThread
    /* renamed from: d */
    public final zzv m16514d(String str, String str2) {
        Cursor cursor;
        Throwable th;
        SQLiteException e;
        C2793aa.m19048a(str);
        C2793aa.m19048a(str2);
        mo15665j();
        m16022w();
        try {
            try {
                cursor = m16513e().query("conditional_properties", new String[]{"origin", "value", C3476a.C3477a.f20636n, C3476a.C3477a.f20626d, C3476a.C3477a.f20627e, "timed_out_event", C3476a.C3477a.f20635m, "triggered_event", C3476a.C3477a.f20637o, C3476a.C3477a.f20632j, "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
                String string = cursor.getString(0);
                try {
                    Object a = m16546a(cursor, 1);
                    zzv zzvVar = new zzv(str, string, new zzkj(str2, cursor.getLong(8), a, string), cursor.getLong(6), cursor.getInt(2) != 0, cursor.getString(3), (zzan) mo15926z_().m15934a(cursor.getBlob(5), zzan.CREATOR), cursor.getLong(4), (zzan) mo15926z_().m15934a(cursor.getBlob(7), zzan.CREATOR), cursor.getLong(9), (zzan) mo15926z_().m15934a(cursor.getBlob(10), zzan.CREATOR));
                    if (cursor.moveToNext()) {
                        mo15690D_().m16450J_().m16427a("Got multiple records for conditional property, expected one", C3589dw.m16443a(str), mo15687G_().m16452c(str2));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzvVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    mo15690D_().m16450J_().m16426a("Error querying conditional property", C3589dw.m16443a(str), mo15687G_().m16452c(str2), e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            } catch (SQLiteException e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
    }

    @WorkerThread
    /* renamed from: e */
    public final int m16511e(String str, String str2) {
        C2793aa.m19048a(str);
        C2793aa.m19048a(str2);
        mo15665j();
        m16022w();
        try {
            return m16513e().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16426a("Error deleting conditional property", C3589dw.m16443a(str), mo15687G_().m16452c(str2), e);
            return 0;
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final List<zzv> m16522b(String str, String str2, String str3) {
        C2793aa.m19048a(str);
        mo15665j();
        m16022w();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return m16528a(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        mo15690D_().m16450J_().m16428a("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzv> m16528a(java.lang.String r25, java.lang.String[] r26) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16528a(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011f A[Catch: SQLiteException -> 0x01f4, all -> 0x021e, TryCatch #1 {SQLiteException -> 0x01f4, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:25:0x0157, B:26:0x015b, B:28:0x0166, B:33:0x0170, B:35:0x017b, B:39:0x0183, B:42:0x0198, B:43:0x019c, B:45:0x01a7, B:46:0x01b9, B:48:0x01bf, B:50:0x01cb, B:51:0x01d4, B:53:0x01dd), top: B:74:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0157 A[Catch: SQLiteException -> 0x01f4, all -> 0x021e, TryCatch #1 {SQLiteException -> 0x01f4, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:25:0x0157, B:26:0x015b, B:28:0x0166, B:33:0x0170, B:35:0x017b, B:39:0x0183, B:42:0x0198, B:43:0x019c, B:45:0x01a7, B:46:0x01b9, B:48:0x01bf, B:50:0x01cb, B:51:0x01d4, B:53:0x01dd), top: B:74:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x017b A[Catch: SQLiteException -> 0x01f4, all -> 0x021e, TryCatch #1 {SQLiteException -> 0x01f4, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:25:0x0157, B:26:0x015b, B:28:0x0166, B:33:0x0170, B:35:0x017b, B:39:0x0183, B:42:0x0198, B:43:0x019c, B:45:0x01a7, B:46:0x01b9, B:48:0x01bf, B:50:0x01cb, B:51:0x01d4, B:53:0x01dd), top: B:74:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0198 A[Catch: SQLiteException -> 0x01f4, all -> 0x021e, TryCatch #1 {SQLiteException -> 0x01f4, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:25:0x0157, B:26:0x015b, B:28:0x0166, B:33:0x0170, B:35:0x017b, B:39:0x0183, B:42:0x0198, B:43:0x019c, B:45:0x01a7, B:46:0x01b9, B:48:0x01bf, B:50:0x01cb, B:51:0x01d4, B:53:0x01dd), top: B:74:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a7 A[Catch: SQLiteException -> 0x01f4, all -> 0x021e, TryCatch #1 {SQLiteException -> 0x01f4, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:25:0x0157, B:26:0x015b, B:28:0x0166, B:33:0x0170, B:35:0x017b, B:39:0x0183, B:42:0x0198, B:43:0x019c, B:45:0x01a7, B:46:0x01b9, B:48:0x01bf, B:50:0x01cb, B:51:0x01d4, B:53:0x01dd), top: B:74:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01bf A[Catch: SQLiteException -> 0x01f4, all -> 0x021e, TryCatch #1 {SQLiteException -> 0x01f4, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:25:0x0157, B:26:0x015b, B:28:0x0166, B:33:0x0170, B:35:0x017b, B:39:0x0183, B:42:0x0198, B:43:0x019c, B:45:0x01a7, B:46:0x01b9, B:48:0x01bf, B:50:0x01cb, B:51:0x01d4, B:53:0x01dd), top: B:74:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01dd A[Catch: SQLiteException -> 0x01f4, all -> 0x021e, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x01f4, blocks: (B:11:0x006f, B:13:0x00d0, B:18:0x00da, B:21:0x011f, B:22:0x0124, B:25:0x0157, B:26:0x015b, B:28:0x0166, B:33:0x0170, B:35:0x017b, B:39:0x0183, B:42:0x0198, B:43:0x019c, B:45:0x01a7, B:46:0x01b9, B:48:0x01bf, B:50:0x01cb, B:51:0x01d4, B:53:0x01dd), top: B:74:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0221  */
    @androidx.annotation.WorkerThread
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C3625fe m16524b(java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16524b(java.lang.String):com.google.android.gms.measurement.internal.fe");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16542a(C3625fe feVar) {
        C2793aa.m19050a(feVar);
        mo15665j();
        m16022w();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, feVar.m16286c());
        contentValues.put("app_instance_id", feVar.m16282d());
        contentValues.put("gmp_app_id", feVar.m16279e());
        contentValues.put("resettable_device_id_hash", feVar.m16270h());
        contentValues.put("last_bundle_index", Long.valueOf(feVar.m16248s()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(feVar.m16264j()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(feVar.m16262k()));
        contentValues.put("app_version", feVar.m16260l());
        contentValues.put("app_store", feVar.m16256n());
        contentValues.put("gmp_version", Long.valueOf(feVar.m16254o()));
        contentValues.put("dev_cert_hash", Long.valueOf(feVar.m16252p()));
        contentValues.put("measurement_enabled", Boolean.valueOf(feVar.m16249r()));
        contentValues.put("day", Long.valueOf(feVar.m16244w()));
        contentValues.put("daily_public_events_count", Long.valueOf(feVar.m16243x()));
        contentValues.put("daily_events_count", Long.valueOf(feVar.m16242y()));
        contentValues.put("daily_conversions_count", Long.valueOf(feVar.m16241z()));
        contentValues.put("config_fetched_time", Long.valueOf(feVar.m16247t()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(feVar.m16246u()));
        contentValues.put("app_version_int", Long.valueOf(feVar.m16258m()));
        contentValues.put("firebase_instance_id", feVar.m16267i());
        contentValues.put("daily_error_events_count", Long.valueOf(feVar.m16304B()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(feVar.m16305A()));
        contentValues.put("health_monitor_sample", feVar.m16303C());
        contentValues.put("android_id", Long.valueOf(feVar.m16301E()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(feVar.m16300F()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(feVar.m16299G()));
        contentValues.put("admob_app_id", feVar.m16276f());
        contentValues.put("dynamite_version", Long.valueOf(feVar.m16250q()));
        if (feVar.m16297I() != null) {
            if (feVar.m16297I().size() == 0) {
                mo15690D_().m16436e().m16428a("Safelisted events should not be an empty list. appId", feVar.m16286c());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", feVar.m16297I()));
            }
        }
        if (C3351jw.m17398b() && mo15692B_().m15818e(feVar.m16286c(), C3769o.f21428aI)) {
            contentValues.put("ga_app_id", feVar.m16273g());
        }
        try {
            SQLiteDatabase e = m16513e();
            if (e.update("apps", contentValues, "app_id = ?", new String[]{feVar.m16286c()}) == 0 && e.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                mo15690D_().m16450J_().m16428a("Failed to insert/update app (got -1). appId", C3589dw.m16443a(feVar.m16286c()));
            }
        } catch (SQLiteException e2) {
            mo15690D_().m16450J_().m16427a("Error storing app. appId", C3589dw.m16443a(feVar.m16286c()), e2);
        }
    }

    /* renamed from: c */
    public final long m16518c(String str) {
        C2793aa.m19048a(str);
        mo15665j();
        m16022w();
        try {
            return m16513e().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, mo15692B_().m15827b(str, C3769o.f21487s))))});
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16427a("Error deleting over the limit events. appId", C3589dw.m16443a(str), e);
            return 0L;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final C3539c m16548a(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C2793aa.m19048a(str);
        mo15665j();
        m16022w();
        String[] strArr = {str};
        C3539c cVar = new C3539c();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase e = m16513e();
                Cursor query = e.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    mo15690D_().m16436e().m16428a("Not updating daily counts, app is not known. appId", C3589dw.m16443a(str));
                    if (query != null) {
                        query.close();
                    }
                    return cVar;
                }
                if (query.getLong(0) == j) {
                    cVar.f20702b = query.getLong(1);
                    cVar.f20701a = query.getLong(2);
                    cVar.f20703c = query.getLong(3);
                    cVar.f20704d = query.getLong(4);
                    cVar.f20705e = query.getLong(5);
                }
                if (z) {
                    cVar.f20702b++;
                }
                if (z2) {
                    cVar.f20701a++;
                }
                if (z3) {
                    cVar.f20703c++;
                }
                if (z4) {
                    cVar.f20704d++;
                }
                if (z5) {
                    cVar.f20705e++;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(cVar.f20701a));
                contentValues.put("daily_events_count", Long.valueOf(cVar.f20702b));
                contentValues.put("daily_conversions_count", Long.valueOf(cVar.f20703c));
                contentValues.put("daily_error_events_count", Long.valueOf(cVar.f20704d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(cVar.f20705e));
                e.update("apps", contentValues, "app_id=?", strArr);
                if (query != null) {
                    query.close();
                }
                return cVar;
            } catch (SQLiteException e2) {
                mo15690D_().m16450J_().m16427a("Error updating daily counts. appId", C3589dw.m16443a(str), e2);
                if (0 != 0) {
                    cursor.close();
                }
                return cVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    @androidx.annotation.WorkerThread
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] m16515d(java.lang.String r11) {
        /*
            r10 = this;
            com.google.android.gms.common.internal.C2793aa.m19048a(r11)
            r10.mo15665j()
            r10.m16022w()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.m16513e()     // Catch: all -> 0x0054, SQLiteException -> 0x0057
            java.lang.String r2 = "apps"
            java.lang.String r3 = "remote_config"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: all -> 0x0054, SQLiteException -> 0x0057
            java.lang.String r4 = "app_id=?"
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: all -> 0x0054, SQLiteException -> 0x0057
            r9 = 0
            r5[r9] = r11     // Catch: all -> 0x0054, SQLiteException -> 0x0057
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: all -> 0x0054, SQLiteException -> 0x0057
            boolean r2 = r1.moveToFirst()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            if (r2 != 0) goto L_0x0031
            if (r1 == 0) goto L_0x0030
            r1.close()
        L_0x0030:
            return r0
        L_0x0031:
            byte[] r2 = r1.getBlob(r9)     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            boolean r3 = r1.moveToNext()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            if (r3 == 0) goto L_0x004c
            com.google.android.gms.measurement.internal.dw r3 = r10.mo15690D_()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            com.google.android.gms.measurement.internal.dy r3 = r3.m16450J_()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            java.lang.String r4 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r11)     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            r3.m16428a(r4, r5)     // Catch: SQLiteException -> 0x0052, all -> 0x0070
        L_0x004c:
            if (r1 == 0) goto L_0x0051
            r1.close()
        L_0x0051:
            return r2
        L_0x0052:
            r2 = move-exception
            goto L_0x0059
        L_0x0054:
            r11 = move-exception
            r1 = r0
            goto L_0x0071
        L_0x0057:
            r2 = move-exception
            r1 = r0
        L_0x0059:
            com.google.android.gms.measurement.internal.dw r3 = r10.mo15690D_()     // Catch: all -> 0x0070
            com.google.android.gms.measurement.internal.dy r3 = r3.m16450J_()     // Catch: all -> 0x0070
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r11)     // Catch: all -> 0x0070
            r3.m16427a(r4, r11, r2)     // Catch: all -> 0x0070
            if (r1 == 0) goto L_0x006f
            r1.close()
        L_0x006f:
            return r0
        L_0x0070:
            r11 = move-exception
        L_0x0071:
            if (r1 == 0) goto L_0x0076
            r1.close()
        L_0x0076:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16515d(java.lang.String):byte[]");
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m16544a(zzbr.C3460g gVar, boolean z) {
        mo15665j();
        m16022w();
        C2793aa.m19050a(gVar);
        C2793aa.m19048a(gVar.m16866x());
        C2793aa.m19046a(gVar.m16893k());
        m16495s_();
        long a = mo15663l().mo18446a();
        if (gVar.m16888l() < a - C3763kg.m15805u() || gVar.m16888l() > C3763kg.m15805u() + a) {
            mo15690D_().m16436e().m16426a("Storing bundle outside of the max uploading time span. appId, now, timestamp", C3589dw.m16443a(gVar.m16866x()), Long.valueOf(a), Long.valueOf(gVar.m16888l()));
        }
        try {
            byte[] c = mo15926z_().m15930c(gVar.m18119ah());
            mo15690D_().m16431x().m16428a("Saving bundle, size", Integer.valueOf(c.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put(C1442b.f9734at, gVar.m16866x());
            contentValues.put("bundle_end_timestamp", Long.valueOf(gVar.m16888l()));
            contentValues.put("data", c);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (gVar.m17004Z()) {
                contentValues.put("retry_count", Integer.valueOf(gVar.m16978aa()));
            }
            try {
                if (m16513e().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                mo15690D_().m16450J_().m16428a("Failed to insert bundle (got -1). appId", C3589dw.m16443a(gVar.m16866x()));
                return false;
            } catch (SQLiteException e) {
                mo15690D_().m16450J_().m16427a("Error storing bundle. appId", C3589dw.m16443a(gVar.m16866x()), e);
                return false;
            }
        } catch (IOException e2) {
            mo15690D_().m16450J_().m16427a("Data loss. Failed to serialize bundle. appId", C3589dw.m16443a(gVar.m16866x()), e2);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    @androidx.annotation.WorkerThread
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m16510f() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.m16513e()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: all -> 0x0024, SQLiteException -> 0x0029
            boolean r2 = r0.moveToFirst()     // Catch: SQLiteException -> 0x0022, all -> 0x003e
            if (r2 == 0) goto L_0x001c
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: SQLiteException -> 0x0022, all -> 0x003e
            if (r0 == 0) goto L_0x001b
            r0.close()
        L_0x001b:
            return r1
        L_0x001c:
            if (r0 == 0) goto L_0x0021
            r0.close()
        L_0x0021:
            return r1
        L_0x0022:
            r2 = move-exception
            goto L_0x002b
        L_0x0024:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L_0x003f
        L_0x0029:
            r2 = move-exception
            r0 = r1
        L_0x002b:
            com.google.android.gms.measurement.internal.dw r3 = r6.mo15690D_()     // Catch: all -> 0x003e
            com.google.android.gms.measurement.internal.dy r3 = r3.m16450J_()     // Catch: all -> 0x003e
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.m16428a(r4, r2)     // Catch: all -> 0x003e
            if (r0 == 0) goto L_0x003d
            r0.close()
        L_0x003d:
            return r1
        L_0x003e:
            r1 = move-exception
        L_0x003f:
            if (r0 == 0) goto L_0x0044
            r0.close()
        L_0x0044:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16510f():java.lang.String");
    }

    /* renamed from: r_ */
    public final boolean m16497r_() {
        return m16520b("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    @WorkerThread
    /* renamed from: a */
    public final List<Pair<zzbr.C3460g, Long>> m16536a(String str, int i, int i2) {
        byte[] b;
        mo15665j();
        m16022w();
        C2793aa.m19042b(i > 0);
        C2793aa.m19042b(i2 > 0);
        C2793aa.m19048a(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = m16513e().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i));
                if (!query.moveToFirst()) {
                    List<Pair<zzbr.C3460g, Long>> emptyList = Collections.emptyList();
                    if (query != null) {
                        query.close();
                    }
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                do {
                    long j = query.getLong(0);
                    try {
                        b = mo15926z_().m15931b(query.getBlob(1));
                    } catch (IOException e) {
                        mo15690D_().m16450J_().m16427a("Failed to unzip queued bundle. appId", C3589dw.m16443a(str), e);
                    }
                    if (!arrayList.isEmpty() && b.length + i3 > i2) {
                        break;
                    }
                    try {
                        zzbr.C3460g.C3461a aVar = (zzbr.C3460g.C3461a) C3745jp.m15955a(zzbr.C3460g.m16974ae(), b);
                        if (!query.isNull(2)) {
                            aVar.m16818i(query.getInt(2));
                        }
                        i3 += b.length;
                        arrayList.add(Pair.create((zzbr.C3460g) ((AbstractC3187ed) aVar.mo17899t()), Long.valueOf(j)));
                    } catch (IOException e2) {
                        mo15690D_().m16450J_().m16427a("Failed to merge queued bundle. appId", C3589dw.m16443a(str), e2);
                    }
                    if (!query.moveToNext()) {
                        break;
                    }
                } while (i3 <= i2);
                if (query != null) {
                    query.close();
                }
                return arrayList;
            } catch (SQLiteException e3) {
                mo15690D_().m16450J_().m16427a("Error querying bundles. appId", C3589dw.m16443a(str), e3);
                List<Pair<zzbr.C3460g, Long>> emptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyList2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: s_ */
    public final void m16495s_() {
        int delete;
        mo15665j();
        m16022w();
        if (m16488y()) {
            long a = mo15691C_().f20833f.m16398a();
            long b = mo15663l().mo18445b();
            if (Math.abs(b - a) > C3769o.f21394B.m16482a(null).longValue()) {
                mo15691C_().f20833f.m16397a(b);
                mo15665j();
                m16022w();
                if (m16488y() && (delete = m16513e().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(mo15663l().mo18446a()), String.valueOf(C3763kg.m15805u())})) > 0) {
                    mo15690D_().m16431x().m16428a("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m16526a(List<Long> list) {
        mo15665j();
        m16022w();
        C2793aa.m19050a(list);
        C2793aa.m19056a(list.size());
        if (m16488y()) {
            String join = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 80);
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(sb2);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m16520b(sb3.toString(), (String[]) null) > 0) {
                mo15690D_().m16436e().m16429a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase e = m16513e();
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + C6359n.f32699c);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                e.execSQL(sb4.toString());
            } catch (SQLiteException e2) {
                mo15690D_().m16450J_().m16428a("Error incrementing retry count. error", e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m16529a(String str, List<zzbj.C3438a> list) {
        boolean z;
        m16022w();
        mo15665j();
        C2793aa.m19048a(str);
        C2793aa.m19050a(list);
        SQLiteDatabase e = m16513e();
        e.beginTransaction();
        try {
            m16022w();
            mo15665j();
            C2793aa.m19048a(str);
            SQLiteDatabase e2 = m16513e();
            e2.delete("property_filters", "app_id=?", new String[]{str});
            e2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzbj.C3438a aVar : list) {
                m16022w();
                mo15665j();
                C2793aa.m19048a(str);
                C2793aa.m19050a(aVar);
                if (!aVar.m17243a()) {
                    mo15690D_().m16436e().m16428a("Audience with no ID. appId", C3589dw.m16443a(str));
                } else {
                    int b = aVar.m17237b();
                    Iterator<zzbj.C3440b> it = aVar.m17233e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().m17224a()) {
                                mo15690D_().m16436e().m16427a("Event filter with no ID. Audience definition ignored. appId, audienceId", C3589dw.m16443a(str), Integer.valueOf(b));
                                break;
                            }
                        } else {
                            Iterator<zzbj.C3444d> it2 = aVar.m17235c().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().m17189a()) {
                                        mo15690D_().m16436e().m16427a("Property filter with no ID. Audience definition ignored. appId, audienceId", C3589dw.m16443a(str), Integer.valueOf(b));
                                        break;
                                    }
                                } else {
                                    Iterator<zzbj.C3440b> it3 = aVar.m17233e().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!m16535a(str, b, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzbj.C3444d> it4 = aVar.m17235c().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!m16534a(str, b, it4.next())) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        m16022w();
                                        mo15665j();
                                        C2793aa.m19048a(str);
                                        SQLiteDatabase e3 = m16513e();
                                        e3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(b)});
                                        e3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(b)});
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (zzbj.C3438a aVar2 : list) {
                arrayList.add(aVar2.m17243a() ? Integer.valueOf(aVar2.m17237b()) : null);
            }
            m16516c(str, arrayList);
            e.setTransactionSuccessful();
        } finally {
            e.endTransaction();
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final boolean m16535a(String str, int i, zzbj.C3440b bVar) {
        m16022w();
        mo15665j();
        C2793aa.m19048a(str);
        C2793aa.m19050a(bVar);
        Integer num = null;
        if (TextUtils.isEmpty(bVar.m17217c())) {
            C3591dy e = mo15690D_().m16436e();
            Object a = C3589dw.m16443a(str);
            Integer valueOf = Integer.valueOf(i);
            if (bVar.m17224a()) {
                num = Integer.valueOf(bVar.m17218b());
            }
            e.m16426a("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", a, valueOf, String.valueOf(num));
            return false;
        }
        byte[] ah = bVar.m18119ah();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", bVar.m17224a() ? Integer.valueOf(bVar.m17218b()) : null);
        contentValues.put("event_name", bVar.m17217c());
        if (mo15692B_().m15818e(str, C3769o.f21462as)) {
            contentValues.put("session_scoped", bVar.m17210j() ? Boolean.valueOf(bVar.m17209k()) : null);
        }
        contentValues.put("data", ah);
        try {
            if (m16513e().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo15690D_().m16450J_().m16428a("Failed to insert event filter (got -1). appId", C3589dw.m16443a(str));
            return true;
        } catch (SQLiteException e2) {
            mo15690D_().m16450J_().m16427a("Error storing event filter. appId", C3589dw.m16443a(str), e2);
            return false;
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final boolean m16534a(String str, int i, zzbj.C3444d dVar) {
        m16022w();
        mo15665j();
        C2793aa.m19048a(str);
        C2793aa.m19050a(dVar);
        Integer num = null;
        if (TextUtils.isEmpty(dVar.m17185c())) {
            C3591dy e = mo15690D_().m16436e();
            Object a = C3589dw.m16443a(str);
            Integer valueOf = Integer.valueOf(i);
            if (dVar.m17189a()) {
                num = Integer.valueOf(dVar.m17186b());
            }
            e.m16426a("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", a, valueOf, String.valueOf(num));
            return false;
        }
        byte[] ah = dVar.m18119ah();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", dVar.m17189a() ? Integer.valueOf(dVar.m17186b()) : null);
        contentValues.put("property_name", dVar.m17185c());
        if (mo15692B_().m15818e(str, C3769o.f21462as)) {
            contentValues.put("session_scoped", dVar.m17181g() ? Boolean.valueOf(dVar.m17180h()) : null);
        }
        contentValues.put("data", ah);
        try {
            if (m16513e().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo15690D_().m16450J_().m16428a("Failed to insert property filter (got -1). appId", C3589dw.m16443a(str));
            return false;
        } catch (SQLiteException e2) {
            mo15690D_().m16450J_().m16427a("Error storing property filter. appId", C3589dw.m16443a(str), e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.C3440b>> m16508f(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.m16022w()
            r12.mo15665j()
            com.google.android.gms.common.internal.C2793aa.m19048a(r13)
            com.google.android.gms.common.internal.C2793aa.m19048a(r14)
            androidx.b.a r0 = new androidx.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.m16513e()
            r9 = 0
            java.lang.String r2 = "event_filters"
            java.lang.String r3 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            java.lang.String r4 = "app_id=? AND event_name=?"
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            r10 = 0
            r5[r10] = r13     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            r11 = 1
            r5[r11] = r14     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            boolean r1 = r14.moveToFirst()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r1 != 0) goto L_0x0042
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r14 == 0) goto L_0x0041
            r14.close()
        L_0x0041:
            return r13
        L_0x0042:
            byte[] r1 = r14.getBlob(r11)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$b$a r2 = com.google.android.gms.internal.measurement.zzbj.C3440b.m17208l()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fk r1 = com.google.android.gms.measurement.internal.C3745jp.m15955a(r2, r1)     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$b$a r1 = (com.google.android.gms.internal.measurement.zzbj.C3440b.C3441a) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fl r1 = r1.mo17899t()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.ed r1 = (com.google.android.gms.internal.measurement.AbstractC3187ed) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$b r1 = (com.google.android.gms.internal.measurement.zzbj.C3440b) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            int r2 = r14.getInt(r10)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.Object r3 = r0.get(r3)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.util.List r3 = (java.util.List) r3     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r3 != 0) goto L_0x0074
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r3.<init>()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r0.put(r2, r3)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
        L_0x0074:
            r3.add(r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            goto L_0x008a
        L_0x0078:
            r1 = move-exception
            com.google.android.gms.measurement.internal.dw r2 = r12.mo15690D_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r2 = r2.m16450J_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.String r3 = "Failed to merge filter. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r13)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r2.m16427a(r3, r4, r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
        L_0x008a:
            boolean r1 = r14.moveToNext()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r1 != 0) goto L_0x0042
            if (r14 == 0) goto L_0x0095
            r14.close()
        L_0x0095:
            return r0
        L_0x0096:
            r0 = move-exception
            goto L_0x009d
        L_0x0098:
            r13 = move-exception
            r14 = r9
            goto L_0x00b5
        L_0x009b:
            r0 = move-exception
            r14 = r9
        L_0x009d:
            com.google.android.gms.measurement.internal.dw r1 = r12.mo15690D_()     // Catch: all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r1 = r1.m16450J_()     // Catch: all -> 0x00b4
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r13)     // Catch: all -> 0x00b4
            r1.m16427a(r2, r13, r0)     // Catch: all -> 0x00b4
            if (r14 == 0) goto L_0x00b3
            r14.close()
        L_0x00b3:
            return r9
        L_0x00b4:
            r13 = move-exception
        L_0x00b5:
            if (r14 == 0) goto L_0x00ba
            r14.close()
        L_0x00ba:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16508f(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.C3444d>> m16506g(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.m16022w()
            r12.mo15665j()
            com.google.android.gms.common.internal.C2793aa.m19048a(r13)
            com.google.android.gms.common.internal.C2793aa.m19048a(r14)
            androidx.b.a r0 = new androidx.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.m16513e()
            r9 = 0
            java.lang.String r2 = "property_filters"
            java.lang.String r3 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            java.lang.String r4 = "app_id=? AND property_name=?"
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            r10 = 0
            r5[r10] = r13     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            r11 = 1
            r5[r11] = r14     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: all -> 0x0098, SQLiteException -> 0x009b
            boolean r1 = r14.moveToFirst()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r1 != 0) goto L_0x0042
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r14 == 0) goto L_0x0041
            r14.close()
        L_0x0041:
            return r13
        L_0x0042:
            byte[] r1 = r14.getBlob(r11)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$d$a r2 = com.google.android.gms.internal.measurement.zzbj.C3444d.m17179i()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fk r1 = com.google.android.gms.measurement.internal.C3745jp.m15955a(r2, r1)     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$d$a r1 = (com.google.android.gms.internal.measurement.zzbj.C3444d.C3445a) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fl r1 = r1.mo17899t()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.ed r1 = (com.google.android.gms.internal.measurement.AbstractC3187ed) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$d r1 = (com.google.android.gms.internal.measurement.zzbj.C3444d) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            int r2 = r14.getInt(r10)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.Object r3 = r0.get(r3)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.util.List r3 = (java.util.List) r3     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r3 != 0) goto L_0x0074
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r3.<init>()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r0.put(r2, r3)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
        L_0x0074:
            r3.add(r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            goto L_0x008a
        L_0x0078:
            r1 = move-exception
            com.google.android.gms.measurement.internal.dw r2 = r12.mo15690D_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r2 = r2.m16450J_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.String r3 = "Failed to merge filter"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r13)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r2.m16427a(r3, r4, r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
        L_0x008a:
            boolean r1 = r14.moveToNext()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            if (r1 != 0) goto L_0x0042
            if (r14 == 0) goto L_0x0095
            r14.close()
        L_0x0095:
            return r0
        L_0x0096:
            r0 = move-exception
            goto L_0x009d
        L_0x0098:
            r13 = move-exception
            r14 = r9
            goto L_0x00b5
        L_0x009b:
            r0 = move-exception
            r14 = r9
        L_0x009d:
            com.google.android.gms.measurement.internal.dw r1 = r12.mo15690D_()     // Catch: all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r1 = r1.m16450J_()     // Catch: all -> 0x00b4
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r13)     // Catch: all -> 0x00b4
            r1.m16427a(r2, r13, r0)     // Catch: all -> 0x00b4
            if (r14 == 0) goto L_0x00b3
            r14.close()
        L_0x00b3:
            return r9
        L_0x00b4:
            r13 = move-exception
        L_0x00b5:
            if (r14 == 0) goto L_0x00ba
            r14.close()
        L_0x00ba:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16506g(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> m16521b(java.lang.String r13, java.util.List<java.lang.String> r14) {
        /*
            r12 = this;
            r12.m16022w()
            r12.mo15665j()
            com.google.android.gms.common.internal.C2793aa.m19048a(r13)
            com.google.android.gms.common.internal.C2793aa.m19050a(r14)
            androidx.b.a r0 = new androidx.b.a
            r0.<init>()
            boolean r1 = r14.isEmpty()
            if (r1 == 0) goto L_0x0018
            return r0
        L_0x0018:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "app_id=? AND property_name in ("
            r1.append(r2)
            r2 = 0
            r3 = 0
        L_0x0024:
            int r4 = r14.size()
            if (r3 >= r4) goto L_0x0039
            if (r3 <= 0) goto L_0x0031
            java.lang.String r4 = ","
            r1.append(r4)
        L_0x0031:
            java.lang.String r4 = "?"
            r1.append(r4)
            int r3 = r3 + 1
            goto L_0x0024
        L_0x0039:
            java.lang.String r3 = ")"
            r1.append(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r14)
            r3.add(r2, r13)
            android.database.sqlite.SQLiteDatabase r4 = r12.m16513e()
            r14 = 0
            java.lang.String r5 = "property_filters"
            java.lang.String r6 = "audience_id"
            java.lang.String r7 = "filter_id"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7}     // Catch: all -> 0x00ab, SQLiteException -> 0x00ae
            java.lang.String r7 = r1.toString()     // Catch: all -> 0x00ab, SQLiteException -> 0x00ae
            java.lang.String[] r1 = new java.lang.String[r2]     // Catch: all -> 0x00ab, SQLiteException -> 0x00ae
            java.lang.Object[] r1 = r3.toArray(r1)     // Catch: all -> 0x00ab, SQLiteException -> 0x00ae
            r8 = r1
            java.lang.String[] r8 = (java.lang.String[]) r8     // Catch: all -> 0x00ab, SQLiteException -> 0x00ae
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: all -> 0x00ab, SQLiteException -> 0x00ae
            boolean r3 = r1.moveToFirst()     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            if (r3 != 0) goto L_0x0075
            if (r1 == 0) goto L_0x0074
            r1.close()
        L_0x0074:
            return r0
        L_0x0075:
            int r3 = r1.getInt(r2)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            java.lang.Object r4 = r0.get(r4)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            java.util.List r4 = (java.util.List) r4     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            if (r4 != 0) goto L_0x0091
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            r4.<init>()     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            r0.put(r3, r4)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
        L_0x0091:
            r3 = 1
            int r3 = r1.getInt(r3)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            r4.add(r3)     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            boolean r3 = r1.moveToNext()     // Catch: SQLiteException -> 0x00a9, all -> 0x00c7
            if (r3 != 0) goto L_0x0075
            if (r1 == 0) goto L_0x00a8
            r1.close()
        L_0x00a8:
            return r0
        L_0x00a9:
            r0 = move-exception
            goto L_0x00b0
        L_0x00ab:
            r13 = move-exception
            r1 = r14
            goto L_0x00c8
        L_0x00ae:
            r0 = move-exception
            r1 = r14
        L_0x00b0:
            com.google.android.gms.measurement.internal.dw r2 = r12.mo15690D_()     // Catch: all -> 0x00c7
            com.google.android.gms.measurement.internal.dy r2 = r2.m16450J_()     // Catch: all -> 0x00c7
            java.lang.String r3 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r13)     // Catch: all -> 0x00c7
            r2.m16427a(r3, r13, r0)     // Catch: all -> 0x00c7
            if (r1 == 0) goto L_0x00c6
            r1.close()
        L_0x00c6:
            return r14
        L_0x00c7:
            r13 = move-exception
        L_0x00c8:
            if (r1 == 0) goto L_0x00cd
            r1.close()
        L_0x00cd:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16521b(java.lang.String, java.util.List):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> m16512e(java.lang.String r8) {
        /*
            r7 = this;
            r7.m16022w()
            r7.mo15665j()
            com.google.android.gms.common.internal.C2793aa.m19048a(r8)
            androidx.b.a r0 = new androidx.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r7.m16513e()
            r2 = 0
            java.lang.String r3 = "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;"
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: all -> 0x0067, SQLiteException -> 0x006a
            r5 = 0
            r4[r5] = r8     // Catch: all -> 0x0067, SQLiteException -> 0x006a
            r6 = 1
            r4[r6] = r8     // Catch: all -> 0x0067, SQLiteException -> 0x006a
            android.database.Cursor r1 = r1.rawQuery(r3, r4)     // Catch: all -> 0x0067, SQLiteException -> 0x006a
            boolean r3 = r1.moveToFirst()     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            if (r3 != 0) goto L_0x0032
            java.util.Map r8 = java.util.Collections.emptyMap()     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            if (r1 == 0) goto L_0x0031
            r1.close()
        L_0x0031:
            return r8
        L_0x0032:
            int r3 = r1.getInt(r5)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            java.lang.Object r4 = r0.get(r4)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            java.util.List r4 = (java.util.List) r4     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            if (r4 != 0) goto L_0x004e
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            r4.<init>()     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            r0.put(r3, r4)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
        L_0x004e:
            int r3 = r1.getInt(r6)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            r4.add(r3)     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            boolean r3 = r1.moveToNext()     // Catch: SQLiteException -> 0x0065, all -> 0x0083
            if (r3 != 0) goto L_0x0032
            if (r1 == 0) goto L_0x0064
            r1.close()
        L_0x0064:
            return r0
        L_0x0065:
            r0 = move-exception
            goto L_0x006c
        L_0x0067:
            r8 = move-exception
            r1 = r2
            goto L_0x0084
        L_0x006a:
            r0 = move-exception
            r1 = r2
        L_0x006c:
            com.google.android.gms.measurement.internal.dw r3 = r7.mo15690D_()     // Catch: all -> 0x0083
            com.google.android.gms.measurement.internal.dy r3 = r3.m16450J_()     // Catch: all -> 0x0083
            java.lang.String r4 = "Database error querying scoped filters. appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r8)     // Catch: all -> 0x0083
            r3.m16427a(r4, r8, r0)     // Catch: all -> 0x0083
            if (r1 == 0) goto L_0x0082
            r1.close()
        L_0x0082:
            return r2
        L_0x0083:
            r8 = move-exception
        L_0x0084:
            if (r1 == 0) goto L_0x0089
            r1.close()
        L_0x0089:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16512e(java.lang.String):java.util.Map");
    }

    /* renamed from: c */
    private final boolean m16516c(String str, List<Integer> list) {
        C2793aa.m19048a(str);
        m16022w();
        mo15665j();
        SQLiteDatabase e = m16513e();
        try {
            long b = m16520b("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, mo15692B_().m15827b(str, C3769o.f21401I)));
            if (b <= max) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                Integer num = list.get(i);
                if (num == null || !(num instanceof Integer)) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String join = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 140);
            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb3.append(sb2);
            sb3.append(" order by rowid desc limit -1 offset ?)");
            return e.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(max)}) > 0;
        } catch (SQLiteException e2) {
            mo15690D_().m16450J_().m16427a("Database error querying filters. appId", C3589dw.m16443a(str), e2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, com.google.android.gms.internal.measurement.zzbr.C3462h> m16509f(java.lang.String r12) {
        /*
            r11 = this;
            r11.m16022w()
            r11.mo15665j()
            com.google.android.gms.common.internal.C2793aa.m19048a(r12)
            android.database.sqlite.SQLiteDatabase r0 = r11.m16513e()
            r8 = 0
            java.lang.String r1 = "audience_filter_values"
            java.lang.String r2 = "audience_id"
            java.lang.String r3 = "current_results"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch: all -> 0x007e, SQLiteException -> 0x0081
            java.lang.String r3 = "app_id=?"
            r9 = 1
            java.lang.String[] r4 = new java.lang.String[r9]     // Catch: all -> 0x007e, SQLiteException -> 0x0081
            r10 = 0
            r4[r10] = r12     // Catch: all -> 0x007e, SQLiteException -> 0x0081
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5, r6, r7)     // Catch: all -> 0x007e, SQLiteException -> 0x0081
            boolean r1 = r0.moveToFirst()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            if (r1 != 0) goto L_0x0033
            if (r0 == 0) goto L_0x0032
            r0.close()
        L_0x0032:
            return r8
        L_0x0033:
            androidx.b.a r1 = new androidx.b.a     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r1.<init>()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
        L_0x0038:
            int r2 = r0.getInt(r10)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            byte[] r3 = r0.getBlob(r9)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h$a r4 = com.google.android.gms.internal.measurement.zzbr.C3462h.m16777i()     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.fk r3 = com.google.android.gms.measurement.internal.C3745jp.m15955a(r4, r3)     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h$a r3 = (com.google.android.gms.internal.measurement.zzbr.C3462h.C3463a) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.fl r3 = r3.mo17899t()     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.ed r3 = (com.google.android.gms.internal.measurement.AbstractC3187ed) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h r3 = (com.google.android.gms.internal.measurement.zzbr.C3462h) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r1.put(r2, r3)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            goto L_0x0070
        L_0x005a:
            r3 = move-exception
            com.google.android.gms.measurement.internal.dw r4 = r11.mo15690D_()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.measurement.internal.dy r4 = r4.m16450J_()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            java.lang.String r5 = "Failed to merge filter results. appId, audienceId, error"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r12)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r4.m16426a(r5, r6, r2, r3)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
        L_0x0070:
            boolean r2 = r0.moveToNext()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            if (r2 != 0) goto L_0x0038
            if (r0 == 0) goto L_0x007b
            r0.close()
        L_0x007b:
            return r1
        L_0x007c:
            r1 = move-exception
            goto L_0x0083
        L_0x007e:
            r12 = move-exception
            r0 = r8
            goto L_0x009b
        L_0x0081:
            r1 = move-exception
            r0 = r8
        L_0x0083:
            com.google.android.gms.measurement.internal.dw r2 = r11.mo15690D_()     // Catch: all -> 0x009a
            com.google.android.gms.measurement.internal.dy r2 = r2.m16450J_()     // Catch: all -> 0x009a
            java.lang.String r3 = "Database error querying filter results. appId"
            java.lang.Object r12 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r12)     // Catch: all -> 0x009a
            r2.m16427a(r3, r12, r1)     // Catch: all -> 0x009a
            if (r0 == 0) goto L_0x0099
            r0.close()
        L_0x0099:
            return r8
        L_0x009a:
            r12 = move-exception
        L_0x009b:
            if (r0 == 0) goto L_0x00a0
            r0.close()
        L_0x00a0:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16509f(java.lang.String):java.util.Map");
    }

    @WorkerThread
    /* renamed from: a */
    private static void m16547a(ContentValues contentValues, String str, Object obj) {
        C2793aa.m19048a(str);
        C2793aa.m19050a(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put(str, (Double) obj);
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    private final Object m16546a(Cursor cursor, int i) {
        int type = cursor.getType(i);
        switch (type) {
            case 0:
                mo15690D_().m16450J_().m16429a("Loaded invalid null value from database");
                return null;
            case 1:
                return Long.valueOf(cursor.getLong(i));
            case 2:
                return Double.valueOf(cursor.getDouble(i));
            case 3:
                return cursor.getString(i);
            case 4:
                mo15690D_().m16450J_().m16429a("Loaded invalid blob type value, ignoring it");
                return null;
            default:
                mo15690D_().m16450J_().m16428a("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                return null;
        }
    }

    @WorkerThread
    /* renamed from: t_ */
    public final long m16493t_() {
        return m16527a("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: h */
    public final long m16505h(String str, String str2) {
        long j;
        SQLiteException e;
        ContentValues contentValues;
        C2793aa.m19048a(str);
        C2793aa.m19048a(str2);
        mo15665j();
        m16022w();
        SQLiteDatabase e2 = m16513e();
        e2.beginTransaction();
        try {
            try {
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 32);
                sb.append("select ");
                sb.append(str2);
                sb.append(" from app2 where app_id=?");
                j = m16527a(sb.toString(), new String[]{str}, -1L);
                if (j == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(C1442b.f9734at, str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (e2.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        mo15690D_().m16450J_().m16427a("Failed to insert column (got -1). appId", C3589dw.m16443a(str), str2);
                        return -1L;
                    }
                    j = 0;
                }
            } catch (SQLiteException e3) {
                e = e3;
                j = 0;
            }
            try {
                contentValues = new ContentValues();
                contentValues.put(C1442b.f9734at, str);
                contentValues.put(str2, Long.valueOf(1 + j));
            } catch (SQLiteException e4) {
                e = e4;
                mo15690D_().m16450J_().m16426a("Error inserting column. appId", C3589dw.m16443a(str), str2, e);
                return j;
            }
            if (e2.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                mo15690D_().m16450J_().m16427a("Failed to update column (got 0). appId", C3589dw.m16443a(str), str2);
                return -1L;
            }
            e2.setTransactionSuccessful();
            return j;
        } finally {
            e2.endTransaction();
        }
    }

    @WorkerThread
    /* renamed from: u_ */
    public final long m16491u_() {
        return m16527a("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    /* renamed from: a */
    public final long m16545a(zzbr.C3460g gVar) throws IOException {
        mo15665j();
        m16022w();
        C2793aa.m19050a(gVar);
        C2793aa.m19048a(gVar.m16866x());
        byte[] ah = gVar.m18119ah();
        long a = mo15926z_().m15935a(ah);
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, gVar.m16866x());
        contentValues.put("metadata_fingerprint", Long.valueOf(a));
        contentValues.put(TtmlNode.f17445l, ah);
        try {
            m16513e().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return a;
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16427a("Error storing raw event metadata. appId", C3589dw.m16443a(gVar.m16866x()), e);
            throw e;
        }
    }

    /* renamed from: v_ */
    public final boolean m16490v_() {
        return m16520b("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    /* renamed from: w_ */
    public final boolean m16489w_() {
        return m16520b("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    /* renamed from: g */
    public final long m16507g(String str) {
        C2793aa.m19048a(str);
        return m16527a("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Type inference failed for: r5v0, types: [long] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m16549a(long r5) {
        /*
            r4 = this;
            r4.mo15665j()
            r4.m16022w()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.m16513e()     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            r6 = 0
            r3[r6] = r5     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            boolean r1 = r5.moveToFirst()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            if (r1 != 0) goto L_0x0034
            com.google.android.gms.measurement.internal.dw r6 = r4.mo15690D_()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            com.google.android.gms.measurement.internal.dy r6 = r6.m16431x()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.m16429a(r1)     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            if (r5 == 0) goto L_0x0033
            r5.close()
        L_0x0033:
            return r0
        L_0x0034:
            java.lang.String r6 = r5.getString(r6)     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            if (r5 == 0) goto L_0x003d
            r5.close()
        L_0x003d:
            return r6
        L_0x003e:
            r6 = move-exception
            goto L_0x0045
        L_0x0040:
            r6 = move-exception
            r5 = r0
            goto L_0x0059
        L_0x0043:
            r6 = move-exception
            r5 = r0
        L_0x0045:
            com.google.android.gms.measurement.internal.dw r1 = r4.mo15690D_()     // Catch: all -> 0x0058
            com.google.android.gms.measurement.internal.dy r1 = r1.m16450J_()     // Catch: all -> 0x0058
            java.lang.String r2 = "Error selecting expired configs"
            r1.m16428a(r2, r6)     // Catch: all -> 0x0058
            if (r5 == 0) goto L_0x0057
            r5.close()
        L_0x0057:
            return r0
        L_0x0058:
            r6 = move-exception
        L_0x0059:
            if (r5 == 0) goto L_0x005e
            r5.close()
        L_0x005e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16549a(long):java.lang.String");
    }

    /* renamed from: m */
    public final long m16504m() {
        Cursor cursor = null;
        try {
            try {
                cursor = m16513e().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return -1L;
                }
                long j = cursor.getLong(0);
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                mo15690D_().m16450J_().m16428a("Error querying raw events", e);
                if (cursor != null) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<com.google.android.gms.internal.measurement.zzbr.C3452c, java.lang.Long> m16533a(java.lang.String r8, java.lang.Long r9) {
        /*
            r7 = this;
            r7.mo15665j()
            r7.m16022w()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.m16513e()     // Catch: all -> 0x0079, SQLiteException -> 0x007c
            java.lang.String r2 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: all -> 0x0079, SQLiteException -> 0x007c
            r4 = 0
            r3[r4] = r8     // Catch: all -> 0x0079, SQLiteException -> 0x007c
            java.lang.String r5 = java.lang.String.valueOf(r9)     // Catch: all -> 0x0079, SQLiteException -> 0x007c
            r6 = 1
            r3[r6] = r5     // Catch: all -> 0x0079, SQLiteException -> 0x007c
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: all -> 0x0079, SQLiteException -> 0x007c
            boolean r2 = r1.moveToFirst()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r2 != 0) goto L_0x0037
            com.google.android.gms.measurement.internal.dw r8 = r7.mo15690D_()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.measurement.internal.dy r8 = r8.m16431x()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.String r9 = "Main event not found"
            r8.m16429a(r9)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r1 == 0) goto L_0x0036
            r1.close()
        L_0x0036:
            return r0
        L_0x0037:
            byte[] r2 = r1.getBlob(r4)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            long r3 = r1.getLong(r6)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c$a r4 = com.google.android.gms.internal.measurement.zzbr.C3452c.m17093j()     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.fk r2 = com.google.android.gms.measurement.internal.C3745jp.m15955a(r4, r2)     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c$a r2 = (com.google.android.gms.internal.measurement.zzbr.C3452c.C3453a) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.fl r2 = r2.mo17899t()     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.ed r2 = (com.google.android.gms.internal.measurement.AbstractC3187ed) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c r2 = (com.google.android.gms.internal.measurement.zzbr.C3452c) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            android.util.Pair r8 = android.util.Pair.create(r2, r3)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r1 == 0) goto L_0x005e
            r1.close()
        L_0x005e:
            return r8
        L_0x005f:
            r2 = move-exception
            com.google.android.gms.measurement.internal.dw r3 = r7.mo15690D_()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.measurement.internal.dy r3 = r3.m16450J_()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.C3589dw.m16443a(r8)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            r3.m16426a(r4, r8, r9, r2)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r1 == 0) goto L_0x0076
            r1.close()
        L_0x0076:
            return r0
        L_0x0077:
            r8 = move-exception
            goto L_0x007e
        L_0x0079:
            r8 = move-exception
            r1 = r0
            goto L_0x0092
        L_0x007c:
            r8 = move-exception
            r1 = r0
        L_0x007e:
            com.google.android.gms.measurement.internal.dw r9 = r7.mo15690D_()     // Catch: all -> 0x0091
            com.google.android.gms.measurement.internal.dy r9 = r9.m16450J_()     // Catch: all -> 0x0091
            java.lang.String r2 = "Error selecting main event"
            r9.m16428a(r2, r8)     // Catch: all -> 0x0091
            if (r1 == 0) goto L_0x0090
            r1.close()
        L_0x0090:
            return r0
        L_0x0091:
            r8 = move-exception
        L_0x0092:
            if (r1 == 0) goto L_0x0097
            r1.close()
        L_0x0097:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3566d.m16533a(java.lang.String, java.lang.Long):android.util.Pair");
    }

    /* renamed from: a */
    public final boolean m16532a(String str, Long l, long j, zzbr.C3452c cVar) {
        mo15665j();
        m16022w();
        C2793aa.m19050a(cVar);
        C2793aa.m19048a(str);
        C2793aa.m19050a(l);
        byte[] ah = cVar.m18119ah();
        mo15690D_().m16431x().m16427a("Saving complex main event, appId, data size", mo15687G_().m16456a(str), Integer.valueOf(ah.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", ah);
        try {
            if (m16513e().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            mo15690D_().m16450J_().m16428a("Failed to insert complex main event (got -1). appId", C3589dw.m16443a(str));
            return false;
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16427a("Error storing complex main event. appId", C3589dw.m16443a(str), e);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m16539a(C3766l lVar, long j, boolean z) {
        mo15665j();
        m16022w();
        C2793aa.m19050a(lVar);
        C2793aa.m19048a(lVar.f21385a);
        zzbr.C3452c.C3453a b = zzbr.C3452c.m17093j().m17080b(lVar.f21388d);
        Iterator<String> it = lVar.f21389e.iterator();
        while (it.hasNext()) {
            String next = it.next();
            zzbr.C3456e.C3457a a = zzbr.C3456e.m17049h().m17041a(next);
            mo15926z_().m15950a(a, lVar.f21389e.m15659a(next));
            b.m17085a(a);
        }
        byte[] ah = ((zzbr.C3452c) ((AbstractC3187ed) b.mo17899t())).m18119ah();
        mo15690D_().m16431x().m16427a("Saving event, name, data size", mo15687G_().m16456a(lVar.f21386b), Integer.valueOf(ah.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1442b.f9734at, lVar.f21385a);
        contentValues.put("name", lVar.f21386b);
        contentValues.put("timestamp", Long.valueOf(lVar.f21387c));
        contentValues.put("metadata_fingerprint", Long.valueOf(j));
        contentValues.put("data", ah);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (m16513e().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            mo15690D_().m16450J_().m16428a("Failed to insert raw event (got -1). appId", C3589dw.m16443a(lVar.f21385a));
            return false;
        } catch (SQLiteException e) {
            mo15690D_().m16450J_().m16427a("Error storing raw event. appId", C3589dw.m16443a(lVar.f21385a), e);
            return false;
        }
    }

    /* renamed from: y */
    private final boolean m16488y() {
        return mo15686H_().getDatabasePath("google_app_measurement.db").exists();
    }
}
