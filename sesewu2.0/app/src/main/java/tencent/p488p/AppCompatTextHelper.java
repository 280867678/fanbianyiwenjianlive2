package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p210g0.ResourcesCompat;
import tencent.p271i.C2348b;
import tencent.p458o0.ViewCompat;
import tencent.p520q0.EditorInfoCompat;
import tencent.p583s1.outline;

/* renamed from: tencent.p.o */
/* loaded from: classes.dex */
public class AppCompatTextHelper {

    /* renamed from: a */
    public final TextView f16762a;

    /* renamed from: b */
    public TintInfo f16763b;

    /* renamed from: c */
    public TintInfo f16764c;

    /* renamed from: d */
    public TintInfo f16765d;

    /* renamed from: e */
    public TintInfo f16766e;

    /* renamed from: f */
    public TintInfo f16767f;

    /* renamed from: g */
    public TintInfo f16768g;

    /* renamed from: h */
    public TintInfo f16769h;

    /* renamed from: i */
    public final AppCompatTextViewAutoSizeHelper f16770i;

    /* renamed from: j */
    public int f16771j = 0;

    /* renamed from: k */
    public int f16772k = -1;

    /* renamed from: l */
    public Typeface f16773l;

    /* renamed from: m */
    public boolean f16774m;

    /* compiled from: AppCompatTextHelper.java */
    /* renamed from: tencent.p.o$a */
    /* loaded from: classes.dex */
    public class C4241a extends ResourcesCompat {

        /* renamed from: a */
        public final /* synthetic */ int f16775a;

        /* renamed from: b */
        public final /* synthetic */ int f16776b;

        /* renamed from: c */
        public final /* synthetic */ WeakReference f16777c;

        public C4241a(int i, int i2, WeakReference weakReference) {
            this.f16775a = i;
            this.f16776b = i2;
            this.f16777c = weakReference;
        }

        @Override // tencent.p210g0.ResourcesCompat
        /* renamed from: d */
        public void mo5133d(int i) {
        }

        @Override // tencent.p210g0.ResourcesCompat
        /* renamed from: e */
        public void mo5132e(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.f16775a) != -1) {
                typeface = Typeface.create(typeface, i, (this.f16776b & 2) != 0);
            }
            AppCompatTextHelper oVar = AppCompatTextHelper.this;
            WeakReference weakReference = this.f16777c;
            if (oVar.f16774m) {
                oVar.f16773l = typeface;
                TextView textView = (TextView) weakReference.get();
                if (textView != null) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    if (textView.isAttachedToWindow()) {
                        textView.post(new RunnableC4243p(oVar, textView, typeface, oVar.f16771j));
                    } else {
                        textView.setTypeface(typeface, oVar.f16771j);
                    }
                }
            }
        }
    }

    public AppCompatTextHelper(TextView textView) {
        this.f16762a = textView;
        this.f16770i = new AppCompatTextViewAutoSizeHelper(textView);
    }

    /* renamed from: c */
    public static TintInfo m5144c(Context context, AppCompatDrawableManager gVar, int i) {
        ColorStateList d = gVar.m5190d(context, i);
        if (d == null) {
            return null;
        }
        TintInfo i0Var = new TintInfo();
        i0Var.f16725d = true;
        i0Var.f16722a = d;
        return i0Var;
    }

    /* renamed from: a */
    public final void m5146a(Drawable drawable, TintInfo i0Var) {
        if (drawable != null && i0Var != null) {
            AppCompatDrawableManager.m5188f(drawable, i0Var, this.f16762a.getDrawableState());
        }
    }

    /* renamed from: b */
    public void m5145b() {
        if (!(this.f16763b == null && this.f16764c == null && this.f16765d == null && this.f16766e == null)) {
            Drawable[] compoundDrawables = this.f16762a.getCompoundDrawables();
            m5146a(compoundDrawables[0], this.f16763b);
            m5146a(compoundDrawables[1], this.f16764c);
            m5146a(compoundDrawables[2], this.f16765d);
            m5146a(compoundDrawables[3], this.f16766e);
        }
        if (this.f16767f != null || this.f16768g != null) {
            Drawable[] compoundDrawablesRelative = this.f16762a.getCompoundDrawablesRelative();
            m5146a(compoundDrawablesRelative[0], this.f16767f);
            m5146a(compoundDrawablesRelative[2], this.f16768g);
        }
    }

    /* renamed from: d */
    public boolean m5143d() {
        AppCompatTextViewAutoSizeHelper qVar = this.f16770i;
        return qVar.m5120i() && qVar.f16785a != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x036b, code lost:
        if (r3 != null) goto L195;
     */
    @android.annotation.SuppressLint({"NewApi"})
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5142e(android.util.AttributeSet r22, int r23) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.AppCompatTextHelper.m5142e(android.util.AttributeSet, int):void");
    }

    /* renamed from: f */
    public void m5141f(Context context, int i) {
        String n;
        TintTypedArray k0Var = new TintTypedArray(context, context.obtainStyledAttributes(i, C2348b.f10463x));
        if (k0Var.m5159p(14)) {
            this.f16762a.setAllCaps(k0Var.m5174a(14, false));
        }
        if (k0Var.m5159p(0) && k0Var.m5169f(0, -1) == 0) {
            this.f16762a.setTextSize(0, 0.0f);
        }
        m5134m(context, k0Var);
        if (k0Var.m5159p(13) && (n = k0Var.m5161n(13)) != null) {
            this.f16762a.setFontVariationSettings(n);
        }
        k0Var.f16731b.recycle();
        Typeface typeface = this.f16773l;
        if (typeface != null) {
            this.f16762a.setTypeface(typeface, this.f16771j);
        }
    }

    /* renamed from: g */
    public void m5140g(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        CharSequence charSequence;
        int i = Build.VERSION.SDK_INT;
        if (i < 30 && inputConnection != null) {
            CharSequence text = textView.getText();
            if (i >= 30) {
                AppOpsManagerCompat.m9014D(editorInfo, text, 0);
                return;
            }
            Objects.requireNonNull(text);
            if (i >= 30) {
                AppOpsManagerCompat.m9014D(editorInfo, text, 0);
                return;
            }
            int i2 = editorInfo.initialSelStart;
            int i3 = editorInfo.initialSelEnd;
            int i4 = i2 > i3 ? i3 + 0 : i2 + 0;
            int i5 = i2 > i3 ? i2 - 0 : i3 + 0;
            int length = text.length();
            if (i4 < 0 || i5 > length) {
                EditorInfoCompat.m4809b(editorInfo, null, 0, 0);
                return;
            }
            int i6 = editorInfo.inputType & 4095;
            if (i6 == 129 || i6 == 225 || i6 == 18) {
                EditorInfoCompat.m4809b(editorInfo, null, 0, 0);
            } else if (length <= 2048) {
                EditorInfoCompat.m4809b(editorInfo, text, i4, i5);
            } else {
                int i7 = i5 - i4;
                int i8 = i7 > 1024 ? 0 : i7;
                int i9 = 2048 - i8;
                int min = Math.min(text.length() - i5, i9 - Math.min(i4, (int) (i9 * 0.8d)));
                int min2 = Math.min(i4, i9 - min);
                int i10 = i4 - min2;
                if (EditorInfoCompat.m4810a(text, i10, 0)) {
                    i10++;
                    min2--;
                }
                if (EditorInfoCompat.m4810a(text, (i5 + min) - 1, 1)) {
                    min--;
                }
                int i11 = min2 + i8 + min;
                if (i8 != i7) {
                    charSequence = TextUtils.concat(text.subSequence(i10, i10 + min2), text.subSequence(i5, min + i5));
                } else {
                    charSequence = text.subSequence(i10, i11 + i10);
                }
                int i12 = min2 + 0;
                EditorInfoCompat.m4809b(editorInfo, charSequence, i12, i8 + i12);
            }
        }
    }

    /* renamed from: h */
    public void m5139h(int i, int i2, int i3, int i4) {
        AppCompatTextViewAutoSizeHelper qVar = this.f16770i;
        if (qVar.m5120i()) {
            DisplayMetrics displayMetrics = qVar.f16794j.getResources().getDisplayMetrics();
            qVar.m5119j(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (qVar.m5122g()) {
                qVar.m5128a();
            }
        }
    }

    /* renamed from: i */
    public void m5138i(int[] iArr, int i) {
        AppCompatTextViewAutoSizeHelper qVar = this.f16770i;
        if (qVar.m5120i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = qVar.f16794j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                qVar.f16790f = qVar.m5127b(iArr2);
                if (!qVar.m5121h()) {
                    StringBuilder T = outline.m3646T("None of the preset sizes is valid: ");
                    T.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(T.toString());
                }
            } else {
                qVar.f16791g = false;
            }
            if (qVar.m5122g()) {
                qVar.m5128a();
            }
        }
    }

    /* renamed from: j */
    public void m5137j(int i) {
        AppCompatTextViewAutoSizeHelper qVar = this.f16770i;
        if (!qVar.m5120i()) {
            return;
        }
        if (i == 0) {
            qVar.f16785a = 0;
            qVar.f16788d = -1.0f;
            qVar.f16789e = -1.0f;
            qVar.f16787c = -1.0f;
            qVar.f16790f = new int[0];
            qVar.f16786b = false;
        } else if (i == 1) {
            DisplayMetrics displayMetrics = qVar.f16794j.getResources().getDisplayMetrics();
            qVar.m5119j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (qVar.m5122g()) {
                qVar.m5128a();
            }
        } else {
            throw new IllegalArgumentException(outline.m3595w("Unknown auto-size text type: ", i));
        }
    }

    /* renamed from: k */
    public void m5136k(ColorStateList colorStateList) {
        if (this.f16769h == null) {
            this.f16769h = new TintInfo();
        }
        TintInfo i0Var = this.f16769h;
        i0Var.f16722a = colorStateList;
        i0Var.f16725d = colorStateList != null;
        this.f16763b = i0Var;
        this.f16764c = i0Var;
        this.f16765d = i0Var;
        this.f16766e = i0Var;
        this.f16767f = i0Var;
        this.f16768g = i0Var;
    }

    /* renamed from: l */
    public void m5135l(PorterDuff.Mode mode) {
        if (this.f16769h == null) {
            this.f16769h = new TintInfo();
        }
        TintInfo i0Var = this.f16769h;
        i0Var.f16723b = mode;
        i0Var.f16724c = mode != null;
        this.f16763b = i0Var;
        this.f16764c = i0Var;
        this.f16765d = i0Var;
        this.f16766e = i0Var;
        this.f16767f = i0Var;
        this.f16768g = i0Var;
    }

    /* renamed from: m */
    public final void m5134m(Context context, TintTypedArray k0Var) {
        String n;
        this.f16771j = k0Var.m5165j(2, this.f16771j);
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 28) {
            int j = k0Var.m5165j(11, -1);
            this.f16772k = j;
            if (j != -1) {
                this.f16771j = (this.f16771j & 2) | 0;
            }
        }
        int i2 = 10;
        if (k0Var.m5159p(10) || k0Var.m5159p(12)) {
            this.f16773l = null;
            if (k0Var.m5159p(12)) {
                i2 = 12;
            }
            int i3 = this.f16772k;
            int i4 = this.f16771j;
            if (!context.isRestricted()) {
                try {
                    Typeface i5 = k0Var.m5166i(i2, this.f16771j, new C4241a(i3, i4, new WeakReference(this.f16762a)));
                    if (i5 != null) {
                        if (i < 28 || this.f16772k == -1) {
                            this.f16773l = i5;
                        } else {
                            this.f16773l = Typeface.create(Typeface.create(i5, 0), this.f16772k, (this.f16771j & 2) != 0);
                        }
                    }
                    this.f16774m = this.f16773l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f16773l == null && (n = k0Var.m5161n(i2)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f16772k == -1) {
                    this.f16773l = Typeface.create(n, this.f16771j);
                    return;
                }
                Typeface create = Typeface.create(n, 0);
                int i6 = this.f16772k;
                if ((this.f16771j & 2) != 0) {
                    z = true;
                }
                this.f16773l = Typeface.create(create, i6, z);
            }
        } else if (k0Var.m5159p(1)) {
            this.f16774m = false;
            int j2 = k0Var.m5165j(1, 1);
            if (j2 == 1) {
                this.f16773l = Typeface.SANS_SERIF;
            } else if (j2 == 2) {
                this.f16773l = Typeface.SERIF;
            } else if (j2 == 3) {
                this.f16773l = Typeface.MONOSPACE;
            }
        }
    }
}
