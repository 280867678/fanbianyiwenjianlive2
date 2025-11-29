package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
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
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.c;
import androidx.core.content.res.f;
import androidx.core.i.i;
import androidx.core.view.ViewCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.android.exoplayer2.C;
import com.google.firebase.analytics.FirebaseAnalytics;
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
    private static final String A = "int1";
    private static final String B = "int2";
    private static final String C = "tint_list";
    private static final String D = "tint_mode";
    static final PorterDuff.Mode E = PorterDuff.Mode.SRC_IN;
    private static final String j = "IconCompat";
    public static final int k = -1;
    public static final int l = 1;
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 4;
    public static final int p = 5;
    public static final int q = 6;
    private static final float r = 0.25f;
    private static final float s = 0.6666667f;
    private static final float t = 0.9166667f;
    private static final float u = 0.010416667f;
    private static final float v = 0.020833334f;
    private static final int w = 61;
    private static final int x = 30;
    private static final String y = "type";
    private static final String z = "obj";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: a  reason: collision with root package name */
    public int f885a;

    /* renamed from: b  reason: collision with root package name */
    Object f886b;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: c  reason: collision with root package name */
    public byte[] f887c;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f888d;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int e;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int f;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ColorStateList g;
    PorterDuff.Mode h;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String i;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface IconType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public IconCompat() {
        this.f885a = -1;
        this.f887c = null;
        this.f888d = null;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = E;
        this.i = null;
    }

    public static IconCompat a(Context context, @DrawableRes int i) {
        if (context != null) {
            return a(context.getResources(), context.getPackageName(), i);
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    public static IconCompat b(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(1);
            iconCompat.f886b = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    private static String b(int i) {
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

    private InputStream d(Context context) {
        Uri m2 = m();
        String scheme = m2.getScheme();
        if (FirebaseAnalytics.b.N.equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(m2);
            } catch (Exception e) {
                Log.w(j, "Unable to load image from URI: " + m2, e);
                return null;
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f886b));
            } catch (FileNotFoundException e2) {
                Log.w(j, "Unable to load image from path: " + m2, e2);
                return null;
            }
        }
    }

    private Drawable e(Context context) {
        switch (this.f885a) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.f886b);
            case 2:
                String k2 = k();
                if (TextUtils.isEmpty(k2)) {
                    k2 = context.getPackageName();
                }
                try {
                    return f.c(a(context, k2), this.e, context.getTheme());
                } catch (RuntimeException e) {
                    Log.e(j, String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.e), this.f886b), e);
                    break;
                }
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.f886b, this.e, this.f));
            case 4:
                InputStream d2 = d(context);
                if (d2 != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(d2));
                }
                break;
            case 5:
                return new BitmapDrawable(context.getResources(), a((Bitmap) this.f886b, false));
            case 6:
                InputStream d3 = d(context);
                if (d3 != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        return new AdaptiveIconDrawable(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(d3)));
                    }
                    return new BitmapDrawable(context.getResources(), a(BitmapFactory.decodeStream(d3), false));
                }
                break;
        }
        return null;
    }

    @Nullable
    @RequiresApi(23)
    private static Uri f(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e(j, "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e(j, "Unable to get icon uri", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e(j, "Unable to get icon uri", e3);
            return null;
        }
    }

    @NonNull
    @RequiresApi(23)
    public Icon c(@Nullable Context context) {
        Icon icon;
        switch (this.f885a) {
            case -1:
                return (Icon) this.f886b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                icon = Icon.createWithBitmap((Bitmap) this.f886b);
                break;
            case 2:
                icon = Icon.createWithResource(k(), this.e);
                break;
            case 3:
                icon = Icon.createWithData((byte[]) this.f886b, this.e, this.f);
                break;
            case 4:
                icon = Icon.createWithContentUri((String) this.f886b);
                break;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    icon = Icon.createWithBitmap(a((Bitmap) this.f886b, false));
                    break;
                } else {
                    icon = Icon.createWithAdaptiveBitmap((Bitmap) this.f886b);
                    break;
                }
            case 6:
                if (context != null) {
                    InputStream d2 = d(context);
                    if (d2 != null) {
                        if (Build.VERSION.SDK_INT < 26) {
                            icon = Icon.createWithBitmap(a(BitmapFactory.decodeStream(d2), false));
                            break;
                        } else {
                            icon = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(d2));
                            break;
                        }
                    } else {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + m());
                    }
                } else {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + m());
                }
        }
        ColorStateList colorStateList = this.g;
        if (colorStateList != null) {
            icon.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.h;
        if (mode != E) {
            icon.setTintMode(mode);
        }
        return icon;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void h() {
        this.h = PorterDuff.Mode.valueOf(this.i);
        switch (this.f885a) {
            case -1:
                Parcelable parcelable = this.f888d;
                if (parcelable != null) {
                    this.f886b = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f888d;
                if (parcelable2 != null) {
                    this.f886b = parcelable2;
                    return;
                }
                byte[] bArr = this.f887c;
                this.f886b = bArr;
                this.f885a = 3;
                this.e = 0;
                this.f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                this.f886b = new String(this.f887c, Charset.forName(C.k));
                return;
            case 3:
                this.f886b = this.f887c;
                return;
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public Bitmap i() {
        if (this.f885a != -1 || Build.VERSION.SDK_INT < 23) {
            int i = this.f885a;
            if (i == 1) {
                return (Bitmap) this.f886b;
            }
            if (i == 5) {
                return a((Bitmap) this.f886b, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
        Object obj = this.f886b;
        if (obj instanceof Bitmap) {
            return (Bitmap) obj;
        }
        return null;
    }

    @IdRes
    public int j() {
        if (this.f885a == -1 && Build.VERSION.SDK_INT >= 23) {
            return c((Icon) this.f886b);
        }
        if (this.f885a == 2) {
            return this.e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public String k() {
        if (this.f885a == -1 && Build.VERSION.SDK_INT >= 23) {
            return d((Icon) this.f886b);
        }
        if (this.f885a == 2) {
            return ((String) this.f886b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int l() {
        if (this.f885a != -1 || Build.VERSION.SDK_INT < 23) {
            return this.f885a;
        }
        return e((Icon) this.f886b);
    }

    @NonNull
    public Uri m() {
        if (this.f885a == -1 && Build.VERSION.SDK_INT >= 23) {
            return f((Icon) this.f886b);
        }
        int i = this.f885a;
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.f886b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @NonNull
    @RequiresApi(23)
    @Deprecated
    public Icon n() {
        return c((Context) null);
    }

    @NonNull
    public String toString() {
        if (this.f885a == -1) {
            return String.valueOf(this.f886b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(b(this.f885a));
        switch (this.f885a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f886b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f886b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(k());
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(j())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.e);
                if (this.f != 0) {
                    sb.append(" off=");
                    sb.append(this.f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f886b);
                break;
        }
        if (this.g != null) {
            sb.append(" tint=");
            sb.append(this.g);
        }
        if (this.h != E) {
            sb.append(" mode=");
            sb.append(this.h);
        }
        sb.append(")");
        return sb.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat a(Resources resources, String str, @DrawableRes int i) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        } else if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.e = i;
            if (resources != null) {
                try {
                    iconCompat.f886b = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f886b = str;
            }
            return iconCompat;
        } else {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
    }

    public static IconCompat b(String str) {
        if (str != null) {
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f886b = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    public static IconCompat b(Uri uri) {
        if (uri != null) {
            return b(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @Nullable
    @RequiresApi(23)
    private static String d(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e(j, "Unable to get icon package", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e(j, "Unable to get icon package", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e(j, "Unable to get icon package", e3);
            return null;
        }
    }

    @Nullable
    public Drawable b(@NonNull Context context) {
        a(context);
        if (Build.VERSION.SDK_INT >= 23) {
            return c(context).loadDrawable(context);
        }
        Drawable e = e(context);
        if (!(e == null || (this.g == null && this.h == E))) {
            e.mutate();
            a.a(e, this.g);
            a.a(e, this.h);
        }
        return e;
    }

    private IconCompat(int i) {
        this.f885a = -1;
        this.f887c = null;
        this.f888d = null;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = E;
        this.i = null;
        this.f885a = i;
    }

    public static IconCompat a(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(5);
            iconCompat.f886b = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    public static IconCompat a(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            IconCompat iconCompat = new IconCompat(3);
            iconCompat.f886b = bArr;
            iconCompat.e = i;
            iconCompat.f = i2;
            return iconCompat;
        }
        throw new IllegalArgumentException("Data must not be null.");
    }

    @Nullable
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat b(@NonNull Icon icon) {
        if (e(icon) == 2 && c(icon) == 0) {
            return null;
        }
        return a(icon);
    }

    @NonNull
    public static IconCompat a(@NonNull String str) {
        if (str != null) {
            IconCompat iconCompat = new IconCompat(6);
            iconCompat.f886b = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @NonNull
    public static IconCompat a(@NonNull Uri uri) {
        if (uri != null) {
            return a(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    public IconCompat a(@ColorInt int i) {
        return a(ColorStateList.valueOf(i));
    }

    public IconCompat a(ColorStateList colorStateList) {
        this.g = colorStateList;
        return this;
    }

    public IconCompat a(PorterDuff.Mode mode) {
        this.h = mode;
        return this;
    }

    @DrawableRes
    @IdRes
    @RequiresApi(23)
    private static int c(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e(j, "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            Log.e(j, "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            Log.e(j, "Unable to get icon resource", e3);
            return 0;
        }
    }

    @RequiresApi(23)
    private static int e(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e(j, "Unable to get icon type " + icon, e);
            return -1;
        } catch (NoSuchMethodException e2) {
            Log.e(j, "Unable to get icon type " + icon, e2);
            return -1;
        } catch (InvocationTargetException e3) {
            Log.e(j, "Unable to get icon type " + icon, e3);
            return -1;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(@NonNull Context context) {
        if (this.f885a == 2) {
            String str = (String) this.f886b;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                int identifier = a(context, str5).getIdentifier(str4, str3, str5);
                if (this.e != identifier) {
                    Log.i(j, "Id has changed for " + str5 + "/" + str4);
                    this.e = identifier;
                }
            }
        }
    }

    private static Resources a(Context context, String str) {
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
            Log.e(j, String.format("Unable to find pkg=%s for icon", str), e);
            return null;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(@NonNull Intent intent, @Nullable Drawable drawable, @NonNull Context context) {
        Bitmap bitmap;
        a(context);
        int i = this.f885a;
        if (i == 1) {
            bitmap = (Bitmap) this.f886b;
            if (drawable != null) {
                bitmap = bitmap.copy(bitmap.getConfig(), true);
            }
        } else if (i == 2) {
            try {
                Context createPackageContext = context.createPackageContext(k(), 0);
                if (drawable == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(createPackageContext, this.e));
                    return;
                }
                Drawable c2 = c.c(createPackageContext, this.e);
                if (c2.getIntrinsicWidth() > 0 && c2.getIntrinsicHeight() > 0) {
                    bitmap = Bitmap.createBitmap(c2.getIntrinsicWidth(), c2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    c2.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    c2.draw(new Canvas(bitmap));
                }
                int launcherLargeIconSize = ((ActivityManager) createPackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                bitmap = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                c2.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                c2.draw(new Canvas(bitmap));
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalArgumentException("Can't find package " + this.f886b, e);
            }
        } else if (i == 5) {
            bitmap = a((Bitmap) this.f886b, true);
        } else {
            throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
        }
        if (drawable != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmap));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmap);
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        switch (this.f885a) {
            case -1:
                bundle.putParcelable(z, (Parcelable) this.f886b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable(z, (Bitmap) this.f886b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString(z, (String) this.f886b);
                break;
            case 3:
                bundle.putByteArray(z, (byte[]) this.f886b);
                break;
        }
        bundle.putInt("type", this.f885a);
        bundle.putInt(A, this.e);
        bundle.putInt(B, this.f);
        ColorStateList colorStateList = this.g;
        if (colorStateList != null) {
            bundle.putParcelable(C, colorStateList);
        }
        PorterDuff.Mode mode = this.h;
        if (mode != E) {
            bundle.putString(D, mode.name());
        }
        return bundle;
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void a(boolean z2) {
        this.i = this.h.name();
        switch (this.f885a) {
            case -1:
                if (!z2) {
                    this.f888d = (Parcelable) this.f886b;
                    return;
                }
                throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z2) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f886b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f887c = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.f888d = (Parcelable) this.f886b;
                return;
            case 2:
                this.f887c = ((String) this.f886b).getBytes(Charset.forName(C.k));
                return;
            case 3:
                this.f887c = (byte[]) this.f886b;
                return;
            case 4:
            case 6:
                this.f887c = this.f886b.toString().getBytes(Charset.forName(C.k));
                return;
        }
    }

    @Nullable
    public static IconCompat a(@NonNull Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.e = bundle.getInt(A);
        iconCompat.f = bundle.getInt(B);
        if (bundle.containsKey(C)) {
            iconCompat.g = (ColorStateList) bundle.getParcelable(C);
        }
        if (bundle.containsKey(D)) {
            iconCompat.h = PorterDuff.Mode.valueOf(bundle.getString(D));
        }
        switch (i) {
            case -1:
            case 1:
            case 5:
                iconCompat.f886b = bundle.getParcelable(z);
                break;
            case 0:
            default:
                Log.w(j, "Unknown type " + i);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f886b = bundle.getString(z);
                break;
            case 3:
                iconCompat.f886b = bundle.getByteArray(z);
                break;
        }
        return iconCompat;
    }

    @Nullable
    @RequiresApi(23)
    public static IconCompat a(@NonNull Context context, @NonNull Icon icon) {
        i.a(icon);
        int e = e(icon);
        if (e == 2) {
            String d2 = d(icon);
            try {
                return a(a(context, d2), d2, c(icon));
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else if (e == 4) {
            return b(f(icon));
        } else {
            if (e == 6) {
                return a(f(icon));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f886b = icon;
            return iconCompat;
        }
    }

    @Nullable
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat a(@NonNull Icon icon) {
        i.a(icon);
        int e = e(icon);
        if (e == 2) {
            return a((Resources) null, d(icon), c(icon));
        }
        if (e == 4) {
            return b(f(icon));
        }
        if (e == 6) {
            return a(f(icon));
        }
        IconCompat iconCompat = new IconCompat(-1);
        iconCompat.f886b = icon;
        return iconCompat;
    }

    @VisibleForTesting
    static Bitmap a(Bitmap bitmap, boolean z2) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * s);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f = min;
        float f2 = 0.5f * f;
        float f3 = t * f2;
        if (z2) {
            float f4 = u * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * v, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(ViewCompat.t);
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
