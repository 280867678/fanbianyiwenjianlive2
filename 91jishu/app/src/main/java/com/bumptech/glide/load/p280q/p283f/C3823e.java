package com.bumptech.glide.load.p280q.p283f;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.f.e */
/* loaded from: classes.dex */
public class C3823e implements AbstractC3544l<Uri, Drawable> {

    /* renamed from: a */
    private final Context f14638a;

    public C3823e(Context context) {
        this.f14638a = context.getApplicationContext();
    }

    /* renamed from: d */
    private Context m13403d(Uri uri, String str) {
        if (str.equals(this.f14638a.getPackageName())) {
            return this.f14638a;
        }
        try {
            return this.f14638a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f14638a.getPackageName())) {
                return this.f14638a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    /* renamed from: e */
    private int m13402e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }

    /* renamed from: f */
    private int m13401f(Context context, Uri uri) {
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
    private int m13400g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m13401f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m13402e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Drawable> mo13342b(Uri uri, int i, int i2, C3542j c3542j) {
        Context m13403d = m13403d(uri, uri.getAuthority());
        return C3822d.m13405d(C3819a.m13414b(this.f14638a, m13403d, m13400g(m13403d, uri)));
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: h */
    public boolean mo13343a(Uri uri, C3542j c3542j) {
        return uri.getScheme().equals("android.resource");
    }
}
