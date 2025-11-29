package com.bumptech.glide.load.p285q.p288f;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.f.e */
/* loaded from: classes.dex */
public class C3896e implements AbstractC3617l<Uri, Drawable> {

    /* renamed from: a */
    private final Context f14811a;

    public C3896e(Context context) {
        this.f14811a = context.getApplicationContext();
    }

    /* renamed from: d */
    private Context m14314d(Uri uri, String str) {
        if (str.equals(this.f14811a.getPackageName())) {
            return this.f14811a;
        }
        try {
            return this.f14811a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f14811a.getPackageName())) {
                return this.f14811a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    /* renamed from: e */
    private int m14313e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }

    /* renamed from: f */
    private int m14312f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    /* renamed from: g */
    private int m14311g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m14312f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m14313e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Drawable> mo14253b(Uri uri, int i, int i2, C3615j c3615j) {
        Context m14314d = m14314d(uri, uri.getAuthority());
        return C3895d.m14316d(C3892a.m14325b(this.f14811a, m14314d, m14311g(m14314d, uri)));
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: h */
    public boolean mo14254a(Uri uri, C3615j c3615j) {
        return uri.getScheme().equals("android.resource");
    }
}
