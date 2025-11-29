package com.trend.lazyinject.lib.utils;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;

/* loaded from: classes2.dex */
public class ContentProviderCompat {
    /* renamed from: a */
    public static Bundle m7395a(Context context, Uri uri, String str, String str2, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 17) {
            return context.getContentResolver().call(uri, str, str2, bundle);
        }
        ContentProviderClient b = m7394b(context, uri);
        Bundle bundle2 = null;
        try {
            try {
                bundle2 = b.call(str, str2, bundle);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            return bundle2;
        } finally {
            m7397a(b);
        }
    }

    /* renamed from: b */
    public static ContentProviderClient m7394b(Context context, Uri uri) {
        ContentProviderClient a = m7396a(context, uri);
        if (a == null) {
            int i = 0;
            while (i < 5 && a == null) {
                SystemClock.sleep(100L);
                i++;
                a = m7396a(context, uri);
            }
        }
        return a;
    }

    /* renamed from: a */
    public static ContentProviderClient m7396a(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 16) {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }
        return context.getContentResolver().acquireContentProviderClient(uri);
    }

    /* renamed from: a */
    public static void m7397a(ContentProviderClient contentProviderClient) {
        if (contentProviderClient != null) {
            try {
                if (Build.VERSION.SDK_INT >= 24) {
                    contentProviderClient.close();
                } else {
                    contentProviderClient.release();
                }
            } catch (Exception unused) {
            }
        }
    }
}
