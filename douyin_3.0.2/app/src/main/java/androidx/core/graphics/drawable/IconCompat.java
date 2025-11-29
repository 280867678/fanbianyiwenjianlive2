package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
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
import androidx.core.p029h.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.android.exoplayer2.C2061C;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: a */
    public static final int f3387a = -1;

    /* renamed from: i */
    static final PorterDuff.Mode f3388i = PorterDuff.Mode.SRC_IN;

    /* renamed from: l */
    private static final String f3389l = "IconCompat";

    /* renamed from: m */
    private static final float f3390m = 0.25f;

    /* renamed from: n */
    private static final float f3391n = 0.6666667f;

    /* renamed from: o */
    private static final float f3392o = 0.9166667f;

    /* renamed from: p */
    private static final float f3393p = 0.010416667f;

    /* renamed from: q */
    private static final float f3394q = 0.020833334f;

    /* renamed from: r */
    private static final int f3395r = 61;

    /* renamed from: s */
    private static final int f3396s = 30;

    /* renamed from: t */
    private static final String f3397t = "type";

    /* renamed from: u */
    private static final String f3398u = "obj";

    /* renamed from: v */
    private static final String f3399v = "int1";

    /* renamed from: w */
    private static final String f3400w = "int2";

    /* renamed from: x */
    private static final String f3401x = "tint_list";

    /* renamed from: y */
    private static final String f3402y = "tint_mode";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: b */
    public int f3403b;

    /* renamed from: c */
    Object f3404c;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: d */
    public byte[] f3405d;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: e */
    public Parcelable f3406e;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: f */
    public int f3407f;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: g */
    public int f3408g;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: h */
    public ColorStateList f3409h;

    /* renamed from: j */
    PorterDuff.Mode f3410j;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: k */
    public String f3411k;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* loaded from: classes.dex */
    public @interface IconType {
    }

    /* renamed from: b */
    private static String m35705b(int i) {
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
            default:
                return "UNKNOWN";
        }
    }

    /* renamed from: a */
    public static IconCompat m35720a(Context context, @DrawableRes int i) {
        if (context != null) {
            return m35715a(context.getResources(), context.getPackageName(), i);
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static IconCompat m35715a(Resources resources, String str, @DrawableRes int i) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        } else if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f3407f = i;
            if (resources != null) {
                try {
                    iconCompat.f3404c = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f3404c = str;
            }
            return iconCompat;
        } else {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
    }

    /* renamed from: a */
    public static IconCompat m35714a(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(1);
            iconCompat.f3404c = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    /* renamed from: b */
    public static IconCompat m35703b(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(5);
            iconCompat.f3404c = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    /* renamed from: a */
    public static IconCompat m35707a(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            IconCompat iconCompat = new IconCompat(3);
            iconCompat.f3404c = bArr;
            iconCompat.f3407f = i;
            iconCompat.f3408g = i2;
            return iconCompat;
        }
        throw new IllegalArgumentException("Data must not be null.");
    }

    /* renamed from: a */
    public static IconCompat m35708a(String str) {
        if (str != null) {
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f3404c = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    /* renamed from: a */
    public static IconCompat m35710a(Uri uri) {
        if (uri != null) {
            return m35708a(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public IconCompat() {
        this.f3403b = -1;
        this.f3405d = null;
        this.f3406e = null;
        this.f3407f = 0;
        this.f3408g = 0;
        this.f3409h = null;
        this.f3410j = f3388i;
        this.f3411k = null;
    }

    private IconCompat(int i) {
        this.f3403b = -1;
        this.f3405d = null;
        this.f3406e = null;
        this.f3407f = 0;
        this.f3408g = 0;
        this.f3409h = null;
        this.f3410j = f3388i;
        this.f3411k = null;
        this.f3403b = i;
    }

    /* renamed from: a */
    public int m35723a() {
        if (this.f3403b != -1 || Build.VERSION.SDK_INT < 23) {
            return this.f3403b;
        }
        return m35702b((Icon) this.f3404c);
    }

    @NonNull
    /* renamed from: b */
    public String m35706b() {
        if (this.f3403b == -1 && Build.VERSION.SDK_INT >= 23) {
            return m35699c((Icon) this.f3404c);
        }
        if (this.f3403b == 2) {
            return ((String) this.f3404c).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    @IdRes
    /* renamed from: c */
    public int m35701c() {
        if (this.f3403b == -1 && Build.VERSION.SDK_INT >= 23) {
            return m35697d((Icon) this.f3404c);
        }
        if (this.f3403b == 2) {
            return this.f3407f;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public Bitmap m35698d() {
        if (this.f3403b != -1 || Build.VERSION.SDK_INT < 23) {
            int i = this.f3403b;
            if (i == 1) {
                return (Bitmap) this.f3404c;
            }
            if (i == 5) {
                return m35713a((Bitmap) this.f3404c, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
        Object obj = this.f3404c;
        if (obj instanceof Bitmap) {
            return (Bitmap) obj;
        }
        return null;
    }

    @NonNull
    /* renamed from: e */
    public Uri m35696e() {
        if (this.f3403b != -1 || Build.VERSION.SDK_INT < 23) {
            return Uri.parse((String) this.f3404c);
        }
        return m35695e((Icon) this.f3404c);
    }

    /* renamed from: a */
    public IconCompat m35722a(@ColorInt int i) {
        return m35716a(ColorStateList.valueOf(i));
    }

    /* renamed from: a */
    public IconCompat m35716a(ColorStateList colorStateList) {
        this.f3409h = colorStateList;
        return this;
    }

    /* renamed from: a */
    public IconCompat m35712a(PorterDuff.Mode mode) {
        this.f3410j = mode;
        return this;
    }

    @RequiresApi(23)
    /* renamed from: f */
    public Icon m35694f() {
        Icon icon;
        int i = this.f3403b;
        if (i == -1) {
            return (Icon) this.f3404c;
        }
        switch (i) {
            case 1:
                icon = Icon.createWithBitmap((Bitmap) this.f3404c);
                break;
            case 2:
                icon = Icon.createWithResource(m35706b(), this.f3407f);
                break;
            case 3:
                icon = Icon.createWithData((byte[]) this.f3404c, this.f3407f, this.f3408g);
                break;
            case 4:
                icon = Icon.createWithContentUri((String) this.f3404c);
                break;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    icon = Icon.createWithBitmap(m35713a((Bitmap) this.f3404c, false));
                    break;
                } else {
                    icon = Icon.createWithAdaptiveBitmap((Bitmap) this.f3404c);
                    break;
                }
            default:
                throw new IllegalArgumentException("Unknown type");
        }
        ColorStateList colorStateList = this.f3409h;
        if (colorStateList != null) {
            icon.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f3410j;
        if (mode != f3388i) {
            icon.setTintMode(mode);
        }
        return icon;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m35721a(Context context) {
        if (this.f3403b == 2) {
            String str = (String) this.f3404c;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                int identifier = m35718a(context, str5).getIdentifier(str4, str3, str5);
                if (this.f3407f != identifier) {
                    Log.i(f3389l, "Id has changed for " + str5 + "/" + str4);
                    this.f3407f = identifier;
                }
            }
        }
    }

    /* renamed from: b */
    public Drawable m35704b(Context context) {
        m35721a(context);
        if (Build.VERSION.SDK_INT >= 23) {
            return m35694f().loadDrawable(context);
        }
        Drawable c = m35700c(context);
        if (!(c == null || (this.f3409h == null && this.f3410j == f3388i))) {
            c.mutate();
            DrawableCompat.m35688a(c, this.f3409h);
            DrawableCompat.m35685a(c, this.f3410j);
        }
        return c;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.graphics.drawable.Drawable m35700c(android.content.Context r7) {
        /*
            r6 = this;
            int r0 = r6.f3403b
            r1 = 0
            r2 = 0
            switch(r0) {
                case 1: goto L_0x00e1;
                case 2: goto L_0x00a7;
                case 3: goto L_0x0091;
                case 4: goto L_0x001b;
                case 5: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x00ef
        L_0x0009:
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r7 = r7.getResources()
            java.lang.Object r2 = r6.f3404c
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            android.graphics.Bitmap r1 = m35713a(r2, r1)
            r0.<init>(r7, r1)
            return r0
        L_0x001b:
            java.lang.Object r0 = r6.f3404c
            java.lang.String r0 = (java.lang.String) r0
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r1 = r0.getScheme()
            java.lang.String r3 = "content"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0060
            java.lang.String r3 = "file"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0038
            goto L_0x0060
        L_0x0038:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: FileNotFoundException -> 0x0048
            java.io.File r3 = new java.io.File     // Catch: FileNotFoundException -> 0x0048
            java.lang.Object r4 = r6.f3404c     // Catch: FileNotFoundException -> 0x0048
            java.lang.String r4 = (java.lang.String) r4     // Catch: FileNotFoundException -> 0x0048
            r3.<init>(r4)     // Catch: FileNotFoundException -> 0x0048
            r1.<init>(r3)     // Catch: FileNotFoundException -> 0x0048
            r0 = r1
            goto L_0x0081
        L_0x0048:
            r1 = move-exception
            java.lang.String r3 = "IconCompat"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unable to load image from path: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            android.util.Log.w(r3, r0, r1)
            goto L_0x0080
        L_0x0060:
            android.content.ContentResolver r1 = r7.getContentResolver()     // Catch: Exception -> 0x0069
            java.io.InputStream r0 = r1.openInputStream(r0)     // Catch: Exception -> 0x0069
            goto L_0x0081
        L_0x0069:
            r1 = move-exception
            java.lang.String r3 = "IconCompat"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unable to load image from URI: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            android.util.Log.w(r3, r0, r1)
        L_0x0080:
            r0 = r2
        L_0x0081:
            if (r0 == 0) goto L_0x00ef
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r7 = r7.getResources()
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeStream(r0)
            r1.<init>(r7, r0)
            return r1
        L_0x0091:
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r7 = r7.getResources()
            java.lang.Object r1 = r6.f3404c
            byte[] r1 = (byte[]) r1
            int r2 = r6.f3407f
            int r3 = r6.f3408g
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeByteArray(r1, r2, r3)
            r0.<init>(r7, r1)
            return r0
        L_0x00a7:
            java.lang.String r0 = r6.m35706b()
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L_0x00b5
            java.lang.String r0 = r7.getPackageName()
        L_0x00b5:
            android.content.res.Resources r0 = m35718a(r7, r0)
            int r3 = r6.f3407f     // Catch: RuntimeException -> 0x00c4
            android.content.res.Resources$Theme r7 = r7.getTheme()     // Catch: RuntimeException -> 0x00c4
            android.graphics.drawable.Drawable r7 = androidx.core.content.res.ResourcesCompat.m35808a(r0, r3, r7)     // Catch: RuntimeException -> 0x00c4
            return r7
        L_0x00c4:
            r7 = move-exception
            java.lang.String r0 = "IconCompat"
            java.lang.String r3 = "Unable to load resource 0x%08x from pkg=%s"
            r4 = 2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            int r5 = r6.f3407f
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4[r1] = r5
            r1 = 1
            java.lang.Object r5 = r6.f3404c
            r4[r1] = r5
            java.lang.String r1 = java.lang.String.format(r3, r4)
            android.util.Log.e(r0, r1, r7)
            goto L_0x00ef
        L_0x00e1:
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r7 = r7.getResources()
            java.lang.Object r1 = r6.f3404c
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r0.<init>(r7, r1)
            return r0
        L_0x00ef:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.m35700c(android.content.Context):android.graphics.drawable.Drawable");
    }

    /* renamed from: a */
    private static Resources m35718a(Context context, String str) {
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
            Log.e(f3389l, String.format("Unable to find pkg=%s for icon", str), e);
            return null;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m35717a(@NonNull Intent intent, @Nullable Drawable drawable, @NonNull Context context) {
        Bitmap bitmap;
        m35721a(context);
        int i = this.f3403b;
        if (i != 5) {
            switch (i) {
                case 1:
                    bitmap = (Bitmap) this.f3404c;
                    if (drawable != null) {
                        bitmap = bitmap.copy(bitmap.getConfig(), true);
                        break;
                    }
                    break;
                case 2:
                    try {
                        Context createPackageContext = context.createPackageContext(m35706b(), 0);
                        if (drawable == null) {
                            intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(createPackageContext, this.f3407f));
                            return;
                        }
                        Drawable a = ContextCompat.m35941a(createPackageContext, this.f3407f);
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
                        throw new IllegalArgumentException("Can't find package " + this.f3404c, e);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
        } else {
            bitmap = m35713a((Bitmap) this.f3404c, true);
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
    public Bundle m35693g() {
        Bundle bundle = new Bundle();
        int i = this.f3403b;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    bundle.putParcelable(f3398u, (Bitmap) this.f3404c);
                    break;
                case 2:
                case 4:
                    bundle.putString(f3398u, (String) this.f3404c);
                    break;
                case 3:
                    bundle.putByteArray(f3398u, (byte[]) this.f3404c);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid icon");
            }
        } else {
            bundle.putParcelable(f3398u, (Parcelable) this.f3404c);
        }
        bundle.putInt("type", this.f3403b);
        bundle.putInt(f3399v, this.f3407f);
        bundle.putInt(f3400w, this.f3408g);
        ColorStateList colorStateList = this.f3409h;
        if (colorStateList != null) {
            bundle.putParcelable(f3401x, colorStateList);
        }
        PorterDuff.Mode mode = this.f3410j;
        if (mode != f3388i) {
            bundle.putString(f3402y, mode.name());
        }
        return bundle;
    }

    public String toString() {
        if (this.f3403b == -1) {
            return String.valueOf(this.f3404c);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m35705b(this.f3403b));
        switch (this.f3403b) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f3404c).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f3404c).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(m35706b());
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m35701c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f3407f);
                if (this.f3408g != 0) {
                    sb.append(" off=");
                    sb.append(this.f3408g);
                    break;
                }
                break;
            case 4:
                sb.append(" uri=");
                sb.append(this.f3404c);
                break;
        }
        if (this.f3409h != null) {
            sb.append(" tint=");
            sb.append(this.f3409h);
        }
        if (this.f3410j != f3388i) {
            sb.append(" mode=");
            sb.append(this.f3410j);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    /* renamed from: a */
    public void mo31300a(boolean z) {
        this.f3411k = this.f3410j.name();
        int i = this.f3403b;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    if (z) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        ((Bitmap) this.f3404c).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                        this.f3405d = byteArrayOutputStream.toByteArray();
                        return;
                    }
                    this.f3406e = (Parcelable) this.f3404c;
                    return;
                case 2:
                    this.f3405d = ((String) this.f3404c).getBytes(Charset.forName(C2061C.f13151k));
                    return;
                case 3:
                    this.f3405d = (byte[]) this.f3404c;
                    return;
                case 4:
                    this.f3405d = this.f3404c.toString().getBytes(Charset.forName(C2061C.f13151k));
                    return;
                default:
                    return;
            }
        } else if (!z) {
            this.f3406e = (Parcelable) this.f3404c;
        } else {
            throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    /* renamed from: h */
    public void mo31299h() {
        this.f3410j = PorterDuff.Mode.valueOf(this.f3411k);
        int i = this.f3403b;
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    Parcelable parcelable = this.f3406e;
                    if (parcelable != null) {
                        this.f3404c = parcelable;
                        return;
                    }
                    byte[] bArr = this.f3405d;
                    this.f3404c = bArr;
                    this.f3403b = 3;
                    this.f3407f = 0;
                    this.f3408g = bArr.length;
                    return;
                case 2:
                case 4:
                    this.f3404c = new String(this.f3405d, Charset.forName(C2061C.f13151k));
                    return;
                case 3:
                    this.f3404c = this.f3405d;
                    return;
                default:
                    return;
            }
        } else {
            Parcelable parcelable2 = this.f3406e;
            if (parcelable2 != null) {
                this.f3404c = parcelable2;
                return;
            }
            throw new IllegalArgumentException("Invalid icon");
        }
    }

    @Nullable
    /* renamed from: a */
    public static IconCompat m35709a(@NonNull Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.f3407f = bundle.getInt(f3399v);
        iconCompat.f3408g = bundle.getInt(f3400w);
        if (bundle.containsKey(f3401x)) {
            iconCompat.f3409h = (ColorStateList) bundle.getParcelable(f3401x);
        }
        if (bundle.containsKey(f3402y)) {
            iconCompat.f3410j = PorterDuff.Mode.valueOf(bundle.getString(f3402y));
        }
        if (i != -1) {
            switch (i) {
                case 1:
                case 5:
                    break;
                case 2:
                case 4:
                    iconCompat.f3404c = bundle.getString(f3398u);
                    break;
                case 3:
                    iconCompat.f3404c = bundle.getByteArray(f3398u);
                    break;
                default:
                    Log.w(f3389l, "Unknown type " + i);
                    return null;
            }
            return iconCompat;
        }
        iconCompat.f3404c = bundle.getParcelable(f3398u);
        return iconCompat;
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: a */
    public static IconCompat m35719a(@NonNull Context context, @NonNull Icon icon) {
        Preconditions.m35564a(icon);
        int b = m35702b(icon);
        if (b == 2) {
            String c = m35699c(icon);
            try {
                return m35715a(m35718a(context, c), c, m35697d(icon));
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else if (b == 4) {
            return m35710a(m35695e(icon));
        } else {
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f3404c = icon;
            return iconCompat;
        }
    }

    @Nullable
    @RequiresApi(23)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static IconCompat m35711a(@NonNull Icon icon) {
        Preconditions.m35564a(icon);
        int b = m35702b(icon);
        if (b == 2) {
            return m35715a((Resources) null, m35699c(icon), m35697d(icon));
        }
        if (b == 4) {
            return m35710a(m35695e(icon));
        }
        IconCompat iconCompat = new IconCompat(-1);
        iconCompat.f3404c = icon;
        return iconCompat;
    }

    @RequiresApi(23)
    /* renamed from: b */
    private static int m35702b(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e(f3389l, "Unable to get icon type " + icon, e);
            return -1;
        } catch (NoSuchMethodException e2) {
            Log.e(f3389l, "Unable to get icon type " + icon, e2);
            return -1;
        } catch (InvocationTargetException e3) {
            Log.e(f3389l, "Unable to get icon type " + icon, e3);
            return -1;
        }
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: c */
    private static String m35699c(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e(f3389l, "Unable to get icon package", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e(f3389l, "Unable to get icon package", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e(f3389l, "Unable to get icon package", e3);
            return null;
        }
    }

    @DrawableRes
    @IdRes
    @RequiresApi(23)
    /* renamed from: d */
    private static int m35697d(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e) {
            Log.e(f3389l, "Unable to get icon resource", e);
            return 0;
        } catch (NoSuchMethodException e2) {
            Log.e(f3389l, "Unable to get icon resource", e2);
            return 0;
        } catch (InvocationTargetException e3) {
            Log.e(f3389l, "Unable to get icon resource", e3);
            return 0;
        }
    }

    @Nullable
    @RequiresApi(23)
    /* renamed from: e */
    private static Uri m35695e(@NonNull Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.e(f3389l, "Unable to get icon uri", e);
            return null;
        } catch (NoSuchMethodException e2) {
            Log.e(f3389l, "Unable to get icon uri", e2);
            return null;
        } catch (InvocationTargetException e3) {
            Log.e(f3389l, "Unable to get icon uri", e3);
            return null;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    static Bitmap m35713a(Bitmap bitmap, boolean z) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * f3391n);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f = min;
        float f2 = 0.5f * f;
        float f3 = f3392o * f2;
        if (z) {
            float f4 = f3393p * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * f3394q, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(ViewCompat.f3799s);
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
