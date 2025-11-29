package cd;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p022v7.widget.AppCompatEditText;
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
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̖̖̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22692 {
    private static final String TAG = "ACTVAutoSizeHelper";

    /* renamed from: ̗̗̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private static final int f68686 = 12;

    /* renamed from: ̗̗̖̖̗̙̖  reason: not valid java name and contains not printable characters */
    private static final int f68687 = 1048576;

    /* renamed from: ̗̗̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f68688 = 1;

    /* renamed from: ̗̗̙̙̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68690 = 112;

    /* renamed from: ̗̗̙̙̙̗̙  reason: not valid java name and contains not printable characters */
    static final float f68691 = -1.0f;
    private final Context mContext;

    /* renamed from: ̗̗̖̖̗̖̖  reason: not valid java name and contains not printable characters */
    private final TextView f68692;

    /* renamed from: ̗̗̙̖̙̖̗  reason: not valid java name and contains not printable characters */
    private TextPaint f68699;

    /* renamed from: ̗̗̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final RectF f68689 = new RectF();

    /* renamed from: ̗̗̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    private static ConcurrentHashMap<String, Method> f68685 = new ConcurrentHashMap<>();

    /* renamed from: ̗̗̙̖̙̗̗  reason: not valid java name and contains not printable characters */
    private int f68700 = 0;

    /* renamed from: ̗̗̙̖̗̖̗  reason: not valid java name and contains not printable characters */
    private boolean f68698 = false;

    /* renamed from: ̗̗̖̙̗̙̖  reason: not valid java name and contains not printable characters */
    private float f68694 = -1.0f;

    /* renamed from: ̗̗̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    private float f68697 = -1.0f;

    /* renamed from: ̗̗̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    private float f68693 = -1.0f;

    /* renamed from: ̗̗̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    private int[] f68695 = new int[0];

    /* renamed from: ̗̗̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    private boolean f68696 = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22692(TextView textView) {
        this.f68692 = textView;
        this.mContext = this.f68692.getContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public void m69195(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(attributeSet, C22830.AppCompatTextView, i, 0);
        if (obtainStyledAttributes.hasValue(C22830.AppCompatTextView_autoSizeTextType)) {
            this.f68700 = obtainStyledAttributes.getInt(C22830.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(C22830.AppCompatTextView_autoSizeStepGranularity) ? obtainStyledAttributes.getDimension(C22830.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes.hasValue(C22830.AppCompatTextView_autoSizeMinTextSize) ? obtainStyledAttributes.getDimension(C22830.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes.hasValue(C22830.AppCompatTextView_autoSizeMaxTextSize) ? obtainStyledAttributes.getDimension(C22830.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (obtainStyledAttributes.hasValue(C22830.AppCompatTextView_autoSizePresetSizes) && (resourceId = obtainStyledAttributes.getResourceId(C22830.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m69199(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!m73055()) {
            this.f68700 = 0;
        } else if (this.f68700 == 1) {
            if (!this.f68696) {
                DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m69200(dimension2, dimension3, dimension);
            }
            m73058();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (m73055()) {
            switch (i) {
                case 0:
                    m73054();
                    return;
                case 1:
                    DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
                    m69200(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                    if (m73058()) {
                        m73059();
                        return;
                    }
                    return;
                default:
                    throw new IllegalArgumentException(CryptoBox.decrypt("21A6F323B289DBFFF727491DE6E65EF7A33CC027ADF24D6C0B701A077C2EE997") + i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (m73055()) {
            DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
            m69200(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (m73058()) {
                m73059();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public void setAutoSizeTextTypeUniformWithPresetSizes(@AbstractC22905 int[] iArr, int i) throws IllegalArgumentException {
        if (m73055()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                this.f68695 = m69191(iArr2);
                if (!m73056()) {
                    throw new IllegalArgumentException(CryptoBox.decrypt("B5E86D9AC8D3FE113EC66F1A890D00B76BDEC23E429D8808122A6A1B90CA8BC3C7F474A55890BD00") + Arrays.toString(iArr));
                }
            } else {
                this.f68696 = false;
            }
            if (m73058()) {
                m73059();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public int getAutoSizeTextType() {
        return this.f68700;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public int getAutoSizeStepGranularity() {
        return Math.round(this.f68694);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public int getAutoSizeMinTextSize() {
        return Math.round(this.f68697);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public int getAutoSizeMaxTextSize() {
        return Math.round(this.f68693);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    public int[] getAutoSizeTextAvailableSizes() {
        return this.f68695;
    }

    /* renamed from: ̖ */
    private void m69199(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                iArr[i] = typedArray.getDimensionPixelSize(i, -1);
            }
            this.f68695 = m69191(iArr);
            m73056();
        }
    }

    /* renamed from: ̗̙̖̗̗̙  reason: not valid java name and contains not printable characters */
    private boolean m73056() {
        int length = this.f68695.length;
        this.f68696 = length > 0;
        if (this.f68696) {
            this.f68700 = 1;
            int[] iArr = this.f68695;
            this.f68697 = iArr[0];
            this.f68693 = iArr[length - 1];
            this.f68694 = -1.0f;
        }
        return this.f68696;
    }

    /* renamed from: ̗ */
    private int[] m69191(int[] iArr) {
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

    /* renamed from: ̖ */
    private void m69200(float f, float f2, float f3) throws IllegalArgumentException {
        if (f <= 0.0f) {
            throw new IllegalArgumentException(CryptoBox.decrypt("FD4FFEA117613AF930535A10CC84E3774F506BDA4E3EF45AE6ACD3AC93EFC89C") + f + CryptoBox.decrypt("266FD5CB1E2F965FA63D2AC9D2114481DBDA72DDBBC1C5FC444BABBE86128160"));
        } else if (f2 <= f) {
            throw new IllegalArgumentException(CryptoBox.decrypt("14E5B1CAE4C542291A38342968DD5DE7A9B277237ABDF9B7CFC164BBD79B98ED") + f2 + CryptoBox.decrypt("266FD5CB1E2F965FA63D2AC9D2114481DBDA72DDBBC1C5FC04ED855F66190F54A6E745E4C31397CF16348644DD410A9A") + CryptoBox.decrypt("0F1D4D4DB02A8B2A6550C010292E071E") + f + CryptoBox.decrypt("242CD8AD67C6AD97"));
        } else if (f3 > 0.0f) {
            this.f68700 = 1;
            this.f68697 = f;
            this.f68693 = f2;
            this.f68694 = f3;
            this.f68696 = false;
        } else {
            throw new IllegalArgumentException(CryptoBox.decrypt("409AFC36D985DC799BFB7DDFBB6A180325449949F2C895ACB1875E8882F3EDF24C4C85F573A729C4") + f3 + CryptoBox.decrypt("266FD5CB1E2F965FA63D2AC9D2114481DBDA72DDBBC1C5FC444BABBE86128160"));
        }
    }

    /* renamed from: ̗̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    private boolean m73058() {
        if (!m73055() || this.f68700 != 1) {
            this.f68698 = false;
        } else {
            if (!this.f68696 || this.f68695.length == 0) {
                float round = Math.round(this.f68697);
                int i = 1;
                while (Math.round(this.f68694 + round) <= Math.round(this.f68693)) {
                    i++;
                    round += this.f68694;
                }
                int[] iArr = new int[i];
                float f = this.f68697;
                for (int i2 = 0; i2 < i; i2++) {
                    iArr[i2] = Math.round(f);
                    f += this.f68694;
                }
                this.f68695 = m69191(iArr);
            }
            this.f68698 = true;
        }
        return this.f68698;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗̖̙̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73059() {
        if (m73060()) {
            if (this.f68698) {
                if (this.f68692.getMeasuredHeight() > 0 && this.f68692.getMeasuredWidth() > 0) {
                    int measuredWidth = ((Boolean) m69192((Object) this.f68692, CryptoBox.decrypt("7EB07308BF764624C81AFB5AEFE303AB650807E05AB2C502AB5AF29ECA74E3EA"), (String) false)).booleanValue() ? 1048576 : (this.f68692.getMeasuredWidth() - this.f68692.getTotalPaddingLeft()) - this.f68692.getTotalPaddingRight();
                    int height = (this.f68692.getHeight() - this.f68692.getCompoundPaddingBottom()) - this.f68692.getCompoundPaddingTop();
                    if (measuredWidth > 0 && height > 0) {
                        synchronized (f68689) {
                            f68689.setEmpty();
                            f68689.right = measuredWidth;
                            f68689.bottom = height;
                            float f = m69196(f68689);
                            if (f != this.f68692.getTextSize()) {
                                m73061(0, f);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f68698 = true;
        }
    }

    /* renamed from: ̗̖̖̖̖̖  reason: not valid java name and contains not printable characters */
    private void m73054() {
        this.f68700 = 0;
        this.f68697 = -1.0f;
        this.f68693 = -1.0f;
        this.f68694 = -1.0f;
        this.f68695 = new int[0];
        this.f68698 = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̙̖̙  reason: not valid java name and contains not printable characters */
    public void m73061(int i, float f) {
        Resources resources;
        Context context = this.mContext;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        m73057(TypedValue.applyDimension(i, f, resources.getDisplayMetrics()));
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    private void m73057(float f) {
        if (f != this.f68692.getPaint().getTextSize()) {
            this.f68692.getPaint().setTextSize(f);
            boolean isInLayout = Build.VERSION.SDK_INT >= 18 ? this.f68692.isInLayout() : false;
            if (this.f68692.getLayout() != null) {
                this.f68698 = false;
                try {
                    Method method = m69198(CryptoBox.decrypt("1DEEF67E57AAEE79237B16C764C948B1"));
                    if (method != null) {
                        method.invoke(this.f68692, new Object[0]);
                    }
                } catch (Exception e) {
                    Log.w(CryptoBox.decrypt("0B90A7940D139C616FF7DEDE5FFAA166D9548C61F104E017"), CryptoBox.decrypt("D458B7B6F779CA2F92C7372833BA26D798264DB9D54BFC6EFEF0D826B6B3A0FE9A2B84FAB16FF0C5C244D9EC01CE0DFB"), e);
                }
                if (!isInLayout) {
                    this.f68692.requestLayout();
                } else {
                    this.f68692.forceLayout();
                }
                this.f68692.invalidate();
            }
        }
    }

    /* renamed from: ̗ */
    private int m69196(RectF rectF) {
        int length = this.f68695.length;
        if (length != 0) {
            int i = length - 1;
            int i2 = 1;
            int i3 = 0;
            while (i2 <= i) {
                int i4 = (i2 + i) / 2;
                if (m69197(this.f68695[i4], rectF)) {
                    i2 = i4 + 1;
                    i3 = i2;
                } else {
                    i3 = i4 - 1;
                    i = i3;
                }
            }
            return this.f68695[i3];
        }
        throw new IllegalStateException(CryptoBox.decrypt("AB9FA8FD238C84E1D0EB099F7D822B8184247685459B177ED9C175117C0E003CE2CC510511DF6C69"));
    }

    /* renamed from: ̗ */
    private boolean m69197(int i, RectF rectF) {
        StaticLayout staticLayout;
        CharSequence transformation;
        CharSequence text = this.f68692.getText();
        TransformationMethod transformationMethod = this.f68692.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f68692)) == null)) {
            text = transformation;
        }
        int maxLines = Build.VERSION.SDK_INT >= 16 ? this.f68692.getMaxLines() : -1;
        TextPaint textPaint = this.f68699;
        if (textPaint == null) {
            this.f68699 = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f68699.set(this.f68692.getPaint());
        this.f68699.setTextSize(i);
        Layout.Alignment alignment = (Layout.Alignment) m69192((Object) this.f68692, CryptoBox.decrypt("11E6CCEA1E2096E65904364D04CD42FCA53906292B7C5B09"), (String) Layout.Alignment.ALIGN_NORMAL);
        if (Build.VERSION.SDK_INT >= 23) {
            staticLayout = m69193(text, alignment, Math.round(rectF.right), maxLines);
        } else {
            staticLayout = m69194(text, alignment, Math.round(rectF.right));
        }
        return (maxLines == -1 || (staticLayout.getLineCount() <= maxLines && staticLayout.getLineEnd(staticLayout.getLineCount() - 1) == text.length())) && ((float) staticLayout.getHeight()) <= rectF.bottom;
    }

    @AbstractC22935(23)
    /* renamed from: ̗ */
    private StaticLayout m69193(CharSequence charSequence, Layout.Alignment alignment, int i, int i2) {
        TextDirectionHeuristic textDirectionHeuristic = (TextDirectionHeuristic) m69192((Object) this.f68692, CryptoBox.decrypt("5E1026A5CC74ABB245F72D2631B9766C3A343F60C4AC2F89E5642A3090A5DFCA"), (String) TextDirectionHeuristics.FIRSTSTRONG_LTR);
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f68699, i).setAlignment(alignment).setLineSpacing(this.f68692.getLineSpacingExtra(), this.f68692.getLineSpacingMultiplier()).setIncludePad(this.f68692.getIncludeFontPadding()).setBreakStrategy(this.f68692.getBreakStrategy()).setHyphenationFrequency(this.f68692.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        return hyphenationFrequency.setMaxLines(i2).setTextDirection(textDirectionHeuristic).build();
    }

    /* renamed from: ̗ */
    private StaticLayout m69194(CharSequence charSequence, Layout.Alignment alignment, int i) {
        boolean z;
        float f;
        float f2;
        if (Build.VERSION.SDK_INT >= 16) {
            f2 = this.f68692.getLineSpacingMultiplier();
            f = this.f68692.getLineSpacingExtra();
            z = this.f68692.getIncludeFontPadding();
        } else {
            f2 = ((Float) m69192((Object) this.f68692, CryptoBox.decrypt("41B401E47A83311F16A6A8DA39E478D6885C63D4642145A2167935038912B9F6"), (String) Float.valueOf(1.0f))).floatValue();
            f = ((Float) m69192((Object) this.f68692, CryptoBox.decrypt("41B401E47A83311F1656E554EFE2A4B7057F8523A4415BC2"), (String) Float.valueOf(0.0f))).floatValue();
            z = ((Boolean) m69192((Object) this.f68692, CryptoBox.decrypt("8C8D465956EB76835BA470FD287D13275680EA1EDE802053"), (String) true)).booleanValue();
        }
        return new StaticLayout(charSequence, this.f68699, i, alignment, f2, f, z);
    }

    /* renamed from: ̗ */
    private <T> T m69192(@AbstractC22905 Object obj, @AbstractC22905 String str, @AbstractC22905 T t) {
        try {
            return (T) m69198(str).invoke(obj, new Object[0]);
        } catch (Exception e) {
            String decrypt = CryptoBox.decrypt("0B90A7940D139C616FF7DEDE5FFAA166D9548C61F104E017");
            Log.w(decrypt, CryptoBox.decrypt("D458B7B6F779CA2F92C7372833BA26D798264DB9D54BFC6E45762BC5EB21C2A4") + str + CryptoBox.decrypt("0F63AB6F9A272A98BDE1E53FEF13AF5A"), e);
            return t;
        }
    }

    @AbstractC22926
    /* renamed from: ̖̖ */
    private Method m69198(@AbstractC22905 String str) {
        try {
            Method method = f68685.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f68685.put(str, method);
            }
            return method;
        } catch (Exception e) {
            String decrypt = CryptoBox.decrypt("0B90A7940D139C616FF7DEDE5FFAA166D9548C61F104E017");
            Log.w(decrypt, CryptoBox.decrypt("D458B7B6F779CA2F62E5E3F3792E418EAA5D370CEF3CCE5B837128B0E5259828") + str + CryptoBox.decrypt("0F63AB6F9A272A98BDE1E53FEF13AF5A"), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗̙̙̖̙̖  reason: not valid java name and contains not printable characters */
    public boolean m73060() {
        return m73055() && this.f68700 != 0;
    }

    /* renamed from: ̗̖̙̗̙̗  reason: not valid java name and contains not printable characters */
    private boolean m73055() {
        return !(this.f68692 instanceof AppCompatEditText);
    }
}
