package com.bumptech.glide.load.resource.p144b;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.b.e */
/* loaded from: classes.dex */
public class ResourceDrawableDecoder implements ResourceDecoder<Uri, Drawable> {

    /* renamed from: a */
    private static final String f12094a = "android";

    /* renamed from: b */
    private static final int f12095b = 0;

    /* renamed from: c */
    private static final int f12096c = 2;

    /* renamed from: d */
    private static final int f12097d = 0;

    /* renamed from: e */
    private static final int f12098e = 1;

    /* renamed from: f */
    private static final int f12099f = 1;

    /* renamed from: g */
    private static final int f12100g = 0;

    /* renamed from: h */
    private final Context f12101h;

    public ResourceDrawableDecoder(Context context) {
        this.f12101h = context.getApplicationContext();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull Uri uri, @NonNull Options fVar) {
        return uri.getScheme().equals("android.resource");
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Drawable> mo24533a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        Context a = m24758a(uri, uri.getAuthority());
        return NonOwnedDrawableResource.m24763a(DrawableDecoderCompat.m24777a(this.f12101h, a, m24762a(a, uri)));
    }

    @NonNull
    /* renamed from: a */
    private Context m24758a(Uri uri, String str) {
        if (str.equals(this.f12101h.getPackageName())) {
            return this.f12101h;
        }
        try {
            return this.f12101h.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f12101h.getPackageName())) {
                return this.f12101h;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    @DrawableRes
    /* renamed from: a */
    private int m24762a(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m24757b(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m24761a(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @DrawableRes
    /* renamed from: b */
    private int m24757b(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, f12094a);
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    @DrawableRes
    /* renamed from: a */
    private int m24761a(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }
}
