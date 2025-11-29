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
public final class C3097ax implements AbstractC3103bc {
    @GuardedBy("ConfigurationContentLoader.class")

    /* renamed from: a */
    private static final Map<Uri, C3097ax> f19962a = new ArrayMap();

    /* renamed from: h */
    private static final String[] f19963h = {CacheEntity.KEY, "value"};

    /* renamed from: b */
    private final ContentResolver f19964b;

    /* renamed from: c */
    private final Uri f19965c;

    /* renamed from: f */
    private volatile Map<String, String> f19968f;

    /* renamed from: d */
    private final ContentObserver f19966d = new C3099az(this, null);

    /* renamed from: e */
    private final Object f19967e = new Object();
    @GuardedBy("this")

    /* renamed from: g */
    private final List<AbstractC3104bd> f19969g = new ArrayList();

    private C3097ax(ContentResolver contentResolver, Uri uri) {
        this.f19964b = contentResolver;
        this.f19965c = uri;
        contentResolver.registerContentObserver(uri, false, this.f19966d);
    }

    /* renamed from: a */
    public static C3097ax m18176a(ContentResolver contentResolver, Uri uri) {
        C3097ax axVar;
        synchronized (C3097ax.class) {
            axVar = f19962a.get(uri);
            if (axVar == null) {
                try {
                    C3097ax axVar2 = new C3097ax(contentResolver, uri);
                    try {
                        f19962a.put(uri, axVar2);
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
    public final Map<String, String> m18177a() {
        Map<String, String> map = this.f19968f;
        if (map == null) {
            synchronized (this.f19967e) {
                map = this.f19968f;
                if (map == null) {
                    map = m18172e();
                    this.f19968f = map;
                }
            }
        }
        return map != null ? map : Collections.emptyMap();
    }

    /* renamed from: b */
    public final void m18175b() {
        synchronized (this.f19967e) {
            this.f19968f = null;
            AbstractC3113bm.m18153a();
        }
        synchronized (this) {
            for (AbstractC3104bd bdVar : this.f19969g) {
                bdVar.m18167a();
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    private final Map<String, String> m18172e() {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                Map<String, String> map = (Map) C3106bf.m18166a(new AbstractC3105be(this) { // from class: com.google.android.gms.internal.measurement.bb

                    /* renamed from: a */
                    private final C3097ax f19980a;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19980a = this;
                    }

                    @Override // com.google.android.gms.internal.measurement.AbstractC3105be
                    /* renamed from: a */
                    public final Object mo18165a() {
                        return this.f19980a.m18173d();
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
    public static synchronized void m18174c() {
        synchronized (C3097ax.class) {
            for (C3097ax axVar : f19962a.values()) {
                axVar.f19964b.unregisterContentObserver(axVar.f19966d);
            }
            f19962a.clear();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3103bc
    /* renamed from: a */
    public final /* synthetic */ Object mo18128a(String str) {
        return m18177a().get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final /* synthetic */ Map m18173d() {
        Map map;
        Cursor query = this.f19964b.query(this.f19965c, f19963h, null, null, null);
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
