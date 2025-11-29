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
    static final String f8884a = "file:///";

    /* renamed from: b */
    static final String f8885b = "file:///android_asset/";

    /* renamed from: c */
    private final Uri f8886c;

    /* renamed from: d */
    private final Bitmap f8887d;

    /* renamed from: e */
    private final Integer f8888e;

    /* renamed from: f */
    private boolean f8889f;

    /* renamed from: g */
    private int f8890g;

    /* renamed from: h */
    private int f8891h;

    /* renamed from: i */
    private Rect f8892i;

    /* renamed from: j */
    private boolean f8893j;

    private ImageSource(Bitmap bitmap, boolean z) {
        this.f8887d = bitmap;
        this.f8886c = null;
        this.f8888e = null;
        this.f8889f = false;
        this.f8890g = bitmap.getWidth();
        this.f8891h = bitmap.getHeight();
        this.f8893j = z;
    }

    private ImageSource(@NonNull Uri uri) {
        String uri2 = uri.toString();
        if (uri2.startsWith(f8884a) && !new File(uri2.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(uri2, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f8887d = null;
        this.f8886c = uri;
        this.f8888e = null;
        this.f8889f = true;
    }

    private ImageSource(int i) {
        this.f8887d = null;
        this.f8886c = null;
        this.f8888e = Integer.valueOf(i);
        this.f8889f = true;
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m29865a(int i) {
        return new ImageSource(i);
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m29860a(@NonNull String str) {
        if (str != null) {
            return m29856b(f8885b + str);
        }
        throw new NullPointerException("Asset name must not be null");
    }

    @NonNull
    /* renamed from: b */
    public static ImageSource m29856b(@NonNull String str) {
        if (str != null) {
            if (!str.contains("://")) {
                if (str.startsWith("/")) {
                    str = str.substring(1);
                }
                str = f8884a + str;
            }
            return new ImageSource(Uri.parse(str));
        }
        throw new NullPointerException("Uri must not be null");
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m29861a(@NonNull Uri uri) {
        if (uri != null) {
            return new ImageSource(uri);
        }
        throw new NullPointerException("Uri must not be null");
    }

    @NonNull
    /* renamed from: a */
    public static ImageSource m29863a(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return new ImageSource(bitmap, false);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @NonNull
    /* renamed from: b */
    public static ImageSource m29857b(@NonNull Bitmap bitmap) {
        if (bitmap != null) {
            return new ImageSource(bitmap, true);
        }
        throw new NullPointerException("Bitmap must not be null");
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m29866a() {
        return m29859a(true);
    }

    @NonNull
    /* renamed from: b */
    public ImageSource m29858b() {
        return m29859a(false);
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m29859a(boolean z) {
        this.f8889f = z;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m29862a(Rect rect) {
        this.f8892i = rect;
        m29847k();
        return this;
    }

    @NonNull
    /* renamed from: a */
    public ImageSource m29864a(int i, int i2) {
        if (this.f8887d == null) {
            this.f8890g = i;
            this.f8891h = i2;
        }
        m29847k();
        return this;
    }

    /* renamed from: k */
    private void m29847k() {
        Rect rect = this.f8892i;
        if (rect != null) {
            this.f8889f = true;
            this.f8890g = rect.width();
            this.f8891h = this.f8892i.height();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final Uri m29855c() {
        return this.f8886c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final Bitmap m29854d() {
        return this.f8887d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final Integer m29853e() {
        return this.f8888e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final boolean m29852f() {
        return this.f8889f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public final int m29851g() {
        return this.f8890g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final int m29850h() {
        return this.f8891h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final Rect m29849i() {
        return this.f8892i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final boolean m29848j() {
        return this.f8893j;
    }
}
