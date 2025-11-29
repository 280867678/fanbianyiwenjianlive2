package cc.shinichi.library.view.helper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: cc.shinichi.library.view.helper.a */
/* loaded from: classes.dex */
public final class ImageSource {

    /* renamed from: a */
    static final String f10408a = "file:///";

    /* renamed from: b */
    static final String f10409b = "file:///android_asset/";

    /* renamed from: c */
    private final Uri f10410c;

    /* renamed from: d */
    private final Bitmap f10411d;

    /* renamed from: e */
    private final Integer f10412e;

    /* renamed from: f */
    private boolean f10413f;

    /* renamed from: g */
    private int f10414g;

    /* renamed from: h */
    private int f10415h;

    /* renamed from: i */
    private Rect f10416i;

    /* renamed from: j */
    private boolean f10417j;

    private ImageSource(Bitmap bitmap, boolean z) {
        this.f10411d = bitmap;
        this.f10410c = null;
        this.f10412e = null;
        this.f10413f = false;
        this.f10414g = bitmap.getWidth();
        this.f10415h = bitmap.getHeight();
        this.f10417j = z;
    }

    private ImageSource(@NonNull Uri uri) {
        String uri2 = uri.toString();
        if (uri2.startsWith(f10408a) && !new File(uri2.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(uri2, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f10411d = null;
        this.f10410c = uri;
        this.f10412e = null;
        this.f10413f = true;
    }

    private ImageSource(int i) {
        this.f10411d = null;
        this.f10410c = null;
        this.f10412e = Integer.valueOf(i);
        this.f10413f = true;
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m33722a(int i) {
        return new ImageSource(i);
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m33717a(@NonNull String str) {
        if (str != null) {
            return m33713b(f10409b + str);
        }
        throw new NullPointerException("Asset name must not be null");
    }

    @NonNull
    /* renamed from: b */
    public static ImageSource m33713b(@NonNull String str) {
        if (str != null) {
            if (!str.contains("://")) {
                if (str.startsWith("/")) {
                    str = str.substring(1);
                }
                str = f10408a + str;
            }
            return new ImageSource(Uri.parse(str));
        }
        throw new NullPointerException("Uri must not be null");
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m33718a(@NonNull Uri uri) {
        if (uri != null) {
            return new ImageSource(uri);
        }
        throw new NullPointerException("Uri must not be null");
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m33720a(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return new ImageSource(bitmap, false);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @NonNull
    /* renamed from: b */
    public static ImageSource m33714b(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return new ImageSource(bitmap, true);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m33723a() {
        return m33716a(true);
    }

    @NonNull
    /* renamed from: b */
    public ImageSource m33715b() {
        return m33716a(false);
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m33716a(boolean z) {
        this.f10413f = z;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m33719a(Rect rect) {
        this.f10416i = rect;
        m33704k();
        return this;
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m33721a(int i, int i2) {
        if (this.f10411d == null) {
            this.f10414g = i;
            this.f10415h = i2;
        }
        m33704k();
        return this;
    }

    /* renamed from: k */
    private void m33704k() {
        Rect rect = this.f10416i;
        if (rect != null) {
            this.f10413f = true;
            this.f10414g = rect.width();
            this.f10415h = this.f10416i.height();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final Uri m33712c() {
        return this.f10410c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final Bitmap m33711d() {
        return this.f10411d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final Integer m33710e() {
        return this.f10412e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final boolean m33709f() {
        return this.f10413f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final int m33708g() {
        return this.f10414g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final int m33707h() {
        return this.f10415h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final Rect m33706i() {
        return this.f10416i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final boolean m33705j() {
        return this.f10417j;
    }
}
