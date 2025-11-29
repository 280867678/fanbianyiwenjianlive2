package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzco implements zzcs {

    /* renamed from: a */
    public static final Map<Uri, zzco> f20360a = new ArrayMap();

    /* renamed from: b */
    public static final String[] f20361b = {"key", "value"};

    /* renamed from: c */
    public final ContentResolver f20362c;

    /* renamed from: d */
    public final Uri f20363d;

    /* renamed from: g */
    public volatile Map<String, String> f20366g;

    /* renamed from: e */
    public final ContentObserver f20364e = new zzcq(this, null);

    /* renamed from: f */
    public final Object f20365f = new Object();

    /* renamed from: h */
    public final List<zzct> f20367h = new ArrayList();

    public zzco(ContentResolver contentResolver, Uri uri) {
        this.f20362c = contentResolver;
        this.f20363d = uri;
        contentResolver.registerContentObserver(uri, false, this.f20364e);
    }

    /* renamed from: a */
    public static zzco m23950a(ContentResolver contentResolver, Uri uri) {
        zzco zzcoVar;
        synchronized (zzco.class) {
            zzcoVar = f20360a.get(uri);
            if (zzcoVar == null) {
                try {
                    zzco zzcoVar2 = new zzco(contentResolver, uri);
                    try {
                        f20360a.put(uri, zzcoVar2);
                    } catch (SecurityException unused) {
                    }
                    zzcoVar = zzcoVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return zzcoVar;
    }

    /* renamed from: c */
    public static synchronized void m23948c() {
        synchronized (zzco.class) {
            for (zzco zzcoVar : f20360a.values()) {
                zzcoVar.f20362c.unregisterContentObserver(zzcoVar.f20364e);
            }
            f20360a.clear();
        }
    }

    /* renamed from: b */
    public final void m23949b() {
        synchronized (this.f20365f) {
            this.f20366g = null;
            zzdc.m23932a();
        }
        synchronized (this) {
            for (zzct zzctVar : this.f20367h) {
                zzctVar.m23945b();
            }
        }
    }

    /* renamed from: d */
    public final /* synthetic */ Map m23947d() {
        Map map;
        Cursor query = this.f20362c.query(this.f20363d, f20361b, null, null, null);
        if (query == null) {
            return Collections.emptyMap();
        }
        try {
            int count = query.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            if (count <= 256) {
                map = new ArrayMap(count);
            } else {
                map = new HashMap(count, 1.0f);
            }
            while (query.moveToNext()) {
                map.put(query.getString(0), query.getString(1));
            }
            return map;
        } finally {
            query.close();
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    public final Map<String, String> m23946e() {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                Map<String, String> map = (Map) zzcv.m23944a(new zzcu(this) { // from class: com.google.android.gms.internal.measurement.zzcr

                    /* renamed from: a */
                    public final zzco f20371a;

                    {
                        this.f20371a = this;
                    }

                    @Override // com.google.android.gms.internal.measurement.zzcu
                    /* renamed from: b */
                    public final Object mo23943b() {
                        return this.f20371a.m23947d();
                    }
                });
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                return map;
            } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                return null;
            }
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    /* renamed from: a */
    public final Map<String, String> m23951a() {
        Map<String, String> map = this.f20366g;
        if (map == null) {
            synchronized (this.f20365f) {
                map = this.f20366g;
                if (map == null) {
                    map = m23946e();
                    this.f20366g = map;
                }
            }
        }
        return map != null ? map : Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.measurement.zzcs
    /* renamed from: a */
    public final /* synthetic */ Object mo23904a(String str) {
        return m23951a().get(str);
    }
}
