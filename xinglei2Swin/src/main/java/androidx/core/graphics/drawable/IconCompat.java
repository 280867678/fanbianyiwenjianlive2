package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.Intent.ShortcutIconResource;
import android.content.pm.ApplicationInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build.VERSION;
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
import androidx.annotation.RestrictTo.Scope;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.Preconditions;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.eclipsesource.v8.Platform;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;

public class IconCompat extends CustomVersionedParcelable {
    private static final float ADAPTIVE_ICON_INSET_FACTOR = 0.25f;
    private static final int AMBIENT_SHADOW_ALPHA = 30;
    private static final float BLUR_FACTOR = 0.010416667f;
    static final Mode DEFAULT_TINT_MODE = Mode.SRC_IN;
    private static final float DEFAULT_VIEW_PORT_SCALE = 0.6666667f;
    private static final String EXTRA_INT1 = "int1";
    private static final String EXTRA_INT2 = "int2";
    private static final String EXTRA_OBJ = "obj";
    private static final String EXTRA_STRING1 = "string1";
    private static final String EXTRA_TINT_LIST = "tint_list";
    private static final String EXTRA_TINT_MODE = "tint_mode";
    private static final String EXTRA_TYPE = "type";
    private static final float ICON_DIAMETER_FACTOR = 0.9166667f;
    private static final int KEY_SHADOW_ALPHA = 61;
    private static final float KEY_SHADOW_OFFSET_FACTOR = 0.020833334f;
    private static final String TAG = "IconCompat";
    public static final int TYPE_ADAPTIVE_BITMAP = 5;
    public static final int TYPE_BITMAP = 1;
    public static final int TYPE_DATA = 3;
    public static final int TYPE_RESOURCE = 2;
    public static final int TYPE_UNKNOWN = -1;
    public static final int TYPE_URI = 4;
    public static final int TYPE_URI_ADAPTIVE_BITMAP = 6;
    @RestrictTo({Scope.LIBRARY})
    public byte[] mData = null;
    @RestrictTo({Scope.LIBRARY})
    public int mInt1 = 0;
    @RestrictTo({Scope.LIBRARY})
    public int mInt2 = 0;
    Object mObj1;
    @RestrictTo({Scope.LIBRARY})
    public Parcelable mParcelable = null;
    @RestrictTo({Scope.LIBRARY})
    public String mString1;
    @RestrictTo({Scope.LIBRARY})
    public ColorStateList mTintList = null;
    Mode mTintMode = DEFAULT_TINT_MODE;
    @RestrictTo({Scope.LIBRARY})
    public String mTintModeStr = null;
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public int mType = -1;

    @RestrictTo({Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface IconType {
    }

    private static String typeToString(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return ApiConstant.DATA;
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

    public static IconCompat createWithResource(Context context, @DrawableRes int i) {
        if (context != null) {
            return createWithResource(context.getResources(), context.getPackageName(), i);
        }
        throw new IllegalArgumentException("Context must not be null.");
    }

    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static androidx.core.graphics.drawable.IconCompat createWithResource(android.content.res.Resources r2, java.lang.String r3, @androidx.annotation.DrawableRes int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r3 == 0) goto L_0x002c;
    L_0x0002:
        if (r4 == 0) goto L_0x0024;
    L_0x0004:
        r0 = new androidx.core.graphics.drawable.IconCompat;
        r1 = 2;
        r0.<init>(r1);
        r0.mInt1 = r4;
        if (r2 == 0) goto L_0x001d;
    L_0x000e:
        r2 = r2.getResourceName(r4);	 Catch:{ NotFoundException -> 0x0015 }
        r0.mObj1 = r2;	 Catch:{ NotFoundException -> 0x0015 }
        goto L_0x0021;
    L_0x0015:
        r2 = new java.lang.IllegalArgumentException;
        r3 = "Icon resource cannot be found";
        r2.<init>(r3);
        throw r2;
    L_0x001d:
        r2 = "";
        r0.mObj1 = r2;
    L_0x0021:
        r0.mString1 = r3;
        return r0;
    L_0x0024:
        r2 = new java.lang.IllegalArgumentException;
        r3 = "Drawable resource ID must not be 0";
        r2.<init>(r3);
        throw r2;
    L_0x002c:
        r2 = new java.lang.IllegalArgumentException;
        r3 = "Package must not be null.";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.createWithResource(android.content.res.Resources, java.lang.String, int):androidx.core.graphics.drawable.IconCompat");
    }

    public static IconCompat createWithBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(1);
            iconCompat.mObj1 = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    public static IconCompat createWithAdaptiveBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            IconCompat iconCompat = new IconCompat(5);
            iconCompat.mObj1 = bitmap;
            return iconCompat;
        }
        throw new IllegalArgumentException("Bitmap must not be null.");
    }

    public static IconCompat createWithData(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            IconCompat iconCompat = new IconCompat(3);
            iconCompat.mObj1 = bArr;
            iconCompat.mInt1 = i;
            iconCompat.mInt2 = i2;
            return iconCompat;
        }
        throw new IllegalArgumentException("Data must not be null.");
    }

    public static IconCompat createWithContentUri(String str) {
        if (str != null) {
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.mObj1 = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    public static IconCompat createWithContentUri(Uri uri) {
        if (uri != null) {
            return createWithContentUri(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @NonNull
    public static IconCompat createWithAdaptiveBitmapContentUri(@NonNull String str) {
        if (str != null) {
            IconCompat iconCompat = new IconCompat(6);
            iconCompat.mObj1 = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    @NonNull
    public static IconCompat createWithAdaptiveBitmapContentUri(@NonNull Uri uri) {
        if (uri != null) {
            return createWithAdaptiveBitmapContentUri(uri.toString());
        }
        throw new IllegalArgumentException("Uri must not be null.");
    }

    private IconCompat(int i) {
        this.mType = i;
    }

    public int getType() {
        if (this.mType != -1 || VERSION.SDK_INT < 23) {
            return this.mType;
        }
        return getType((Icon) this.mObj1);
    }

    @NonNull
    public String getResPackage() {
        if (this.mType == -1 && VERSION.SDK_INT >= 23) {
            return getResPackage((Icon) this.mObj1);
        }
        if (this.mType == 2) {
            return this.mString1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("called getResPackage() on ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    @IdRes
    public int getResId() {
        if (this.mType == -1 && VERSION.SDK_INT >= 23) {
            return getResId((Icon) this.mObj1);
        }
        if (this.mType == 2) {
            return this.mInt1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("called getResId() on ");
        stringBuilder.append(this);
        throw new IllegalStateException(stringBuilder.toString());
    }

    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public Bitmap getBitmap() {
        if (this.mType != -1 || VERSION.SDK_INT < 23) {
            int i = this.mType;
            if (i == 1) {
                return (Bitmap) this.mObj1;
            }
            if (i == 5) {
                return createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, true);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("called getBitmap() on ");
            stringBuilder.append(this);
            throw new IllegalStateException(stringBuilder.toString());
        }
        Object obj = this.mObj1;
        return obj instanceof Bitmap ? (Bitmap) obj : null;
    }

    @NonNull
    public Uri getUri() {
        if (this.mType == -1 && VERSION.SDK_INT >= 23) {
            return getUri((Icon) this.mObj1);
        }
        int i = this.mType;
        if (i != 4) {
            if (i != 6) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("called getUri() on ");
                stringBuilder.append(this);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        return Uri.parse((String) this.mObj1);
    }

    public IconCompat setTint(@ColorInt int i) {
        return setTintList(ColorStateList.valueOf(i));
    }

    public IconCompat setTintList(ColorStateList colorStateList) {
        this.mTintList = colorStateList;
        return this;
    }

    public IconCompat setTintMode(Mode mode) {
        this.mTintMode = mode;
        return this;
    }

    @RequiresApi(23)
    @NonNull
    @Deprecated
    public Icon toIcon() {
        return toIcon(null);
    }

    @RequiresApi(23)
    @NonNull
    public Icon toIcon(@Nullable Context context) {
        switch (this.mType) {
            case -1:
                return (Icon) this.mObj1;
            case 1:
                context = Icon.createWithBitmap((Bitmap) this.mObj1);
                break;
            case 2:
                context = Icon.createWithResource(getResPackage(), this.mInt1);
                break;
            case 3:
                context = Icon.createWithData((byte[]) this.mObj1, this.mInt1, this.mInt2);
                break;
            case 4:
                context = Icon.createWithContentUri((String) this.mObj1);
                break;
            case 5:
                if (VERSION.SDK_INT < 26) {
                    context = Icon.createWithBitmap(createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, false));
                    break;
                }
                context = Icon.createWithAdaptiveBitmap((Bitmap) this.mObj1);
                break;
            case 6:
                StringBuilder stringBuilder;
                if (context != null) {
                    context = getUriInputStream(context);
                    if (context != null) {
                        if (VERSION.SDK_INT < 26) {
                            context = Icon.createWithBitmap(createLegacyIconFromAdaptiveIcon(BitmapFactory.decodeStream(context), false));
                            break;
                        }
                        context = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(context));
                        break;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Cannot load adaptive icon from uri: ");
                    stringBuilder.append(getUri());
                    throw new IllegalStateException(stringBuilder.toString());
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("Context is required to resolve the file uri of the icon: ");
                stringBuilder.append(getUri());
                throw new IllegalArgumentException(stringBuilder.toString());
            default:
                throw new IllegalArgumentException("Unknown type");
        }
        ColorStateList colorStateList = this.mTintList;
        if (colorStateList != null) {
            context.setTintList(colorStateList);
        }
        Mode mode = this.mTintMode;
        if (mode != DEFAULT_TINT_MODE) {
            context.setTintMode(mode);
        }
        return context;
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public void checkResource(@NonNull Context context) {
        if (this.mType == 2) {
            Object obj = this.mObj1;
            if (obj != null) {
                String str = (String) obj;
                String str2 = ":";
                if (str.contains(str2)) {
                    String str3 = str.split(str2, -1)[1];
                    String str4 = "/";
                    String str5 = str3.split(str4, -1)[0];
                    str3 = str3.split(str4, -1)[1];
                    str2 = str.split(str2, -1)[0];
                    String resPackage = getResPackage();
                    context = getResources(context, resPackage).getIdentifier(str3, str5, str2);
                    if (this.mInt1 != context) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Id has changed for ");
                        stringBuilder.append(resPackage);
                        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                        stringBuilder.append(str);
                        Log.i(TAG, stringBuilder.toString());
                        this.mInt1 = context;
                    }
                }
            }
        }
    }

    @Nullable
    public Drawable loadDrawable(@NonNull Context context) {
        checkResource(context);
        if (VERSION.SDK_INT >= 23) {
            return toIcon(context).loadDrawable(context);
        }
        context = loadDrawableInner(context);
        if (!(context == null || (this.mTintList == null && this.mTintMode == DEFAULT_TINT_MODE))) {
            context.mutate();
            DrawableCompat.setTintList(context, this.mTintList);
            DrawableCompat.setTintMode(context, this.mTintMode);
        }
        return context;
    }

    private Drawable loadDrawableInner(Context context) {
        InputStream uriInputStream;
        switch (this.mType) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.mObj1);
            case 2:
                String resPackage = getResPackage();
                if (TextUtils.isEmpty(resPackage)) {
                    resPackage = context.getPackageName();
                }
                try {
                    return ResourcesCompat.getDrawable(getResources(context, resPackage), this.mInt1, context.getTheme());
                } catch (Context context2) {
                    Log.e(TAG, String.format("Unable to load resource 0x%08x from pkg=%s", new Object[]{Integer.valueOf(this.mInt1), this.mObj1}), context2);
                    break;
                }
            case 3:
                return new BitmapDrawable(context2.getResources(), BitmapFactory.decodeByteArray((byte[]) this.mObj1, this.mInt1, this.mInt2));
            case 4:
                uriInputStream = getUriInputStream(context2);
                if (uriInputStream != null) {
                    return new BitmapDrawable(context2.getResources(), BitmapFactory.decodeStream(uriInputStream));
                }
                break;
            case 5:
                return new BitmapDrawable(context2.getResources(), createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, false));
            case 6:
                uriInputStream = getUriInputStream(context2);
                if (uriInputStream != null) {
                    if (VERSION.SDK_INT >= 26) {
                        return new AdaptiveIconDrawable(null, new BitmapDrawable(context2.getResources(), BitmapFactory.decodeStream(uriInputStream)));
                    }
                    return new BitmapDrawable(context2.getResources(), createLegacyIconFromAdaptiveIcon(BitmapFactory.decodeStream(uriInputStream), false));
                }
                break;
            default:
                break;
        }
        return null;
    }

    private InputStream getUriInputStream(Context context) {
        Uri uri = getUri();
        String scheme = uri.getScheme();
        boolean equals = UriUtil.LOCAL_CONTENT_SCHEME.equals(scheme);
        String str = TAG;
        if (!equals) {
            if (!"file".equals(scheme)) {
                try {
                    return new FileInputStream(new File((String) this.mObj1));
                } catch (Context context2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to load image from path: ");
                    stringBuilder.append(uri);
                    Log.w(str, stringBuilder.toString(), context2);
                    return null;
                }
            }
        }
        try {
            return context2.getContentResolver().openInputStream(uri);
        } catch (Context context22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to load image from URI: ");
            stringBuilder.append(uri);
            Log.w(str, stringBuilder.toString(), context22);
            return null;
        }
    }

    private static Resources getResources(Context context, String str) {
        if (Platform.ANDROID.equals(str)) {
            return Resources.getSystem();
        }
        context = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return context.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (Context context2) {
            Log.e(TAG, String.format("Unable to find pkg=%s for icon", new Object[]{str}), context2);
            return null;
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public void addToShortcutIntent(@NonNull Intent intent, @Nullable Drawable drawable, @NonNull Context context) {
        checkResource(context);
        int i = this.mType;
        if (i == 1) {
            context = (Bitmap) this.mObj1;
            if (drawable != null) {
                context = context.copy(context.getConfig(), true);
            }
        } else if (i == 2) {
            try {
                context = context.createPackageContext(getResPackage(), 0);
                if (drawable == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", ShortcutIconResource.fromContext(context, this.mInt1));
                    return;
                }
                Drawable drawable2 = ContextCompat.getDrawable(context, this.mInt1);
                if (drawable2.getIntrinsicWidth() > 0) {
                    if (drawable2.getIntrinsicHeight() > 0) {
                        context = Bitmap.createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), Config.ARGB_8888);
                        drawable2.setBounds(0, 0, context.getWidth(), context.getHeight());
                        drawable2.draw(new Canvas(context));
                    }
                }
                context = ((ActivityManager) context.getSystemService("activity")).getLauncherLargeIconSize();
                context = Bitmap.createBitmap(context, context, Config.ARGB_8888);
                drawable2.setBounds(0, 0, context.getWidth(), context.getHeight());
                drawable2.draw(new Canvas(context));
            } catch (Intent intent2) {
                context = new StringBuilder();
                context.append("Can't find package ");
                context.append(this.mObj1);
                throw new IllegalArgumentException(context.toString(), intent2);
            }
        } else if (i == 5) {
            context = createLegacyIconFromAdaptiveIcon((Bitmap) this.mObj1, true);
        } else {
            throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
        }
        if (drawable != null) {
            i = context.getWidth();
            int height = context.getHeight();
            drawable.setBounds(i / 2, height / 2, i, height);
            drawable.draw(new Canvas(context));
        }
        intent2.putExtra("android.intent.extra.shortcut.ICON", context);
    }

    @NonNull
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i = this.mType;
        String str = EXTRA_OBJ;
        switch (i) {
            case -1:
                bundle.putParcelable(str, (Parcelable) this.mObj1);
                break;
            case 1:
            case 5:
                bundle.putParcelable(str, (Bitmap) this.mObj1);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString(str, (String) this.mObj1);
                break;
            case 3:
                bundle.putByteArray(str, (byte[]) this.mObj1);
                break;
            default:
                throw new IllegalArgumentException("Invalid icon");
        }
        bundle.putInt("type", this.mType);
        bundle.putInt(EXTRA_INT1, this.mInt1);
        bundle.putInt(EXTRA_INT2, this.mInt2);
        bundle.putString(EXTRA_STRING1, this.mString1);
        Parcelable parcelable = this.mTintList;
        if (parcelable != null) {
            bundle.putParcelable(EXTRA_TINT_LIST, parcelable);
        }
        Mode mode = this.mTintMode;
        if (mode != DEFAULT_TINT_MODE) {
            bundle.putString(EXTRA_TINT_MODE, mode.name());
        }
        return bundle;
    }

    @NonNull
    public String toString() {
        if (this.mType == -1) {
            return String.valueOf(this.mObj1);
        }
        StringBuilder stringBuilder = new StringBuilder("Icon(typ=");
        stringBuilder.append(typeToString(this.mType));
        switch (this.mType) {
            case 1:
            case 5:
                stringBuilder.append(" size=");
                stringBuilder.append(((Bitmap) this.mObj1).getWidth());
                stringBuilder.append("x");
                stringBuilder.append(((Bitmap) this.mObj1).getHeight());
                break;
            case 2:
                stringBuilder.append(" pkg=");
                stringBuilder.append(this.mString1);
                stringBuilder.append(" id=");
                stringBuilder.append(String.format("0x%08x", new Object[]{Integer.valueOf(getResId())}));
                break;
            case 3:
                stringBuilder.append(" len=");
                stringBuilder.append(this.mInt1);
                if (this.mInt2 != 0) {
                    stringBuilder.append(" off=");
                    stringBuilder.append(this.mInt2);
                    break;
                }
                break;
            case 4:
            case 6:
                stringBuilder.append(" uri=");
                stringBuilder.append(this.mObj1);
                break;
            default:
                break;
        }
        if (this.mTintList != null) {
            stringBuilder.append(" tint=");
            stringBuilder.append(this.mTintList);
        }
        if (this.mTintMode != DEFAULT_TINT_MODE) {
            stringBuilder.append(" mode=");
            stringBuilder.append(this.mTintMode);
        }
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public void onPreParceling(boolean z) {
        this.mTintModeStr = this.mTintMode.name();
        String str = "UTF-16";
        switch (this.mType) {
            case -1:
                if (z) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.mParcelable = (Parcelable) this.mObj1;
                return;
            case 1:
            case 5:
                if (z) {
                    Bitmap bitmap = (Bitmap) this.mObj1;
                    OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.mData = byteArrayOutputStream.toByteArray();
                    return;
                }
                this.mParcelable = (Parcelable) this.mObj1;
                return;
            case 2:
                this.mData = ((String) this.mObj1).getBytes(Charset.forName(str));
                return;
            case 3:
                this.mData = (byte[]) this.mObj1;
                return;
            case 4:
            case 6:
                this.mData = this.mObj1.toString().getBytes(Charset.forName(str));
                return;
            default:
                return;
        }
    }

    public void onPostParceling() {
        this.mTintMode = Mode.valueOf(this.mTintModeStr);
        Parcelable parcelable;
        switch (this.mType) {
            case -1:
                parcelable = this.mParcelable;
                if (parcelable != null) {
                    this.mObj1 = parcelable;
                    return;
                }
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                parcelable = this.mParcelable;
                if (parcelable != null) {
                    this.mObj1 = parcelable;
                    return;
                }
                Object obj = this.mData;
                this.mObj1 = obj;
                this.mType = 3;
                this.mInt1 = 0;
                this.mInt2 = obj.length;
                return;
            case 2:
            case 4:
            case 6:
                this.mObj1 = new String(this.mData, Charset.forName("UTF-16"));
                if (this.mType == 2 && this.mString1 == null) {
                    this.mString1 = ((String) this.mObj1).split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.mObj1 = this.mData;
                return;
            default:
                return;
        }
    }

    @Nullable
    public static IconCompat createFromBundle(@NonNull Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.mInt1 = bundle.getInt(EXTRA_INT1);
        iconCompat.mInt2 = bundle.getInt(EXTRA_INT2);
        iconCompat.mString1 = bundle.getString(EXTRA_STRING1);
        String str = EXTRA_TINT_LIST;
        if (bundle.containsKey(str)) {
            iconCompat.mTintList = (ColorStateList) bundle.getParcelable(str);
        }
        str = EXTRA_TINT_MODE;
        if (bundle.containsKey(str)) {
            iconCompat.mTintMode = Mode.valueOf(bundle.getString(str));
        }
        str = EXTRA_OBJ;
        switch (i) {
            case -1:
            case 1:
            case 5:
                iconCompat.mObj1 = bundle.getParcelable(str);
                break;
            case 2:
            case 4:
            case 6:
                iconCompat.mObj1 = bundle.getString(str);
                break;
            case 3:
                iconCompat.mObj1 = bundle.getByteArray(str);
                break;
            default:
                bundle = new StringBuilder();
                bundle.append("Unknown type ");
                bundle.append(i);
                Log.w(TAG, bundle.toString());
                return null;
        }
        return iconCompat;
    }

    @androidx.annotation.RequiresApi(23)
    @androidx.annotation.Nullable
    public static androidx.core.graphics.drawable.IconCompat createFromIcon(@androidx.annotation.NonNull android.content.Context r2, @androidx.annotation.NonNull android.graphics.drawable.Icon r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        androidx.core.util.Preconditions.checkNotNull(r3);
        r0 = getType(r3);
        r1 = 2;
        if (r0 == r1) goto L_0x002b;
    L_0x000a:
        r2 = 4;
        if (r0 == r2) goto L_0x0022;
    L_0x000d:
        r2 = 6;
        if (r0 == r2) goto L_0x0019;
    L_0x0010:
        r2 = new androidx.core.graphics.drawable.IconCompat;
        r0 = -1;
        r2.<init>(r0);
        r2.mObj1 = r3;
        return r2;
    L_0x0019:
        r2 = getUri(r3);
        r2 = createWithAdaptiveBitmapContentUri(r2);
        return r2;
    L_0x0022:
        r2 = getUri(r3);
        r2 = createWithContentUri(r2);
        return r2;
    L_0x002b:
        r0 = getResPackage(r3);
        r2 = getResources(r2, r0);	 Catch:{ NotFoundException -> 0x003c }
        r3 = getResId(r3);	 Catch:{ NotFoundException -> 0x003c }
        r2 = createWithResource(r2, r0, r3);	 Catch:{ NotFoundException -> 0x003c }
        return r2;
    L_0x003c:
        r2 = new java.lang.IllegalArgumentException;
        r3 = "Icon resource cannot be found";
        r2.<init>(r3);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.drawable.IconCompat.createFromIcon(android.content.Context, android.graphics.drawable.Icon):androidx.core.graphics.drawable.IconCompat");
    }

    @RequiresApi(23)
    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat createFromIcon(@NonNull Icon icon) {
        Preconditions.checkNotNull(icon);
        int type = getType(icon);
        if (type == 2) {
            return createWithResource(null, getResPackage(icon), getResId(icon));
        }
        if (type == 4) {
            return createWithContentUri(getUri(icon));
        }
        if (type == 6) {
            return createWithAdaptiveBitmapContentUri(getUri(icon));
        }
        IconCompat iconCompat = new IconCompat(-1);
        iconCompat.mObj1 = icon;
        return iconCompat;
    }

    @RequiresApi(23)
    @Nullable
    @RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat createFromIconOrNullIfZeroResId(@NonNull Icon icon) {
        if (getType(icon) == 2 && getResId(icon) == 0) {
            return null;
        }
        return createFromIcon(icon);
    }

    @RequiresApi(23)
    private static int getType(@NonNull Icon icon) {
        StringBuilder stringBuilder;
        String str = "Unable to get icon type ";
        String str2 = TAG;
        if (VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            icon = ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
            return icon;
        } catch (Throwable e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(icon);
            Log.e(str2, stringBuilder.toString(), e);
            return -1;
        } catch (Throwable e2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(icon);
            Log.e(str2, stringBuilder.toString(), e2);
            return -1;
        } catch (Throwable e22) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(icon);
            Log.e(str2, stringBuilder.toString(), e22);
            return -1;
        }
    }

    @RequiresApi(23)
    @Nullable
    private static String getResPackage(@NonNull Icon icon) {
        String str = "Unable to get icon package";
        String str2 = TAG;
        if (VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (Icon icon2) {
            Log.e(str2, str, icon2);
            return null;
        } catch (Icon icon22) {
            Log.e(str2, str, icon22);
            return null;
        } catch (Icon icon222) {
            Log.e(str2, str, icon222);
            return null;
        }
    }

    @RequiresApi(23)
    @IdRes
    @DrawableRes
    private static int getResId(@NonNull Icon icon) {
        String str = "Unable to get icon resource";
        String str2 = TAG;
        if (VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (Icon icon2) {
            Log.e(str2, str, icon2);
            return 0;
        } catch (Icon icon22) {
            Log.e(str2, str, icon22);
            return 0;
        } catch (Icon icon222) {
            Log.e(str2, str, icon222);
            return 0;
        }
    }

    @RequiresApi(23)
    @Nullable
    private static Uri getUri(@NonNull Icon icon) {
        String str = "Unable to get icon uri";
        String str2 = TAG;
        if (VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (Icon icon2) {
            Log.e(str2, str, icon2);
            return null;
        } catch (Icon icon22) {
            Log.e(str2, str, icon22);
            return null;
        } catch (Icon icon222) {
            Log.e(str2, str, icon222);
            return null;
        }
    }

    @VisibleForTesting
    static Bitmap createLegacyIconFromAdaptiveIcon(Bitmap bitmap, boolean z) {
        int min = (int) (((float) Math.min(bitmap.getWidth(), bitmap.getHeight())) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f = (float) min;
        float f2 = 0.5f * f;
        float f3 = ICON_DIAMETER_FACTOR * f2;
        if (z) {
            z = true * f;
            paint.setColor(0);
            paint.setShadowLayer(z, 0.0f, f * KEY_SHADOW_OFFSET_FACTOR, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(z, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(true);
        TileMode tileMode = TileMode.CLAMP;
        z = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((float) ((-(bitmap.getWidth() - min)) / 2), (float) ((-(bitmap.getHeight() - min)) / 2));
        z.setLocalMatrix(matrix);
        paint.setShader(z);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }
}
