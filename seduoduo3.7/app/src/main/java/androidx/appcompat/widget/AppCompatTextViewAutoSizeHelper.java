package androidx.appcompat.widget;

import android.annotation.SuppressLint;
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
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.C0072R;
import androidx.core.view.ViewCompat;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class AppCompatTextViewAutoSizeHelper {

    /* renamed from: a */
    public static final RectF f1049a = new RectF();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: b */
    public static ConcurrentHashMap<String, Method> f1050b = new ConcurrentHashMap<>();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: c */
    public static ConcurrentHashMap<String, Field> f1051c = new ConcurrentHashMap<>();

    /* renamed from: d */
    public int f1052d = 0;

    /* renamed from: e */
    public boolean f1053e = false;

    /* renamed from: f */
    public float f1054f = -1.0f;

    /* renamed from: g */
    public float f1055g = -1.0f;

    /* renamed from: h */
    public float f1056h = -1.0f;

    /* renamed from: i */
    public int[] f1057i = new int[0];

    /* renamed from: j */
    public boolean f1058j = false;

    /* renamed from: k */
    public TextPaint f1059k;
    @NonNull

    /* renamed from: l */
    public final TextView f1060l;

    /* renamed from: m */
    public final Context f1061m;

    /* renamed from: n */
    public final Impl f1062n;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Impl {
        /* renamed from: a */
        public void mo41936a(StaticLayout.Builder builder, TextView textView) {
        }

        /* renamed from: a */
        public boolean mo41935a(TextView textView) {
            return ((Boolean) AppCompatTextViewAutoSizeHelper.m41947b(textView, "getHorizontallyScrolling", false)).booleanValue();
        }
    }

    /* loaded from: classes.dex */
    private static class Impl23 extends Impl {
        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        /* renamed from: a */
        public void mo41936a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) AppCompatTextViewAutoSizeHelper.m41947b(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* loaded from: classes.dex */
    private static class Impl29 extends Impl23 {
        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        /* renamed from: a */
        public boolean mo41935a(TextView textView) {
            return textView.isHorizontallyScrollable();
        }

        @Override // androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl23, androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.Impl
        /* renamed from: a */
        public void mo41936a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }
    }

    public AppCompatTextViewAutoSizeHelper(@NonNull TextView textView) {
        this.f1060l = textView;
        this.f1061m = this.f1060l.getContext();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            this.f1062n = new Impl29();
        } else if (i >= 23) {
            this.f1062n = new Impl23();
        } else {
            this.f1062n = new Impl();
        }
    }

    /* renamed from: a */
    public void m41958a(@Nullable AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f1061m.obtainStyledAttributes(attributeSet, C0072R.styleable.AppCompatTextView, i, 0);
        TextView textView = this.f1060l;
        ViewCompat.m39649a(textView, textView.getContext(), C0072R.styleable.AppCompatTextView, attributeSet, obtainStyledAttributes, i, 0);
        if (obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTextView_autoSizeTextType)) {
            this.f1052d = obtainStyledAttributes.getInt(C0072R.styleable.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTextView_autoSizeStepGranularity) ? obtainStyledAttributes.getDimension(C0072R.styleable.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTextView_autoSizeMinTextSize) ? obtainStyledAttributes.getDimension(C0072R.styleable.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTextView_autoSizeMaxTextSize) ? obtainStyledAttributes.getDimension(C0072R.styleable.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (obtainStyledAttributes.hasValue(C0072R.styleable.AppCompatTextView_autoSizePresetSizes) && (resourceId = obtainStyledAttributes.getResourceId(C0072R.styleable.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m41960a(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!m41937k()) {
            this.f1052d = 0;
        } else if (this.f1052d == 1) {
            if (!this.f1058j) {
                DisplayMetrics displayMetrics = this.f1061m.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m41965a(dimension2, dimension3, dimension);
            }
            m41939i();
        }
    }

    /* renamed from: b */
    public void m41950b(int i) {
        if (!m41937k()) {
            return;
        }
        if (i == 0) {
            m41951b();
        } else if (i == 1) {
            DisplayMetrics displayMetrics = this.f1061m.getResources().getDisplayMetrics();
            m41965a(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m41939i()) {
                m41967a();
            }
        } else {
            throw new IllegalArgumentException("Unknown auto-size text type: " + i);
        }
    }

    /* renamed from: c */
    public int m41945c() {
        return Math.round(this.f1056h);
    }

    /* renamed from: d */
    public int m41944d() {
        return Math.round(this.f1055g);
    }

    /* renamed from: e */
    public int m41943e() {
        return Math.round(this.f1054f);
    }

    /* renamed from: f */
    public int[] m41942f() {
        return this.f1057i;
    }

    /* renamed from: g */
    public int m41941g() {
        return this.f1052d;
    }

    /* renamed from: h */
    public boolean m41940h() {
        return m41937k() && this.f1052d != 0;
    }

    /* renamed from: i */
    public final boolean m41939i() {
        if (!m41937k() || this.f1052d != 1) {
            this.f1053e = false;
        } else {
            if (!this.f1058j || this.f1057i.length == 0) {
                int floor = ((int) Math.floor((this.f1056h - this.f1055g) / this.f1054f)) + 1;
                int[] iArr = new int[floor];
                for (int i = 0; i < floor; i++) {
                    iArr[i] = Math.round(this.f1055g + (i * this.f1054f));
                }
                this.f1057i = m41953a(iArr);
            }
            this.f1053e = true;
        }
        return this.f1053e;
    }

    /* renamed from: j */
    public final boolean m41938j() {
        int length = this.f1057i.length;
        this.f1058j = length > 0;
        if (this.f1058j) {
            this.f1052d = 1;
            int[] iArr = this.f1057i;
            this.f1055g = iArr[0];
            this.f1056h = iArr[length - 1];
            this.f1054f = -1.0f;
        }
        return this.f1058j;
    }

    /* renamed from: k */
    public final boolean m41937k() {
        return !(this.f1060l instanceof AppCompatEditText);
    }

    /* renamed from: b */
    public final void m41951b() {
        this.f1052d = 0;
        this.f1055g = -1.0f;
        this.f1056h = -1.0f;
        this.f1054f = -1.0f;
        this.f1057i = new int[0];
        this.f1053e = false;
    }

    /* renamed from: b */
    public final StaticLayout m41948b(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f1059k, i);
        StaticLayout.Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(this.f1060l.getLineSpacingExtra(), this.f1060l.getLineSpacingMultiplier()).setIncludePad(this.f1060l.getIncludeFontPadding()).setBreakStrategy(this.f1060l.getBreakStrategy()).setHyphenationFrequency(this.f1060l.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i2);
        try {
            this.f1062n.mo41936a(obtain, this.f1060l);
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return obtain.build();
    }

    /* renamed from: a */
    public void m41962a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (m41937k()) {
            DisplayMetrics displayMetrics = this.f1061m.getResources().getDisplayMetrics();
            m41965a(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (m41939i()) {
                m41967a();
            }
        }
    }

    /* renamed from: b */
    public final StaticLayout m41949b(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1059k, i, alignment, this.f1060l.getLineSpacingMultiplier(), this.f1060l.getLineSpacingExtra(), this.f1060l.getIncludeFontPadding());
    }

    /* renamed from: b */
    public static <T> T m41947b(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            return (T) m41946b(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    /* renamed from: a */
    public void m41952a(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        if (m41937k()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1061m.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.f1057i = m41953a(iArr2);
                if (!m41938j()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1058j = false;
            }
            if (m41939i()) {
                m41967a();
            }
        }
    }

    @Nullable
    /* renamed from: b */
    public static Method m41946b(@NonNull String str) {
        try {
            Method method = f1050b.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1050b.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* renamed from: a */
    public final void m41960a(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.f1057i = m41953a(iArr);
            m41938j();
        }
    }

    /* renamed from: a */
    public final int[] m41953a(int[] iArr) {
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
    public final void m41965a(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        } else if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        } else if (f3 > 0.0f) {
            this.f1052d = 1;
            this.f1055g = f;
            this.f1056h = f2;
            this.f1054f = f3;
            this.f1058j = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
    }

    /* renamed from: a */
    public void m41967a() {
        if (m41940h()) {
            if (this.f1053e) {
                if (this.f1060l.getMeasuredHeight() > 0 && this.f1060l.getMeasuredWidth() > 0) {
                    int measuredWidth = this.f1062n.mo41935a(this.f1060l) ? SKWinNTUtils.MEM_TOP_DOWN : (this.f1060l.getMeasuredWidth() - this.f1060l.getTotalPaddingLeft()) - this.f1060l.getTotalPaddingRight();
                    int height = (this.f1060l.getHeight() - this.f1060l.getCompoundPaddingBottom()) - this.f1060l.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        synchronized (f1049a) {
                            f1049a.setEmpty();
                            f1049a.right = measuredWidth;
                            f1049a.bottom = height;
                            float a = m41959a(f1049a);
                            if (a != this.f1060l.getTextSize()) {
                                m41963a(0, a);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f1053e = true;
        }
    }

    /* renamed from: a */
    public void m41963a(int i, float f) {
        Resources resources;
        Context context = this.f1061m;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        m41966a(TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    /* renamed from: a */
    public final void m41966a(float f) {
        if (f != this.f1060l.getPaint().getTextSize()) {
            this.f1060l.getPaint().setTextSize(f);
            boolean isInLayout = Build.VERSION.SDK_INT >= 18 ? this.f1060l.isInLayout() : false;
            if (this.f1060l.getLayout() != null) {
                this.f1053e = false;
                try {
                    Method b = m41946b("nullLayouts");
                    if (b != null) {
                        b.invoke(this.f1060l, new Object[0]);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (!isInLayout) {
                    this.f1060l.requestLayout();
                } else {
                    this.f1060l.forceLayout();
                }
                this.f1060l.invalidate();
            }
        }
    }

    /* renamed from: a */
    public final int m41959a(RectF rectF) {
        int length = this.f1057i.length;
        if (length != 0) {
            int i = length - 1;
            int i2 = 1;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = (i2 + i) / 2;
                if (m41961a(this.f1057i[i4], rectF)) {
                    i2 = i4 + 1;
                    i3 = i2;
                } else {
                    i3 = i4 - 1;
                    i = i3;
                }
            }
            return this.f1057i[i3];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m41964a(int i) {
        TextPaint textPaint = this.f1059k;
        if (textPaint == null) {
            this.f1059k = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1059k.set(this.f1060l.getPaint());
        this.f1059k.setTextSize(i);
    }

    @VisibleForTesting
    /* renamed from: a */
    public StaticLayout m41956a(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            return m41948b(charSequence, alignment, i, i2);
        }
        if (i3 >= 16) {
            return m41949b(charSequence, alignment, i);
        }
        return m41957a(charSequence, alignment, i);
    }

    /* renamed from: a */
    public final boolean m41961a(int i, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1060l.getText();
        TransformationMethod transformationMethod = this.f1060l.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f1060l)) == null)) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f1060l.getMaxLines() : -1;
        m41964a(i);
        StaticLayout a = m41956a(text, (Layout.Alignment) m41947b(this.f1060l, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (a.getLineCount() <= maxLines && a.getLineEnd(a.getLineCount() - 1) == text.length())) && ((float) a.getHeight()) <= rectF.bottom;
    }

    /* renamed from: a */
    public final StaticLayout m41957a(CharSequence charSequence, Layout.Alignment alignment, int i) {
        return new StaticLayout(charSequence, this.f1059k, i, alignment, ((Float) m41955a(this.f1060l, "mSpacingMult", Float.valueOf(1.0f))).floatValue(), ((Float) m41955a(this.f1060l, "mSpacingAdd", Float.valueOf(0.0f))).floatValue(), ((Boolean) m41955a(this.f1060l, "mIncludePad", true)).booleanValue());
    }

    /* renamed from: a */
    public static <T> T m41955a(@NonNull Object obj, @NonNull String str, @NonNull T t) {
        try {
            Field a = m41954a(str);
            return a == null ? t : (T) a.get(obj);
        } catch (IllegalAccessException e) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e);
            return t;
        }
    }

    @Nullable
    /* renamed from: a */
    public static Field m41954a(@NonNull String str) {
        try {
            Field field = f1051c.get(str);
            if (field == null && (field = TextView.class.getDeclaredField(str)) != null) {
                field.setAccessible(true);
                f1051c.put(str, field);
            }
            return field;
        } catch (NoSuchFieldException e) {
            Log.w("ACTVAutoSizeHelper", "Failed to access TextView#" + str + " member", e);
            return null;
        }
    }
}
