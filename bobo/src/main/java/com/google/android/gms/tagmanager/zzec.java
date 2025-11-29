package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.zzd;
import com.google.android.gms.common.util.zzh;
import com.slzhibo.library.utils.DateUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* access modifiers changed from: package-private */
public final class zzec implements zzcc {
    private static final String zzdug = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time");
    private final Context mContext;
    private zzd zzata;
    private final zzee zzkhb;
    private volatile zzbe zzkhc;
    private final zzcd zzkhd;
    private final String zzkhe;
    private long zzkhf;
    private final int zzkhg;

    zzec(zzcd zzcd, Context context) {
        this(zzcd, context, "gtm_urls.db", 2000);
    }

    private zzec(zzcd zzcd, Context context, String str, int i) {
        this.mContext = context.getApplicationContext();
        this.zzkhe = str;
        this.zzkhd = zzcd;
        this.zzata = zzh.zzamg();
        this.zzkhb = new zzee(this, this.mContext, this.zzkhe);
        this.zzkhc = new zzfv(this.mContext, new zzed(this));
        this.zzkhf = 0;
        this.zzkhg = 2000;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        if (0 == 0) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002c, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r2 != null) goto L_0x001e;
     */
    private final int zzbfl() {
        SQLiteDatabase zzlk = zzlk("Error opening database for getNumStoredHits.");
        int i = 0;
        if (zzlk == null) {
            return 0;
        }
        Cursor cursor = null;
        try {
            cursor = zzlk.rawQuery("SELECT COUNT(*) from gtm_hits", null);
            if (cursor.moveToFirst()) {
                i = (int) cursor.getLong(0);
            }
        } catch (SQLiteException unused) {
            zzdj.zzcu("Error getting numStoredHits");
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        if (r9 == null) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0033, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        if (r9 != null) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0025, code lost:
        r9.close();
     */
    private final int zzbfm() {
        SQLiteDatabase zzlk = zzlk("Error opening database for getNumStoredHits.");
        int i = 0;
        if (zzlk == null) {
            return 0;
        }
        Cursor cursor = null;
        try {
            cursor = zzlk.query("gtm_hits", new String[]{"hit_id", "hit_first_send_time"}, "hit_first_send_time=0", null, null, null, null);
            i = cursor.getCount();
        } catch (SQLiteException unused) {
            zzdj.zzcu("Error getting num untried hits");
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private final void zze(String[] strArr) {
        SQLiteDatabase zzlk;
        if (strArr != null && strArr.length != 0 && (zzlk = zzlk("Error opening database for deleteHits.")) != null) {
            boolean z = true;
            try {
                zzlk.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
                zzcd zzcd = this.zzkhd;
                if (zzbfl() != 0) {
                    z = false;
                }
                zzcd.zzbu(z);
            } catch (SQLiteException unused) {
                zzdj.zzcu("Error deleting hits");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004e, code lost:
        if (r2 != null) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0071, code lost:
        if (0 == 0) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0073, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        return r1;
     */
    private final List<String> zzep(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzdj.zzcu("Invalid maxHits specified. Skipping");
            return arrayList;
        }
        SQLiteDatabase zzlk = zzlk("Error opening database for peekHitIds.");
        if (zzlk == null) {
            return arrayList;
        }
        Cursor cursor = null;
        try {
            cursor = zzlk.query("gtm_hits", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
            if (cursor.moveToFirst()) {
                do {
                    arrayList.add(String.valueOf(cursor.getLong(0)));
                } while (cursor.moveToNext());
            }
        } catch (SQLiteException e) {
            String valueOf = String.valueOf(e.getMessage());
            zzdj.zzcu(valueOf.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(valueOf) : new String("Error in peekHits fetching hitIds: "));
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x013f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0140, code lost:
        r14 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0143, code lost:
        r0 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00fa A[Catch:{ all -> 0x0135 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ff A[Catch:{ all -> 0x0135 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0116 A[Catch:{ all -> 0x0135 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x013f A[ExcHandler: all (th java.lang.Throwable), Splitter:B:6:0x003a] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x015c A[Catch:{ all -> 0x016f }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0161 A[Catch:{ all -> 0x016f }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0172  */
    private final List<zzbx> zzeq(int i) {
        Cursor cursor;
        Throwable th;
        SQLiteException e;
        ArrayList arrayList;
        Throwable th2;
        ArrayList arrayList2;
        SQLiteException e2;
        int size;
        ArrayList arrayList3 = new ArrayList();
        SQLiteDatabase zzlk = zzlk("Error opening database for peekHits");
        if (zzlk == null) {
            return arrayList3;
        }
        try {
            int i2 = 0;
            Cursor query = zzlk.query("gtm_hits", new String[]{"hit_id", "hit_time", "hit_first_send_time"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(40));
            try {
                arrayList = new ArrayList();
                if (query.moveToFirst()) {
                    do {
                        try {
                            arrayList.add(new zzbx(query.getLong(0), query.getLong(1), query.getLong(2)));
                        } catch (SQLiteException e3) {
                            e = e3;
                            arrayList3 = arrayList;
                            cursor = query;
                            try {
                                String valueOf = String.valueOf(e.getMessage());
                                zzdj.zzcu(valueOf.length() == 0 ? "Error in peekHits fetching hitIds: ".concat(valueOf) : new String("Error in peekHits fetching hitIds: "));
                                if (cursor != null) {
                                }
                                return arrayList3;
                            } catch (Throwable th3) {
                                th = th3;
                                if (cursor != null) {
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = query;
                            if (cursor != null) {
                            }
                            throw th;
                        }
                    } while (query.moveToNext());
                }
                if (query != null) {
                    query.close();
                }
                try {
                    arrayList2 = arrayList;
                    try {
                        query = zzlk.query("gtm_hits", new String[]{"hit_id", "hit_url"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(40));
                    } catch (SQLiteException e4) {
                        e2 = e4;
                        query = query;
                        try {
                            String valueOf2 = String.valueOf(e2.getMessage());
                            zzdj.zzcu(valueOf2.length() != 0 ? "Error in peekHits fetching hit url: ".concat(valueOf2) : new String("Error in peekHits fetching hit url: "));
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = arrayList2;
                            size = arrayList5.size();
                            boolean z = false;
                            while (i2 < size) {
                            }
                            if (query != null) {
                            }
                            return arrayList4;
                        } catch (Throwable th5) {
                            th2 = th5;
                            if (query != null) {
                                query.close();
                            }
                            throw th2;
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        query = query;
                        if (query != null) {
                        }
                        throw th2;
                    }
                    try {
                        if (query.moveToFirst()) {
                            int i3 = 0;
                            do {
                                if (((SQLiteCursor) query).getWindow().getNumRows() > 0) {
                                    ((zzbx) arrayList2.get(i3)).zzlp(query.getString(1));
                                } else {
                                    zzdj.zzcu(String.format("HitString for hitId %d too large.  Hit will be deleted.", Long.valueOf(((zzbx) arrayList2.get(i3)).zzbey())));
                                }
                                i3++;
                            } while (query.moveToNext());
                        }
                        if (query != null) {
                            query.close();
                        }
                        return arrayList2;
                    } catch (SQLiteException e5) {
                        e2 = e5;
                        String valueOf22 = String.valueOf(e2.getMessage());
                        zzdj.zzcu(valueOf22.length() != 0 ? "Error in peekHits fetching hit url: ".concat(valueOf22) : new String("Error in peekHits fetching hit url: "));
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = arrayList2;
                        size = arrayList52.size();
                        boolean z2 = false;
                        while (i2 < size) {
                            Object obj = arrayList52.get(i2);
                            i2++;
                            zzbx zzbx = (zzbx) obj;
                            if (TextUtils.isEmpty(zzbx.zzbfa())) {
                                if (z2) {
                                    break;
                                }
                                z2 = true;
                            }
                            arrayList42.add(zzbx);
                        }
                        if (query != null) {
                            query.close();
                        }
                        return arrayList42;
                    }
                } catch (SQLiteException e6) {
                    e2 = e6;
                    arrayList2 = arrayList;
                    String valueOf222 = String.valueOf(e2.getMessage());
                    zzdj.zzcu(valueOf222.length() != 0 ? "Error in peekHits fetching hit url: ".concat(valueOf222) : new String("Error in peekHits fetching hit url: "));
                    ArrayList arrayList422 = new ArrayList();
                    ArrayList arrayList522 = arrayList2;
                    size = arrayList522.size();
                    boolean z22 = false;
                    while (i2 < size) {
                    }
                    if (query != null) {
                    }
                    return arrayList422;
                } catch (Throwable th7) {
                    th2 = th7;
                    if (query != null) {
                    }
                    throw th2;
                }
            } catch (SQLiteException e7) {
                e = e7;
                arrayList3 = arrayList;
                cursor = query;
                String valueOf3 = String.valueOf(e.getMessage());
                zzdj.zzcu(valueOf3.length() == 0 ? "Error in peekHits fetching hitIds: ".concat(valueOf3) : new String("Error in peekHits fetching hitIds: "));
                if (cursor != null) {
                }
                return arrayList3;
            } catch (Throwable th8) {
            }
        } catch (SQLiteException e8) {
            e = e8;
            cursor = null;
            String valueOf32 = String.valueOf(e.getMessage());
            zzdj.zzcu(valueOf32.length() == 0 ? "Error in peekHits fetching hitIds: ".concat(valueOf32) : new String("Error in peekHits fetching hitIds: "));
            if (cursor != null) {
                cursor.close();
            }
            return arrayList3;
        } catch (Throwable th9) {
            th = th9;
            cursor = null;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public final void zzh(long j, long j2) {
        SQLiteDatabase zzlk = zzlk("Error opening database for getNumStoredHits.");
        if (zzlk != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_first_send_time", Long.valueOf(j2));
            try {
                zzlk.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
            } catch (SQLiteException unused) {
                StringBuilder sb = new StringBuilder(69);
                sb.append("Error setting HIT_FIRST_DISPATCH_TIME for hitId: ");
                sb.append(j);
                zzdj.zzcu(sb.toString());
                zzp(j);
            }
        }
    }

    private final SQLiteDatabase zzlk(String str) {
        try {
            return this.zzkhb.getWritableDatabase();
        } catch (SQLiteException unused) {
            zzdj.zzcu(str);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final void zzp(long j) {
        zze(new String[]{String.valueOf(j)});
    }

    @Override // com.google.android.gms.tagmanager.zzcc
    public final void dispatch() {
        zzdj.v("GTM Dispatch running...");
        if (this.zzkhc.zzbeq()) {
            List<zzbx> zzeq = zzeq(40);
            if (zzeq.isEmpty()) {
                zzdj.v("...nothing to dispatch");
                this.zzkhd.zzbu(true);
                return;
            }
            this.zzkhc.zzal(zzeq);
            if (zzbfm() > 0) {
                zzfo.zzbgg().dispatch();
            }
        }
    }

    @Override // com.google.android.gms.tagmanager.zzcc
    public final void zzb(long j, String str) {
        long currentTimeMillis = this.zzata.currentTimeMillis();
        if (currentTimeMillis > this.zzkhf + DateUtils.ONE_DAY_MILLIONS) {
            this.zzkhf = currentTimeMillis;
            SQLiteDatabase zzlk = zzlk("Error opening database for deleteStaleHits.");
            if (zzlk != null) {
                zzlk.delete("gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzata.currentTimeMillis() - 2592000000L)});
                this.zzkhd.zzbu(zzbfl() == 0);
            }
        }
        int zzbfl = (zzbfl() - this.zzkhg) + 1;
        if (zzbfl > 0) {
            List<String> zzep = zzep(zzbfl);
            int size = zzep.size();
            StringBuilder sb = new StringBuilder(51);
            sb.append("Store full, deleting ");
            sb.append(size);
            sb.append(" hits to make room.");
            zzdj.v(sb.toString());
            zze((String[]) zzep.toArray(new String[0]));
        }
        SQLiteDatabase zzlk2 = zzlk("Error opening database for putHit");
        if (zzlk2 != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_time", Long.valueOf(j));
            contentValues.put("hit_url", str);
            contentValues.put("hit_first_send_time", (Integer) 0);
            try {
                zzlk2.insert("gtm_hits", null, contentValues);
                this.zzkhd.zzbu(false);
            } catch (SQLiteException unused) {
                zzdj.zzcu("Error storing hit");
            }
        }
    }
}
