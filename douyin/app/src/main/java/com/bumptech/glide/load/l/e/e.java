package com.bumptech.glide.load.l.e;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.util.List;

/* compiled from: ResourceDrawableDecoder.java */
/* loaded from: classes.dex */
public class e implements g<Uri, Drawable> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4028b = "android";

    /* renamed from: c  reason: collision with root package name */
    private static final int f4029c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4030d = 2;
    private static final int e = 0;
    private static final int f = 1;
    private static final int g = 1;
    private static final int h = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Context f4031a;

    public e(Context context) {
        this.f4031a = context.getApplicationContext();
    }

    @DrawableRes
    private int b(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return a(context, uri);
        }
        if (pathSegments.size() == 1) {
            return a(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    public boolean a(@NonNull Uri uri, @NonNull f fVar) {
        return uri.getScheme().equals("android.resource");
    }

    @Nullable
    public u<Drawable> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        Context a2 = a(uri, uri.getAuthority());
        return d.a(a.a(this.f4031a, a2, b(a2, uri)));
    }

    @NonNull
    private Context a(Uri uri, String str) {
        if (str.equals(this.f4031a.getPackageName())) {
            return this.f4031a;
        }
        try {
            return this.f4031a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            if (str.contains(this.f4031a.getPackageName())) {
                return this.f4031a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e2);
        }
    }

    @DrawableRes
    private int a(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, f4028b);
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    @DrawableRes
    private int a(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e2) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e2);
        }
    }
}
