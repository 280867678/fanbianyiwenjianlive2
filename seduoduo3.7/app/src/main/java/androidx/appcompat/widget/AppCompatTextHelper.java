package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.core.widget.AutoSizeableTextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class AppCompatTextHelper {
    @NonNull

    /* renamed from: a */
    public final TextView f1025a;

    /* renamed from: b */
    public TintInfo f1026b;

    /* renamed from: c */
    public TintInfo f1027c;

    /* renamed from: d */
    public TintInfo f1028d;

    /* renamed from: e */
    public TintInfo f1029e;

    /* renamed from: f */
    public TintInfo f1030f;

    /* renamed from: g */
    public TintInfo f1031g;

    /* renamed from: h */
    public TintInfo f1032h;
    @NonNull

    /* renamed from: i */
    public final AppCompatTextViewAutoSizeHelper f1033i;

    /* renamed from: j */
    public int f1034j = 0;

    /* renamed from: k */
    public int f1035k = -1;

    /* renamed from: l */
    public Typeface f1036l;

    /* renamed from: m */
    public boolean f1037m;

    public AppCompatTextHelper(@NonNull TextView textView) {
        this.f1025a = textView;
        this.f1033i = new AppCompatTextViewAutoSizeHelper(this.f1025a);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m41986a(@androidx.annotation.Nullable android.util.AttributeSet r19, int r20) {
        /*
            Method dump skipped, instructions count: 838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatTextHelper.m41986a(android.util.AttributeSet, int):void");
    }

    /* renamed from: b */
    public void m41980b() {
        this.f1033i.m41967a();
    }

    /* renamed from: c */
    public int m41978c() {
        return this.f1033i.m41945c();
    }

    /* renamed from: d */
    public int m41977d() {
        return this.f1033i.m41944d();
    }

    /* renamed from: e */
    public int m41976e() {
        return this.f1033i.m41943e();
    }

    /* renamed from: f */
    public int[] m41975f() {
        return this.f1033i.m41942f();
    }

    /* renamed from: g */
    public int m41974g() {
        return this.f1033i.m41941g();
    }

    @Nullable
    /* renamed from: h */
    public ColorStateList m41973h() {
        TintInfo tintInfo = this.f1032h;
        if (tintInfo != null) {
            return tintInfo.f1348a;
        }
        return null;
    }

    @Nullable
    /* renamed from: i */
    public PorterDuff.Mode m41972i() {
        TintInfo tintInfo = this.f1032h;
        if (tintInfo != null) {
            return tintInfo.f1349b;
        }
        return null;
    }

    /* renamed from: j */
    public boolean m41971j() {
        return this.f1033i.m41940h();
    }

    /* renamed from: k */
    public void m41970k() {
        m41997a();
    }

    /* renamed from: l */
    public final void m41969l() {
        TintInfo tintInfo = this.f1032h;
        this.f1026b = tintInfo;
        this.f1027c = tintInfo;
        this.f1028d = tintInfo;
        this.f1029e = tintInfo;
        this.f1030f = tintInfo;
        this.f1031g = tintInfo;
    }

    /* renamed from: b */
    public final void m41979b(int i, float f) {
        this.f1033i.m41963a(i, f);
    }

    /* renamed from: a */
    public final void m41991a(Context context, TintTypedArray tintTypedArray) {
        int i;
        String d;
        this.f1034j = tintTypedArray.m41671d(C0072R.styleable.TextAppearance_android_textStyle, this.f1034j);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1035k = tintTypedArray.m41671d(C0072R.styleable.TextAppearance_android_textFontWeight, -1);
            if (this.f1035k != -1) {
                this.f1034j = (this.f1034j & 2) | 0;
            }
        }
        if (tintTypedArray.m41666g(C0072R.styleable.TextAppearance_android_fontFamily) || tintTypedArray.m41666g(C0072R.styleable.TextAppearance_fontFamily)) {
            this.f1036l = null;
            if (tintTypedArray.m41666g(C0072R.styleable.TextAppearance_fontFamily)) {
                i = C0072R.styleable.TextAppearance_fontFamily;
            } else {
                i = C0072R.styleable.TextAppearance_android_fontFamily;
            }
            final int i2 = this.f1035k;
            final int i3 = this.f1034j;
            if (!context.isRestricted()) {
                final WeakReference weakReference = new WeakReference(this.f1025a);
                try {
                    Typeface a = tintTypedArray.m41683a(i, this.f1034j, new ResourcesCompat.FontCallback() { // from class: androidx.appcompat.widget.AppCompatTextHelper.1
                        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                        /* renamed from: a */
                        public void mo20237a(int i4) {
                        }

                        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                        /* renamed from: a */
                        public void mo20236a(@NonNull Typeface typeface) {
                            int i4;
                            if (Build.VERSION.SDK_INT >= 28 && (i4 = i2) != -1) {
                                typeface = Typeface.create(typeface, i4, (i3 & 2) != 0);
                            }
                            AppCompatTextHelper.this.m41984a(weakReference, typeface);
                        }
                    });
                    if (a != null) {
                        if (Build.VERSION.SDK_INT < 28 || this.f1035k == -1) {
                            this.f1036l = a;
                        } else {
                            this.f1036l = Typeface.create(Typeface.create(a, 0), this.f1035k, (this.f1034j & 2) != 0);
                        }
                    }
                    this.f1037m = this.f1036l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f1036l == null && (d = tintTypedArray.m41672d(i)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f1035k == -1) {
                    this.f1036l = Typeface.create(d, this.f1034j);
                    return;
                }
                Typeface create = Typeface.create(d, 0);
                int i4 = this.f1035k;
                if ((this.f1034j & 2) != 0) {
                    z = true;
                }
                this.f1036l = Typeface.create(create, i4, z);
            }
        } else if (tintTypedArray.m41666g(C0072R.styleable.TextAppearance_android_typeface)) {
            this.f1037m = false;
            int d2 = tintTypedArray.m41671d(C0072R.styleable.TextAppearance_android_typeface, 1);
            if (d2 == 1) {
                this.f1036l = Typeface.SANS_SERIF;
            } else if (d2 == 2) {
                this.f1036l = Typeface.SERIF;
            } else if (d2 == 3) {
                this.f1036l = Typeface.MONOSPACE;
            }
        }
    }

    /* renamed from: a */
    public void m41984a(WeakReference<TextView> weakReference, final Typeface typeface) {
        if (this.f1037m) {
            this.f1036l = typeface;
            final TextView textView = weakReference.get();
            if (textView == null) {
                return;
            }
            if (ViewCompat.m39667J(textView)) {
                final int i = this.f1034j;
                textView.post(new Runnable() { // from class: androidx.appcompat.widget.AppCompatTextHelper.2
                    @Override // java.lang.Runnable
                    public void run() {
                        textView.setTypeface(typeface, i);
                    }
                });
                return;
            }
            textView.setTypeface(typeface, this.f1034j);
        }
    }

    /* renamed from: a */
    public void m41993a(Context context, int i) {
        String d;
        ColorStateList a;
        ColorStateList a2;
        ColorStateList a3;
        TintTypedArray a4 = TintTypedArray.m41681a(context, i, C0072R.styleable.TextAppearance);
        if (a4.m41666g(C0072R.styleable.TextAppearance_textAllCaps)) {
            m41983a(a4.m41682a(C0072R.styleable.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (a4.m41666g(C0072R.styleable.TextAppearance_android_textColor) && (a3 = a4.m41686a(C0072R.styleable.TextAppearance_android_textColor)) != null) {
                this.f1025a.setTextColor(a3);
            }
            if (a4.m41666g(C0072R.styleable.TextAppearance_android_textColorLink) && (a2 = a4.m41686a(C0072R.styleable.TextAppearance_android_textColorLink)) != null) {
                this.f1025a.setLinkTextColor(a2);
            }
            if (a4.m41666g(C0072R.styleable.TextAppearance_android_textColorHint) && (a = a4.m41686a(C0072R.styleable.TextAppearance_android_textColorHint)) != null) {
                this.f1025a.setHintTextColor(a);
            }
        }
        if (a4.m41666g(C0072R.styleable.TextAppearance_android_textSize) && a4.m41673c(C0072R.styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f1025a.setTextSize(0, 0.0f);
        }
        m41991a(context, a4);
        if (Build.VERSION.SDK_INT >= 26 && a4.m41666g(C0072R.styleable.TextAppearance_fontVariationSettings) && (d = a4.m41672d(C0072R.styleable.TextAppearance_fontVariationSettings)) != null) {
            this.f1025a.setFontVariationSettings(d);
        }
        a4.m41678b();
        Typeface typeface = this.f1036l;
        if (typeface != null) {
            this.f1025a.setTypeface(typeface, this.f1034j);
        }
    }

    /* renamed from: a */
    public void m41983a(boolean z) {
        this.f1025a.setAllCaps(z);
    }

    /* renamed from: a */
    public void m41997a() {
        if (!(this.f1026b == null && this.f1027c == null && this.f1028d == null && this.f1029e == null)) {
            Drawable[] compoundDrawables = this.f1025a.getCompoundDrawables();
            m41987a(compoundDrawables[0], this.f1026b);
            m41987a(compoundDrawables[1], this.f1027c);
            m41987a(compoundDrawables[2], this.f1028d);
            m41987a(compoundDrawables[3], this.f1029e);
        }
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        if (this.f1030f != null || this.f1031g != null) {
            Drawable[] compoundDrawablesRelative = this.f1025a.getCompoundDrawablesRelative();
            m41987a(compoundDrawablesRelative[0], this.f1030f);
            m41987a(compoundDrawablesRelative[2], this.f1031g);
        }
    }

    /* renamed from: a */
    public final void m41987a(Drawable drawable, TintInfo tintInfo) {
        if (drawable != null && tintInfo != null) {
            AppCompatDrawableManager.m42056a(drawable, tintInfo, this.f1025a.getDrawableState());
        }
    }

    /* renamed from: a */
    public static TintInfo m41992a(Context context, AppCompatDrawableManager appCompatDrawableManager, int i) {
        ColorStateList b = appCompatDrawableManager.m42054b(context, i);
        if (b == null) {
            return null;
        }
        TintInfo tintInfo = new TintInfo();
        tintInfo.f1351d = true;
        tintInfo.f1348a = b;
        return tintInfo;
    }

    /* renamed from: a */
    public void m41982a(boolean z, int i, int i2, int i3, int i4) {
        if (!AutoSizeableTextView.f3795a) {
            m41980b();
        }
    }

    /* renamed from: a */
    public void m41995a(int i, float f) {
        if (!AutoSizeableTextView.f3795a && !m41971j()) {
            m41979b(i, f);
        }
    }

    /* renamed from: a */
    public void m41996a(int i) {
        this.f1033i.m41950b(i);
    }

    /* renamed from: a */
    public void m41994a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.f1033i.m41962a(i, i2, i3, i4);
    }

    /* renamed from: a */
    public void m41981a(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        this.f1033i.m41952a(iArr, i);
    }

    /* renamed from: a */
    public void m41990a(@Nullable ColorStateList colorStateList) {
        if (this.f1032h == null) {
            this.f1032h = new TintInfo();
        }
        TintInfo tintInfo = this.f1032h;
        tintInfo.f1348a = colorStateList;
        tintInfo.f1351d = colorStateList != null;
        m41969l();
    }

    /* renamed from: a */
    public void m41989a(@Nullable PorterDuff.Mode mode) {
        if (this.f1032h == null) {
            this.f1032h = new TintInfo();
        }
        TintInfo tintInfo = this.f1032h;
        tintInfo.f1349b = mode;
        tintInfo.f1350c = mode != null;
        m41969l();
    }

    /* renamed from: a */
    public final void m41988a(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (Build.VERSION.SDK_INT >= 17 && (drawable5 != null || drawable6 != null)) {
            Drawable[] compoundDrawablesRelative = this.f1025a.getCompoundDrawablesRelative();
            TextView textView = this.f1025a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        } else if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            if (Build.VERSION.SDK_INT >= 17) {
                Drawable[] compoundDrawablesRelative2 = this.f1025a.getCompoundDrawablesRelative();
                if (!(compoundDrawablesRelative2[0] == null && compoundDrawablesRelative2[2] == null)) {
                    TextView textView2 = this.f1025a;
                    Drawable drawable7 = compoundDrawablesRelative2[0];
                    if (drawable2 == null) {
                        drawable2 = compoundDrawablesRelative2[1];
                    }
                    Drawable drawable8 = compoundDrawablesRelative2[2];
                    if (drawable4 == null) {
                        drawable4 = compoundDrawablesRelative2[3];
                    }
                    textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
                    return;
                }
            }
            Drawable[] compoundDrawables = this.f1025a.getCompoundDrawables();
            TextView textView3 = this.f1025a;
            if (drawable == null) {
                drawable = compoundDrawables[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawables[1];
            }
            if (drawable3 == null) {
                drawable3 = compoundDrawables[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawables[3];
            }
            textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }
    }

    /* renamed from: a */
    public void m41985a(@NonNull TextView textView, @Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT < 30 && inputConnection != null) {
            EditorInfoCompat.m39318a(editorInfo, textView.getText());
        }
    }
}
