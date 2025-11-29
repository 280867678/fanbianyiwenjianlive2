package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.support.p036v7.p037a.C0512a;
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
import com.zhihu.matisse.filter.Filter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.aa */
/* loaded from: classes.dex */
public class AppCompatTextViewAutoSizeHelper {

    /* renamed from: a */
    private static final RectF f3777a = new RectF();

    /* renamed from: b */
    private static ConcurrentHashMap<String, Method> f3778b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private int f3779c = 0;

    /* renamed from: d */
    private boolean f3780d = false;

    /* renamed from: e */
    private float f3781e = -1.0f;

    /* renamed from: f */
    private float f3782f = -1.0f;

    /* renamed from: g */
    private float f3783g = -1.0f;

    /* renamed from: h */
    private int[] f3784h = new int[0];

    /* renamed from: i */
    private boolean f3785i = false;

    /* renamed from: j */
    private TextPaint f3786j;

    /* renamed from: k */
    private final TextView f3787k;

    /* renamed from: l */
    private final Context f3788l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatTextViewAutoSizeHelper(TextView textView) {
        this.f3787k = textView;
        this.f3788l = this.f3787k.getContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22409a(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f3788l.obtainStyledAttributes(attributeSet, C0512a.C0522j.AppCompatTextView, i, 0);
        if (obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTextView_autoSizeTextType)) {
            this.f3779c = obtainStyledAttributes.getInt(C0512a.C0522j.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTextView_autoSizeStepGranularity) ? obtainStyledAttributes.getDimension(C0512a.C0522j.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTextView_autoSizeMinTextSize) ? obtainStyledAttributes.getDimension(C0512a.C0522j.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTextView_autoSizeMaxTextSize) ? obtainStyledAttributes.getDimension(C0512a.C0522j.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (obtainStyledAttributes.hasValue(C0512a.C0522j.AppCompatTextView_autoSizePresetSizes) && (resourceId = obtainStyledAttributes.getResourceId(C0512a.C0522j.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m22411a(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!m22393k()) {
            this.f3779c = 0;
        } else if (this.f3779c == 1) {
            if (!this.f3785i) {
                DisplayMetrics displayMetrics = this.f3788l.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m22416a(dimension2, dimension3, dimension);
            }
            m22395i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22415a(int i) {
        if (m22393k()) {
            switch (i) {
                case 0:
                    m22394j();
                    return;
                case 1:
                    DisplayMetrics displayMetrics = this.f3788l.getResources().getDisplayMetrics();
                    m22416a(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (m22395i()) {
                        m22398f();
                        return;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("Unknown auto-size text type: " + i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22413a(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (m22393k()) {
            DisplayMetrics displayMetrics = this.f3788l.getResources().getDisplayMetrics();
            m22416a(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (m22395i()) {
                m22398f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22403a(int[] iArr, int i) throws IllegalArgumentException {
        if (m22393k()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f3788l.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.f3784h = m22404a(iArr2);
                if (!m22396h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f3785i = false;
            }
            if (m22395i()) {
                m22398f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m22418a() {
        return this.f3779c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m22402b() {
        return Math.round(this.f3781e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m22401c() {
        return Math.round(this.f3782f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m22400d() {
        return Math.round(this.f3783g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int[] m22399e() {
        return this.f3784h;
    }

    /* renamed from: a */
    private void m22411a(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.f3784h = m22404a(iArr);
            m22396h();
        }
    }

    /* renamed from: h */
    private boolean m22396h() {
        int length = this.f3784h.length;
        this.f3785i = length > 0;
        if (this.f3785i) {
            this.f3779c = 1;
            int[] iArr = this.f3784h;
            this.f3782f = iArr[0];
            this.f3783g = iArr[length - 1];
            this.f3781e = -1.0f;
        }
        return this.f3785i;
    }

    /* renamed from: a */
    private int[] m22404a(int[] iArr) {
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
    private void m22416a(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        } else if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        } else if (f3 > 0.0f) {
            this.f3779c = 1;
            this.f3782f = f;
            this.f3783g = f2;
            this.f3781e = f3;
            this.f3785i = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
    }

    /* renamed from: i */
    private boolean m22395i() {
        if (!m22393k() || this.f3779c != 1) {
            this.f3780d = false;
        } else {
            if (!this.f3785i || this.f3784h.length == 0) {
                float round = Math.round(this.f3782f);
                int i = 1;
                while (Math.round(this.f3781e + round) <= Math.round(this.f3783g)) {
                    i++;
                    round += this.f3781e;
                }
                int[] iArr = new int[i];
                float f = this.f3782f;
                for (int i2 = 0; i2 < i; i2++) {
                    iArr[i2] = Math.round(f);
                    f += this.f3781e;
                }
                this.f3784h = m22404a(iArr);
            }
            this.f3780d = true;
        }
        return this.f3780d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m22398f() {
        if (m22397g()) {
            if (this.f3780d) {
                if (this.f3787k.getMeasuredHeight() > 0 && this.f3787k.getMeasuredWidth() > 0) {
                    int measuredWidth = ((Boolean) m22406a((Object) this.f3787k, "getHorizontallyScrolling", (String) false)).booleanValue() ? NTLMConstants.FLAG_UNIDENTIFIED_4 : (this.f3787k.getMeasuredWidth() - this.f3787k.getTotalPaddingLeft()) - this.f3787k.getTotalPaddingRight();
                    int height = (this.f3787k.getHeight() - this.f3787k.getCompoundPaddingBottom()) - this.f3787k.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        synchronized (f3777a) {
                            f3777a.setEmpty();
                            f3777a.right = measuredWidth;
                            f3777a.bottom = height;
                            float a = m22410a(f3777a);
                            if (a != this.f3787k.getTextSize()) {
                                m22414a(0, a);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f3780d = true;
        }
    }

    /* renamed from: j */
    private void m22394j() {
        this.f3779c = 0;
        this.f3782f = -1.0f;
        this.f3783g = -1.0f;
        this.f3781e = -1.0f;
        this.f3784h = new int[0];
        this.f3780d = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22414a(int i, float f) {
        Resources resources;
        Context context = this.f3788l;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        m22417a(TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    /* renamed from: a */
    private void m22417a(float f) {
        if (f != this.f3787k.getPaint().getTextSize()) {
            this.f3787k.getPaint().setTextSize(f);
            boolean isInLayout = Build.VERSION.SDK_INT >= 18 ? this.f3787k.isInLayout() : false;
            if (this.f3787k.getLayout() != null) {
                this.f3780d = false;
                try {
                    Method a = m22405a("nullLayouts");
                    if (a != null) {
                        a.invoke(this.f3787k, new Object[0]);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (!isInLayout) {
                    this.f3787k.requestLayout();
                } else {
                    this.f3787k.forceLayout();
                }
                this.f3787k.invalidate();
            }
        }
    }

    /* renamed from: a */
    private int m22410a(RectF rectF) {
        int length = this.f3784h.length;
        if (length != 0) {
            int i = length - 1;
            int i2 = 1;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = (i2 + i) / 2;
                if (m22412a(this.f3784h[i4], rectF)) {
                    i2 = i4 + 1;
                    i3 = i2;
                } else {
                    i3 = i4 - 1;
                    i = i3;
                }
            }
            return this.f3784h[i3];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    /* renamed from: a */
    private boolean m22412a(int i, RectF rectF) {
        StaticLayout staticLayout;
        CharSequence transformation;
        CharSequence text = this.f3787k.getText();
        TransformationMethod transformationMethod = this.f3787k.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f3787k)) == null)) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f3787k.getMaxLines() : -1;
        TextPaint textPaint = this.f3786j;
        if (textPaint == null) {
            this.f3786j = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f3786j.set(this.f3787k.getPaint());
        this.f3786j.setTextSize(i);
        Layout.Alignment alignment = (Layout.Alignment) m22406a((Object) this.f3787k, "getLayoutAlignment", (String) Layout.Alignment.ALIGN_NORMAL);
        if (Build.VERSION.SDK_INT >= 23) {
            staticLayout = m22407a(text, alignment, Math.round(rectF.right), maxLines);
        } else {
            staticLayout = m22408a(text, alignment, Math.round(rectF.right));
        }
        return (maxLines == -1 || (staticLayout.getLineCount() <= maxLines && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) && ((float) staticLayout.getHeight()) <= rectF.bottom;
    }

    /* renamed from: a */
    private StaticLayout m22407a(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        TextDirectionHeuristic textDirectionHeuristic = (TextDirectionHeuristic) m22406a((Object) this.f3787k, "getTextDirectionHeuristic", (String) TextDirectionHeuristics.FIRSTSTRONG_LTR);
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f3786j, i).setAlignment(alignment).setLineSpacing(this.f3787k.getLineSpacingExtra(), this.f3787k.getLineSpacingMultiplier()).setIncludePad(this.f3787k.getIncludeFontPadding()).setBreakStrategy(this.f3787k.getBreakStrategy()).setHyphenationFrequency(this.f3787k.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Filter.MAX;
        }
        return hyphenationFrequency.setMaxLines(i2).setTextDirection(textDirectionHeuristic).build();
    }

    /* renamed from: a */
    private StaticLayout m22408a(CharSequence charSequence, Layout.Alignment alignment, int i) {
        boolean z;
        float f;
        float f2;
        if (Build.VERSION.SDK_INT >= 16) {
            f2 = this.f3787k.getLineSpacingMultiplier();
            f = this.f3787k.getLineSpacingExtra();
            z = this.f3787k.getIncludeFontPadding();
        } else {
            f2 = ((Float) m22406a((Object) this.f3787k, "getLineSpacingMultiplier", (String) Float.valueOf(1.0f))).floatValue();
            f = ((Float) m22406a((Object) this.f3787k, "getLineSpacingExtra", (String) Float.valueOf(0.0f))).floatValue();
            z = ((Boolean) m22406a((Object) this.f3787k, "getIncludeFontPadding", (String) true)).booleanValue();
        }
        return new StaticLayout(charSequence, this.f3786j, i, alignment, f2, f, z);
    }

    /* renamed from: a */
    private <T> T m22406a(Object obj, String str, T t) {
        try {
            return (T) m22405a(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    /* renamed from: a */
    private Method m22405a(String str) {
        try {
            Method method = f3778b.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f3778b.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m22397g() {
        return m22393k() && this.f3779c != 0;
    }

    /* renamed from: k */
    private boolean m22393k() {
        return !(this.f3787k instanceof AppCompatEditText);
    }
}
