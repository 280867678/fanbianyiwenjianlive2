package tencent.p488p;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: tencent.p.q */
/* loaded from: classes.dex */
public class AppCompatTextViewAutoSizeHelper {

    /* renamed from: l */
    public static final RectF f16782l = new RectF();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: m */
    public static ConcurrentHashMap<String, Method> f16783m = new ConcurrentHashMap<>();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: n */
    public static ConcurrentHashMap<String, Field> f16784n = new ConcurrentHashMap<>();

    /* renamed from: a */
    public int f16785a = 0;

    /* renamed from: b */
    public boolean f16786b = false;

    /* renamed from: c */
    public float f16787c = -1.0f;

    /* renamed from: d */
    public float f16788d = -1.0f;

    /* renamed from: e */
    public float f16789e = -1.0f;

    /* renamed from: f */
    public int[] f16790f = new int[0];

    /* renamed from: g */
    public boolean f16791g = false;

    /* renamed from: h */
    public TextPaint f16792h;

    /* renamed from: i */
    public final TextView f16793i;

    /* renamed from: j */
    public final Context f16794j;

    /* renamed from: k */
    public final C4246c f16795k;

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: tencent.p.q$a */
    /* loaded from: classes.dex */
    public static class C4244a extends C4246c {
        @Override // tencent.p488p.AppCompatTextViewAutoSizeHelper.C4246c
        /* renamed from: a */
        public void mo5118a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) AppCompatTextViewAutoSizeHelper.m5124e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: tencent.p.q$b */
    /* loaded from: classes.dex */
    public static class C4245b extends C4244a {
        @Override // tencent.p488p.AppCompatTextViewAutoSizeHelper.C4244a, tencent.p488p.AppCompatTextViewAutoSizeHelper.C4246c
        /* renamed from: a */
        public void mo5118a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // tencent.p488p.AppCompatTextViewAutoSizeHelper.C4246c
        /* renamed from: b */
        public boolean mo5117b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: tencent.p.q$c */
    /* loaded from: classes.dex */
    public static class C4246c {
        /* renamed from: a */
        public void mo5118a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        /* renamed from: b */
        public boolean mo5117b(TextView textView) {
            return ((Boolean) AppCompatTextViewAutoSizeHelper.m5124e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    public AppCompatTextViewAutoSizeHelper(TextView textView) {
        this.f16793i = textView;
        this.f16794j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f16795k = new C4245b();
        } else {
            this.f16795k = new C4244a();
        }
    }

    /* renamed from: d */
    public static Method m5125d(String str) {
        try {
            Method method = f16783m.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f16783m.put(str, method);
            }
            return method;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* renamed from: e */
    public static <T> T m5124e(Object obj, String str, T t) {
        try {
            return (T) m5125d(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return t;
        }
    }

    /* renamed from: a */
    public void m5128a() {
        if (m5120i() && this.f16785a != 0) {
            if (this.f16786b) {
                if (this.f16793i.getMeasuredHeight() > 0 && this.f16793i.getMeasuredWidth() > 0) {
                    int measuredWidth = this.f16795k.mo5117b(this.f16793i) ? 1048576 : (this.f16793i.getMeasuredWidth() - this.f16793i.getTotalPaddingLeft()) - this.f16793i.getTotalPaddingRight();
                    int height = (this.f16793i.getHeight() - this.f16793i.getCompoundPaddingBottom()) - this.f16793i.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        RectF rectF = f16782l;
                        synchronized (rectF) {
                            rectF.setEmpty();
                            rectF.right = measuredWidth;
                            rectF.bottom = height;
                            float c = m5126c(rectF);
                            if (c != this.f16793i.getTextSize()) {
                                m5123f(0, c);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f16786b = true;
        }
    }

    /* renamed from: b */
    public final int[] m5127b(int[] iArr) {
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

    /* renamed from: c */
    public final int m5126c(RectF rectF) {
        CharSequence transformation;
        int length = this.f16790f.length;
        if (length != 0) {
            int i = length - 1;
            int i2 = 1;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = (i2 + i) / 2;
                int i5 = this.f16790f[i4];
                CharSequence text = this.f16793i.getText();
                TransformationMethod transformationMethod = this.f16793i.getTransformationMethod();
                if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f16793i)) == null)) {
                    text = transformation;
                }
                int maxLines = this.f16793i.getMaxLines();
                TextPaint textPaint = this.f16792h;
                if (textPaint == null) {
                    this.f16792h = new TextPaint();
                } else {
                    textPaint.reset();
                }
                this.f16792h.set(this.f16793i.getPaint());
                this.f16792h.setTextSize(i5);
                StaticLayout.Builder obtain = StaticLayout.Builder.obtain(text, 0, text.length(), this.f16792h, Math.round(rectF.right));
                obtain.setAlignment((Layout.Alignment) m5124e(this.f16793i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL)).setLineSpacing(this.f16793i.getLineSpacingExtra(), this.f16793i.getLineSpacingMultiplier()).setIncludePad(this.f16793i.getIncludeFontPadding()).setBreakStrategy(this.f16793i.getBreakStrategy()).setHyphenationFrequency(this.f16793i.getHyphenationFrequency()).setMaxLines(maxLines == -1 ? Integer.MAX_VALUE : maxLines);
                try {
                    this.f16795k.mo5118a(obtain, this.f16793i);
                } catch (ClassCastException unused) {
                    Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
                }
                StaticLayout build = obtain.build();
                if ((maxLines == -1 || (build.getLineCount() <= maxLines && build.getLineEnd(build.getLineCount() - 1) == text.length())) && ((float) build.getHeight()) <= rectF.bottom) {
                    i2 = i4 + 1;
                    i3 = i2;
                } else {
                    i3 = i4 - 1;
                    i = i3;
                }
            }
            return this.f16790f[i3];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    /* renamed from: f */
    public void m5123f(int i, float f) {
        Resources resources;
        Context context = this.f16794j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        float applyDimension = TypedValue.applyDimension(i, f, resources.getDisplayMetrics());
        if (applyDimension != this.f16793i.getPaint().getTextSize()) {
            this.f16793i.getPaint().setTextSize(applyDimension);
            boolean isInLayout = this.f16793i.isInLayout();
            if (this.f16793i.getLayout() != null) {
                this.f16786b = false;
                try {
                    Method d = m5125d("nullLayouts");
                    if (d != null) {
                        d.invoke(this.f16793i, new Object[0]);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (!isInLayout) {
                    this.f16793i.requestLayout();
                } else {
                    this.f16793i.forceLayout();
                }
                this.f16793i.invalidate();
            }
        }
    }

    /* renamed from: g */
    public final boolean m5122g() {
        if (!m5120i() || this.f16785a != 1) {
            this.f16786b = false;
        } else {
            if (!this.f16791g || this.f16790f.length == 0) {
                int floor = ((int) Math.floor((this.f16789e - this.f16788d) / this.f16787c)) + 1;
                int[] iArr = new int[floor];
                for (int i = 0; i < floor; i++) {
                    iArr[i] = Math.round((i * this.f16787c) + this.f16788d);
                }
                this.f16790f = m5127b(iArr);
            }
            this.f16786b = true;
        }
        return this.f16786b;
    }

    /* renamed from: h */
    public final boolean m5121h() {
        int[] iArr = this.f16790f;
        int length = iArr.length;
        boolean z = length > 0;
        this.f16791g = z;
        if (z) {
            this.f16785a = 1;
            this.f16788d = iArr[0];
            this.f16789e = iArr[length - 1];
            this.f16787c = -1.0f;
        }
        return z;
    }

    /* renamed from: i */
    public final boolean m5120i() {
        return !(this.f16793i instanceof AppCompatEditText);
    }

    /* renamed from: j */
    public final void m5119j(float f, float f2, float f3) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
        } else if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        } else if (f3 > 0.0f) {
            this.f16785a = 1;
            this.f16788d = f;
            this.f16789e = f2;
            this.f16787c = f3;
            this.f16791g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f3 + "px) is less or equal to (0px)");
        }
    }
}
