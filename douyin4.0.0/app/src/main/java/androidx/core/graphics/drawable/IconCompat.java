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
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.p032h.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.android.exoplayer2.C2423C;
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

    /* renamed from: A */
    private static final String f4742A = "obj";

    /* renamed from: B */
    private static final String f4743B = "int1";

    /* renamed from: C */
    private static final String f4744C = "int2";

    /* renamed from: D */
    private static final String f4745D = "tint_list";

    /* renamed from: E */
    private static final String f4746E = "tint_mode";

    /* renamed from: a */
    public static final int f4747a = -1;

    /* renamed from: b */
    public static final int f4748b = 1;

    /* renamed from: c */
    public static final int f4749c = 2;

    /* renamed from: d */
    public static final int f4750d = 3;

    /* renamed from: e */
    public static final int f4751e = 4;

    /* renamed from: f */
    public static final int f4752f = 5;

    /* renamed from: g */
    public static final int f4753g = 6;

    /* renamed from: o */
    static final PorterDuff.Mode f4754o = PorterDuff.Mode.SRC_IN;

    /* renamed from: r */
    private static final String f4755r = "IconCompat";

    /* renamed from: s */
    private static final float f4756s = 0.25f;

    /* renamed from: t */
    private static final float f4757t = 0.6666667f;

    /* renamed from: u */
    private static final float f4758u = 0.9166667f;

    /* renamed from: v */
    private static final float f4759v = 0.010416667f;

    /* renamed from: w */
    private static final float f4760w = 0.020833334f;

    /* renamed from: x */
    private static final int f4761x = 61;

    /* renamed from: y */
    private static final int f4762y = 30;

    /* renamed from: z */
    private static final String f4763z = "type";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: h */
    public int f4764h;

    /* renamed from: i */
    Object f4765i;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: j */
    public byte[] f4766j;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: k */
    public Parcelable f4767k;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: l */
    public int f4768l;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: m */
    public int f4769m;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: n */
    public ColorStateList f4770n;

    /* renamed from: p */
    PorterDuff.Mode f4771p;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: q */
    public String f4772q;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface IconType {
    }

    /* renamed from: b */
    private static String m39509b(int i) {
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

    /* renamed from: a */
    public static IconCompat m39524a(Context context, @DrawableRes int i) {
        if (context != null) {
            return m39519a(context.getResources(), context.getPackageName(), i);
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static IconCompat m39519a(Resources resources, String str, @DrawableRes int i) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        } else if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f4768l = i;
            if (resources != null) {
                try {
                    iconCompat.f4765i = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f4765i = str;
            }
            return iconCompat;
        } else {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
    }

    /* renamed from: a */
    public static IconCompat m39518a(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(1);
            iconCompat.f4765i = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    /* renamed from: b */
    public static IconCompat m39507b(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(5);
            iconCompat.f4765i = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    /* renamed from: a */
    public static IconCompat m39511a(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            IconCompat iconCompat = new IconCompat(3);
            iconCompat.f4765i = bArr;
            iconCompat.f4768l = i;
            iconCompat.f4769m = i2;
            return iconCompat;
        }
        throw new IllegalArgumentException("Data must not be null.");
    }

    /* renamed from: a */
    public static IconCompat m39512a(String str) {
        if (str != null) {
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f4765i = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    /* renamed from: a */
    public static IconCompat m39514a(Uri uri) {
        if (uri != null) {
            return m39512a(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @NonNull
    /* renamed from: b */
    public static IconCompat m39504b(@NonNull String str) {
        if (str != null) {
            IconCompat iconCompat = new IconCompat(6);
            iconCompat.f4765i = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @NonNull
    /* renamed from: b */
    public static IconCompat m39505b(@NonNull Uri uri) {
        if (uri != null) {
            return m39504b(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public IconCompat() {
        this.f4764h = -1;
        this.f4766j = null;
        this.f4767k = null;
        this.f4768l = 0;
        this.f4769m = 0;
        this.f4770n = null;
        this.f4771p = f4754o;
        this.f4772q = null;
    }

    private IconCompat(int i) {
        this.f4764h = -1;
        this.f4766j = null;
        this.f4767k = null;
        this.f4768l = 0;
        this.f4769m = 0;
        this.f4770n = null;
        this.f4771p = f4754o;
        this.f4772q = null;
        this.f4764h = i;
    }

    /* renamed from: a */
    public int m39527a() {
        if (this.f4764h != -1 || Build.VERSION.SDK_INT < 23) {
            return this.f4764h;
        }
        return m39501c((Icon) this.f4765i);
    }

    @NonNull
    /* renamed from: b */
    public String m39510b() {
        if (this.f4764h == -1 && Build.VERSION.SDK_INT >= 23) {
            return m39498d((Icon) this.f4765i);
        }
        if (this.f4764h == 2) {
            return ((String) this.f4765i).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    @IdRes
    /* renamed from: c */
    public int m39503c() {
        if (this.f4764h == -1 && Build.VERSION.SDK_INT >= 23) {
            return m39495e((Icon) this.f4765i);
        }
        if (this.f4764h == 2) {
            return this.f4768l;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public Bitmap m39500d() {
        if (this.f4764h != -1 || Build.VERSION.SDK_INT < 23) {
            int i = this.f4764h;
            if (i == 1) {
                return (Bitmap) this.f4765i;
            }
            if (i == 5) {
                return m39517a((Bitmap) this.f4765i, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
        Object obj = this.f4765i;
        if (obj instanceof Bitmap) {
            return (Bitmap) obj;
        }
        return null;
    }

    @NonNull
    /* renamed from: e */
    public Uri m39497e() {
        if (this.f4764h == -1 && Build.VERSION.SDK_INT >= 23) {
            return m39493f((Icon) this.f4765i);
        }
        int i = this.f4764h;
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.f4765i);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* renamed from: a */
    public IconCompat m39526a(@ColorInt int i) {
        return m39520a(ColorStateList.valueOf(i));
    }

    /* renamed from: a */
    public IconCompat m39520a(ColorStateList colorStateList) {
        this.f4770n = colorStateList;
        return this;
    }

    /* renamed from: a */
    public IconCompat m39516a(PorterDuff.Mode mode) {
        this.f4771p = mode;
        return this;
    }

    @NonNull
    @RequiresApi(23)
    @Deprecated
    /* renamed from: f */
    public Icon m39494f() {
        return m39525a((Context) null);
    }

    @NonNull
    @RequiresApi(23)
    /* renamed from: a */
    public Icon m39525a(@Nullable Context context) {
        Icon icon;
        int i = this.f4764h;
        if (i == -1) {
            return (Icon) this.f4765i;
        }
        switch (i) {
            case 1:
                icon = Icon.createWithBitmap((Bitmap) this.f4765i);
                break;
            case 2:
                icon = Icon.createWithResource(m39510b(), this.f4768l);
                break;
            case 3:
                icon = Icon.createWithData((byte[]) this.f4765i, this.f4768l, this.f4769m);
                break;
            case 4:
                icon = Icon.createWithContentUri((String) this.f4765i);
                break;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    icon = Icon.createWithBitmap(m39517a((Bitmap) this.f4765i, false));
                    break;
                } else {
                    icon = Icon.createWithAdaptiveBitmap((Bitmap) this.f4765i);
                    break;
                }
            case 6:
                if (context != null) {
                    InputStream e = m39496e(context);
                    if (e != null) {
                        if (Build.VERSION.SDK_INT < 26) {
                            icon = Icon.createWithBitmap(m39517a(BitmapFactory.decodeStream(e), false));
                            break;
                        } else {
                            icon = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(e));
                            break;
                        }
                    } else {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + m39497e());
                    }
                } else {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + m39497e());
                }
            default:
                throw new IllegalArgumentException("Unknown type");
        }
        ColorStateList colorStateList = this.f4770n;
        if (colorStateList != null) {
            icon.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f4771p;
        if (mode != f4754o) {
            icon.setTintMode(mode);
        }
        return icon;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public void m39508b(@NonNull Context context) {
        if (this.f4764h == 2) {
            String str = (String) this.f4765i;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                int identifier = m39522a(context, str5).getIdentifier(str4, str3, str5);
                if (this.f4768l != identifier) {
                    Log.i(f4755r, "Id has changed for " + str5 + "/" + str4);
                    this.f4768l = identifier;
                }
            }
        }
    }

    @Nullable
    /* renamed from: c */
    public Drawable m39502c(@NonNull Context context) {
        m39508b(context);
        if (Build.VERSION.SDK_INT >= 23) {
            return m39525a(context).loadDrawable(context);
        }
        Drawable d = m39499d(context);
        if (!(d == null || (this.f4770n == null && this.f4771p == f4754o))) {
            d.mutate();
            DrawableCompat.m39487a(d, this.f4770n);
            DrawableCompat.m39484a(d, this.f4771p);
        }
        return d;
    }

    /* renamed from: d */
    private Drawable m39499d(Context context) {
        switch (this.f4764h) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.f4765i);
            case 2:
                String b = m39510b();
                if (TextUtils.isEmpty(b)) {
                    b = context.getPackageName();
                }
                try {
                    return ResourcesCompat.m39601a(m39522a(context, b), this.f4768l, context.getTheme());
                } catch (RuntimeException e) {
                    Log.e(f4755r, String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.f4768l), this.f4765i), e);
                    break;
                }
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.f4765i, this.f4768l, this.f4769m));
            case 4:
                InputStream e2 = m39496e(context);
                if (e2 != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(e2));
                }
                break;
            case 5:
                return new BitmapDrawable(context.getResources(), m39517a((Bitmap) this.f4765i, false));
            case 6:
                InputStream e3 = m39496e(context);
                if (e3 != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        return new AdaptiveIconDrawable(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(e3)));
                    }
                    return new BitmapDrawable(context.getResources(), m39517a(BitmapFactory.decodeStream(e3), false));
                }
                break;
        }
        return null;
    }

    /* renamed from: e */
    private InputStream m39496e(Context context) {
        Uri e = m39497e();
        String scheme = e.getScheme();
        if (FirebaseAnalytics.C4375b.f24926N.equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(e);
            } catch (Exception e2) {
                Log.w(f4755r, "Unable to load image from URI: " + e, e2);
                return null;
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f4765i));
            } catch (FileNotFoundException e3) {
                Log.w(f4755r, "Unable to load image from path: " + e, e3);
                return null;
            }
        }
    }

    /* renamed from: a */
    private static Resources m39522a(Context context, String str) {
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
            Log.e(f4755r, String.format("Unable to find pkg=%s for icon", str), e);
            return null;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m39521a(@NonNull Intent intent, @Nullable Drawable drawable, @NonNull Context context) {
        Bitmap bitmap;
        m39508b(context);
        int i = this.f4764h;
        if (i != 5) {
            switch (i) {
                case 1:
                    bitmap = (Bitmap) this.f4765i;
                    if (drawable != null) {
                        bitmap = bitmap.copy(bitmap.getConfig(), true);
                        break;
                    }
                    break;
                case 2:
                    try {
                        Context createPackageContext = context.createPackageContext(m39510b(), 0);
                        if (drawable == null) {
                            intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(createPackageContext, this.f4768l));
                            return;
                        }
                        Drawable a = ContextCompat.m39737a(createPackageContext, this.f4768l);
                        if (a.getIntrinsicWidth() > 0 && a.getIntrinsicHeight() > 0) {
                            bitmap = Bitmap.createBitmap(a.getIntrinsicWidth(), a.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                            a.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            a.draw(new Canvas(bitmap));
                            break;
                        }
                        int launcherLargeIconSize = ((ActivityManager) createPackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                        bitmap = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                        a.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        a.draw(new Canvas(bitmap));
                    } catch (PackageManager.NameNotFoundException e) {
                        throw new IllegalArgumentException("Can't find package " + this.f4765i, e);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
        } else {
            bitmap = m39517a((Bitmap) this.f4765i, true);
        }
        if (drawable != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmap));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmap);
    }

    /* renamed from: g */
    public Bundle m39492g() {
        Bundle bundle = new Bundle();
        int i = this.f4764h;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    bundle.putParcelable(f4742A, (Bitmap) this.f4765i);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle.putString(f4742A, (String) this.f4765i);
                    break;
                case 3:
                    bundle.putByteArray(f4742A, (byte[]) this.f4765i);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid icon");
            }
        } else {
            bundle.putParcelable(f4742A, (Parcelable) this.f4765i);
        }
        bundle.putInt("type", this.f4764h);
        bundle.putInt(f4743B, this.f4768l);
        bundle.putInt(f4744C, this.f4769m);
        ColorStateList colorStateList = this.f4770n;
        if (colorStateList != null) {
            bundle.putParcelable(f4745D, colorStateList);
        }
        PorterDuff.Mode mode = this.f4771p;
        if (mode != f4754o) {
            bundle.putString(f4746E, mode.name());
        }
        return bundle;
    }

    @NonNull
    public String toString() {
        if (this.f4764h == -1) {
            return String.valueOf(this.f4765i);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m39509b(this.f4764h));
        switch (this.f4764h) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f4765i).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f4765i).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(m39510b());
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m39503c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f4768l);
                if (this.f4769m != 0) {
                    sb.append(" off=");
                    sb.append(this.f4769m);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f4765i);
                break;
        }
        if (this.f4770n != null) {
            sb.append(" tint=");
            sb.append(this.f4770n);
        }
        if (this.f4771p != f4754o) {
            sb.append(" mode=");
            sb.append(this.f4771p);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    /* renamed from: a */
    public void mo35286a(boolean z) {
        this.f4772q = this.f4771p.name();
        int i = this.f4764h;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    if (z) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ((Bitmap) this.f4765i).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                        this.f4766j = byteArrayOutputStream.toByteArray();
                        return;
                    }
                    this.f4767k = (Parcelable) this.f4765i;
                    return;
                case 2:
                    this.f4766j = ((String) this.f4765i).getBytes(Charset.forName(C2423C.f15177k));
                    return;
                case 3:
                    this.f4766j = (byte[]) this.f4765i;
                    return;
                case 4:
                case 6:
                    this.f4766j = this.f4765i.toString().getBytes(Charset.forName(C2423C.f15177k));
                    return;
                default:
                    return;
            }
        } else if (!z) {
            this.f4767k = (Parcelable) this.f4765i;
        } else {
            throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    /* renamed from: h */
    public void mo35285h() {
        this.f4771p = PorterDuff.Mode.valueOf(this.f4772q);
        int i = this.f4764h;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    Parcelable parcelable = this.f4767k;
                    if (parcelable != null) {
                        this.f4765i = parcelable;
                        return;
                    }
                    byte[] bArr = this.f4766j;
                    this.f4765i = bArr;
                    this.f4764h = 3;
                    this.f4768l = 0;
                    this.f4769m = bArr.length;
                    return;
                case 2:
                case 4:
                case 6:
                    this.f4765i = new String(this.f4766j, Charset.forName(C2423C.f15177k));
                    return;
                case 3:
                    this.f4765i = this.f4766j;
                    return;
                default:
                    return;
            }
        } else {
            Parcelable parcelable2 = this.f4767k;
            if (parcelable2 != null) {
                this.f4765i = parcelable2;
                return;
            }
            throw new IllegalArgumentException("Invalid icon");
        }
    }

    @Nullable
    /* renamed from: a */
    public static IconCompat m39513a(@NonNull Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.f4768l = bundle.getInt(f4743B);
        iconCompat.f4769m = bundle.getInt(f4744C);
        if (bundle.containsKey(f4745D)) {
            iconCompat.f4770n = (ColorStateList) bundle.getParcelable(f4745D);
        }
        if (bundle.containsKey(f4746E)) {
            iconCompat.f4771p = PorterDuff.Mode.valueOf(bundle.getString(f4746E));
        }
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    break;
                case 2:
                case 4:
                case 6:
                    iconCompat.f4765i = bundle.getString(f4742A);
                    break;
                case 3:
                    iconCompat.f4765i = bundle.getByteArray(f4742A);
                    break;
                default:
                    Log.w(f4755r, "Unknown type " + i);
                    return null;
            }
            return iconCompat;
        }
        iconCompat.f4765i = bundle.getParcelable(f4742A);
        return iconCompat;
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: a */
    public static IconCompat m39523a(@NonNull Context context, @NonNull Icon icon) {
        Preconditions.m39339a(icon);
        int c = m39501c(icon);
        if (c == 2) {
            String d = m39498d(icon);
            try {
                return m39519a(m39522a(context, d), d, m39495e(icon));
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else if (c == 4) {
            return m39514a(m39493f(icon));
        } else {
            if (c == 6) {
                return m39505b(m39493f(icon));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f4765i = icon;
            return iconCompat;
        }
    }

    @Nullable
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static IconCompat m39515a(@NonNull Icon icon) {
        Preconditions.m39339a(icon);
        int c = m39501c(icon);
        if (c == 2) {
            return m39519a((Resources) null, m39498d(icon), m39495e(icon));
        }
        if (c == 4) {
            return m39514a(m39493f(icon));
        }
        if (c == 6) {
            return m39505b(m39493f(icon));
        }
        IconCompat iconCompat = new IconCompat(-1);
        iconCompat.f4765i = icon;
        return iconCompat;
    }

    @Nullable
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public static IconCompat m39506b(@NonNull Icon icon) {
        if (m39501c(icon) == 2 && m39495e(icon) == 0) {
            return null;
        }
        return m39515a(icon);
    }

    @RequiresApi(23)
    /* renamed from: c */
    private static int m39501c(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e(f4755r, "Unable to get icon type " + icon, e);
            return -1;
        } catch (NoSuchMethodException e2) {
            Log.e(f4755r, "Unable to get icon type " + icon, e2);
            return -1;
        } catch (InvocationTargetException e3) {
            Log.e(f4755r, "Unable to get icon type " + icon, e3);
            return -1;
        }
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: d */
    private static String m39498d(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e(f4755r, "Unable to get icon package", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e(f4755r, "Unable to get icon package", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e(f4755r, "Unable to get icon package", e3);
            return null;
        }
    }

    @DrawableRes
    @IdRes
    @RequiresApi(23)
    /* renamed from: e */
    private static int m39495e(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e(f4755r, "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            Log.e(f4755r, "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            Log.e(f4755r, "Unable to get icon resource", e3);
            return 0;
        }
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: f */
    private static Uri m39493f(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e(f4755r, "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e(f4755r, "Unable to get icon uri", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e(f4755r, "Unable to get icon uri", e3);
            return null;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    static Bitmap m39517a(Bitmap bitmap, boolean z) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * f4757t);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f = min;
        float f2 = 0.5f * f;
        float f3 = f4758u * f2;
        if (z) {
            float f4 = f4759v * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * f4760w, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(ViewCompat.f5179s);
        BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2, (-(bitmap.getHeight() - min)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }
}
