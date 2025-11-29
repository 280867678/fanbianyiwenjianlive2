package tencent.p465o7;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p643u.ArrayMap;
import tencent.p643u.MapCollections;
import tencent.p643u.SimpleArrayMap;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.l5 */
/* loaded from: classes.dex */
public final class C3837l5 {

    /* renamed from: g */
    public static final Map f15849g = new ArrayMap();

    /* renamed from: h */
    public static final String[] f15850h = {"key", "value"};

    /* renamed from: a */
    public final ContentResolver f15851a;

    /* renamed from: b */
    public final Uri f15852b;

    /* renamed from: c */
    public final ContentObserver f15853c;

    /* renamed from: e */
    public volatile Map f15855e;

    /* renamed from: d */
    public final Object f15854d = new Object();

    /* renamed from: f */
    public final List f15856f = new ArrayList();

    public C3837l5(ContentResolver contentResolver, Uri uri) {
        C3822k5 k5Var = new C3822k5(this);
        this.f15853c = k5Var;
        Objects.requireNonNull(contentResolver);
        Objects.requireNonNull(uri);
        this.f15851a = contentResolver;
        this.f15852b = uri;
        contentResolver.registerContentObserver(uri, false, k5Var);
    }

    /* renamed from: a */
    public static C3837l5 m5995a(ContentResolver contentResolver, Uri uri) {
        C3837l5 l5Var;
        synchronized (C3837l5.class) {
            Map map = f15849g;
            l5Var = (C3837l5) ((SimpleArrayMap) map).get(uri);
            if (l5Var == null) {
                try {
                    C3837l5 l5Var2 = new C3837l5(contentResolver, uri);
                    try {
                        ((SimpleArrayMap) map).put(uri, l5Var2);
                    } catch (SecurityException unused) {
                    }
                    l5Var = l5Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return l5Var;
    }

    /* renamed from: c */
    public static synchronized void m5993c() {
        synchronized (C3837l5.class) {
            Iterator it = ((MapCollections.C5543e) ((ArrayMap) f15849g).values()).iterator();
            while (it.hasNext()) {
                C3837l5 l5Var = (C3837l5) it.next();
                l5Var.f15851a.unregisterContentObserver(l5Var.f15853c);
            }
            ((SimpleArrayMap) f15849g).clear();
        }
    }

    /* renamed from: b */
    public final Map m5994b() {
        Map map;
        Map map2 = this.f15855e;
        if (map2 == null) {
            synchronized (this.f15854d) {
                map2 = this.f15855e;
                if (map2 == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        map = (Map) C5817h0.m2413x0(new AbstractC3882o5() { // from class: tencent.o7.j5
                            /* JADX WARN: Finally extract failed */
                            @Override // tencent.p465o7.AbstractC3882o5
                            /* renamed from: c */
                            public final Object mo5811c() {
                                Map map3;
                                C3837l5 l5Var = C3837l5.this;
                                Cursor query = l5Var.f15851a.query(l5Var.f15852b, C3837l5.f15850h, null, null, null);
                                if (query == null) {
                                    return Collections.emptyMap();
                                }
                                try {
                                    int count = query.getCount();
                                    if (count == 0) {
                                        Map emptyMap = Collections.emptyMap();
                                        query.close();
                                        return emptyMap;
                                    }
                                    if (count <= 256) {
                                        map3 = new ArrayMap(count);
                                    } else {
                                        map3 = new HashMap(count, 1.0f);
                                    }
                                    while (query.moveToNext()) {
                                        map3.put(query.getString(0), query.getString(1));
                                    }
                                    query.close();
                                    return map3;
                                } catch (Throwable th) {
                                    query.close();
                                    throw th;
                                }
                            }
                        });
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                    } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                        Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                        StrictMode.setThreadPolicy(allowThreadDiskReads);
                        map = null;
                    }
                    this.f15855e = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : Collections.emptyMap();
    }
}
