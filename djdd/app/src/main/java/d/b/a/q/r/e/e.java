package d.b.a.q.r.e;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.p;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.stub.StubApp;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;
import java.util.List;

/* compiled from: ResourceDrawableDecoder.java */
/* loaded from: classes.dex */
public class e implements l<Uri, Drawable> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f7022b = 2;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7023c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final int f7024d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final int f7025e = 1;

    /* renamed from: f  reason: collision with root package name */
    private static final int f7026f = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Context f7027a;

    public e(Context context) {
        this.f7027a = StubApp.getOrigApplicationContext(context.getApplicationContext());
    }

    public boolean a(@g0 Uri uri, @g0 k kVar) {
        return uri.getScheme().equals("android.resource");
    }

    @h0
    public u<Drawable> a(@g0 Uri uri, int i2, int i3, @g0 k kVar) {
        int a2 = a(uri);
        String authority = uri.getAuthority();
        return d.a(a.a(this.f7027a, authority.equals(this.f7027a.getPackageName()) ? this.f7027a : a(uri, authority), a2));
    }

    @g0
    private Context a(Uri uri, String str) {
        try {
            return this.f7027a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e2);
        }
    }

    @p
    private int a(Uri uri) {
        Integer num;
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            String authority = uri.getAuthority();
            String str = pathSegments.get(1);
            num = Integer.valueOf(this.f7027a.getResources().getIdentifier(str, pathSegments.get(0), authority));
        } else {
            if (pathSegments.size() == 1) {
                try {
                    num = Integer.valueOf(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                }
            }
            num = null;
        }
        if (num == null) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
        } else if (num.intValue() != 0) {
            return num.intValue();
        } else {
            throw new IllegalArgumentException("Failed to obtain resource id for: " + uri);
        }
    }
}
