package com.bumptech.glide.load.resource.p151b;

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
    private static final String f13838a = "android";

    /* renamed from: b */
    private static final int f13839b = 0;

    /* renamed from: c */
    private static final int f13840c = 2;

    /* renamed from: d */
    private static final int f13841d = 0;

    /* renamed from: e */
    private static final int f13842e = 1;

    /* renamed from: f */
    private static final int f13843f = 1;

    /* renamed from: g */
    private static final int f13844g = 0;

    /* renamed from: h */
    private final Context f13845h;

    public ResourceDrawableDecoder(Context context) {
        this.f13845h = context.getApplicationContext();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull Uri uri, @NonNull Options fVar) {
        return uri.getScheme().equals("android.resource");
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Drawable> mo27666a(@NonNull Uri uri, int i, int i2, @NonNull Options fVar) {
        Context a = m27891a(uri, uri.getAuthority());
        return NonOwnedDrawableResource.m27896a(DrawableDecoderCompat.m27910a(this.f13845h, a, m27895a(a, uri)));
    }

    @NonNull
    /* renamed from: a */
    private Context m27891a(Uri uri, String str) {
        if (str.equals(this.f13845h.getPackageName())) {
            return this.f13845h;
        }
        try {
            return this.f13845h.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f13845h.getPackageName())) {
                return this.f13845h;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    @DrawableRes
    /* renamed from: a */
    private int m27895a(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m27890b(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m27894a(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @DrawableRes
    /* renamed from: b */
    private int m27890b(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, f13838a);
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    @DrawableRes
    /* renamed from: a */
    private int m27894a(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }
}
