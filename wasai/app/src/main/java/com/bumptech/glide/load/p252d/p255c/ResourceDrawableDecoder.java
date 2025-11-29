package com.bumptech.glide.load.p252d.p255c;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import java.util.List;

/* renamed from: com.bumptech.glide.load.d.c.e */
/* loaded from: classes.dex */
public class ResourceDrawableDecoder implements ResourceDecoder<Uri, Drawable> {

    /* renamed from: a */
    private final Context f14278a;

    public ResourceDrawableDecoder(Context context) {
        this.f14278a = context.getApplicationContext();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(Uri uri, Options jVar) {
        return uri.getScheme().equals("android.resource");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Drawable> mo10475a(Uri uri, int i, int i2, Options jVar) {
        Context a = m10565a(uri, uri.getAuthority());
        return NonOwnedDrawableResource.m10570a(DrawableDecoderCompat.m10580a(this.f14278a, a, m10569a(a, uri)));
    }

    /* renamed from: a */
    private Context m10565a(Uri uri, String str) {
        if (str.equals(this.f14278a.getPackageName())) {
            return this.f14278a;
        }
        try {
            return this.f14278a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f14278a.getPackageName())) {
                return this.f14278a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    /* renamed from: a */
    private int m10569a(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m10564b(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m10568a(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    /* renamed from: b */
    private int m10564b(Context context, Uri uri) {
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

    /* renamed from: a */
    private int m10568a(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }
}
