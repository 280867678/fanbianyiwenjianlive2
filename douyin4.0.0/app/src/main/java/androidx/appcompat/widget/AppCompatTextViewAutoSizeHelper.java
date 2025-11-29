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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.C0060R;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.m */
/* loaded from: classes.dex */
public class AppCompatTextViewAutoSizeHelper {

    /* renamed from: a */
    static final float f1623a = -1.0f;

    /* renamed from: b */
    private static final String f1624b = "ACTVAutoSizeHelper";

    /* renamed from: d */
    private static final int f1626d = 12;

    /* renamed from: e */
    private static final int f1627e = 112;

    /* renamed from: f */
    private static final int f1628f = 1;

    /* renamed from: i */
    private static final int f1631i = 1048576;

    /* renamed from: j */
    private int f1632j = 0;

    /* renamed from: k */
    private boolean f1633k = false;

    /* renamed from: l */
    private float f1634l = f1623a;

    /* renamed from: m */
    private float f1635m = f1623a;

    /* renamed from: n */
    private float f1636n = f1623a;

    /* renamed from: o */
    private int[] f1637o = new int[0];

    /* renamed from: p */
    private boolean f1638p = false;

    /* renamed from: q */
    private TextPaint f1639q;
    @NonNull

    /* renamed from: r */
    private final TextView f1640r;

    /* renamed from: s */
    private final Context f1641s;

    /* renamed from: t */
    private final C0256a f1642t;

    /* renamed from: c */
    private static final RectF f1625c = new RectF();

    /* renamed from: g */
    private static ConcurrentHashMap<String, Method> f1629g = new ConcurrentHashMap<>();

    /* renamed from: h */
    private static ConcurrentHashMap<String, Field> f1630h = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: androidx.appcompat.widget.m$a */
    /* loaded from: classes.dex */
    public static class C0256a {
        /* renamed from: a */
        void mo42506a(StaticLayout.Builder builder, TextView textView) {
        }

        C0256a() {
        }

        /* renamed from: a */
        boolean mo42505a(TextView textView) {
            return ((Boolean) AppCompatTextViewAutoSizeHelper.m42525a(textView, "getHorizontallyScrolling", false)).booleanValue();
        }
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    @RequiresApi(23)
    /* renamed from: androidx.appcompat.widget.m$b */
    /* loaded from: classes.dex */
    private static class C0257b extends C0256a {
        C0257b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.C0256a
        /* renamed from: a */
        void mo42506a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) AppCompatTextViewAutoSizeHelper.m42525a(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    @RequiresApi(29)
    /* renamed from: androidx.appcompat.widget.m$c */
    /* loaded from: classes.dex */
    private static class C0258c extends C0257b {
        C0258c() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.C0256a
        /* renamed from: a */
        boolean mo42505a(TextView textView) {
            return textView.isHorizontallyScrollable();
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.C0257b, androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.C0256a
        /* renamed from: a */
        void mo42506a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextViewAutoSizeHelper(@NonNull TextView textView) {
        this.f1640r = textView;
        this.f1641s = this.f1640r.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1642t = new C0258c();
        } else if (Build.VERSION.SDK_INT >= 23) {
            this.f1642t = new C0257b();
        } else {
            this.f1642t = new C0256a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42528a(@Nullable AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f1641s.obtainStyledAttributes(attributeSet, C0060R.styleable.AppCompatTextView, i, 0);
        TextView textView = this.f1640r;
        ViewCompat.m39072a(textView, textView.getContext(), C0060R.styleable.AppCompatTextView, attributeSet, obtainStyledAttributes, i, 0);
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeTextType)) {
            this.f1632j = obtainStyledAttributes.getInt(C0060R.styleable.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeStepGranularity) ? obtainStyledAttributes.getDimension(C0060R.styleable.AppCompatTextView_autoSizeStepGranularity, f1623a) : f1623a;
        float dimension2 = obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeMinTextSize) ? obtainStyledAttributes.getDimension(C0060R.styleable.AppCompatTextView_autoSizeMinTextSize, f1623a) : f1623a;
        float dimension3 = obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeMaxTextSize) ? obtainStyledAttributes.getDimension(C0060R.styleable.AppCompatTextView_autoSizeMaxTextSize, f1623a) : f1623a;
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizePresetSizes) && (resourceId = obtainStyledAttributes.getResourceId(C0060R.styleable.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m42530a(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!m42507k()) {
            this.f1632j = 0;
        } else if (this.f1632j == 1) {
            if (!this.f1638p) {
                DisplayMetrics displayMetrics = this.f1641s.getResources().getDisplayMetrics();
                if (dimension2 == f1623a) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == f1623a) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == f1623a) {
                    dimension = 1.0f;
                }
                m42535a(dimension2, dimension3, dimension);
            }
            m42509i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42534a(int i) {
        if (m42507k()) {
            switch (i) {
                case 0:
                    m42508j();
                    return;
                case 1:
                    DisplayMetrics displayMetrics = this.f1641s.getResources().getDisplayMetrics();
                    m42535a(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (m42509i()) {
                        m42512f();
                        return;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("Unknown auto-size text type: " + i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42532a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (m42507k()) {
            DisplayMetrics displayMetrics = this.f1641s.getResources().getDisplayMetrics();
            m42535a(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (m42509i()) {
                m42512f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42522a(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        if (m42507k()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1641s.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.f1637o = m42523a(iArr2);
                if (!m42510h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1638p = false;
            }
            if (m42509i()) {
                m42512f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public int m42537a() {
        return this.f1632j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public int m42521b() {
        return Math.round(this.f1634l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public int m42515c() {
        return Math.round(this.f1635m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public int m42514d() {
        return Math.round(this.f1636n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: e */
    public int[] m42513e() {
        return this.f1637o;
    }

    /* renamed from: a */
    private void m42530a(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.f1637o = m42523a(iArr);
            m42510h();
        }
    }

    /* renamed from: h */
    private boolean m42510h() {
        int length = this.f1637o.length;
        this.f1638p = length > 0;
        if (this.f1638p) {
            this.f1632j = 1;
            int[] iArr = this.f1637o;
            this.f1635m = iArr[0];
            this.f1636n = iArr[length - 1];
            this.f1634l = f1623a;
        }
        return this.f1638p;
    }

    /* renamed from: a */
    private int[] m42523a(int[] iArr) {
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

    /* renamed from: a */
    private void m42535a(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        } else if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        } else if (f3 > 0.0f) {
            this.f1632j = 1;
            this.f1635m = f;
            this.f1636n = f2;
            this.f1634l = f3;
            this.f1638p = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
    }

    /* renamed from: i */
    private boolean m42509i() {
        if (!m42507k() || this.f1632j != 1) {
            this.f1633k = false;
        } else {
            if (!this.f1638p || this.f1637o.length == 0) {
                int floor = ((int) Math.floor((this.f1636n - this.f1635m) / this.f1634l)) + 1;
                int[] iArr = new int[floor];
                for (int i = 0; i < floor; i++) {
                    iArr[i] = Math.round(this.f1635m + (i * this.f1634l));
                }
                this.f1637o = m42523a(iArr);
            }
            this.f1633k = true;
        }
        return this.f1633k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: f */
    public void m42512f() {
        if (m42511g()) {
            if (this.f1633k) {
                if (this.f1640r.getMeasuredHeight() > 0 && this.f1640r.getMeasuredWidth() > 0) {
                    int measuredWidth = this.f1642t.mo42505a(this.f1640r) ? 1048576 : (this.f1640r.getMeasuredWidth() - this.f1640r.getTotalPaddingLeft()) - this.f1640r.getTotalPaddingRight();
                    int height = (this.f1640r.getHeight() - this.f1640r.getCompoundPaddingBottom()) - this.f1640r.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        synchronized (f1625c) {
                            f1625c.setEmpty();
                            f1625c.right = measuredWidth;
                            f1625c.bottom = height;
                            float a = m42529a(f1625c);
                            if (a != this.f1640r.getTextSize()) {
                                m42533a(0, a);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f1633k = true;
        }
    }

    /* renamed from: j */
    private void m42508j() {
        this.f1632j = 0;
        this.f1635m = f1623a;
        this.f1636n = f1623a;
        this.f1634l = f1623a;
        this.f1637o = new int[0];
        this.f1633k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m42533a(int i, float f) {
        Resources resources;
        Context context = this.f1641s;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        m42536a(TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    /* renamed from: a */
    private void m42536a(float f) {
        if (f != this.f1640r.getPaint().getTextSize()) {
            this.f1640r.getPaint().setTextSize(f);
            boolean isInLayout = Build.VERSION.SDK_INT >= 18 ? this.f1640r.isInLayout() : false;
            if (this.f1640r.getLayout() != null) {
                this.f1633k = false;
                try {
                    Method a = m42524a("nullLayouts");
                    if (a != null) {
                        a.invoke(this.f1640r, new Object[0]);
                    }
                } catch (Exception e) {
                    Log.w(f1624b, "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (!isInLayout) {
                    this.f1640r.requestLayout();
                } else {
                    this.f1640r.forceLayout();
                }
                this.f1640r.invalidate();
            }
        }
    }

    /* renamed from: a */
    private int m42529a(RectF rectF) {
        int length = this.f1637o.length;
        if (length != 0) {
            int i = length - 1;
            int i2 = 1;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = (i2 + i) / 2;
                if (m42531a(this.f1637o[i4], rectF)) {
                    i2 = i4 + 1;
                    i3 = i2;
                } else {
                    i3 = i4 - 1;
                    i = i3;
                }
            }
            return this.f1637o[i3];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    @VisibleForTesting
    /* renamed from: b */
    void m42520b(int i) {
        TextPaint textPaint = this.f1639q;
        if (textPaint == null) {
            this.f1639q = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1639q.set(this.f1640r.getPaint());
        this.f1639q.setTextSize(i);
    }

    @VisibleForTesting
    /* renamed from: a */
    StaticLayout m42526a(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return m42518b(charSequence, alignment, i, i2);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return m42527a(charSequence, alignment, i);
        }
        return m42519b(charSequence, alignment, i);
    }

    /* renamed from: a */
    private boolean m42531a(int i, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1640r.getText();
        TransformationMethod transformationMethod = this.f1640r.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f1640r)) == null)) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f1640r.getMaxLines() : -1;
        m42520b(i);
        StaticLayout a = m42526a(text, (Layout.Alignment) m42525a(this.f1640r, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (a.getLineCount() <= maxLines && a.getLineEnd(a.getLineCount() - 1) == text.length())) && ((float) a.getHeight()) <= rectF.bottom;
    }

    @RequiresApi(23)
    /* renamed from: b */
    private StaticLayout m42518b(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f1639q, i);
        StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(this.f1640r.getLineSpacingExtra(), this.f1640r.getLineSpacingMultiplier()).setIncludePad(this.f1640r.getIncludeFontPadding()).setBreakStrategy(this.f1640r.getBreakStrategy()).setHyphenationFrequency(this.f1640r.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i2);
        try {
            this.f1642t.mo42506a(obtain, this.f1640r);
        } catch (ClassCastException unused) {
            Log.w(f1624b, "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return obtain.build();
    }

    @RequiresApi(16)
    /* renamed from: a */
    private StaticLayout m42527a(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1639q, i, alignment, this.f1640r.getLineSpacingMultiplier(), this.f1640r.getLineSpacingExtra(), this.f1640r.getIncludeFontPadding());
    }

    /* renamed from: b */
    private StaticLayout m42519b(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1639q, i, alignment, ((Float) m42517b(this.f1640r, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) m42517b(this.f1640r, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) m42517b(this.f1640r, "mIncludePad", true)).booleanValue());
    }

    /* renamed from: a */
    static <T> T m42525a(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            return (T) m42524a(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            Log.w(f1624b, "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    /* renamed from: b */
    private static <T> T m42517b(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            Field b = m42516b(str);
            return b == null ? t : (T) b.get(obj);
        } catch (IllegalAccessException e) {
            Log.w(f1624b, "Failed to access TextView#" + str + " member", e);
            return t;
        }
    }

    @Nullable
    /* renamed from: a */
    private static Method m42524a(@NonNull String str) {
        try {
            Method method = f1629g.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1629g.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w(f1624b, "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    private static Field m42516b(@NonNull String str) {
        try {
            Field field = f1630h.get(str);
            if (field == null && (field = TextView.class.getDeclaredField(str)) != null) {
                field.setAccessible(true);
                f1630h.put(str, field);
            }
            return field;
        } catch (NoSuchFieldException e) {
            Log.w(f1624b, "Failed to access TextView#" + str + " member", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: g */
    public boolean m42511g() {
        return m42507k() && this.f1632j != 0;
    }

    /* renamed from: k */
    private boolean m42507k() {
        return !(this.f1640r instanceof AppCompatEditText);
    }
}
