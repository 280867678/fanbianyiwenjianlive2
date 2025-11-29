package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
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
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.ResourcesCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import com.tencent.smtt.sdk.WebView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: a */
    public static final PorterDuff.Mode f3300a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public int f3301b;

    /* renamed from: c */
    public Object f3302c;

    /* renamed from: d */
    public byte[] f3303d;

    /* renamed from: e */
    public Parcelable f3304e;

    /* renamed from: f */
    public int f3305f;

    /* renamed from: g */
    public int f3306g;

    /* renamed from: h */
    public ColorStateList f3307h;

    /* renamed from: i */
    public PorterDuff.Mode f3308i;

    /* renamed from: j */
    public String f3309j;

    /* renamed from: k */
    public String f3310k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IconType {
    }

    public IconCompat() {
        this.f3301b = -1;
        this.f3303d = null;
        this.f3304e = null;
        this.f3305f = 0;
        this.f3306g = 0;
        this.f3307h = null;
        this.f3308i = f3300a;
        this.f3309j = null;
    }

    /* renamed from: a */
    public static IconCompat m39950a(Context context, @DrawableRes int i) {
        if (context != null) {
            return m39948a(context.getResources(), context.getPackageName(), i);
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    /* renamed from: a */
    public static String m39952a(int i) {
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
                return NetInfoModule.CONNECTION_TYPE_UNKNOWN;
        }
    }

    @Nullable
    /* renamed from: b */
    public Bitmap m39944b() {
        if (this.f3301b != -1 || Build.VERSION.SDK_INT < 23) {
            int i = this.f3301b;
            if (i == 1) {
                return (Bitmap) this.f3302c;
            }
            if (i == 5) {
                return m39947a((Bitmap) this.f3302c, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
        Object obj = this.f3302c;
        if (obj instanceof Bitmap) {
            return (Bitmap) obj;
        }
        return null;
    }

    @IdRes
    /* renamed from: c */
    public int m39941c() {
        if (this.f3301b == -1 && Build.VERSION.SDK_INT >= 23) {
            return m39946a((Icon) this.f3302c);
        }
        if (this.f3301b == 2) {
            return this.f3305f;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    /* renamed from: d */
    public String m39938d() {
        if (this.f3301b == -1 && Build.VERSION.SDK_INT >= 23) {
            return m39942b((Icon) this.f3302c);
        }
        if (this.f3301b != 2) {
            throw new IllegalStateException("called getResPackage() on " + this);
        } else if (TextUtils.isEmpty(this.f3310k)) {
            return ((String) this.f3302c).split(":", -1)[0];
        } else {
            return this.f3310k;
        }
    }

    /* renamed from: e */
    public int m39935e() {
        if (this.f3301b != -1 || Build.VERSION.SDK_INT < 23) {
            return this.f3301b;
        }
        return m39939c((Icon) this.f3302c);
    }

    @NonNull
    /* renamed from: f */
    public Uri m39933f() {
        if (this.f3301b == -1 && Build.VERSION.SDK_INT >= 23) {
            return m39936d((Icon) this.f3302c);
        }
        int i = this.f3301b;
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.f3302c);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* renamed from: g */
    public void m39932g() {
        this.f3308i = PorterDuff.Mode.valueOf(this.f3309j);
        switch (this.f3301b) {
            case -1:
                Parcelable parcelable = this.f3304e;
                if (parcelable != null) {
                    this.f3302c = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f3304e;
                if (parcelable2 != null) {
                    this.f3302c = parcelable2;
                    return;
                }
                byte[] bArr = this.f3303d;
                this.f3302c = bArr;
                this.f3301b = 3;
                this.f3305f = 0;
                this.f3306g = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                this.f3302c = new String(this.f3303d, Charset.forName("UTF-16"));
                if (this.f3301b == 2 && this.f3310k == null) {
                    this.f3310k = ((String) this.f3302c).split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f3302c = this.f3303d;
                return;
        }
    }

    @NonNull
    /* renamed from: h */
    public Bundle m39931h() {
        Bundle bundle = new Bundle();
        switch (this.f3301b) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f3302c);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f3302c);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f3302c);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f3302c);
                break;
        }
        bundle.putInt("type", this.f3301b);
        bundle.putInt("int1", this.f3305f);
        bundle.putInt("int2", this.f3306g);
        bundle.putString("string1", this.f3310k);
        ColorStateList colorStateList = this.f3307h;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f3308i;
        if (mode != f3300a) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @NonNull
    @Deprecated
    /* renamed from: i */
    public Icon m39930i() {
        return m39934e(null);
    }

    @NonNull
    public String toString() {
        if (this.f3301b == -1) {
            return String.valueOf(this.f3302c);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m39952a(this.f3301b));
        switch (this.f3301b) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f3302c).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f3302c).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f3310k);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m39941c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f3305f);
                if (this.f3306g != 0) {
                    sb.append(" off=");
                    sb.append(this.f3306g);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f3302c);
                break;
        }
        if (this.f3307h != null) {
            sb.append(" tint=");
            sb.append(this.f3307h);
        }
        if (this.f3308i != f3300a) {
            sb.append(" mode=");
            sb.append(this.f3308i);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public static IconCompat m39948a(Resources resources, String str, @DrawableRes int i) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        } else if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f3305f = i;
            if (resources != null) {
                try {
                    iconCompat.f3302c = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f3302c = str;
            }
            iconCompat.f3310k = str;
            return iconCompat;
        } else {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
    }

    @NonNull
    /* renamed from: e */
    public Icon m39934e(@Nullable Context context) {
        Icon icon;
        switch (this.f3301b) {
            case -1:
                return (Icon) this.f3302c;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                icon = Icon.createWithBitmap((Bitmap) this.f3302c);
                break;
            case 2:
                icon = Icon.createWithResource(m39938d(), this.f3305f);
                break;
            case 3:
                icon = Icon.createWithData((byte[]) this.f3302c, this.f3305f, this.f3306g);
                break;
            case 4:
                icon = Icon.createWithContentUri((String) this.f3302c);
                break;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    icon = Icon.createWithBitmap(m39947a((Bitmap) this.f3302c, false));
                    break;
                } else {
                    icon = Icon.createWithAdaptiveBitmap((Bitmap) this.f3302c);
                    break;
                }
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    icon = Icon.createWithAdaptiveBitmapContentUri(m39933f());
                    break;
                } else if (context != null) {
                    InputStream b = m39943b(context);
                    if (b != null) {
                        if (Build.VERSION.SDK_INT < 26) {
                            icon = Icon.createWithBitmap(m39947a(BitmapFactory.decodeStream(b), false));
                            break;
                        } else {
                            icon = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(b));
                            break;
                        }
                    } else {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + m39933f());
                    }
                } else {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + m39933f());
                }
        }
        ColorStateList colorStateList = this.f3307h;
        if (colorStateList != null) {
            icon.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f3308i;
        if (mode != f3300a) {
            icon.setTintMode(mode);
        }
        return icon;
    }

    @Nullable
    /* renamed from: c */
    public Drawable m39940c(@NonNull Context context) {
        m39951a(context);
        if (Build.VERSION.SDK_INT >= 23) {
            return m39934e(context).loadDrawable(context);
        }
        Drawable d = m39937d(context);
        if (!(d == null || (this.f3307h == null && this.f3308i == f3300a))) {
            d.mutate();
            DrawableCompat.m39966a(d, this.f3307h);
            DrawableCompat.m39963a(d, this.f3308i);
        }
        return d;
    }

    @Nullable
    /* renamed from: b */
    public InputStream m39943b(@NonNull Context context) {
        Uri f = m39933f();
        String scheme = f.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(f);
            } catch (Exception e) {
                Log.w("IconCompat", "Unable to load image from URI: " + f, e);
                return null;
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f3302c));
            } catch (FileNotFoundException e2) {
                Log.w("IconCompat", "Unable to load image from path: " + f, e2);
                return null;
            }
        }
    }

    /* renamed from: d */
    public final Drawable m39937d(Context context) {
        switch (this.f3301b) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.f3302c);
            case 2:
                String d = m39938d();
                if (TextUtils.isEmpty(d)) {
                    d = context.getPackageName();
                }
                try {
                    return ResourcesCompat.m40076a(m39949a(context, d), this.f3305f, context.getTheme());
                } catch (RuntimeException e) {
                    Log.e("IconCompat", String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.f3305f), this.f3302c), e);
                    break;
                }
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.f3302c, this.f3305f, this.f3306g));
            case 4:
                InputStream b = m39943b(context);
                if (b != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(b));
                }
                break;
            case 5:
                return new BitmapDrawable(context.getResources(), m39947a((Bitmap) this.f3302c, false));
            case 6:
                InputStream b2 = m39943b(context);
                if (b2 != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        return new AdaptiveIconDrawable(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(b2)));
                    }
                    return new BitmapDrawable(context.getResources(), m39947a(BitmapFactory.decodeStream(b2), false));
                }
                break;
        }
        return null;
    }

    public IconCompat(int i) {
        this.f3301b = -1;
        this.f3303d = null;
        this.f3304e = null;
        this.f3305f = 0;
        this.f3306g = 0;
        this.f3307h = null;
        this.f3308i = f3300a;
        this.f3309j = null;
        this.f3301b = i;
    }

    /* renamed from: a */
    public void m39951a(@NonNull Context context) {
        Object obj;
        if (this.f3301b == 2 && (obj = this.f3302c) != null) {
            String str = (String) obj;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                if ("0_resource_name_obfuscated".equals(str4)) {
                    Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                    return;
                }
                String d = m39938d();
                int identifier = m39949a(context, d).getIdentifier(str4, str3, str5);
                if (this.f3305f != identifier) {
                    Log.i("IconCompat", "Id has changed for " + d + " " + str);
                    this.f3305f = identifier;
                }
            }
        }
    }

    /* renamed from: c */
    public static int m39939c(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e);
            return -1;
        } catch (NoSuchMethodException e2) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e2);
            return -1;
        } catch (InvocationTargetException e3) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e3);
            return -1;
        }
    }

    @Nullable
    /* renamed from: b */
    public static String m39942b(@NonNull Icon icon) {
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

    /* renamed from: a */
    public static Resources m39949a(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", str), e);
            return null;
        }
    }

    /* renamed from: a */
    public void m39945a(boolean z) {
        this.f3309j = this.f3308i.name();
        switch (this.f3301b) {
            case -1:
                if (!z) {
                    this.f3304e = (Parcelable) this.f3302c;
                    return;
                }
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f3302c).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f3303d = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.f3304e = (Parcelable) this.f3302c;
                return;
            case 2:
                this.f3303d = ((String) this.f3302c).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f3303d = (byte[]) this.f3302c;
                return;
            case 4:
            case 6:
                this.f3303d = this.f3302c.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    @Nullable
    /* renamed from: d */
    public static Uri m39936d(@NonNull Icon icon) {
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

    @DrawableRes
    @IdRes
    /* renamed from: a */
    public static int m39946a(@NonNull Icon icon) {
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

    @VisibleForTesting
    /* renamed from: a */
    public static Bitmap m39947a(Bitmap bitmap, boolean z) {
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
        paint.setColor(WebView.NIGHT_MODE_COLOR);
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
}
