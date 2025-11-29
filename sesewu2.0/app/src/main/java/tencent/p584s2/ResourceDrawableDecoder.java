package tencent.p584s2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p583s1.outline;

/* renamed from: tencent.s2.d */
/* loaded from: classes.dex */
public class ResourceDrawableDecoder implements ResourceDecoder<Uri, Drawable> {

    /* renamed from: a */
    public final Context f20107a;

    public ResourceDrawableDecoder(Context context) {
        this.f20107a = context.getApplicationContext();
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Resource<Drawable> mo3134a(Uri uri, int i, int i2, Options oVar) {
        return m3588c(uri);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(Uri uri, Options oVar) {
        return uri.getScheme().equals("android.resource");
    }

    /* renamed from: c */
    public Resource m3588c(Uri uri) {
        Context context;
        int i;
        String authority = uri.getAuthority();
        if (authority.equals(this.f20107a.getPackageName())) {
            context = this.f20107a;
        } else {
            try {
                context = this.f20107a.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (authority.contains(this.f20107a.getPackageName())) {
                    context = this.f20107a;
                } else {
                    throw new IllegalArgumentException(outline.m3664B("Failed to obtain context or unrecognized Uri format for: ", uri), e);
                }
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            i = context.getResources().getIdentifier(str2, str, authority2);
            if (i == 0) {
                i = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (i == 0) {
                throw new IllegalArgumentException(outline.m3664B("Failed to find resource id for: ", uri));
            }
        } else if (pathSegments.size() == 1) {
            try {
                i = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException(outline.m3664B("Unrecognized Uri format: ", uri), e2);
            }
        } else {
            throw new IllegalArgumentException(outline.m3664B("Unrecognized Uri format: ", uri));
        }
        Drawable a = DrawableDecoderCompat.m3589a(this.f20107a, context, i, null);
        if (a != null) {
            return new NonOwnedDrawableResource(a);
        }
        return null;
    }
}
