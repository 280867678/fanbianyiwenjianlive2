package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.GuardedBy;
import b.b.a;
import com.lzy.okgo.cache.CacheEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class x0 implements c1 {
    @GuardedBy("ConfigurationContentLoader.class")
    private static final Map<Uri, x0> g = new a();
    private static final String[] h = {CacheEntity.KEY, "value"};

    /* renamed from: a  reason: collision with root package name */
    private final ContentResolver f6365a;

    /* renamed from: b  reason: collision with root package name */
    private final Uri f6366b;
    private volatile Map<String, String> e;

    /* renamed from: c  reason: collision with root package name */
    private final ContentObserver f6367c = new z0(this, null);

    /* renamed from: d  reason: collision with root package name */
    private final Object f6368d = new Object();
    @GuardedBy("this")
    private final List<d1> f = new ArrayList();

    private x0(ContentResolver contentResolver, Uri uri) {
        this.f6365a = contentResolver;
        this.f6366b = uri;
        contentResolver.registerContentObserver(uri, false, this.f6367c);
    }

    public static x0 a(ContentResolver contentResolver, Uri uri) {
        x0 x0Var;
        synchronized (x0.class) {
            x0Var = g.get(uri);
            if (x0Var == null) {
                try {
                    x0 x0Var2 = new x0(contentResolver, uri);
                    try {
                        g.put(uri, x0Var2);
                    } catch (SecurityException unused) {
                    }
                    x0Var = x0Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return x0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void d() {
        synchronized (x0.class) {
            for (x0 x0Var : g.values()) {
                x0Var.f6365a.unregisterContentObserver(x0Var.f6367c);
            }
            g.clear();
        }
    }

    /* JADX WARN: Finally extract failed */
    private final Map<String, String> e() {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                Map<String, String> map = (Map) f1.a(new e1(this) { // from class: com.google.android.gms.internal.measurement.b1

                    /* renamed from: a  reason: collision with root package name */
                    private final x0 f6173a;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6173a = this;
                    }

                    @Override // com.google.android.gms.internal.measurement.e1
                    public final Object zza() {
                        return this.f6173a.c();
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

    public final void b() {
        synchronized (this.f6368d) {
            this.e = null;
            m1.c();
        }
        synchronized (this) {
            for (d1 d1Var : this.f) {
                d1Var.zza();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Map c() {
        Map map;
        Cursor query = this.f6365a.query(this.f6366b, h, null, null, null);
        if (query == null) {
            return Collections.emptyMap();
        }
        try {
            int count = query.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            if (count <= 256) {
                map = new a(count);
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

    public final Map<String, String> a() {
        Map<String, String> map = this.e;
        if (map == null) {
            synchronized (this.f6368d) {
                map = this.e;
                if (map == null) {
                    map = e();
                    this.e = map;
                }
            }
        }
        return map != null ? map : Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.measurement.c1
    public final /* synthetic */ Object a(String str) {
        return a().get(str);
    }
}
