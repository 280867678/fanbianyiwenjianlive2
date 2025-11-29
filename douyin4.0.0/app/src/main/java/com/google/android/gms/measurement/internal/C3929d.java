package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.alipay.sdk.app.p114a.C1654b;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3550ed;
import com.google.android.gms.internal.measurement.C3714jw;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.measurement.p219a.C3839a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.scheduling.C7427n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.d */
/* loaded from: classes.dex */
public final class C3929d extends AbstractC4099jh {

    /* renamed from: b */
    private static final String[] f22760b = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: c */
    private static final String[] f22761c = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: d */
    private static final String[] f22762d = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};

    /* renamed from: e */
    private static final String[] f22763e = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: f */
    private static final String[] f22764f = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: g */
    private static final String[] f22765g = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: h */
    private static final String[] f22766h = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: i */
    private static final String[] f22767i = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: k */
    private final C4095jd f22769k = new C4095jd(mo18249l());

    /* renamed from: j */
    private final C3956e f22768j = new C3956e(this, mo18272G_(), "google_app_measurement.db");

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3929d(C4103jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4099jh
    /* renamed from: a */
    protected final boolean mo18446a() {
        return false;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m19110b() {
        m18607w();
        m19098e().beginTransaction();
    }

    @WorkerThread
    /* renamed from: c */
    public final void m19104c() {
        m18607w();
        m19098e().setTransactionSuccessful();
    }

    @WorkerThread
    /* renamed from: p_ */
    public final void m19085p_() {
        m18607w();
        m19098e().endTransaction();
    }

    @WorkerThread
    /* renamed from: b */
    private final long m19105b(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = m19098e().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                mo18276C_().m19035I_().m19012a("Database error", str, e);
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
    private final long m19112a(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = m19098e().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                mo18276C_().m19035I_().m19012a("Database error", str, e);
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
    public final SQLiteDatabase m19098e() {
        mo18251j();
        try {
            return this.f22768j.getWritableDatabase();
        } catch (SQLiteException e) {
            mo18276C_().m19021e().m19013a("Error opening database", e);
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
    public final com.google.android.gms.measurement.internal.C4119k m19116a(java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19116a(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.k");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m19125a(C4119k kVar) {
        C3156aa.m21635a(kVar);
        mo18251j();
        m18607w();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, kVar.f23380a);
        contentValues.put("name", kVar.f23381b);
        contentValues.put("lifetime_count", Long.valueOf(kVar.f23382c));
        contentValues.put("current_bundle_count", Long.valueOf(kVar.f23383d));
        contentValues.put("last_fire_timestamp", Long.valueOf(kVar.f23385f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(kVar.f23386g));
        contentValues.put("last_bundled_day", kVar.f23387h);
        contentValues.put("last_sampled_complex_event_id", kVar.f23388i);
        contentValues.put("last_sampling_rate", kVar.f23389j);
        if (mo18278A_().m18403e(kVar.f23380a, C4132o.f23489at)) {
            contentValues.put("current_session_count", Long.valueOf(kVar.f23384e));
        }
        contentValues.put("last_exempt_from_sampling", (kVar.f23390k == null || !kVar.f23390k.booleanValue()) ? null : 1L);
        try {
            if (m19098e().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                mo18276C_().m19035I_().m19013a("Failed to insert/update event aggregates (got -1). appId", C3952dw.m19028a(kVar.f23380a));
            }
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19012a("Error storing event aggregates. appId", C3952dw.m19028a(kVar.f23380a), e);
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m19108b(String str, String str2) {
        C3156aa.m21633a(str);
        C3156aa.m21633a(str2);
        mo18251j();
        m18607w();
        try {
            mo18276C_().m19016x().m19013a("Deleted user attribute rows", Integer.valueOf(m19098e().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2})));
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19011a("Error deleting user attribute. appId", C3952dw.m19028a(str), mo18273F_().m19037c(str2), e);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m19126a(C4112jt jtVar) {
        C3156aa.m21635a(jtVar);
        mo18251j();
        m18607w();
        if (m19102c(jtVar.f23364a, jtVar.f23366c) == null) {
            if (C4111js.m18485a(jtVar.f23366c)) {
                if (m19105b("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{jtVar.f23364a}) >= 25) {
                    return false;
                }
            } else if (mo18278A_().m18403e(jtVar.f23364a, C4132o.f23476ag)) {
                if (!"_npa".equals(jtVar.f23366c) && m19105b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{jtVar.f23364a, jtVar.f23365b}) >= 25) {
                    return false;
                }
            } else if (m19105b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{jtVar.f23364a, jtVar.f23365b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, jtVar.f23364a);
        contentValues.put("origin", jtVar.f23365b);
        contentValues.put("name", jtVar.f23366c);
        contentValues.put("set_timestamp", Long.valueOf(jtVar.f23367d));
        m19132a(contentValues, "value", jtVar.f23368e);
        try {
            if (m19098e().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                mo18276C_().m19035I_().m19013a("Failed to insert/update user property (got -1). appId", C3952dw.m19028a(jtVar.f23364a));
            }
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19012a("Error storing user property. appId", C3952dw.m19028a(jtVar.f23364a), e);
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
    public final com.google.android.gms.measurement.internal.C4112jt m19102c(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            r8 = r20
            com.google.android.gms.common.internal.C3156aa.m21633a(r19)
            com.google.android.gms.common.internal.C3156aa.m21633a(r20)
            r18.mo18251j()
            r18.m18607w()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r18.m19098e()     // Catch: all -> 0x007e, SQLiteException -> 0x0083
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
            java.lang.Object r7 = r11.m19131a(r10, r2)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            java.lang.String r3 = r10.getString(r0)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            com.google.android.gms.measurement.internal.jt r0 = new com.google.android.gms.measurement.internal.jt     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            r1 = r0
            r2 = r19
            r4 = r20
            r1.<init>(r2, r3, r4, r5, r7)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            boolean r1 = r10.moveToNext()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            if (r1 == 0) goto L_0x006e
            com.google.android.gms.measurement.internal.dw r1 = r18.mo18276C_()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            com.google.android.gms.measurement.internal.dy r1 = r1.m19035I_()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            java.lang.String r2 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r19)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            r1.m19013a(r2, r3)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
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
            com.google.android.gms.measurement.internal.dw r1 = r18.mo18276C_()     // Catch: all -> 0x00a6
            com.google.android.gms.measurement.internal.dy r1 = r1.m19035I_()     // Catch: all -> 0x00a6
            java.lang.String r2 = "Error querying user property. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r19)     // Catch: all -> 0x00a6
            com.google.android.gms.measurement.internal.du r4 = r18.mo18273F_()     // Catch: all -> 0x00a6
            java.lang.String r4 = r4.m19037c(r8)     // Catch: all -> 0x00a6
            r1.m19011a(r2, r3, r4, r0)     // Catch: all -> 0x00a6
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19102c(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.jt");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.C4112jt> m19122a(java.lang.String r14) {
        /*
            r13 = this;
            com.google.android.gms.common.internal.C3156aa.m21633a(r14)
            r13.mo18251j()
            r13.m18607w()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r13.m19098e()     // Catch: all -> 0x0084, SQLiteException -> 0x0087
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
            java.lang.Object r10 = r13.m19131a(r2, r3)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            if (r10 != 0) goto L_0x006c
            com.google.android.gms.measurement.internal.dw r3 = r13.mo18276C_()     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            com.google.android.gms.measurement.internal.dy r3 = r3.m19035I_()     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            java.lang.String r4 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r14)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
            r3.m19013a(r4, r5)     // Catch: SQLiteException -> 0x0082, all -> 0x00a0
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
            com.google.android.gms.measurement.internal.dw r3 = r13.mo18276C_()     // Catch: all -> 0x00a0
            com.google.android.gms.measurement.internal.dy r3 = r3.m19035I_()     // Catch: all -> 0x00a0
            java.lang.String r4 = "Error querying user properties. appId"
            java.lang.Object r14 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r14)     // Catch: all -> 0x00a0
            r3.m19012a(r4, r14, r0)     // Catch: all -> 0x00a0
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19122a(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0090, code lost:
        mo18276C_().m19035I_().m19013a("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.C4112jt> m19115a(java.lang.String r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19115a(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m19123a(zzv zzvVar) {
        C3156aa.m21635a(zzvVar);
        mo18251j();
        m18607w();
        if (m19102c(zzvVar.f23568a, zzvVar.f23570c.f23538a) == null && m19105b("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzvVar.f23568a}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, zzvVar.f23568a);
        contentValues.put("origin", zzvVar.f23569b);
        contentValues.put("name", zzvVar.f23570c.f23538a);
        m19132a(contentValues, "value", zzvVar.f23570c.m18239a());
        contentValues.put(C3839a.C3840a.f22662n, Boolean.valueOf(zzvVar.f23572e));
        contentValues.put(C3839a.C3840a.f22652d, zzvVar.f23573f);
        contentValues.put(C3839a.C3840a.f22653e, Long.valueOf(zzvVar.f23575h));
        mo18274E_();
        contentValues.put("timed_out_event", C4111js.m18495a((Parcelable) zzvVar.f23574g));
        contentValues.put(C3839a.C3840a.f22661m, Long.valueOf(zzvVar.f23571d));
        mo18274E_();
        contentValues.put("triggered_event", C4111js.m18495a((Parcelable) zzvVar.f23576i));
        contentValues.put(C3839a.C3840a.f22663o, Long.valueOf(zzvVar.f23570c.f23539b));
        contentValues.put(C3839a.C3840a.f22658j, Long.valueOf(zzvVar.f23577j));
        mo18274E_();
        contentValues.put("expired_event", C4111js.m18495a((Parcelable) zzvVar.f23578k));
        try {
            if (m19098e().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                mo18276C_().m19035I_().m19013a("Failed to insert/update conditional user property (got -1)", C3952dw.m19028a(zzvVar.f23568a));
            }
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19012a("Error storing conditional user property", C3952dw.m19028a(zzvVar.f23568a), e);
        }
        return true;
    }

    @WorkerThread
    /* renamed from: d */
    public final zzv m19099d(String str, String str2) {
        Cursor cursor;
        Throwable th;
        SQLiteException e;
        C3156aa.m21633a(str);
        C3156aa.m21633a(str2);
        mo18251j();
        m18607w();
        try {
            try {
                cursor = m19098e().query("conditional_properties", new String[]{"origin", "value", C3839a.C3840a.f22662n, C3839a.C3840a.f22652d, C3839a.C3840a.f22653e, "timed_out_event", C3839a.C3840a.f22661m, "triggered_event", C3839a.C3840a.f22663o, C3839a.C3840a.f22658j, "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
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
                    Object a = m19131a(cursor, 1);
                    zzv zzvVar = new zzv(str, string, new zzkj(str2, cursor.getLong(8), a, string), cursor.getLong(6), cursor.getInt(2) != 0, cursor.getString(3), (zzan) mo18511y_().m18519a(cursor.getBlob(5), zzan.CREATOR), cursor.getLong(4), (zzan) mo18511y_().m18519a(cursor.getBlob(7), zzan.CREATOR), cursor.getLong(9), (zzan) mo18511y_().m18519a(cursor.getBlob(10), zzan.CREATOR));
                    if (cursor.moveToNext()) {
                        mo18276C_().m19035I_().m19012a("Got multiple records for conditional property, expected one", C3952dw.m19028a(str), mo18273F_().m19037c(str2));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzvVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    mo18276C_().m19035I_().m19011a("Error querying conditional property", C3952dw.m19028a(str), mo18273F_().m19037c(str2), e);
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
    public final int m19096e(String str, String str2) {
        C3156aa.m21633a(str);
        C3156aa.m21633a(str2);
        mo18251j();
        m18607w();
        try {
            return m19098e().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19011a("Error deleting conditional property", C3952dw.m19028a(str), mo18273F_().m19037c(str2), e);
            return 0;
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final List<zzv> m19107b(String str, String str2, String str3) {
        C3156aa.m21633a(str);
        mo18251j();
        m18607w();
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
        return m19113a(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        mo18276C_().m19035I_().m19013a("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzv> m19113a(java.lang.String r25, java.lang.String[] r26) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19113a(java.lang.String, java.lang.String[]):java.util.List");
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
    public final com.google.android.gms.measurement.internal.C3988fe m19109b(java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19109b(java.lang.String):com.google.android.gms.measurement.internal.fe");
    }

    @WorkerThread
    /* renamed from: a */
    public final void m19127a(C3988fe feVar) {
        C3156aa.m21635a(feVar);
        mo18251j();
        m18607w();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, feVar.m18871c());
        contentValues.put("app_instance_id", feVar.m18867d());
        contentValues.put("gmp_app_id", feVar.m18864e());
        contentValues.put("resettable_device_id_hash", feVar.m18855h());
        contentValues.put("last_bundle_index", Long.valueOf(feVar.m18833s()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(feVar.m18849j()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(feVar.m18847k()));
        contentValues.put("app_version", feVar.m18845l());
        contentValues.put("app_store", feVar.m18841n());
        contentValues.put("gmp_version", Long.valueOf(feVar.m18839o()));
        contentValues.put("dev_cert_hash", Long.valueOf(feVar.m18837p()));
        contentValues.put("measurement_enabled", Boolean.valueOf(feVar.m18834r()));
        contentValues.put("day", Long.valueOf(feVar.m18829w()));
        contentValues.put("daily_public_events_count", Long.valueOf(feVar.m18828x()));
        contentValues.put("daily_events_count", Long.valueOf(feVar.m18827y()));
        contentValues.put("daily_conversions_count", Long.valueOf(feVar.m18826z()));
        contentValues.put("config_fetched_time", Long.valueOf(feVar.m18832t()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(feVar.m18831u()));
        contentValues.put("app_version_int", Long.valueOf(feVar.m18843m()));
        contentValues.put("firebase_instance_id", feVar.m18852i());
        contentValues.put("daily_error_events_count", Long.valueOf(feVar.m18889B()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(feVar.m18890A()));
        contentValues.put("health_monitor_sample", feVar.m18888C());
        contentValues.put("android_id", Long.valueOf(feVar.m18886E()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(feVar.m18885F()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(feVar.m18884G()));
        contentValues.put("admob_app_id", feVar.m18861f());
        contentValues.put("dynamite_version", Long.valueOf(feVar.m18835q()));
        if (feVar.m18882I() != null) {
            if (feVar.m18882I().size() == 0) {
                mo18276C_().m19021e().m19013a("Safelisted events should not be an empty list. appId", feVar.m18871c());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", feVar.m18882I()));
            }
        }
        if (C3714jw.m19983b() && mo18278A_().m18403e(feVar.m18871c(), C4132o.f23454aI)) {
            contentValues.put("ga_app_id", feVar.m18858g());
        }
        try {
            SQLiteDatabase e = m19098e();
            if (e.update("apps", contentValues, "app_id = ?", new String[]{feVar.m18871c()}) == 0 && e.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                mo18276C_().m19035I_().m19013a("Failed to insert/update app (got -1). appId", C3952dw.m19028a(feVar.m18871c()));
            }
        } catch (SQLiteException e2) {
            mo18276C_().m19035I_().m19012a("Error storing app. appId", C3952dw.m19028a(feVar.m18871c()), e2);
        }
    }

    /* renamed from: c */
    public final long m19103c(String str) {
        C3156aa.m21633a(str);
        mo18251j();
        m18607w();
        try {
            return m19098e().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, mo18278A_().m18412b(str, C4132o.f23513s))))});
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19012a("Error deleting over the limit events. appId", C3952dw.m19028a(str), e);
            return 0L;
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final C3902c m19133a(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C3156aa.m21633a(str);
        mo18251j();
        m18607w();
        String[] strArr = {str};
        C3902c cVar = new C3902c();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase e = m19098e();
                Cursor query = e.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    mo18276C_().m19021e().m19013a("Not updating daily counts, app is not known. appId", C3952dw.m19028a(str));
                    if (query != null) {
                        query.close();
                    }
                    return cVar;
                }
                if (query.getLong(0) == j) {
                    cVar.f22728b = query.getLong(1);
                    cVar.f22727a = query.getLong(2);
                    cVar.f22729c = query.getLong(3);
                    cVar.f22730d = query.getLong(4);
                    cVar.f22731e = query.getLong(5);
                }
                if (z) {
                    cVar.f22728b++;
                }
                if (z2) {
                    cVar.f22727a++;
                }
                if (z3) {
                    cVar.f22729c++;
                }
                if (z4) {
                    cVar.f22730d++;
                }
                if (z5) {
                    cVar.f22731e++;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(cVar.f22727a));
                contentValues.put("daily_events_count", Long.valueOf(cVar.f22728b));
                contentValues.put("daily_conversions_count", Long.valueOf(cVar.f22729c));
                contentValues.put("daily_error_events_count", Long.valueOf(cVar.f22730d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(cVar.f22731e));
                e.update("apps", contentValues, "app_id=?", strArr);
                if (query != null) {
                    query.close();
                }
                return cVar;
            } catch (SQLiteException e2) {
                mo18276C_().m19035I_().m19012a("Error updating daily counts. appId", C3952dw.m19028a(str), e2);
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
    public final byte[] m19100d(java.lang.String r11) {
        /*
            r10 = this;
            com.google.android.gms.common.internal.C3156aa.m21633a(r11)
            r10.mo18251j()
            r10.m18607w()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.m19098e()     // Catch: all -> 0x0054, SQLiteException -> 0x0057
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
            com.google.android.gms.measurement.internal.dw r3 = r10.mo18276C_()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            com.google.android.gms.measurement.internal.dy r3 = r3.m19035I_()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            java.lang.String r4 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r11)     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            r3.m19013a(r4, r5)     // Catch: SQLiteException -> 0x0052, all -> 0x0070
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
            com.google.android.gms.measurement.internal.dw r3 = r10.mo18276C_()     // Catch: all -> 0x0070
            com.google.android.gms.measurement.internal.dy r3 = r3.m19035I_()     // Catch: all -> 0x0070
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r11)     // Catch: all -> 0x0070
            r3.m19012a(r4, r11, r2)     // Catch: all -> 0x0070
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19100d(java.lang.String):byte[]");
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m19129a(zzbr.C3823g gVar, boolean z) {
        mo18251j();
        m18607w();
        C3156aa.m21635a(gVar);
        C3156aa.m21633a(gVar.m19451x());
        C3156aa.m21631a(gVar.m19478k());
        m19081r_();
        long a = mo18249l().mo21031a();
        if (gVar.m19473l() < a - C4126kg.m18390u() || gVar.m19473l() > C4126kg.m18390u() + a) {
            mo18276C_().m19021e().m19011a("Storing bundle outside of the max uploading time span. appId, now, timestamp", C3952dw.m19028a(gVar.m19451x()), Long.valueOf(a), Long.valueOf(gVar.m19473l()));
        }
        try {
            byte[] c = mo18511y_().m18515c(gVar.m20704ah());
            mo18276C_().m19016x().m19013a("Saving bundle, size", Integer.valueOf(c.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put(C1654b.f11264at, gVar.m19451x());
            contentValues.put("bundle_end_timestamp", Long.valueOf(gVar.m19473l()));
            contentValues.put("data", c);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (gVar.m19589Z()) {
                contentValues.put("retry_count", Integer.valueOf(gVar.m19563aa()));
            }
            try {
                if (m19098e().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                mo18276C_().m19035I_().m19013a("Failed to insert bundle (got -1). appId", C3952dw.m19028a(gVar.m19451x()));
                return false;
            } catch (SQLiteException e) {
                mo18276C_().m19035I_().m19012a("Error storing bundle. appId", C3952dw.m19028a(gVar.m19451x()), e);
                return false;
            }
        } catch (IOException e2) {
            mo18276C_().m19035I_().m19012a("Data loss. Failed to serialize bundle. appId", C3952dw.m19028a(gVar.m19451x()), e2);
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
    public final java.lang.String m19095f() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.m19098e()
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
            com.google.android.gms.measurement.internal.dw r3 = r6.mo18276C_()     // Catch: all -> 0x003e
            com.google.android.gms.measurement.internal.dy r3 = r3.m19035I_()     // Catch: all -> 0x003e
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.m19013a(r4, r2)     // Catch: all -> 0x003e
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19095f():java.lang.String");
    }

    /* renamed from: q_ */
    public final boolean m19083q_() {
        return m19105b("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    @WorkerThread
    /* renamed from: a */
    public final List<Pair<zzbr.C3823g, Long>> m19121a(String str, int i, int i2) {
        byte[] b;
        mo18251j();
        m18607w();
        C3156aa.m21627b(i > 0);
        C3156aa.m21627b(i2 > 0);
        C3156aa.m21633a(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = m19098e().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i));
                if (!query.moveToFirst()) {
                    List<Pair<zzbr.C3823g, Long>> emptyList = Collections.emptyList();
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
                        b = mo18511y_().m18516b(query.getBlob(1));
                    } catch (IOException e) {
                        mo18276C_().m19035I_().m19012a("Failed to unzip queued bundle. appId", C3952dw.m19028a(str), e);
                    }
                    if (!arrayList.isEmpty() && b.length + i3 > i2) {
                        break;
                    }
                    try {
                        zzbr.C3823g.C3824a aVar = (zzbr.C3823g.C3824a) C4108jp.m18540a(zzbr.C3823g.m19559ae(), b);
                        if (!query.isNull(2)) {
                            aVar.m19403i(query.getInt(2));
                        }
                        i3 += b.length;
                        arrayList.add(Pair.create((zzbr.C3823g) ((AbstractC3550ed) aVar.mo20484t()), Long.valueOf(j)));
                    } catch (IOException e2) {
                        mo18276C_().m19035I_().m19012a("Failed to merge queued bundle. appId", C3952dw.m19028a(str), e2);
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
                mo18276C_().m19035I_().m19012a("Error querying bundles. appId", C3952dw.m19028a(str), e3);
                List<Pair<zzbr.C3823g, Long>> emptyList2 = Collections.emptyList();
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
    /* renamed from: r_ */
    public final void m19081r_() {
        int delete;
        mo18251j();
        m18607w();
        if (m19073y()) {
            long a = mo18277B_().f22859f.m18983a();
            long b = mo18249l().mo21030b();
            if (Math.abs(b - a) > C4132o.f23420B.m19067a(null).longValue()) {
                mo18277B_().f22859f.m18982a(b);
                mo18251j();
                m18607w();
                if (m19073y() && (delete = m19098e().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(mo18249l().mo21031a()), String.valueOf(C4126kg.m18390u())})) > 0) {
                    mo18276C_().m19016x().m19013a("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: a */
    public final void m19111a(List<Long> list) {
        mo18251j();
        m18607w();
        C3156aa.m21635a(list);
        C3156aa.m21641a(list.size());
        if (m19073y()) {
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
            if (m19105b(sb3.toString(), (String[]) null) > 0) {
                mo18276C_().m19021e().m19014a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase e = m19098e();
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + C7427n.f36217c);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                e.execSQL(sb4.toString());
            } catch (SQLiteException e2) {
                mo18276C_().m19035I_().m19013a("Error incrementing retry count. error", e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m19114a(String str, List<zzbj.C3801a> list) {
        boolean z;
        m18607w();
        mo18251j();
        C3156aa.m21633a(str);
        C3156aa.m21635a(list);
        SQLiteDatabase e = m19098e();
        e.beginTransaction();
        try {
            m18607w();
            mo18251j();
            C3156aa.m21633a(str);
            SQLiteDatabase e2 = m19098e();
            e2.delete("property_filters", "app_id=?", new String[]{str});
            e2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzbj.C3801a aVar : list) {
                m18607w();
                mo18251j();
                C3156aa.m21633a(str);
                C3156aa.m21635a(aVar);
                if (!aVar.m19828a()) {
                    mo18276C_().m19021e().m19013a("Audience with no ID. appId", C3952dw.m19028a(str));
                } else {
                    int b = aVar.m19822b();
                    Iterator<zzbj.C3803b> it = aVar.m19818e().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().m19809a()) {
                                mo18276C_().m19021e().m19012a("Event filter with no ID. Audience definition ignored. appId, audienceId", C3952dw.m19028a(str), Integer.valueOf(b));
                                break;
                            }
                        } else {
                            Iterator<zzbj.C3807d> it2 = aVar.m19820c().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().m19774a()) {
                                        mo18276C_().m19021e().m19012a("Property filter with no ID. Audience definition ignored. appId, audienceId", C3952dw.m19028a(str), Integer.valueOf(b));
                                        break;
                                    }
                                } else {
                                    Iterator<zzbj.C3803b> it3 = aVar.m19818e().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!m19120a(str, b, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzbj.C3807d> it4 = aVar.m19820c().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!m19119a(str, b, it4.next())) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        m18607w();
                                        mo18251j();
                                        C3156aa.m21633a(str);
                                        SQLiteDatabase e3 = m19098e();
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
            for (zzbj.C3801a aVar2 : list) {
                arrayList.add(aVar2.m19828a() ? Integer.valueOf(aVar2.m19822b()) : null);
            }
            m19101c(str, arrayList);
            e.setTransactionSuccessful();
        } finally {
            e.endTransaction();
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final boolean m19120a(String str, int i, zzbj.C3803b bVar) {
        m18607w();
        mo18251j();
        C3156aa.m21633a(str);
        C3156aa.m21635a(bVar);
        Integer num = null;
        if (TextUtils.isEmpty(bVar.m19802c())) {
            C3954dy e = mo18276C_().m19021e();
            Object a = C3952dw.m19028a(str);
            Integer valueOf = Integer.valueOf(i);
            if (bVar.m19809a()) {
                num = Integer.valueOf(bVar.m19803b());
            }
            e.m19011a("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", a, valueOf, String.valueOf(num));
            return false;
        }
        byte[] ah = bVar.m20704ah();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", bVar.m19809a() ? Integer.valueOf(bVar.m19803b()) : null);
        contentValues.put("event_name", bVar.m19802c());
        if (mo18278A_().m18403e(str, C4132o.f23488as)) {
            contentValues.put("session_scoped", bVar.m19795j() ? Boolean.valueOf(bVar.m19794k()) : null);
        }
        contentValues.put("data", ah);
        try {
            if (m19098e().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo18276C_().m19035I_().m19013a("Failed to insert event filter (got -1). appId", C3952dw.m19028a(str));
            return true;
        } catch (SQLiteException e2) {
            mo18276C_().m19035I_().m19012a("Error storing event filter. appId", C3952dw.m19028a(str), e2);
            return false;
        }
    }

    @WorkerThread
    /* renamed from: a */
    private final boolean m19119a(String str, int i, zzbj.C3807d dVar) {
        m18607w();
        mo18251j();
        C3156aa.m21633a(str);
        C3156aa.m21635a(dVar);
        Integer num = null;
        if (TextUtils.isEmpty(dVar.m19770c())) {
            C3954dy e = mo18276C_().m19021e();
            Object a = C3952dw.m19028a(str);
            Integer valueOf = Integer.valueOf(i);
            if (dVar.m19774a()) {
                num = Integer.valueOf(dVar.m19771b());
            }
            e.m19011a("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", a, valueOf, String.valueOf(num));
            return false;
        }
        byte[] ah = dVar.m20704ah();
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", dVar.m19774a() ? Integer.valueOf(dVar.m19771b()) : null);
        contentValues.put("property_name", dVar.m19770c());
        if (mo18278A_().m18403e(str, C4132o.f23488as)) {
            contentValues.put("session_scoped", dVar.m19766g() ? Boolean.valueOf(dVar.m19765h()) : null);
        }
        contentValues.put("data", ah);
        try {
            if (m19098e().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            mo18276C_().m19035I_().m19013a("Failed to insert property filter (got -1). appId", C3952dw.m19028a(str));
            return false;
        } catch (SQLiteException e2) {
            mo18276C_().m19035I_().m19012a("Error storing property filter. appId", C3952dw.m19028a(str), e2);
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
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.C3803b>> m19093f(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.m18607w()
            r12.mo18251j()
            com.google.android.gms.common.internal.C3156aa.m21633a(r13)
            com.google.android.gms.common.internal.C3156aa.m21633a(r14)
            androidx.b.a r0 = new androidx.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.m19098e()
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
            com.google.android.gms.internal.measurement.zzbj$b$a r2 = com.google.android.gms.internal.measurement.zzbj.C3803b.m19793l()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fk r1 = com.google.android.gms.measurement.internal.C4108jp.m18540a(r2, r1)     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$b$a r1 = (com.google.android.gms.internal.measurement.zzbj.C3803b.C3804a) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fl r1 = r1.mo20484t()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.ed r1 = (com.google.android.gms.internal.measurement.AbstractC3550ed) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$b r1 = (com.google.android.gms.internal.measurement.zzbj.C3803b) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.dw r2 = r12.mo18276C_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r2 = r2.m19035I_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.String r3 = "Failed to merge filter. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r13)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r2.m19012a(r3, r4, r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.dw r1 = r12.mo18276C_()     // Catch: all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r1 = r1.m19035I_()     // Catch: all -> 0x00b4
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r13)     // Catch: all -> 0x00b4
            r1.m19012a(r2, r13, r0)     // Catch: all -> 0x00b4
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19093f(java.lang.String, java.lang.String):java.util.Map");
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
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.C3807d>> m19091g(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.m18607w()
            r12.mo18251j()
            com.google.android.gms.common.internal.C3156aa.m21633a(r13)
            com.google.android.gms.common.internal.C3156aa.m21633a(r14)
            androidx.b.a r0 = new androidx.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.m19098e()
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
            com.google.android.gms.internal.measurement.zzbj$d$a r2 = com.google.android.gms.internal.measurement.zzbj.C3807d.m19764i()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fk r1 = com.google.android.gms.measurement.internal.C4108jp.m18540a(r2, r1)     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$d$a r1 = (com.google.android.gms.internal.measurement.zzbj.C3807d.C3808a) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.fl r1 = r1.mo20484t()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.ed r1 = (com.google.android.gms.internal.measurement.AbstractC3550ed) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$d r1 = (com.google.android.gms.internal.measurement.zzbj.C3807d) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.dw r2 = r12.mo18276C_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r2 = r2.m19035I_()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.String r3 = "Failed to merge filter"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r13)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r2.m19012a(r3, r4, r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.dw r1 = r12.mo18276C_()     // Catch: all -> 0x00b4
            com.google.android.gms.measurement.internal.dy r1 = r1.m19035I_()     // Catch: all -> 0x00b4
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r13)     // Catch: all -> 0x00b4
            r1.m19012a(r2, r13, r0)     // Catch: all -> 0x00b4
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19091g(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> m19106b(java.lang.String r13, java.util.List<java.lang.String> r14) {
        /*
            r12 = this;
            r12.m18607w()
            r12.mo18251j()
            com.google.android.gms.common.internal.C3156aa.m21633a(r13)
            com.google.android.gms.common.internal.C3156aa.m21635a(r14)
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
            android.database.sqlite.SQLiteDatabase r4 = r12.m19098e()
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
            com.google.android.gms.measurement.internal.dw r2 = r12.mo18276C_()     // Catch: all -> 0x00c7
            com.google.android.gms.measurement.internal.dy r2 = r2.m19035I_()     // Catch: all -> 0x00c7
            java.lang.String r3 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r13)     // Catch: all -> 0x00c7
            r2.m19012a(r3, r13, r0)     // Catch: all -> 0x00c7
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19106b(java.lang.String, java.util.List):java.util.Map");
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
    public final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> m19097e(java.lang.String r8) {
        /*
            r7 = this;
            r7.m18607w()
            r7.mo18251j()
            com.google.android.gms.common.internal.C3156aa.m21633a(r8)
            androidx.b.a r0 = new androidx.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r7.m19098e()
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
            com.google.android.gms.measurement.internal.dw r3 = r7.mo18276C_()     // Catch: all -> 0x0083
            com.google.android.gms.measurement.internal.dy r3 = r3.m19035I_()     // Catch: all -> 0x0083
            java.lang.String r4 = "Database error querying scoped filters. appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r8)     // Catch: all -> 0x0083
            r3.m19012a(r4, r8, r0)     // Catch: all -> 0x0083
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19097e(java.lang.String):java.util.Map");
    }

    /* renamed from: c */
    private final boolean m19101c(String str, List<Integer> list) {
        C3156aa.m21633a(str);
        m18607w();
        mo18251j();
        SQLiteDatabase e = m19098e();
        try {
            long b = m19105b("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, mo18278A_().m18412b(str, C4132o.f23427I)));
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
            mo18276C_().m19035I_().m19012a("Database error querying filters. appId", C3952dw.m19028a(str), e2);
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
    public final java.util.Map<java.lang.Integer, com.google.android.gms.internal.measurement.zzbr.C3825h> m19094f(java.lang.String r12) {
        /*
            r11 = this;
            r11.m18607w()
            r11.mo18251j()
            com.google.android.gms.common.internal.C3156aa.m21633a(r12)
            android.database.sqlite.SQLiteDatabase r0 = r11.m19098e()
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
            com.google.android.gms.internal.measurement.zzbr$h$a r4 = com.google.android.gms.internal.measurement.zzbr.C3825h.m19362i()     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.fk r3 = com.google.android.gms.measurement.internal.C4108jp.m18540a(r4, r3)     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h$a r3 = (com.google.android.gms.internal.measurement.zzbr.C3825h.C3826a) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.fl r3 = r3.mo20484t()     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.ed r3 = (com.google.android.gms.internal.measurement.AbstractC3550ed) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h r3 = (com.google.android.gms.internal.measurement.zzbr.C3825h) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r1.put(r2, r3)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            goto L_0x0070
        L_0x005a:
            r3 = move-exception
            com.google.android.gms.measurement.internal.dw r4 = r11.mo18276C_()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.measurement.internal.dy r4 = r4.m19035I_()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            java.lang.String r5 = "Failed to merge filter results. appId, audienceId, error"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r12)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r4.m19011a(r5, r6, r2, r3)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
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
            com.google.android.gms.measurement.internal.dw r2 = r11.mo18276C_()     // Catch: all -> 0x009a
            com.google.android.gms.measurement.internal.dy r2 = r2.m19035I_()     // Catch: all -> 0x009a
            java.lang.String r3 = "Database error querying filter results. appId"
            java.lang.Object r12 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r12)     // Catch: all -> 0x009a
            r2.m19012a(r3, r12, r1)     // Catch: all -> 0x009a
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19094f(java.lang.String):java.util.Map");
    }

    @WorkerThread
    /* renamed from: a */
    private static void m19132a(ContentValues contentValues, String str, Object obj) {
        C3156aa.m21633a(str);
        C3156aa.m21635a(obj);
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
    private final Object m19131a(Cursor cursor, int i) {
        int type = cursor.getType(i);
        switch (type) {
            case 0:
                mo18276C_().m19035I_().m19014a("Loaded invalid null value from database");
                return null;
            case 1:
                return Long.valueOf(cursor.getLong(i));
            case 2:
                return Double.valueOf(cursor.getDouble(i));
            case 3:
                return cursor.getString(i);
            case 4:
                mo18276C_().m19035I_().m19014a("Loaded invalid blob type value, ignoring it");
                return null;
            default:
                mo18276C_().m19035I_().m19013a("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                return null;
        }
    }

    @WorkerThread
    /* renamed from: s_ */
    public final long m19079s_() {
        return m19112a("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @WorkerThread
    /* renamed from: h */
    public final long m19090h(String str, String str2) {
        long j;
        SQLiteException e;
        ContentValues contentValues;
        C3156aa.m21633a(str);
        C3156aa.m21633a(str2);
        mo18251j();
        m18607w();
        SQLiteDatabase e2 = m19098e();
        e2.beginTransaction();
        try {
            try {
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 32);
                sb.append("select ");
                sb.append(str2);
                sb.append(" from app2 where app_id=?");
                j = m19112a(sb.toString(), new String[]{str}, -1L);
                if (j == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(C1654b.f11264at, str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (e2.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        mo18276C_().m19035I_().m19012a("Failed to insert column (got -1). appId", C3952dw.m19028a(str), str2);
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
                contentValues.put(C1654b.f11264at, str);
                contentValues.put(str2, Long.valueOf(1 + j));
            } catch (SQLiteException e4) {
                e = e4;
                mo18276C_().m19035I_().m19011a("Error inserting column. appId", C3952dw.m19028a(str), str2, e);
                return j;
            }
            if (e2.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                mo18276C_().m19035I_().m19012a("Failed to update column (got 0). appId", C3952dw.m19028a(str), str2);
                return -1L;
            }
            e2.setTransactionSuccessful();
            return j;
        } finally {
            e2.endTransaction();
        }
    }

    @WorkerThread
    /* renamed from: t_ */
    public final long m19077t_() {
        return m19112a("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    /* renamed from: a */
    public final long m19130a(zzbr.C3823g gVar) throws IOException {
        mo18251j();
        m18607w();
        C3156aa.m21635a(gVar);
        C3156aa.m21633a(gVar.m19451x());
        byte[] ah = gVar.m20704ah();
        long a = mo18511y_().m18520a(ah);
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, gVar.m19451x());
        contentValues.put("metadata_fingerprint", Long.valueOf(a));
        contentValues.put(TtmlNode.f19471l, ah);
        try {
            m19098e().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return a;
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19012a("Error storing raw event metadata. appId", C3952dw.m19028a(gVar.m19451x()), e);
            throw e;
        }
    }

    /* renamed from: u_ */
    public final boolean m19075u_() {
        return m19105b("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    /* renamed from: v_ */
    public final boolean m19074v_() {
        return m19105b("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    /* renamed from: g */
    public final long m19092g(String str) {
        C3156aa.m21633a(str);
        return m19112a("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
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
    public final java.lang.String m19134a(long r5) {
        /*
            r4 = this;
            r4.mo18251j()
            r4.m18607w()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.m19098e()     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            r6 = 0
            r3[r6] = r5     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            boolean r1 = r5.moveToFirst()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            if (r1 != 0) goto L_0x0034
            com.google.android.gms.measurement.internal.dw r6 = r4.mo18276C_()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            com.google.android.gms.measurement.internal.dy r6 = r6.m19016x()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.m19014a(r1)     // Catch: SQLiteException -> 0x003e, all -> 0x0058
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
            com.google.android.gms.measurement.internal.dw r1 = r4.mo18276C_()     // Catch: all -> 0x0058
            com.google.android.gms.measurement.internal.dy r1 = r1.m19035I_()     // Catch: all -> 0x0058
            java.lang.String r2 = "Error selecting expired configs"
            r1.m19013a(r2, r6)     // Catch: all -> 0x0058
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19134a(long):java.lang.String");
    }

    /* renamed from: m */
    public final long m19089m() {
        Cursor cursor = null;
        try {
            try {
                cursor = m19098e().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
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
                mo18276C_().m19035I_().m19013a("Error querying raw events", e);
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
    public final android.util.Pair<com.google.android.gms.internal.measurement.zzbr.C3815c, java.lang.Long> m19118a(java.lang.String r8, java.lang.Long r9) {
        /*
            r7 = this;
            r7.mo18251j()
            r7.m18607w()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.m19098e()     // Catch: all -> 0x0079, SQLiteException -> 0x007c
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
            com.google.android.gms.measurement.internal.dw r8 = r7.mo18276C_()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.measurement.internal.dy r8 = r8.m19016x()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.String r9 = "Main event not found"
            r8.m19014a(r9)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r1 == 0) goto L_0x0036
            r1.close()
        L_0x0036:
            return r0
        L_0x0037:
            byte[] r2 = r1.getBlob(r4)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            long r3 = r1.getLong(r6)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c$a r4 = com.google.android.gms.internal.measurement.zzbr.C3815c.m19678j()     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.fk r2 = com.google.android.gms.measurement.internal.C4108jp.m18540a(r4, r2)     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c$a r2 = (com.google.android.gms.internal.measurement.zzbr.C3815c.C3816a) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.fl r2 = r2.mo20484t()     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.ed r2 = (com.google.android.gms.internal.measurement.AbstractC3550ed) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c r2 = (com.google.android.gms.internal.measurement.zzbr.C3815c) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            android.util.Pair r8 = android.util.Pair.create(r2, r3)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r1 == 0) goto L_0x005e
            r1.close()
        L_0x005e:
            return r8
        L_0x005f:
            r2 = move-exception
            com.google.android.gms.measurement.internal.dw r3 = r7.mo18276C_()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.measurement.internal.dy r3 = r3.m19035I_()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.C3952dw.m19028a(r8)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            r3.m19011a(r4, r8, r9, r2)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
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
            com.google.android.gms.measurement.internal.dw r9 = r7.mo18276C_()     // Catch: all -> 0x0091
            com.google.android.gms.measurement.internal.dy r9 = r9.m19035I_()     // Catch: all -> 0x0091
            java.lang.String r2 = "Error selecting main event"
            r9.m19013a(r2, r8)     // Catch: all -> 0x0091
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3929d.m19118a(java.lang.String, java.lang.Long):android.util.Pair");
    }

    /* renamed from: a */
    public final boolean m19117a(String str, Long l, long j, zzbr.C3815c cVar) {
        mo18251j();
        m18607w();
        C3156aa.m21635a(cVar);
        C3156aa.m21633a(str);
        C3156aa.m21635a(l);
        byte[] ah = cVar.m20704ah();
        mo18276C_().m19016x().m19012a("Saving complex main event, appId, data size", mo18273F_().m19041a(str), Integer.valueOf(ah.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", ah);
        try {
            if (m19098e().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            mo18276C_().m19035I_().m19013a("Failed to insert complex main event (got -1). appId", C3952dw.m19028a(str));
            return false;
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19012a("Error storing complex main event. appId", C3952dw.m19028a(str), e);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m19124a(C4129l lVar, long j, boolean z) {
        mo18251j();
        m18607w();
        C3156aa.m21635a(lVar);
        C3156aa.m21633a(lVar.f23411a);
        zzbr.C3815c.C3816a b = zzbr.C3815c.m19678j().m19665b(lVar.f23414d);
        Iterator<String> it = lVar.f23415e.iterator();
        while (it.hasNext()) {
            String next = it.next();
            zzbr.C3819e.C3820a a = zzbr.C3819e.m19634h().m19626a(next);
            mo18511y_().m18535a(a, lVar.f23415e.m18244a(next));
            b.m19670a(a);
        }
        byte[] ah = ((zzbr.C3815c) ((AbstractC3550ed) b.mo20484t())).m20704ah();
        mo18276C_().m19016x().m19012a("Saving event, name, data size", mo18273F_().m19041a(lVar.f23412b), Integer.valueOf(ah.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(C1654b.f11264at, lVar.f23411a);
        contentValues.put("name", lVar.f23412b);
        contentValues.put("timestamp", Long.valueOf(lVar.f23413c));
        contentValues.put("metadata_fingerprint", Long.valueOf(j));
        contentValues.put("data", ah);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (m19098e().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            mo18276C_().m19035I_().m19013a("Failed to insert raw event (got -1). appId", C3952dw.m19028a(lVar.f23411a));
            return false;
        } catch (SQLiteException e) {
            mo18276C_().m19035I_().m19012a("Error storing raw event. appId", C3952dw.m19028a(lVar.f23411a), e);
            return false;
        }
    }

    /* renamed from: y */
    private final boolean m19073y() {
        return mo18272G_().getDatabasePath("google_app_measurement.db").exists();
    }
}
