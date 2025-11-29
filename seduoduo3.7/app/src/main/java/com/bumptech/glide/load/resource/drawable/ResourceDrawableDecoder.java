package com.bumptech.glide.load.resource.drawable;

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

/* loaded from: classes.dex */
public class ResourceDrawableDecoder implements ResourceDecoder<Uri, Drawable> {

    /* renamed from: a */
    public final Context f12055a;

    public ResourceDrawableDecoder(Context context) {
        this.f12055a = context.getApplicationContext();
    }

    @DrawableRes
    /* renamed from: b */
    public final int m32439b(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m32444a(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m32443a(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull Uri uri, @NonNull Options options) {
        return uri.getScheme().equals("android.resource");
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Drawable> mo32372a(@NonNull Uri uri, int i, int i2, @NonNull Options options) {
        Context a = m32440a(uri, uri.getAuthority());
        return NonOwnedDrawableResource.m32445a(DrawableDecoderCompat.m32449a(this.f12055a, a, m32439b(a, uri)));
    }

    @NonNull
    /* renamed from: a */
    public final Context m32440a(Uri uri, String str) {
        if (str.equals(this.f12055a.getPackageName())) {
            return this.f12055a;
        }
        try {
            return this.f12055a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f12055a.getPackageName())) {
                return this.f12055a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    @DrawableRes
    /* renamed from: a */
    public final int m32444a(Context context, Uri uri) {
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

    @DrawableRes
    /* renamed from: a */
    public final int m32443a(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }
}
