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
    static final float f1631a = -1.0f;

    /* renamed from: b */
    private static final String f1632b = "ACTVAutoSizeHelper";

    /* renamed from: d */
    private static final int f1634d = 12;

    /* renamed from: e */
    private static final int f1635e = 112;

    /* renamed from: f */
    private static final int f1636f = 1;

    /* renamed from: i */
    private static final int f1639i = 1048576;

    /* renamed from: j */
    private int f1640j = 0;

    /* renamed from: k */
    private boolean f1641k = false;

    /* renamed from: l */
    private float f1642l = f1631a;

    /* renamed from: m */
    private float f1643m = f1631a;

    /* renamed from: n */
    private float f1644n = f1631a;

    /* renamed from: o */
    private int[] f1645o = new int[0];

    /* renamed from: p */
    private boolean f1646p = false;

    /* renamed from: q */
    private TextPaint f1647q;

    /* renamed from: r */
    private final TextView f1648r;

    /* renamed from: s */
    private final Context f1649s;

    /* renamed from: c */
    private static final RectF f1633c = new RectF();

    /* renamed from: g */
    private static ConcurrentHashMap<String, Method> f1637g = new ConcurrentHashMap<>();

    /* renamed from: h */
    private static ConcurrentHashMap<String, Field> f1638h = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextViewAutoSizeHelper(TextView textView) {
        this.f1648r = textView;
        this.f1649s = this.f1648r.getContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37606a(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f1649s.obtainStyledAttributes(attributeSet, C0060R.styleable.AppCompatTextView, i, 0);
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeTextType)) {
            this.f1640j = obtainStyledAttributes.getInt(C0060R.styleable.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeStepGranularity) ? obtainStyledAttributes.getDimension(C0060R.styleable.AppCompatTextView_autoSizeStepGranularity, f1631a) : f1631a;
        float dimension2 = obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeMinTextSize) ? obtainStyledAttributes.getDimension(C0060R.styleable.AppCompatTextView_autoSizeMinTextSize, f1631a) : f1631a;
        float dimension3 = obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizeMaxTextSize) ? obtainStyledAttributes.getDimension(C0060R.styleable.AppCompatTextView_autoSizeMaxTextSize, f1631a) : f1631a;
        if (obtainStyledAttributes.hasValue(C0060R.styleable.AppCompatTextView_autoSizePresetSizes) && (resourceId = obtainStyledAttributes.getResourceId(C0060R.styleable.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m37608a(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!m37585k()) {
            this.f1640j = 0;
        } else if (this.f1640j == 1) {
            if (!this.f1646p) {
                DisplayMetrics displayMetrics = this.f1649s.getResources().getDisplayMetrics();
                if (dimension2 == f1631a) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == f1631a) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == f1631a) {
                    dimension = 1.0f;
                }
                m37613a(dimension2, dimension3, dimension);
            }
            m37587i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m37612a(int i) {
        if (m37585k()) {
            switch (i) {
                case 0:
                    m37586j();
                    return;
                case 1:
                    DisplayMetrics displayMetrics = this.f1649s.getResources().getDisplayMetrics();
                    m37613a(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (m37587i()) {
                        m37590f();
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
    public void m37610a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (m37585k()) {
            DisplayMetrics displayMetrics = this.f1649s.getResources().getDisplayMetrics();
            m37613a(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (m37587i()) {
                m37590f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m37600a(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        if (m37585k()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1649s.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.f1645o = m37601a(iArr2);
                if (!m37588h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1646p = false;
            }
            if (m37587i()) {
                m37590f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public int m37615a() {
        return this.f1640j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: b */
    public int m37599b() {
        return Math.round(this.f1642l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: c */
    public int m37593c() {
        return Math.round(this.f1643m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public int m37592d() {
        return Math.round(this.f1644n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: e */
    public int[] m37591e() {
        return this.f1645o;
    }

    /* renamed from: a */
    private void m37608a(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.f1645o = m37601a(iArr);
            m37588h();
        }
    }

    /* renamed from: h */
    private boolean m37588h() {
        int length = this.f1645o.length;
        this.f1646p = length > 0;
        if (this.f1646p) {
            this.f1640j = 1;
            int[] iArr = this.f1645o;
            this.f1643m = iArr[0];
            this.f1644n = iArr[length - 1];
            this.f1642l = f1631a;
        }
        return this.f1646p;
    }

    /* renamed from: a */
    private int[] m37601a(int[] iArr) {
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
    private void m37613a(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        } else if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        } else if (f3 > 0.0f) {
            this.f1640j = 1;
            this.f1643m = f;
            this.f1644n = f2;
            this.f1642l = f3;
            this.f1646p = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
    }

    /* renamed from: i */
    private boolean m37587i() {
        if (!m37585k() || this.f1640j != 1) {
            this.f1641k = false;
        } else {
            if (!this.f1646p || this.f1645o.length == 0) {
                int floor = ((int) Math.floor((this.f1644n - this.f1643m) / this.f1642l)) + 1;
                int[] iArr = new int[floor];
                for (int i = 0; i < floor; i++) {
                    iArr[i] = Math.round(this.f1643m + (i * this.f1642l));
                }
                this.f1645o = m37601a(iArr);
            }
            this.f1641k = true;
        }
        return this.f1641k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: f */
    public void m37590f() {
        boolean z;
        if (m37589g()) {
            if (this.f1641k) {
                if (this.f1648r.getMeasuredHeight() > 0 && this.f1648r.getMeasuredWidth() > 0) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        z = this.f1648r.isHorizontallyScrollable();
                    } else {
                        z = ((Boolean) m37603a(this.f1648r, "getHorizontallyScrolling", false)).booleanValue();
                    }
                    int measuredWidth = z ? 1048576 : (this.f1648r.getMeasuredWidth() - this.f1648r.getTotalPaddingLeft()) - this.f1648r.getTotalPaddingRight();
                    int height = (this.f1648r.getHeight() - this.f1648r.getCompoundPaddingBottom()) - this.f1648r.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        synchronized (f1633c) {
                            f1633c.setEmpty();
                            f1633c.right = measuredWidth;
                            f1633c.bottom = height;
                            float a = m37607a(f1633c);
                            if (a != this.f1648r.getTextSize()) {
                                m37611a(0, a);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f1641k = true;
        }
    }

    /* renamed from: j */
    private void m37586j() {
        this.f1640j = 0;
        this.f1643m = f1631a;
        this.f1644n = f1631a;
        this.f1642l = f1631a;
        this.f1645o = new int[0];
        this.f1641k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void m37611a(int i, float f) {
        Resources resources;
        Context context = this.f1649s;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        m37614a(TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    /* renamed from: a */
    private void m37614a(float f) {
        if (f != this.f1648r.getPaint().getTextSize()) {
            this.f1648r.getPaint().setTextSize(f);
            boolean isInLayout = Build.VERSION.SDK_INT >= 18 ? this.f1648r.isInLayout() : false;
            if (this.f1648r.getLayout() != null) {
                this.f1641k = false;
                try {
                    Method a = m37602a("nullLayouts");
                    if (a != null) {
                        a.invoke(this.f1648r, new Object[0]);
                    }
                } catch (Exception e) {
                    Log.w(f1632b, "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (!isInLayout) {
                    this.f1648r.requestLayout();
                } else {
                    this.f1648r.forceLayout();
                }
                this.f1648r.invalidate();
            }
        }
    }

    /* renamed from: a */
    private int m37607a(RectF rectF) {
        int length = this.f1645o.length;
        if (length != 0) {
            int i = length - 1;
            int i2 = 1;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = (i2 + i) / 2;
                if (m37609a(this.f1645o[i4], rectF)) {
                    i2 = i4 + 1;
                    i3 = i2;
                } else {
                    i3 = i4 - 1;
                    i = i3;
                }
            }
            return this.f1645o[i3];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    @VisibleForTesting
    /* renamed from: b */
    void m37598b(int i) {
        TextPaint textPaint = this.f1647q;
        if (textPaint == null) {
            this.f1647q = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1647q.set(this.f1648r.getPaint());
        this.f1647q.setTextSize(i);
    }

    @VisibleForTesting
    /* renamed from: a */
    StaticLayout m37604a(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return m37596b(charSequence, alignment, i, i2);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return m37605a(charSequence, alignment, i);
        }
        return m37597b(charSequence, alignment, i);
    }

    /* renamed from: a */
    private boolean m37609a(int i, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1648r.getText();
        TransformationMethod transformationMethod = this.f1648r.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f1648r)) == null)) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f1648r.getMaxLines() : -1;
        m37598b(i);
        StaticLayout a = m37604a(text, (Layout.Alignment) m37603a(this.f1648r, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (a.getLineCount() <= maxLines && a.getLineEnd(a.getLineCount() - 1) == text.length())) && ((float) a.getHeight()) <= rectF.bottom;
    }

    @RequiresApi(23)
    /* renamed from: b */
    private StaticLayout m37596b(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        TextDirectionHeuristic textDirectionHeuristic;
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f1647q, i);
        StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(this.f1648r.getLineSpacingExtra(), this.f1648r.getLineSpacingMultiplier()).setIncludePad(this.f1648r.getIncludeFontPadding()).setBreakStrategy(this.f1648r.getBreakStrategy()).setHyphenationFrequency(this.f1648r.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i2);
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                textDirectionHeuristic = this.f1648r.getTextDirectionHeuristic();
            } else {
                textDirectionHeuristic = (TextDirectionHeuristic) m37603a(this.f1648r, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR);
            }
            obtain.setTextDirection(textDirectionHeuristic);
        } catch (ClassCastException unused) {
            Log.w(f1632b, "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return obtain.build();
    }

    @RequiresApi(16)
    /* renamed from: a */
    private StaticLayout m37605a(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1647q, i, alignment, this.f1648r.getLineSpacingMultiplier(), this.f1648r.getLineSpacingExtra(), this.f1648r.getIncludeFontPadding());
    }

    /* renamed from: b */
    private StaticLayout m37597b(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1647q, i, alignment, ((Float) m37595b(this.f1648r, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) m37595b(this.f1648r, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) m37595b(this.f1648r, "mIncludePad", true)).booleanValue());
    }

    /* renamed from: a */
    private static <T> T m37603a(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            return (T) m37602a(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            Log.w(f1632b, "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    /* renamed from: b */
    private static <T> T m37595b(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            Field b = m37594b(str);
            return b == null ? t : (T) b.get(obj);
        } catch (IllegalAccessException e) {
            Log.w(f1632b, "Failed to access TextView#" + str + " member", e);
            return t;
        }
    }

    @Nullable
    /* renamed from: a */
    private static Method m37602a(@NonNull String str) {
        try {
            Method method = f1637g.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1637g.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w(f1632b, "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    private static Field m37594b(@NonNull String str) {
        try {
            Field field = f1638h.get(str);
            if (field == null && (field = TextView.class.getDeclaredField(str)) != null) {
                field.setAccessible(true);
                f1638h.put(str, field);
            }
            return field;
        } catch (NoSuchFieldException e) {
            Log.w(f1632b, "Failed to access TextView#" + str + " member", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: g */
    public boolean m37589g() {
        return m37585k() && this.f1640j != 0;
    }

    /* renamed from: k */
    private boolean m37585k() {
        return !(this.f1648r instanceof AppCompatEditText);
    }
}
