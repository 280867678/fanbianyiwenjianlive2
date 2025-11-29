package cc.shinichi.library.view.helper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* compiled from: ImageSource.java */
/* loaded from: classes.dex */
public final class a {
    static final String i = "file:///";
    static final String j = "file:///android_asset/";

    /* renamed from: a  reason: collision with root package name */
    private final Uri f2885a;

    /* renamed from: b  reason: collision with root package name */
    private final Bitmap f2886b;

    /* renamed from: c  reason: collision with root package name */
    private final Integer f2887c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2888d;
    private int e;
    private int f;
    private Rect g;
    private boolean h;

    private a(Bitmap bitmap, boolean z) {
        this.f2886b = bitmap;
        this.f2885a = null;
        this.f2887c = null;
        this.f2888d = false;
        this.e = bitmap.getWidth();
        this.f = bitmap.getHeight();
        this.h = z;
    }

    @NonNull
    public static a a(int i2) {
        return new a(i2);
    }

    @NonNull
    public static a b(@NonNull String str) {
        if (str != null) {
            if (!str.contains("://")) {
                if (str.startsWith("/")) {
                    str = str.substring(1);
                }
                str = i + str;
            }
            return new a(Uri.parse(str));
        }
        throw new NullPointerException("Uri must not be null");
    }

    private void k() {
        Rect rect = this.g;
        if (rect != null) {
            this.f2888d = true;
            this.e = rect.width();
            this.f = this.g.height();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int c() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Rect d() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int e() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean f() {
        return this.f2888d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Uri g() {
        return this.f2885a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean h() {
        return this.h;
    }

    @NonNull
    public a i() {
        return a(false);
    }

    @NonNull
    public a j() {
        return a(true);
    }

    @NonNull
    public static a a(@NonNull String str) {
        if (str != null) {
            return b(j + str);
        }
        throw new NullPointerException("Asset name must not be null");
    }

    @NonNull
    public static a a(@NonNull Uri uri) {
        if (uri != null) {
            return new a(uri);
        }
        throw new NullPointerException("Uri must not be null");
    }

    @NonNull
    public static a a(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return new a(bitmap, false);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @NonNull
    public static a b(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return new a(bitmap, true);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @NonNull
    public a a(boolean z) {
        this.f2888d = z;
        return this;
    }

    private a(@NonNull Uri uri) {
        String uri2 = uri.toString();
        if (uri2.startsWith(i) && !new File(uri2.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(uri2, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f2886b = null;
        this.f2885a = uri;
        this.f2887c = null;
        this.f2888d = true;
    }

    @NonNull
    public a a(Rect rect) {
        this.g = rect;
        k();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Integer b() {
        return this.f2887c;
    }

    @NonNull
    public a a(int i2, int i3) {
        if (this.f2886b == null) {
            this.e = i2;
            this.f = i3;
        }
        k();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Bitmap a() {
        return this.f2886b;
    }

    private a(int i2) {
        this.f2886b = null;
        this.f2885a = null;
        this.f2887c = Integer.valueOf(i2);
        this.f2888d = true;
    }
}
