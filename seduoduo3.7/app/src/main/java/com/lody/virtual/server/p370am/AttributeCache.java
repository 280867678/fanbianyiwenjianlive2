package com.lody.virtual.server.p370am;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.WeakHashMap;

/* renamed from: com.lody.virtual.server.am.AttributeCache */
/* loaded from: classes2.dex */
public final class AttributeCache {
    public static AttributeCache sInstance;
    public final Context mContext;
    public final WeakHashMap<String, Package> mPackages = new WeakHashMap<>();
    public final Configuration mConfiguration = new Configuration();

    /* renamed from: com.lody.virtual.server.am.AttributeCache$Entry */
    /* loaded from: classes2.dex */
    public static final class Entry {
        public final TypedArray array;
        public final Context context;

        public Entry(Context context, TypedArray typedArray) {
            this.context = context;
            this.array = typedArray;
        }
    }

    /* renamed from: com.lody.virtual.server.am.AttributeCache$Package */
    /* loaded from: classes2.dex */
    public static final class Package {
        public final Context context;
        public final SparseArray<HashMap<int[], Entry>> mMap = new SparseArray<>();

        public Package(Context context) {
            this.context = context;
        }
    }

    public AttributeCache(Context context) {
        this.mContext = context;
    }

    public static void init(Context context) {
        if (sInstance == null) {
            sInstance = new AttributeCache(context);
        }
    }

    public static AttributeCache instance() {
        return sInstance;
    }

    public Entry get(String str, int i, int[] iArr) {
        HashMap hashMap;
        Entry entry;
        synchronized (this) {
            Package r0 = this.mPackages.get(str);
            if (r0 != null) {
                hashMap = (HashMap) r0.mMap.get(i);
                if (!(hashMap == null || (entry = (Entry) hashMap.get(iArr)) == null)) {
                    return entry;
                }
            } else {
                try {
                    Context createPackageContext = this.mContext.createPackageContext(str, 3);
                    if (createPackageContext == null) {
                        return null;
                    }
                    Package r2 = new Package(createPackageContext);
                    this.mPackages.put(str, r2);
                    hashMap = null;
                    r0 = r2;
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            }
            if (hashMap == null) {
                hashMap = new HashMap();
                r0.mMap.put(i, hashMap);
            }
            try {
                Entry entry2 = new Entry(r0.context, r0.context.obtainStyledAttributes(i, iArr));
                hashMap.put(iArr, entry2);
                return entry2;
            } catch (Resources.NotFoundException unused2) {
                return null;
            }
        }
    }

    public void removePackage(String str) {
        synchronized (this) {
            this.mPackages.remove(str);
        }
    }

    public void updateConfiguration(Configuration configuration) {
        synchronized (this) {
            if ((this.mConfiguration.updateFrom(configuration) & (-1073741985)) != 0) {
                this.mPackages.clear();
            }
        }
    }
}
