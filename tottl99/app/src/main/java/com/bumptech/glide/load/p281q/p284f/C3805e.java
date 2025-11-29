package com.bumptech.glide.load.p281q.p284f;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import java.util.List;

/* renamed from: com.bumptech.glide.load.q.f.e */
/* loaded from: classes.dex */
public class C3805e implements AbstractC3526l<Uri, Drawable> {

    /* renamed from: a */
    private final Context f14632a;

    public C3805e(Context context) {
        this.f14632a = context.getApplicationContext();
    }

    /* renamed from: d */
    private Context m16854d(Uri uri, String str) {
        if (str.equals(this.f14632a.getPackageName())) {
            return this.f14632a;
        }
        try {
            return this.f14632a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f14632a.getPackageName())) {
                return this.f14632a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    /* renamed from: e */
    private int m16855e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }

    /* renamed from: f */
    private int m16856f(Context context, Uri uri) {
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
    private int m16857g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m16856f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m16855e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Drawable> mo6925b(Uri uri, int i, int i2, C3524j c3524j) {
        Context m16854d = m16854d(uri, uri.getAuthority());
        return C3804d.m16852d(C3801a.m16842b(this.f14632a, m16854d, m16857g(m16854d, uri)));
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: h */
    public boolean mo6924a(Uri uri, C3524j c3524j) {
        return uri.getScheme().equals("android.resource");
    }
}
