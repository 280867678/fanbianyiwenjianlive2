package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.p013b.ArrayMap;
import com.lzy.okgo.cache.CacheEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ax */
/* loaded from: classes.dex */
public final class C3460ax implements AbstractC3466bc {
    @GuardedBy("ConfigurationContentLoader.class")

    /* renamed from: a */
    private static final Map<Uri, C3460ax> f21988a = new ArrayMap();

    /* renamed from: h */
    private static final String[] f21989h = {CacheEntity.KEY, "value"};

    /* renamed from: b */
    private final ContentResolver f21990b;

    /* renamed from: c */
    private final Uri f21991c;

    /* renamed from: f */
    private volatile Map<String, String> f21994f;

    /* renamed from: d */
    private final ContentObserver f21992d = new C3462az(this, null);

    /* renamed from: e */
    private final Object f21993e = new Object();
    @GuardedBy("this")

    /* renamed from: g */
    private final List<AbstractC3467bd> f21995g = new ArrayList();

    private C3460ax(ContentResolver contentResolver, Uri uri) {
        this.f21990b = contentResolver;
        this.f21991c = uri;
        contentResolver.registerContentObserver(uri, false, this.f21992d);
    }

    /* renamed from: a */
    public static C3460ax m20761a(ContentResolver contentResolver, Uri uri) {
        C3460ax axVar;
        synchronized (C3460ax.class) {
            axVar = f21988a.get(uri);
            if (axVar == null) {
                try {
                    C3460ax axVar2 = new C3460ax(contentResolver, uri);
                    try {
                        f21988a.put(uri, axVar2);
                        axVar = axVar2;
                    } catch (SecurityException unused) {
                        axVar = axVar2;
                    }
                } catch (SecurityException unused2) {
                }
            }
        }
        return axVar;
    }

    /* renamed from: a */
    public final Map<String, String> m20762a() {
        Map<String, String> map = this.f21994f;
        if (map == null) {
            synchronized (this.f21993e) {
                map = this.f21994f;
                if (map == null) {
                    map = m20757e();
                    this.f21994f = map;
                }
            }
        }
        return map != null ? map : Collections.emptyMap();
    }

    /* renamed from: b */
    public final void m20760b() {
        synchronized (this.f21993e) {
            this.f21994f = null;
            AbstractC3476bm.m20738a();
        }
        synchronized (this) {
            for (AbstractC3467bd bdVar : this.f21995g) {
                bdVar.m20752a();
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    private final Map<String, String> m20757e() {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                Map<String, String> map = (Map) C3469bf.m20751a(new AbstractC3468be(this) { // from class: com.google.android.gms.internal.measurement.bb

                    /* renamed from: a */
                    private final C3460ax f22006a;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22006a = this;
                    }

                    @Override // com.google.android.gms.internal.measurement.AbstractC3468be
                    /* renamed from: a */
                    public final Object mo20750a() {
                        return this.f22006a.m20758d();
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static synchronized void m20759c() {
        synchronized (C3460ax.class) {
            for (C3460ax axVar : f21988a.values()) {
                axVar.f21990b.unregisterContentObserver(axVar.f21992d);
            }
            f21988a.clear();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3466bc
    /* renamed from: a */
    public final /* synthetic */ Object mo20713a(String str) {
        return m20762a().get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final /* synthetic */ Map m20758d() {
        Map map;
        Cursor query = this.f21990b.query(this.f21991c, f21989h, null, null, null);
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
}
