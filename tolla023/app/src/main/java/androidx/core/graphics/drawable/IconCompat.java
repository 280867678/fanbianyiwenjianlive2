package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: a */
    static final PorterDuff.Mode f2811a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public int f2812b;

    /* renamed from: c */
    Object f2813c;

    /* renamed from: d */
    public byte[] f2814d;

    /* renamed from: e */
    public Parcelable f2815e;

    /* renamed from: f */
    public int f2816f;

    /* renamed from: g */
    public int f2817g;

    /* renamed from: h */
    public ColorStateList f2818h;

    /* renamed from: i */
    PorterDuff.Mode f2819i;

    /* renamed from: j */
    public String f2820j;

    public IconCompat() {
        this.f2812b = -1;
        this.f2814d = null;
        this.f2815e = null;
        this.f2816f = 0;
        this.f2817g = 0;
        this.f2818h = null;
        this.f2819i = f2811a;
        this.f2820j = null;
    }

    private IconCompat(int i) {
        this.f2812b = -1;
        this.f2814d = null;
        this.f2815e = null;
        this.f2816f = 0;
        this.f2817g = 0;
        this.f2818h = null;
        this.f2819i = f2811a;
        this.f2820j = null;
        this.f2812b = i;
    }

    /* renamed from: a */
    static Bitmap m25605a(Bitmap bitmap, boolean z) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f = min;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2, (-(bitmap.getHeight() - min)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* renamed from: b */
    public static IconCompat m25604b(Resources resources, String str, int i) {
        if (str != null) {
            if (i == 0) {
                throw new IllegalArgumentException("Drawable resource ID must not be 0");
            }
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f2816f = i;
            if (resources != null) {
                try {
                    iconCompat.f2813c = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f2813c = str;
            }
            return iconCompat;
        }
        throw new IllegalArgumentException("Package must not be null.");
    }

    /* renamed from: d */
    private static int m25602d(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        }
    }

    /* renamed from: f */
    private static String m25600f(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon package", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        }
    }

    /* renamed from: h */
    private static int m25598h(Icon icon) {
        StringBuilder sb;
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            e = e;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        } catch (NoSuchMethodException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        } catch (InvocationTargetException e3) {
            e = e3;
            sb = new StringBuilder();
            sb.append("Unable to get icon type ");
            sb.append(icon);
            Log.e("IconCompat", sb.toString(), e);
            return -1;
        }
    }

    /* renamed from: j */
    private static Uri m25596j(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        }
    }

    /* renamed from: k */
    private InputStream m25595k(Context context) {
        StringBuilder sb;
        String str;
        Uri m25597i = m25597i();
        String scheme = m25597i.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(m25597i);
            } catch (Exception e) {
                e = e;
                sb = new StringBuilder();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f2813c));
            } catch (FileNotFoundException e2) {
                e = e2;
                sb = new StringBuilder();
                str = "Unable to load image from path: ";
            }
        }
        sb.append(str);
        sb.append(m25597i);
        Log.w("IconCompat", sb.toString(), e);
        return null;
    }

    /* renamed from: p */
    private static String m25590p(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* renamed from: c */
    public int m25603c() {
        int i = this.f2812b;
        if (i != -1 || Build.VERSION.SDK_INT < 23) {
            if (i == 2) {
                return this.f2816f;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        return m25602d((Icon) this.f2813c);
    }

    /* renamed from: e */
    public String m25601e() {
        int i = this.f2812b;
        if (i != -1 || Build.VERSION.SDK_INT < 23) {
            if (i == 2) {
                return ((String) this.f2813c).split(":", -1)[0];
            }
            throw new IllegalStateException("called getResPackage() on " + this);
        }
        return m25600f((Icon) this.f2813c);
    }

    /* renamed from: g */
    public int m25599g() {
        int i = this.f2812b;
        return (i != -1 || Build.VERSION.SDK_INT < 23) ? i : m25598h((Icon) this.f2813c);
    }

    /* renamed from: i */
    public Uri m25597i() {
        int i = this.f2812b;
        if (i != -1 || Build.VERSION.SDK_INT < 23) {
            if (i == 4 || i == 6) {
                return Uri.parse((String) this.f2813c);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        return m25596j((Icon) this.f2813c);
    }

    /* renamed from: l */
    public void m25594l() {
        Parcelable parcelable;
        this.f2819i = PorterDuff.Mode.valueOf(this.f2820j);
        switch (this.f2812b) {
            case -1:
                parcelable = this.f2815e;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                parcelable = this.f2815e;
                if (parcelable == null) {
                    byte[] bArr = this.f2814d;
                    this.f2813c = bArr;
                    this.f2812b = 3;
                    this.f2816f = 0;
                    this.f2817g = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                this.f2813c = new String(this.f2814d, Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2813c = this.f2814d;
                return;
        }
        this.f2813c = parcelable;
    }

    /* renamed from: m */
    public void m25593m(boolean z) {
        this.f2820j = this.f2819i.name();
        switch (this.f2812b) {
            case -1:
                if (z) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f2813c).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f2814d = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.f2814d = ((String) this.f2813c).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f2814d = (byte[]) this.f2813c;
                return;
            case 4:
            case 6:
                this.f2814d = this.f2813c.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
        this.f2815e = (Parcelable) this.f2813c;
    }

    @Deprecated
    /* renamed from: n */
    public Icon m25592n() {
        return m25591o(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r0 >= 26) goto L20;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Icon m25591o(Context context) {
        Bitmap bitmap;
        Icon createWithResource;
        Bitmap bitmap2;
        switch (this.f2812b) {
            case -1:
                return (Icon) this.f2813c;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                bitmap = (Bitmap) this.f2813c;
                createWithResource = Icon.createWithBitmap(bitmap);
                break;
            case 2:
                createWithResource = Icon.createWithResource(m25601e(), this.f2816f);
                break;
            case 3:
                createWithResource = Icon.createWithData((byte[]) this.f2813c, this.f2816f, this.f2817g);
                break;
            case 4:
                createWithResource = Icon.createWithContentUri((String) this.f2813c);
                break;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    bitmap2 = (Bitmap) this.f2813c;
                    bitmap = m25605a(bitmap2, false);
                    createWithResource = Icon.createWithBitmap(bitmap);
                    break;
                } else {
                    bitmap2 = (Bitmap) this.f2813c;
                    createWithResource = Icon.createWithAdaptiveBitmap(bitmap2);
                    break;
                }
            case 6:
                if (context == null) {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + m25597i());
                }
                InputStream m25595k = m25595k(context);
                if (m25595k == null) {
                    throw new IllegalStateException("Cannot load adaptive icon from uri: " + m25597i());
                }
                int i = Build.VERSION.SDK_INT;
                bitmap2 = BitmapFactory.decodeStream(m25595k);
                break;
        }
        ColorStateList colorStateList = this.f2818h;
        if (colorStateList != null) {
            createWithResource.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f2819i;
        if (mode != f2811a) {
            createWithResource.setTintMode(mode);
        }
        return createWithResource;
    }

    public String toString() {
        int height;
        if (this.f2812b == -1) {
            return String.valueOf(this.f2813c);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m25590p(this.f2812b));
        switch (this.f2812b) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f2813c).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f2813c).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(m25601e());
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m25603c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f2816f);
                if (this.f2817g != 0) {
                    sb.append(" off=");
                    height = this.f2817g;
                    sb.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f2813c);
                break;
        }
        if (this.f2818h != null) {
            sb.append(" tint=");
            sb.append(this.f2818h);
        }
        if (this.f2819i != f2811a) {
            sb.append(" mode=");
            sb.append(this.f2819i);
        }
        sb.append(")");
        return sb.toString();
    }
}
