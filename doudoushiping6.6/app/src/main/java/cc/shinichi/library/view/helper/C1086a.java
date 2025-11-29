package cc.shinichi.library.view.helper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: cc.shinichi.library.view.helper.a */
/* loaded from: classes2.dex */
public final class C1086a {

    /* renamed from: a */
    static final String f3316a = "file:///";

    /* renamed from: b */
    static final String f3317b = "file:///android_asset/";

    /* renamed from: c */
    private final Uri f3318c;

    /* renamed from: d */
    private final Bitmap f3319d;

    /* renamed from: e */
    private final Integer f3320e;

    /* renamed from: f */
    private boolean f3321f;

    /* renamed from: g */
    private int f3322g;

    /* renamed from: h */
    private int f3323h;

    /* renamed from: i */
    private Rect f3324i;

    /* renamed from: j */
    private boolean f3325j;

    private C1086a(Bitmap bitmap, boolean z) {
        this.f3319d = bitmap;
        this.f3318c = null;
        this.f3320e = null;
        this.f3321f = false;
        this.f3322g = bitmap.getWidth();
        this.f3323h = bitmap.getHeight();
        this.f3325j = z;
    }

    private C1086a(@AbstractC0208af Uri uri) {
        String uri2 = uri.toString();
        if (uri2.startsWith(f3316a) && !new File(uri2.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(uri2, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f3319d = null;
        this.f3318c = uri;
        this.f3320e = null;
        this.f3321f = true;
    }

    private C1086a(int i) {
        this.f3319d = null;
        this.f3318c = null;
        this.f3320e = Integer.valueOf(i);
        this.f3321f = true;
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C1086a m69783a(int i) {
        return new C1086a(i);
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C1086a m69778a(@AbstractC0208af String str) {
        if (str != null) {
            return m69774b(f3317b + str);
        }
        throw new NullPointerException("Asset name must not be null");
    }

    @AbstractC0208af
    /* renamed from: b */
    public static C1086a m69774b(@AbstractC0208af String str) {
        if (str != null) {
            if (!str.contains("://")) {
                if (str.startsWith("/")) {
                    str = str.substring(1);
                }
                str = f3316a + str;
            }
            return new C1086a(Uri.parse(str));
        }
        throw new NullPointerException("Uri must not be null");
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C1086a m69779a(@AbstractC0208af Uri uri) {
        if (uri != null) {
            return new C1086a(uri);
        }
        throw new NullPointerException("Uri must not be null");
    }

    @AbstractC0208af
    /* renamed from: a */
    public static C1086a m69781a(@AbstractC0208af Bitmap bitmap) {
        if (bitmap != null) {
            return new C1086a(bitmap, false);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @AbstractC0208af
    /* renamed from: b */
    public static C1086a m69775b(@AbstractC0208af Bitmap bitmap) {
        if (bitmap != null) {
            return new C1086a(bitmap, true);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @AbstractC0208af
    /* renamed from: a */
    public C1086a m69784a() {
        return m69777a(true);
    }

    @AbstractC0208af
    /* renamed from: b */
    public C1086a m69776b() {
        return m69777a(false);
    }

    @AbstractC0208af
    /* renamed from: a */
    public C1086a m69777a(boolean z) {
        this.f3321f = z;
        return this;
    }

    @AbstractC0208af
    /* renamed from: a */
    public C1086a m69780a(Rect rect) {
        this.f3324i = rect;
        m69765k();
        return this;
    }

    @AbstractC0208af
    /* renamed from: a */
    public C1086a m69782a(int i, int i2) {
        if (this.f3319d == null) {
            this.f3322g = i;
            this.f3323h = i2;
        }
        m69765k();
        return this;
    }

    /* renamed from: k */
    private void m69765k() {
        Rect rect = this.f3324i;
        if (rect != null) {
            this.f3321f = true;
            this.f3322g = rect.width();
            this.f3323h = this.f3324i.height();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final Uri m69773c() {
        return this.f3318c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final Bitmap m69772d() {
        return this.f3319d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final Integer m69771e() {
        return this.f3320e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final boolean m69770f() {
        return this.f3321f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final int m69769g() {
        return this.f3322g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final int m69768h() {
        return this.f3323h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final Rect m69767i() {
        return this.f3324i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final boolean m69766j() {
        return this.f3325j;
    }
}
