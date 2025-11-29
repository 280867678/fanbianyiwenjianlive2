package com.trend.lazyinject.lib.ipc;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes2.dex */
public class InjectIPCProvider extends ContentProvider {

    /* renamed from: a */
    public volatile LazyInjectIPC f33982a;

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Object obj;
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(getClass().getClassLoader());
        Class cls = (Class) bundle.getSerializable("CTYPE");
        String string = bundle.getString("PKEY");
        Object[] a = BundleWrapper.m7421a(bundle);
        if (!(cls == null || string == null)) {
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != -1183693704) {
                if (hashCode == -308949343 && str.equals("provide")) {
                    c = 1;
                }
            } else if (str.equals("invoke")) {
                c = 0;
            }
            if (c == 0) {
                obj = this.f33982a.mo7411b(cls, string, a);
            } else if (c != 1) {
                obj = null;
            } else {
                obj = this.f33982a.mo7412a(cls, string, a);
            }
            if (obj != null) {
                return BundleWrapper.m7419a(obj);
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.f33982a = new InjectIPCService();
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
