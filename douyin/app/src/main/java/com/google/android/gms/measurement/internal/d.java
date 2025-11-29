package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.alipay.sdk.app.c.b;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.measurement.a.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.scheduling.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class d extends h9 {
    private static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};
    private static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final d9 e = new d9(l());

    /* renamed from: d  reason: collision with root package name */
    private final e f6453d = new e(this, f(), "google_app_measurement.db");

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(l9 l9Var) {
        super(l9Var);
    }

    private final boolean Q() {
        return f().getDatabasePath("google_app_measurement.db").exists();
    }

    @WorkerThread
    private final long a(String str, String[] strArr, long j2) {
        Cursor cursor = null;
        try {
            try {
                cursor = x().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return j2;
            } catch (SQLiteException e) {
                b().u().a("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @WorkerThread
    private final long b(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                cursor = x().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                b().u().a("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @WorkerThread
    public final void A() {
        t();
        x().beginTransaction();
    }

    @WorkerThread
    public final void B() {
        t();
        x().endTransaction();
    }

    public final boolean C() {
        return b("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void D() {
        int delete;
        g();
        t();
        if (Q()) {
            long a2 = k().h.a();
            long a3 = l().a();
            if (Math.abs(a3 - a2) > o.F.a(null).longValue()) {
                k().h.a(a3);
                g();
                t();
                if (Q() && (delete = x().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(l().b()), String.valueOf(ga.y())})) > 0) {
                    b().C().a("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
                }
            }
        }
    }

    @WorkerThread
    public final long E() {
        return a("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    @WorkerThread
    public final long F() {
        return a("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    public final boolean G() {
        return b("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public final boolean H() {
        return b("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.t9 c(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            r8 = r20
            com.google.android.gms.common.internal.a0.b(r19)
            com.google.android.gms.common.internal.a0.b(r20)
            r18.g()
            r18.t()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r18.x()     // Catch: all -> 0x007e, SQLiteException -> 0x0083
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
            java.lang.Object r7 = r11.a(r10, r2)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            java.lang.String r3 = r10.getString(r0)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            com.google.android.gms.measurement.internal.t9 r0 = new com.google.android.gms.measurement.internal.t9     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            r1 = r0
            r2 = r19
            r4 = r20
            r1.<init>(r2, r3, r4, r5, r7)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            boolean r1 = r10.moveToNext()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            if (r1 == 0) goto L_0x006e
            com.google.android.gms.measurement.internal.w3 r1 = r18.b()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            com.google.android.gms.measurement.internal.y3 r1 = r1.u()     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            java.lang.String r2 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.w3.a(r19)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
            r1.a(r2, r3)     // Catch: SQLiteException -> 0x0074, all -> 0x00a6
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
            com.google.android.gms.measurement.internal.w3 r1 = r18.b()     // Catch: all -> 0x00a6
            com.google.android.gms.measurement.internal.y3 r1 = r1.u()     // Catch: all -> 0x00a6
            java.lang.String r2 = "Error querying user property. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.w3.a(r19)     // Catch: all -> 0x00a6
            com.google.android.gms.measurement.internal.u3 r4 = r18.i()     // Catch: all -> 0x00a6
            java.lang.String r4 = r4.c(r8)     // Catch: all -> 0x00a6
            r1.a(r2, r3, r4, r0)     // Catch: all -> 0x00a6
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.c(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.t9");
    }

    @WorkerThread
    public final zzv d(String str, String str2) {
        Cursor cursor;
        Throwable th;
        SQLiteException e;
        a0.b(str);
        a0.b(str2);
        g();
        t();
        try {
            try {
                cursor = x().query("conditional_properties", new String[]{"origin", "value", a.C0232a.n, a.C0232a.f6412d, a.C0232a.e, "timed_out_event", a.C0232a.m, "triggered_event", a.C0232a.o, a.C0232a.j, "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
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
                    Object a2 = a(cursor, 1);
                    zzv zzvVar = new zzv(str, string, new zzkj(str2, cursor.getLong(8), a2, string), cursor.getLong(6), cursor.getInt(2) != 0, cursor.getString(3), (zzan) o().a(cursor.getBlob(5), zzan.CREATOR), cursor.getLong(4), (zzan) o().a(cursor.getBlob(7), zzan.CREATOR), cursor.getLong(9), (zzan) o().a(cursor.getBlob(10), zzan.CREATOR));
                    if (cursor.moveToNext()) {
                        b().u().a("Got multiple records for conditional property, expected one", w3.a(str), i().c(str2));
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    return zzvVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    b().u().a("Error querying conditional property", w3.a(str), i().c(str2), e);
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
    public final int e(String str, String str2) {
        a0.b(str);
        a0.b(str2);
        g();
        t();
        try {
            return x().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            b().u().a("Error deleting conditional property", w3.a(str), i().c(str2), e);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.b>> f(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.t()
            r12.g()
            com.google.android.gms.common.internal.a0.b(r13)
            com.google.android.gms.common.internal.a0.b(r14)
            b.b.a r0 = new b.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.x()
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
            com.google.android.gms.internal.measurement.zzbj$b$a r2 = com.google.android.gms.internal.measurement.zzbj.b.z()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.k5 r1 = com.google.android.gms.measurement.internal.p9.a(r2, r1)     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$b$a r1 = (com.google.android.gms.internal.measurement.zzbj.b.a) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.l5 r1 = r1.u()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.d4 r1 = (com.google.android.gms.internal.measurement.d4) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$b r1 = (com.google.android.gms.internal.measurement.zzbj.b) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.w3 r2 = r12.b()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.measurement.internal.y3 r2 = r2.u()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.String r3 = "Failed to merge filter. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.w3.a(r13)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r2.a(r3, r4, r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.w3 r1 = r12.b()     // Catch: all -> 0x00b4
            com.google.android.gms.measurement.internal.y3 r1 = r1.u()     // Catch: all -> 0x00b4
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.w3.a(r13)     // Catch: all -> 0x00b4
            r1.a(r2, r13, r0)     // Catch: all -> 0x00b4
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.f(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.d>> g(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.t()
            r12.g()
            com.google.android.gms.common.internal.a0.b(r13)
            com.google.android.gms.common.internal.a0.b(r14)
            b.b.a r0 = new b.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.x()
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
            com.google.android.gms.internal.measurement.zzbj$d$a r2 = com.google.android.gms.internal.measurement.zzbj.d.w()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.k5 r1 = com.google.android.gms.measurement.internal.p9.a(r2, r1)     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$d$a r1 = (com.google.android.gms.internal.measurement.zzbj.d.a) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.l5 r1 = r1.u()     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.d4 r1 = (com.google.android.gms.internal.measurement.d4) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.internal.measurement.zzbj$d r1 = (com.google.android.gms.internal.measurement.zzbj.d) r1     // Catch: IOException -> 0x0078, SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.w3 r2 = r12.b()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            com.google.android.gms.measurement.internal.y3 r2 = r2.u()     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            java.lang.String r3 = "Failed to merge filter"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.w3.a(r13)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
            r2.a(r3, r4, r1)     // Catch: SQLiteException -> 0x0096, all -> 0x00b4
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
            com.google.android.gms.measurement.internal.w3 r1 = r12.b()     // Catch: all -> 0x00b4
            com.google.android.gms.measurement.internal.y3 r1 = r1.u()     // Catch: all -> 0x00b4
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.w3.a(r13)     // Catch: all -> 0x00b4
            r1.a(r2, r13, r0)     // Catch: all -> 0x00b4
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.g(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting
    @WorkerThread
    public final long h(String str, String str2) {
        Throwable th;
        long j2;
        SQLiteException e;
        ContentValues contentValues;
        a0.b(str);
        a0.b(str2);
        g();
        t();
        SQLiteDatabase x = x();
        x.beginTransaction();
        try {
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 32);
            sb.append("select ");
            sb.append(str2);
            sb.append(" from app2 where app_id=?");
            try {
                try {
                    j2 = a(sb.toString(), new String[]{str}, -1L);
                    if (j2 == -1) {
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put(b.D0, str);
                        contentValues2.put("first_open_count", (Integer) 0);
                        contentValues2.put("previous_install_count", (Integer) 0);
                        if (x.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                            b().u().a("Failed to insert column (got -1). appId", w3.a(str), str2);
                            x.endTransaction();
                            return -1L;
                        }
                        j2 = 0;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    j2 = 0;
                    b().u().a("Error inserting column. appId", w3.a(str), str2, e);
                    x.endTransaction();
                    return j2;
                }
                try {
                    contentValues = new ContentValues();
                    contentValues.put(b.D0, str);
                    contentValues.put(str2, Long.valueOf(1 + j2));
                } catch (SQLiteException e3) {
                    e = e3;
                    b().u().a("Error inserting column. appId", w3.a(str), str2, e);
                    x.endTransaction();
                    return j2;
                }
            } catch (Throwable th2) {
                th = th2;
                x.endTransaction();
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
        } catch (Throwable th3) {
            th = th3;
        }
        if (x.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
            b().u().a("Failed to update column (got 0). appId", w3.a(str), str2);
            x.endTransaction();
            return -1L;
        }
        x.setTransactionSuccessful();
        x.endTransaction();
        return j2;
    }

    @Override // com.google.android.gms.measurement.internal.h9
    protected final boolean v() {
        return false;
    }

    @WorkerThread
    public final void w() {
        t();
        x().setTransactionSuccessful();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    @WorkerThread
    public final SQLiteDatabase x() {
        g();
        try {
            return this.f6453d.getWritableDatabase();
        } catch (SQLiteException e) {
            b().x().a("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String y() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.x()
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
            com.google.android.gms.measurement.internal.w3 r3 = r6.b()     // Catch: all -> 0x003e
            com.google.android.gms.measurement.internal.y3 r3 = r3.u()     // Catch: all -> 0x003e
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.a(r4, r2)     // Catch: all -> 0x003e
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.y():java.lang.String");
    }

    public final long z() {
        Cursor cursor = null;
        try {
            try {
                cursor = x().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return -1L;
                }
                long j2 = cursor.getLong(0);
                if (cursor != null) {
                    cursor.close();
                }
                return j2;
            } catch (SQLiteException e) {
                b().u().a("Error querying raw events", e);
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

    /* JADX WARN: Removed duplicated region for block: B:62:0x015b  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.k a(java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.a(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.k");
    }

    @WorkerThread
    public final void b(String str, String str2) {
        a0.b(str);
        a0.b(str2);
        g();
        t();
        try {
            b().C().a("Deleted user attribute rows", Integer.valueOf(x().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2})));
        } catch (SQLiteException e) {
            b().u().a("Error deleting user attribute. appId", w3.a(str), i().c(str2), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> e(java.lang.String r8) {
        /*
            r7 = this;
            r7.t()
            r7.g()
            com.google.android.gms.common.internal.a0.b(r8)
            b.b.a r0 = new b.b.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r7.x()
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
            com.google.android.gms.measurement.internal.w3 r3 = r7.b()     // Catch: all -> 0x0083
            com.google.android.gms.measurement.internal.y3 r3 = r3.u()     // Catch: all -> 0x0083
            java.lang.String r4 = "Database error querying scoped filters. appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.w3.a(r8)     // Catch: all -> 0x0083
            r3.a(r4, r8, r0)     // Catch: all -> 0x0083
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.e(java.lang.String):java.util.Map");
    }

    @WorkerThread
    public final List<zzv> b(String str, String str2, String str3) {
        a0.b(str);
        g();
        t();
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
        return a(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final long c(String str) {
        a0.b(str);
        g();
        t();
        try {
            return x().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, m().b(str, o.w))))});
        } catch (SQLiteException e) {
            b().u().a("Error deleting over the limit events. appId", w3.a(str), e);
            return 0L;
        }
    }

    public final long g(String str) {
        a0.b(str);
        return a("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, com.google.android.gms.internal.measurement.zzbr.h> f(java.lang.String r12) {
        /*
            r11 = this;
            r11.t()
            r11.g()
            com.google.android.gms.common.internal.a0.b(r12)
            android.database.sqlite.SQLiteDatabase r0 = r11.x()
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
            b.b.a r1 = new b.b.a     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r1.<init>()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
        L_0x0038:
            int r2 = r0.getInt(r10)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            byte[] r3 = r0.getBlob(r9)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h$a r4 = com.google.android.gms.internal.measurement.zzbr.h.w()     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.k5 r3 = com.google.android.gms.measurement.internal.p9.a(r4, r3)     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h$a r3 = (com.google.android.gms.internal.measurement.zzbr.h.a) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.l5 r3 = r3.u()     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.d4 r3 = (com.google.android.gms.internal.measurement.d4) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.internal.measurement.zzbr$h r3 = (com.google.android.gms.internal.measurement.zzbr.h) r3     // Catch: IOException -> 0x005a, SQLiteException -> 0x007c, all -> 0x009a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r1.put(r2, r3)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            goto L_0x0070
        L_0x005a:
            r3 = move-exception
            com.google.android.gms.measurement.internal.w3 r4 = r11.b()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            com.google.android.gms.measurement.internal.y3 r4 = r4.u()     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            java.lang.String r5 = "Failed to merge filter results. appId, audienceId, error"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.w3.a(r12)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
            r4.a(r5, r6, r2, r3)     // Catch: SQLiteException -> 0x007c, all -> 0x009a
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
            com.google.android.gms.measurement.internal.w3 r2 = r11.b()     // Catch: all -> 0x009a
            com.google.android.gms.measurement.internal.y3 r2 = r2.u()     // Catch: all -> 0x009a
            java.lang.String r3 = "Database error querying filter results. appId"
            java.lang.Object r12 = com.google.android.gms.measurement.internal.w3.a(r12)     // Catch: all -> 0x009a
            r2.a(r3, r12, r1)     // Catch: all -> 0x009a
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.f(java.lang.String):java.util.Map");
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.e5 b(java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.b(java.lang.String):com.google.android.gms.measurement.internal.e5");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] d(java.lang.String r11) {
        /*
            r10 = this;
            com.google.android.gms.common.internal.a0.b(r11)
            r10.g()
            r10.t()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r10.x()     // Catch: all -> 0x0054, SQLiteException -> 0x0057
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
            com.google.android.gms.measurement.internal.w3 r3 = r10.b()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            com.google.android.gms.measurement.internal.y3 r3 = r3.u()     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            java.lang.String r4 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.w3.a(r11)     // Catch: SQLiteException -> 0x0052, all -> 0x0070
            r3.a(r4, r5)     // Catch: SQLiteException -> 0x0052, all -> 0x0070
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
            com.google.android.gms.measurement.internal.w3 r3 = r10.b()     // Catch: all -> 0x0070
            com.google.android.gms.measurement.internal.y3 r3 = r3.u()     // Catch: all -> 0x0070
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.measurement.internal.w3.a(r11)     // Catch: all -> 0x0070
            r3.a(r4, r11, r2)     // Catch: all -> 0x0070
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.d(java.lang.String):byte[]");
    }

    private final boolean c(String str, List<Integer> list) {
        a0.b(str);
        t();
        g();
        SQLiteDatabase x = x();
        try {
            long b2 = b("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, m().b(str, o.M)));
            if (b2 <= max) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Integer num = list.get(i2);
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
            return x.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(max)}) > 0;
        } catch (SQLiteException e) {
            b().u().a("Database error querying filters. appId", w3.a(str), e);
            return false;
        }
    }

    @WorkerThread
    public final void a(k kVar) {
        a0.a(kVar);
        g();
        t();
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, kVar.f6525a);
        contentValues.put("name", kVar.f6526b);
        contentValues.put("lifetime_count", Long.valueOf(kVar.f6527c));
        contentValues.put("current_bundle_count", Long.valueOf(kVar.f6528d));
        contentValues.put("last_fire_timestamp", Long.valueOf(kVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(kVar.g));
        contentValues.put("last_bundled_day", kVar.h);
        contentValues.put("last_sampled_complex_event_id", kVar.i);
        contentValues.put("last_sampling_rate", kVar.j);
        if (m().e(kVar.f6525a, o.x0)) {
            contentValues.put("current_session_count", Long.valueOf(kVar.e));
        }
        Boolean bool = kVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (x().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                b().u().a("Failed to insert/update event aggregates (got -1). appId", w3.a(kVar.f6525a));
            }
        } catch (SQLiteException e) {
            b().u().a("Error storing event aggregates. appId", w3.a(kVar.f6525a), e);
        }
    }

    @WorkerThread
    public final boolean a(t9 t9Var) {
        a0.a(t9Var);
        g();
        t();
        if (c(t9Var.f6645a, t9Var.f6647c) == null) {
            if (s9.e(t9Var.f6647c)) {
                if (b("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{t9Var.f6645a}) >= 25) {
                    return false;
                }
            } else if (m().e(t9Var.f6645a, o.k0)) {
                if (!"_npa".equals(t9Var.f6647c) && b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{t9Var.f6645a, t9Var.f6646b}) >= 25) {
                    return false;
                }
            } else if (b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{t9Var.f6645a, t9Var.f6646b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, t9Var.f6645a);
        contentValues.put("origin", t9Var.f6646b);
        contentValues.put("name", t9Var.f6647c);
        contentValues.put("set_timestamp", Long.valueOf(t9Var.f6648d));
        a(contentValues, "value", t9Var.e);
        try {
            if (x().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                b().u().a("Failed to insert/update user property (got -1). appId", w3.a(t9Var.f6645a));
            }
        } catch (SQLiteException e) {
            b().u().a("Error storing user property. appId", w3.a(t9Var.f6645a), e);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> b(java.lang.String r13, java.util.List<java.lang.String> r14) {
        /*
            r12 = this;
            r12.t()
            r12.g()
            com.google.android.gms.common.internal.a0.b(r13)
            com.google.android.gms.common.internal.a0.a(r14)
            b.b.a r0 = new b.b.a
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
            android.database.sqlite.SQLiteDatabase r4 = r12.x()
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
            com.google.android.gms.measurement.internal.w3 r2 = r12.b()     // Catch: all -> 0x00c7
            com.google.android.gms.measurement.internal.y3 r2 = r2.u()     // Catch: all -> 0x00c7
            java.lang.String r3 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.w3.a(r13)     // Catch: all -> 0x00c7
            r2.a(r3, r13, r0)     // Catch: all -> 0x00c7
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.b(java.lang.String, java.util.List):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.t9> a(java.lang.String r14) {
        /*
            r13 = this;
            com.google.android.gms.common.internal.a0.b(r14)
            r13.g()
            r13.t()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r13.x()     // Catch: all -> 0x0082, SQLiteException -> 0x0085
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: all -> 0x0082, SQLiteException -> 0x0085
            java.lang.String r5 = "app_id=?"
            r11 = 1
            java.lang.String[] r6 = new java.lang.String[r11]     // Catch: all -> 0x0082, SQLiteException -> 0x0085
            r12 = 0
            r6[r12] = r14     // Catch: all -> 0x0082, SQLiteException -> 0x0085
            r7 = 0
            r8 = 0
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0082, SQLiteException -> 0x0085
            boolean r3 = r2.moveToFirst()     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            if (r3 != 0) goto L_0x003f
            if (r2 == 0) goto L_0x003e
            r2.close()
        L_0x003e:
            return r0
        L_0x003f:
            java.lang.String r7 = r2.getString(r12)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            java.lang.String r3 = r2.getString(r11)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            if (r3 != 0) goto L_0x004b
            java.lang.String r3 = ""
        L_0x004b:
            r6 = r3
            r3 = 2
            long r8 = r2.getLong(r3)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            r3 = 3
            java.lang.Object r10 = r13.a(r2, r3)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            if (r10 != 0) goto L_0x006a
            com.google.android.gms.measurement.internal.w3 r3 = r13.b()     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            com.google.android.gms.measurement.internal.y3 r3 = r3.u()     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            java.lang.String r4 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.w3.a(r14)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            r3.a(r4, r5)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            goto L_0x0074
        L_0x006a:
            com.google.android.gms.measurement.internal.t9 r3 = new com.google.android.gms.measurement.internal.t9     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            r4 = r3
            r5 = r14
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            r0.add(r3)     // Catch: SQLiteException -> 0x0080, all -> 0x009e
        L_0x0074:
            boolean r3 = r2.moveToNext()     // Catch: SQLiteException -> 0x0080, all -> 0x009e
            if (r3 != 0) goto L_0x003f
            if (r2 == 0) goto L_0x007f
            r2.close()
        L_0x007f:
            return r0
        L_0x0080:
            r0 = move-exception
            goto L_0x0087
        L_0x0082:
            r14 = move-exception
            r2 = r1
            goto L_0x009f
        L_0x0085:
            r0 = move-exception
            r2 = r1
        L_0x0087:
            com.google.android.gms.measurement.internal.w3 r3 = r13.b()     // Catch: all -> 0x009e
            com.google.android.gms.measurement.internal.y3 r3 = r3.u()     // Catch: all -> 0x009e
            java.lang.String r4 = "Error querying user properties. appId"
            java.lang.Object r14 = com.google.android.gms.measurement.internal.w3.a(r14)     // Catch: all -> 0x009e
            r3.a(r4, r14, r0)     // Catch: all -> 0x009e
            if (r2 == 0) goto L_0x009d
            r2.close()
        L_0x009d:
            return r1
        L_0x009e:
            r14 = move-exception
        L_0x009f:
            if (r2 == 0) goto L_0x00a4
            r2.close()
        L_0x00a4:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.a(java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0090, code lost:
        b().u().a("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.t9> a(java.lang.String r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.a(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    @WorkerThread
    public final boolean a(zzv zzvVar) {
        a0.a(zzvVar);
        g();
        t();
        if (c(zzvVar.o0, zzvVar.q0.p0) == null && b("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzvVar.o0}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, zzvVar.o0);
        contentValues.put("origin", zzvVar.p0);
        contentValues.put("name", zzvVar.q0.p0);
        a(contentValues, "value", zzvVar.q0.zza());
        contentValues.put(a.C0232a.n, Boolean.valueOf(zzvVar.s0));
        contentValues.put(a.C0232a.f6412d, zzvVar.t0);
        contentValues.put(a.C0232a.e, Long.valueOf(zzvVar.v0));
        j();
        contentValues.put("timed_out_event", s9.a((Parcelable) zzvVar.u0));
        contentValues.put(a.C0232a.m, Long.valueOf(zzvVar.r0));
        j();
        contentValues.put("triggered_event", s9.a((Parcelable) zzvVar.w0));
        contentValues.put(a.C0232a.o, Long.valueOf(zzvVar.q0.q0));
        contentValues.put(a.C0232a.j, Long.valueOf(zzvVar.x0));
        j();
        contentValues.put("expired_event", s9.a((Parcelable) zzvVar.y0));
        try {
            if (x().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                b().u().a("Failed to insert/update conditional user property (got -1)", w3.a(zzvVar.o0));
            }
        } catch (SQLiteException e) {
            b().u().a("Error storing conditional user property", w3.a(zzvVar.o0), e);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
        b().u().a("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzv> a(java.lang.String r25, java.lang.String[] r26) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.a(java.lang.String, java.lang.String[]):java.util.List");
    }

    @WorkerThread
    public final void a(e5 e5Var) {
        a0.a(e5Var);
        g();
        t();
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, e5Var.l());
        contentValues.put("app_instance_id", e5Var.m());
        contentValues.put("gmp_app_id", e5Var.n());
        contentValues.put("resettable_device_id_hash", e5Var.q());
        contentValues.put("last_bundle_index", Long.valueOf(e5Var.B()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(e5Var.s()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(e5Var.t()));
        contentValues.put("app_version", e5Var.u());
        contentValues.put("app_store", e5Var.w());
        contentValues.put("gmp_version", Long.valueOf(e5Var.x()));
        contentValues.put("dev_cert_hash", Long.valueOf(e5Var.y()));
        contentValues.put("measurement_enabled", Boolean.valueOf(e5Var.A()));
        contentValues.put("day", Long.valueOf(e5Var.F()));
        contentValues.put("daily_public_events_count", Long.valueOf(e5Var.G()));
        contentValues.put("daily_events_count", Long.valueOf(e5Var.H()));
        contentValues.put("daily_conversions_count", Long.valueOf(e5Var.I()));
        contentValues.put("config_fetched_time", Long.valueOf(e5Var.C()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(e5Var.D()));
        contentValues.put("app_version_int", Long.valueOf(e5Var.v()));
        contentValues.put("firebase_instance_id", e5Var.r());
        contentValues.put("daily_error_events_count", Long.valueOf(e5Var.c()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(e5Var.b()));
        contentValues.put("health_monitor_sample", e5Var.d());
        contentValues.put("android_id", Long.valueOf(e5Var.f()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(e5Var.g()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(e5Var.h()));
        contentValues.put("admob_app_id", e5Var.o());
        contentValues.put("dynamite_version", Long.valueOf(e5Var.z()));
        if (e5Var.j() != null) {
            if (e5Var.j().size() == 0) {
                b().x().a("Safelisted events should not be an empty list. appId", e5Var.l());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", e5Var.j()));
            }
        }
        if (w9.a() && m().e(e5Var.l(), o.N0)) {
            contentValues.put("ga_app_id", e5Var.p());
        }
        try {
            SQLiteDatabase x = x();
            if (x.update("apps", contentValues, "app_id = ?", new String[]{e5Var.l()}) == 0 && x.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                b().u().a("Failed to insert/update app (got -1). appId", w3.a(e5Var.l()));
            }
        } catch (SQLiteException e) {
            b().u().a("Error storing app. appId", w3.a(e5Var.l()), e);
        }
    }

    @WorkerThread
    public final c a(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        a0.b(str);
        g();
        t();
        String[] strArr = {str};
        c cVar = new c();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase x = x();
                Cursor query = x.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    b().x().a("Not updating daily counts, app is not known. appId", w3.a(str));
                    if (query != null) {
                        query.close();
                    }
                    return cVar;
                }
                if (query.getLong(0) == j2) {
                    cVar.f6442b = query.getLong(1);
                    cVar.f6441a = query.getLong(2);
                    cVar.f6443c = query.getLong(3);
                    cVar.f6444d = query.getLong(4);
                    cVar.e = query.getLong(5);
                }
                if (z) {
                    cVar.f6442b++;
                }
                if (z2) {
                    cVar.f6441a++;
                }
                if (z3) {
                    cVar.f6443c++;
                }
                if (z4) {
                    cVar.f6444d++;
                }
                if (z5) {
                    cVar.e++;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(cVar.f6441a));
                contentValues.put("daily_events_count", Long.valueOf(cVar.f6442b));
                contentValues.put("daily_conversions_count", Long.valueOf(cVar.f6443c));
                contentValues.put("daily_error_events_count", Long.valueOf(cVar.f6444d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(cVar.e));
                x.update("apps", contentValues, "app_id=?", strArr);
                if (query != null) {
                    query.close();
                }
                return cVar;
            } catch (SQLiteException e) {
                b().u().a("Error updating daily counts. appId", w3.a(str), e);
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

    @WorkerThread
    public final boolean a(zzbr.g gVar, boolean z) {
        g();
        t();
        a0.a(gVar);
        a0.b(gVar.n0());
        a0.b(gVar.c0());
        D();
        long b2 = l().b();
        if (gVar.d0() < b2 - ga.y() || gVar.d0() > ga.y() + b2) {
            b().x().a("Storing bundle outside of the max uploading time span. appId, now, timestamp", w3.a(gVar.n0()), Long.valueOf(b2), Long.valueOf(gVar.d0()));
        }
        try {
            byte[] c2 = o().c(gVar.g());
            b().C().a("Saving bundle, size", Integer.valueOf(c2.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put(b.D0, gVar.n0());
            contentValues.put("bundle_end_timestamp", Long.valueOf(gVar.d0()));
            contentValues.put("data", c2);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (gVar.O()) {
                contentValues.put("retry_count", Integer.valueOf(gVar.Q()));
            }
            try {
                if (x().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                b().u().a("Failed to insert bundle (got -1). appId", w3.a(gVar.n0()));
                return false;
            } catch (SQLiteException e) {
                b().u().a("Error storing bundle. appId", w3.a(gVar.n0()), e);
                return false;
            }
        } catch (IOException e2) {
            b().u().a("Data loss. Failed to serialize bundle. appId", w3.a(gVar.n0()), e2);
            return false;
        }
    }

    @WorkerThread
    public final List<Pair<zzbr.g, Long>> a(String str, int i2, int i3) {
        byte[] b2;
        g();
        t();
        a0.a(i2 > 0);
        a0.a(i3 > 0);
        a0.b(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = x().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i2));
                if (!query.moveToFirst()) {
                    List<Pair<zzbr.g, Long>> emptyList = Collections.emptyList();
                    if (query != null) {
                        query.close();
                    }
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                do {
                    long j2 = query.getLong(0);
                    try {
                        b2 = o().b(query.getBlob(1));
                    } catch (IOException e) {
                        b().u().a("Failed to unzip queued bundle. appId", w3.a(str), e);
                    }
                    if (!arrayList.isEmpty() && b2.length + i4 > i3) {
                        break;
                    }
                    try {
                        zzbr.g.a aVar = (zzbr.g.a) p9.a(zzbr.g.q0(), b2);
                        if (!query.isNull(2)) {
                            aVar.i(query.getInt(2));
                        }
                        i4 += b2.length;
                        arrayList.add(Pair.create((zzbr.g) ((d4) aVar.u()), Long.valueOf(j2)));
                    } catch (IOException e2) {
                        b().u().a("Failed to merge queued bundle. appId", w3.a(str), e2);
                    }
                    if (!query.moveToNext()) {
                        break;
                    }
                } while (i4 <= i3);
                if (query != null) {
                    query.close();
                }
                return arrayList;
            } catch (SQLiteException e3) {
                b().u().a("Error querying bundles. appId", w3.a(str), e3);
                List<Pair<zzbr.g, Long>> emptyList2 = Collections.emptyList();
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
    @VisibleForTesting
    @WorkerThread
    public final void a(List<Long> list) {
        g();
        t();
        a0.a(list);
        a0.a(list.size());
        if (Q()) {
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
            if (b(sb3.toString(), (String[]) null) > 0) {
                b().x().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase x = x();
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + m.f10251c);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                x.execSQL(sb4.toString());
            } catch (SQLiteException e) {
                b().u().a("Error incrementing retry count. error", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void a(String str, List<zzbj.a> list) {
        boolean z;
        t();
        g();
        a0.b(str);
        a0.a(list);
        SQLiteDatabase x = x();
        x.beginTransaction();
        try {
            t();
            g();
            a0.b(str);
            SQLiteDatabase x2 = x();
            x2.delete("property_filters", "app_id=?", new String[]{str});
            x2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzbj.a aVar : list) {
                t();
                g();
                a0.b(str);
                a0.a(aVar);
                if (!aVar.zza()) {
                    b().x().a("Audience with no ID. appId", w3.a(str));
                } else {
                    int n = aVar.n();
                    Iterator<zzbj.b> it = aVar.q().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().zza()) {
                                b().x().a("Event filter with no ID. Audience definition ignored. appId, audienceId", w3.a(str), Integer.valueOf(n));
                                break;
                            }
                        } else {
                            Iterator<zzbj.d> it2 = aVar.o().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().zza()) {
                                        b().x().a("Property filter with no ID. Audience definition ignored. appId, audienceId", w3.a(str), Integer.valueOf(n));
                                        break;
                                    }
                                } else {
                                    Iterator<zzbj.b> it3 = aVar.q().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!a(str, n, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzbj.d> it4 = aVar.o().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!a(str, n, it4.next())) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        t();
                                        g();
                                        a0.b(str);
                                        SQLiteDatabase x3 = x();
                                        x3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(n)});
                                        x3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(n)});
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (zzbj.a aVar2 : list) {
                arrayList.add(aVar2.zza() ? Integer.valueOf(aVar2.n()) : null);
            }
            c(str, arrayList);
            x.setTransactionSuccessful();
        } finally {
            x.endTransaction();
        }
    }

    @WorkerThread
    private final boolean a(String str, int i2, zzbj.b bVar) {
        t();
        g();
        a0.b(str);
        a0.a(bVar);
        Integer num = null;
        if (TextUtils.isEmpty(bVar.o())) {
            y3 x = b().x();
            Object a2 = w3.a(str);
            Integer valueOf = Integer.valueOf(i2);
            if (bVar.zza()) {
                num = Integer.valueOf(bVar.n());
            }
            x.a("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", a2, valueOf, String.valueOf(num));
            return false;
        }
        byte[] g2 = bVar.g();
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", bVar.zza() ? Integer.valueOf(bVar.n()) : null);
        contentValues.put("event_name", bVar.o());
        if (m().e(str, o.w0)) {
            contentValues.put("session_scoped", bVar.x() ? Boolean.valueOf(bVar.y()) : null);
        }
        contentValues.put("data", g2);
        try {
            if (x().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            b().u().a("Failed to insert event filter (got -1). appId", w3.a(str));
            return true;
        } catch (SQLiteException e) {
            b().u().a("Error storing event filter. appId", w3.a(str), e);
            return false;
        }
    }

    @WorkerThread
    private final boolean a(String str, int i2, zzbj.d dVar) {
        t();
        g();
        a0.b(str);
        a0.a(dVar);
        Integer num = null;
        if (TextUtils.isEmpty(dVar.o())) {
            y3 x = b().x();
            Object a2 = w3.a(str);
            Integer valueOf = Integer.valueOf(i2);
            if (dVar.zza()) {
                num = Integer.valueOf(dVar.n());
            }
            x.a("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", a2, valueOf, String.valueOf(num));
            return false;
        }
        byte[] g2 = dVar.g();
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", dVar.zza() ? Integer.valueOf(dVar.n()) : null);
        contentValues.put("property_name", dVar.o());
        if (m().e(str, o.w0)) {
            contentValues.put("session_scoped", dVar.s() ? Boolean.valueOf(dVar.v()) : null);
        }
        contentValues.put("data", g2);
        try {
            if (x().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            b().u().a("Failed to insert property filter (got -1). appId", w3.a(str));
            return false;
        } catch (SQLiteException e) {
            b().u().a("Error storing property filter. appId", w3.a(str), e);
            return false;
        }
    }

    @WorkerThread
    private static void a(ContentValues contentValues, String str, Object obj) {
        a0.b(str);
        a0.a(obj);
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
    private final Object a(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            b().u().a("Loaded invalid null value from database");
            return null;
        } else if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        } else {
            if (type == 2) {
                return Double.valueOf(cursor.getDouble(i2));
            }
            if (type == 3) {
                return cursor.getString(i2);
            }
            if (type != 4) {
                b().u().a("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                return null;
            }
            b().u().a("Loaded invalid blob type value, ignoring it");
            return null;
        }
    }

    public final long a(zzbr.g gVar) throws IOException {
        g();
        t();
        a0.a(gVar);
        a0.b(gVar.n0());
        byte[] g2 = gVar.g();
        long a2 = o().a(g2);
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, gVar.n0());
        contentValues.put("metadata_fingerprint", Long.valueOf(a2));
        contentValues.put(com.google.android.exoplayer2.text.ttml.b.w, g2);
        try {
            x().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return a2;
        } catch (SQLiteException e) {
            b().u().a("Error storing raw event metadata. appId", w3.a(gVar.n0()), e);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Type inference failed for: r5v0, types: [long] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(long r5) {
        /*
            r4 = this;
            r4.g()
            r4.t()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.x()     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            r6 = 0
            r3[r6] = r5     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: all -> 0x0040, SQLiteException -> 0x0043
            boolean r1 = r5.moveToFirst()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            if (r1 != 0) goto L_0x0034
            com.google.android.gms.measurement.internal.w3 r6 = r4.b()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            com.google.android.gms.measurement.internal.y3 r6 = r6.C()     // Catch: SQLiteException -> 0x003e, all -> 0x0058
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.a(r1)     // Catch: SQLiteException -> 0x003e, all -> 0x0058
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
            com.google.android.gms.measurement.internal.w3 r1 = r4.b()     // Catch: all -> 0x0058
            com.google.android.gms.measurement.internal.y3 r1 = r1.u()     // Catch: all -> 0x0058
            java.lang.String r2 = "Error selecting expired configs"
            r1.a(r2, r6)     // Catch: all -> 0x0058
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.a(long):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair<com.google.android.gms.internal.measurement.zzbr.c, java.lang.Long> a(java.lang.String r8, java.lang.Long r9) {
        /*
            r7 = this;
            r7.g()
            r7.t()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.x()     // Catch: all -> 0x0079, SQLiteException -> 0x007c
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
            com.google.android.gms.measurement.internal.w3 r8 = r7.b()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.measurement.internal.y3 r8 = r8.C()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.String r9 = "Main event not found"
            r8.a(r9)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r1 == 0) goto L_0x0036
            r1.close()
        L_0x0036:
            return r0
        L_0x0037:
            byte[] r2 = r1.getBlob(r4)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            long r3 = r1.getLong(r6)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c$a r4 = com.google.android.gms.internal.measurement.zzbr.c.x()     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.k5 r2 = com.google.android.gms.measurement.internal.p9.a(r4, r2)     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c$a r2 = (com.google.android.gms.internal.measurement.zzbr.c.a) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.l5 r2 = r2.u()     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.d4 r2 = (com.google.android.gms.internal.measurement.d4) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.internal.measurement.zzbr$c r2 = (com.google.android.gms.internal.measurement.zzbr.c) r2     // Catch: IOException -> 0x005f, SQLiteException -> 0x0077, all -> 0x0091
            android.util.Pair r8 = android.util.Pair.create(r2, r3)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            if (r1 == 0) goto L_0x005e
            r1.close()
        L_0x005e:
            return r8
        L_0x005f:
            r2 = move-exception
            com.google.android.gms.measurement.internal.w3 r3 = r7.b()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            com.google.android.gms.measurement.internal.y3 r3 = r3.u()     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.w3.a(r8)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
            r3.a(r4, r8, r9, r2)     // Catch: SQLiteException -> 0x0077, all -> 0x0091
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
            com.google.android.gms.measurement.internal.w3 r9 = r7.b()     // Catch: all -> 0x0091
            com.google.android.gms.measurement.internal.y3 r9 = r9.u()     // Catch: all -> 0x0091
            java.lang.String r2 = "Error selecting main event"
            r9.a(r2, r8)     // Catch: all -> 0x0091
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d.a(java.lang.String, java.lang.Long):android.util.Pair");
    }

    public final boolean a(String str, Long l2, long j2, zzbr.c cVar) {
        g();
        t();
        a0.a(cVar);
        a0.b(str);
        a0.a(l2);
        byte[] g2 = cVar.g();
        b().C().a("Saving complex main event, appId, data size", i().a(str), Integer.valueOf(g2.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", g2);
        try {
            if (x().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            b().u().a("Failed to insert complex main event (got -1). appId", w3.a(str));
            return false;
        } catch (SQLiteException e) {
            b().u().a("Error storing complex main event. appId", w3.a(str), e);
            return false;
        }
    }

    public final boolean a(l lVar, long j2, boolean z) {
        g();
        t();
        a0.a(lVar);
        a0.b(lVar.f6539a);
        zzbr.c.a b2 = zzbr.c.x().b(lVar.e);
        Iterator<String> it = lVar.f.iterator();
        while (it.hasNext()) {
            String next = it.next();
            zzbr.e.a a2 = zzbr.e.v().a(next);
            o().a(a2, lVar.f.e(next));
            b2.a(a2);
        }
        byte[] g2 = ((zzbr.c) b2.u()).g();
        b().C().a("Saving event, name, data size", i().a(lVar.f6540b), Integer.valueOf(g2.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(b.D0, lVar.f6539a);
        contentValues.put("name", lVar.f6540b);
        contentValues.put("timestamp", Long.valueOf(lVar.f6542d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", g2);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (x().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            b().u().a("Failed to insert raw event (got -1). appId", w3.a(lVar.f6539a));
            return false;
        } catch (SQLiteException e) {
            b().u().a("Error storing raw event. appId", w3.a(lVar.f6539a), e);
            return false;
        }
    }
}
