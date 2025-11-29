package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p385uc.crashsdk.export.LogType;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p006b.p007a.C0880j;
import p006b.p028g.p038l.C1158w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.o */
/* loaded from: classes.dex */
public class C0262o {

    /* renamed from: a */
    private static final RectF f1235a = new RectF();

    /* renamed from: b */
    private static ConcurrentHashMap<String, Method> f1236b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private static ConcurrentHashMap<String, Field> f1237c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private int f1238d = 0;

    /* renamed from: e */
    private boolean f1239e = false;

    /* renamed from: f */
    private float f1240f = -1.0f;

    /* renamed from: g */
    private float f1241g = -1.0f;

    /* renamed from: h */
    private float f1242h = -1.0f;

    /* renamed from: i */
    private int[] f1243i = new int[0];

    /* renamed from: j */
    private boolean f1244j = false;

    /* renamed from: k */
    private TextPaint f1245k;

    /* renamed from: l */
    private final TextView f1246l;

    /* renamed from: m */
    private final Context f1247m;

    /* renamed from: n */
    private final C0265c f1248n;

    /* renamed from: androidx.appcompat.widget.o$a */
    /* loaded from: classes.dex */
    private static class C0263a extends C0265c {
        C0263a() {
        }

        @Override // androidx.appcompat.widget.C0262o.C0265c
        /* renamed from: a */
        void mo26615a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C0262o.m26624r(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* renamed from: androidx.appcompat.widget.o$b */
    /* loaded from: classes.dex */
    private static class C0264b extends C0263a {
        C0264b() {
        }

        @Override // androidx.appcompat.widget.C0262o.C0263a, androidx.appcompat.widget.C0262o.C0265c
        /* renamed from: a */
        void mo26615a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C0262o.C0265c
        /* renamed from: b */
        boolean mo26614b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.o$c */
    /* loaded from: classes.dex */
    public static class C0265c {
        C0265c() {
        }

        /* renamed from: a */
        void mo26615a(StaticLayout.Builder builder, TextView textView) {
        }

        /* renamed from: b */
        boolean mo26614b(TextView textView) {
            return ((Boolean) C0262o.m26624r(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0262o(TextView textView) {
        this.f1246l = textView;
        this.f1247m = textView.getContext();
        int i = Build.VERSION.SDK_INT;
        this.f1248n = i >= 29 ? new C0264b() : i >= 23 ? new C0263a() : new C0265c();
    }

    /* renamed from: A */
    private void m26646A(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.f1243i = m26639c(iArr);
            m26645B();
        }
    }

    /* renamed from: B */
    private boolean m26645B() {
        int[] iArr = this.f1243i;
        int length = iArr.length;
        boolean z = length > 0;
        this.f1244j = z;
        if (z) {
            this.f1238d = 1;
            this.f1241g = iArr[0];
            this.f1242h = iArr[length - 1];
            this.f1240f = -1.0f;
        }
        return z;
    }

    /* renamed from: C */
    private boolean m26644C(int i, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1246l.getText();
        TransformationMethod transformationMethod = this.f1246l.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1246l)) != null) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f1246l.getMaxLines() : -1;
        m26625q(i);
        StaticLayout m26637e = m26637e(text, (Layout.Alignment) m26624r(this.f1246l, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (m26637e.getLineCount() <= maxLines && m26637e.getLineEnd(m26637e.getLineCount() - 1) == text.length())) && ((float) m26637e.getHeight()) <= rectF.bottom;
    }

    /* renamed from: D */
    private boolean m26643D() {
        return !(this.f1246l instanceof AppCompatEditText);
    }

    /* renamed from: E */
    private void m26642E(float f, float f2, float f3) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        } else if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        } else if (f3 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        } else {
            this.f1238d = 1;
            this.f1241g = f;
            this.f1242h = f2;
            this.f1240f = f3;
            this.f1244j = false;
        }
    }

    /* renamed from: a */
    private static <T> T m26641a(Object obj, String str, T t) {
        try {
            Field m26627o = m26627o(str);
            return m26627o == null ? t : (T) m26627o.get(obj);
        } catch (IllegalAccessException e) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e);
            return t;
        }
    }

    /* renamed from: c */
    private int[] m26639c(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        return iArr2;
    }

    /* renamed from: d */
    private void m26638d() {
        this.f1238d = 0;
        this.f1241g = -1.0f;
        this.f1242h = -1.0f;
        this.f1240f = -1.0f;
        this.f1243i = new int[0];
        this.f1239e = false;
    }

    /* renamed from: f */
    private StaticLayout m26636f(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f1245k, i);
        StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(this.f1246l.getLineSpacingExtra(), this.f1246l.getLineSpacingMultiplier()).setIncludePad(this.f1246l.getIncludeFontPadding()).setBreakStrategy(this.f1246l.getBreakStrategy()).setHyphenationFrequency(this.f1246l.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }
        hyphenationFrequency.setMaxLines(i2);
        try {
            this.f1248n.mo26615a(obtain, this.f1246l);
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return obtain.build();
    }

    /* renamed from: g */
    private StaticLayout m26635g(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1245k, i, alignment, ((Float) m26641a(this.f1246l, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) m26641a(this.f1246l, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) m26641a(this.f1246l, "mIncludePad", Boolean.TRUE)).booleanValue());
    }

    /* renamed from: h */
    private StaticLayout m26634h(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1245k, i, alignment, this.f1246l.getLineSpacingMultiplier(), this.f1246l.getLineSpacingExtra(), this.f1246l.getIncludeFontPadding());
    }

    /* renamed from: i */
    private int m26633i(RectF rectF) {
        int length = this.f1243i.length;
        if (length != 0) {
            int i = length - 1;
            int i2 = 1;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = (i2 + i) / 2;
                if (m26644C(this.f1243i[i4], rectF)) {
                    int i5 = i4 + 1;
                    i3 = i2;
                    i2 = i5;
                } else {
                    i3 = i4 - 1;
                    i = i3;
                }
            }
            return this.f1243i[i3];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    /* renamed from: o */
    private static Field m26627o(String str) {
        try {
            Field field = f1237c.get(str);
            if (field == null && (field = TextView.class.getDeclaredField(str)) != null) {
                field.setAccessible(true);
                f1237c.put(str, field);
            }
            return field;
        } catch (NoSuchFieldException e) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e);
            return null;
        }
    }

    /* renamed from: p */
    private static Method m26626p(String str) {
        try {
            Method method = f1236b.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1236b.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* renamed from: r */
    static <T> T m26624r(Object obj, String str, T t) {
        try {
            return (T) m26626p(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    /* renamed from: x */
    private void m26618x(float f) {
        if (f != this.f1246l.getPaint().getTextSize()) {
            this.f1246l.getPaint().setTextSize(f);
            boolean isInLayout = Build.VERSION.SDK_INT >= 18 ? this.f1246l.isInLayout() : false;
            if (this.f1246l.getLayout() == null) {
                return;
            }
            this.f1239e = false;
            try {
                Method m26626p = m26626p("nullLayouts");
                if (m26626p != null) {
                    m26626p.invoke(this.f1246l, new Object[0]);
                }
            } catch (Exception e) {
                Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
            }
            if (!isInLayout) {
                this.f1246l.requestLayout();
            } else {
                this.f1246l.forceLayout();
            }
            this.f1246l.invalidate();
        }
    }

    /* renamed from: z */
    private boolean m26616z() {
        if (!m26643D() || this.f1238d != 1) {
            this.f1239e = false;
        } else {
            if (!this.f1244j || this.f1243i.length == 0) {
                int floor = ((int) Math.floor((this.f1242h - this.f1241g) / this.f1240f)) + 1;
                int[] iArr = new int[floor];
                for (int i = 0; i < floor; i++) {
                    iArr[i] = Math.round(this.f1241g + (i * this.f1240f));
                }
                this.f1243i = m26639c(iArr);
            }
            this.f1239e = true;
        }
        return this.f1239e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m26640b() {
        if (!m26623s()) {
            return;
        }
        if (this.f1239e) {
            if (this.f1246l.getMeasuredHeight() <= 0 || this.f1246l.getMeasuredWidth() <= 0) {
                return;
            }
            int measuredWidth = this.f1248n.mo26614b(this.f1246l) ? LogType.ANR : (this.f1246l.getMeasuredWidth() - this.f1246l.getTotalPaddingLeft()) - this.f1246l.getTotalPaddingRight();
            int height = (this.f1246l.getHeight() - this.f1246l.getCompoundPaddingBottom()) - this.f1246l.getCompoundPaddingTop();
            if (measuredWidth <= 0 || height <= 0) {
                return;
            }
            RectF rectF = f1235a;
            synchronized (rectF) {
                rectF.setEmpty();
                rectF.right = measuredWidth;
                rectF.bottom = height;
                float m26633i = m26633i(rectF);
                if (m26633i != this.f1246l.getTextSize()) {
                    m26617y(0, m26633i);
                }
            }
        }
        this.f1239e = true;
    }

    /* renamed from: e */
    StaticLayout m26637e(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        return i3 >= 23 ? m26636f(charSequence, alignment, i, i2) : i3 >= 16 ? m26634h(charSequence, alignment, i) : m26635g(charSequence, alignment, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m26632j() {
        return Math.round(this.f1242h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m26631k() {
        return Math.round(this.f1241g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public int m26630l() {
        return Math.round(this.f1240f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public int[] m26629m() {
        return this.f1243i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public int m26628n() {
        return this.f1238d;
    }

    /* renamed from: q */
    void m26625q(int i) {
        TextPaint textPaint = this.f1245k;
        if (textPaint == null) {
            this.f1245k = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1245k.set(this.f1246l.getPaint());
        this.f1245k.setTextSize(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public boolean m26623s() {
        return m26643D() && this.f1238d != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public void m26622t(AttributeSet attributeSet, int i) {
        int resourceId;
        Context context = this.f1247m;
        int[] iArr = C0880j.f4580k0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        TextView textView = this.f1246l;
        C1158w.m22578l0(textView, textView.getContext(), iArr, attributeSet, obtainStyledAttributes, i, 0);
        int i2 = C0880j.f4605p0;
        if (obtainStyledAttributes.hasValue(i2)) {
            this.f1238d = obtainStyledAttributes.getInt(i2, 0);
        }
        int i3 = C0880j.f4600o0;
        float dimension = obtainStyledAttributes.hasValue(i3) ? obtainStyledAttributes.getDimension(i3, -1.0f) : -1.0f;
        int i4 = C0880j.f4590m0;
        float dimension2 = obtainStyledAttributes.hasValue(i4) ? obtainStyledAttributes.getDimension(i4, -1.0f) : -1.0f;
        int i5 = C0880j.f4585l0;
        float dimension3 = obtainStyledAttributes.hasValue(i5) ? obtainStyledAttributes.getDimension(i5, -1.0f) : -1.0f;
        int i6 = C0880j.f4595n0;
        if (obtainStyledAttributes.hasValue(i6) && (resourceId = obtainStyledAttributes.getResourceId(i6, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m26646A(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!m26643D()) {
            this.f1238d = 0;
        } else if (this.f1238d != 1) {
        } else {
            if (!this.f1244j) {
                DisplayMetrics displayMetrics = this.f1247m.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m26642E(dimension2, dimension3, dimension);
            }
            m26616z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public void m26621u(int i, int i2, int i3, int i4) {
        if (m26643D()) {
            DisplayMetrics displayMetrics = this.f1247m.getResources().getDisplayMetrics();
            m26642E(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (!m26616z()) {
                return;
            }
            m26640b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public void m26620v(int[] iArr, int i) {
        if (m26643D()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1247m.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.f1243i = m26639c(iArr2);
                if (!m26645B()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1244j = false;
            }
            if (!m26616z()) {
                return;
            }
            m26640b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public void m26619w(int i) {
        if (m26643D()) {
            if (i == 0) {
                m26638d();
            } else if (i != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i);
            } else {
                DisplayMetrics displayMetrics = this.f1247m.getResources().getDisplayMetrics();
                m26642E(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                if (!m26616z()) {
                    return;
                }
                m26640b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public void m26617y(int i, float f) {
        Context context = this.f1247m;
        m26618x(TypedValue.applyDimension(i, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
