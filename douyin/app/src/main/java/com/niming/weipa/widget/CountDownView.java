package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.CountDownTimer;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.niming.weipa.R;
import com.niming.weipa.utils.j;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CountDownView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0013H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020$H\u0002J\b\u0010-\u001a\u00020\u0013H\u0014J\u0006\u0010.\u001a\u00020\u0013J\u0006\u0010/\u001a\u00020\u0013J\u0014\u00100\u001a\u00020\u00132\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u001e\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020$J\u0006\u00106\u001a\u00020\u0013R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u00067"}, d2 = {"Lcom/niming/weipa/widget/CountDownView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBgColor", "mBgResId", "mCountDownTimer", "Landroid/os/CountDownTimer;", "mDividerPadding", "mDividerTextSize", "mDivierWidth", "mHiddenMode", "mOnFinishListener", "Lkotlin/Function0;", "", "mShowMode", "mTextpadding", "mTimeBlockCount", "mTimeBlockWidth", "mTimeBlockWidthSpec", "mTimeDividerColor", "mTimeTextColor", "mTimeTextSize", "sdf", "Ljava/text/SimpleDateFormat;", "getSdf", "()Ljava/text/SimpleDateFormat;", "sdf$delegate", "Lkotlin/Lazy;", "calculateTime", "remainTimeMillis", "", "createChild", "createDivider", "Landroid/widget/TextView;", "createTimeBlock", "width", "getTwoDigits", "", "origin", "onDetachedFromWindow", "resetToEmpty", "resetToZero", "setOnFinishListener", "l", "setTimeDiff", "serverOldTime", "endTime", "wait_time", "stop", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class CountDownView extends LinearLayout {
    static final /* synthetic */ KProperty[] G0 = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CountDownView.class), "sdf", "getSdf()Ljava/text/SimpleDateFormat;"))};
    private int A0;
    private int B0;
    private CountDownTimer C0;
    private final Lazy D0;
    private Function0<Unit> E0;
    private HashMap F0;
    private int o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private int u0;
    private int v0;
    private int w0;
    private int x0;
    private int y0;
    private int z0;

    /* compiled from: CountDownView.kt */
    /* loaded from: classes2.dex */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CountDownView.this.e();
        }
    }

    /* compiled from: CountDownView.kt */
    /* loaded from: classes2.dex */
    public static final class b extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        private int f9359a = 1000;

        /* renamed from: b  reason: collision with root package name */
        private int f9360b = this.f9359a * 60;

        /* renamed from: c  reason: collision with root package name */
        private int f9361c = this.f9360b * 60;

        /* renamed from: d  reason: collision with root package name */
        private int f9362d = this.f9361c * 24;
        final /* synthetic */ long f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j, long j2, long j3) {
            super(j2, j3);
            this.f = j;
        }

        public final int a() {
            return this.f9362d;
        }

        public final int b() {
            return this.f9361c;
        }

        public final int c() {
            return this.f9360b;
        }

        public final int d() {
            return this.f9359a;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Function0 function0 = CountDownView.this.E0;
            if (function0 != null) {
                Unit unit = (Unit) function0.invoke();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            long j2;
            int i = this.f9362d;
            long j3 = j / i;
            int i2 = this.f9361c;
            long j4 = (j - (i * j3)) / i2;
            int i3 = this.f9360b;
            long j5 = (((j - (i * j3)) - (i2 * j4)) - (i3 * (((j - (i * j3)) - (i2 * j4)) / i3))) / this.f9359a;
            if (CountDownView.this.getChildCount() <= 6) {
                j.a("--childcount is " + CountDownView.this.getChildCount());
                CountDownView.this.d();
                return;
            }
            View childAt = CountDownView.this.getChildAt(0);
            if (!(childAt instanceof TextView)) {
                childAt = null;
            }
            TextView textView = (TextView) childAt;
            if (textView != null) {
                textView.setText(CountDownView.this.b(j3) + (char) 22825);
            }
            View childAt2 = CountDownView.this.getChildAt(2);
            if (!(childAt2 instanceof TextView)) {
                childAt2 = null;
            }
            TextView textView2 = (TextView) childAt2;
            if (textView2 != null) {
                textView2.setText(CountDownView.this.b(j4) + (char) 26102);
            }
            View childAt3 = CountDownView.this.getChildAt(4);
            if (!(childAt3 instanceof TextView)) {
                childAt3 = null;
            }
            TextView textView3 = (TextView) childAt3;
            if (textView3 != null) {
                textView3.setText(CountDownView.this.b(j2) + (char) 20998);
            }
            View childAt4 = CountDownView.this.getChildAt(6);
            if (!(childAt4 instanceof TextView)) {
                childAt4 = null;
            }
            TextView textView4 = (TextView) childAt4;
            if (textView4 != null) {
                textView4.setText(CountDownView.this.b(j5) + (char) 31186);
            }
        }

        public final void a(int i) {
            this.f9362d = i;
        }

        public final void b(int i) {
            this.f9361c = i;
        }

        public final void c(int i) {
            this.f9360b = i;
        }

        public final void d(int i) {
            this.f9359a = i;
        }
    }

    /* compiled from: CountDownView.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function0<SimpleDateFormat> {
        public static final c o0 = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("gmt"));
            return simpleDateFormat;
        }
    }

    /* compiled from: CountDownView.kt */
    /* loaded from: classes2.dex */
    static final class d implements Runnable {
        final /* synthetic */ long p0;
        final /* synthetic */ String q0;
        final /* synthetic */ String r0;

        d(long j, String str, String str2) {
            this.p0 = j;
            this.q0 = str;
            this.r0 = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j;
            try {
                if (this.p0 == -1) {
                    Calendar instance = Calendar.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(instance, "Calendar.getInstance()");
                    j = instance.getTimeInMillis();
                } else {
                    Date parse = CountDownView.this.getSdf().parse(this.q0);
                    Intrinsics.checkExpressionValueIsNotNull(parse, "sdf.parse(serverOldTime)");
                    j = parse.getTime() + this.p0;
                }
                Date parse2 = CountDownView.this.getSdf().parse(this.r0);
                Intrinsics.checkExpressionValueIsNotNull(parse2, "sdf.parse(endTime)");
                CountDownView.this.a(parse2.getTime() - j);
            } catch (Throwable unused) {
                Function0 function0 = CountDownView.this.E0;
                if (function0 != null) {
                    Unit unit = (Unit) function0.invoke();
                }
            }
        }
    }

    @JvmOverloads
    public CountDownView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ CountDownView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        f();
        int i = this.y0;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.A0;
            if (i3 <= 0 || i3 >= this.z0) {
                i3 = this.z0;
            }
            TextView b2 = b(i3);
            if (i2 < this.y0 - 1) {
                TextView f = f();
                addView(b2);
                addView(f);
            } else {
                addView(b2);
            }
        }
    }

    private final TextView f() {
        TextView textView = new TextView(getContext());
        textView.setTextColor(this.x0);
        textView.setTextSize(0, this.t0);
        textView.setText(":");
        textView.setBackgroundColor(0);
        textView.setGravity(17);
        TextPaint paint = textView.getPaint();
        Intrinsics.checkExpressionValueIsNotNull(paint, "paint");
        paint.setFakeBoldText(true);
        int i = this.u0;
        textView.setPadding(i, 0, i, 0);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.B0 = (int) (textView.getPaint().measureText(":") + (this.u0 * 2));
        this.z0 = (((getMeasuredWidth() - ((this.y0 - 1) * this.B0)) - getPaddingLeft()) - getPaddingRight()) / this.y0;
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SimpleDateFormat getSdf() {
        Lazy lazy = this.D0;
        KProperty kProperty = G0[0];
        return (SimpleDateFormat) lazy.getValue();
    }

    public View a(int i) {
        if (this.F0 == null) {
            this.F0 = new HashMap();
        }
        View view = (View) this.F0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.F0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.F0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void d() {
        CountDownTimer countDownTimer = this.C0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.C0 = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    public final void setOnFinishListener(@NotNull Function0<Unit> l) {
        Intrinsics.checkParameterIsNotNull(l, "l");
        this.E0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Lazy lazy;
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.o0 = 1;
        this.p0 = 2;
        this.q0 = -1;
        this.r0 = -1;
        this.s0 = 20;
        this.t0 = 12;
        this.w0 = ViewCompat.t;
        this.x0 = ViewCompat.t;
        this.y0 = 4;
        lazy = LazyKt__LazyJVMKt.lazy(c.o0);
        this.D0 = lazy;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CountDownView, i, 0);
        this.o0 = obtainStyledAttributes.getInteger(3, this.o0);
        this.q0 = obtainStyledAttributes.getResourceId(1, -1);
        this.r0 = obtainStyledAttributes.getColor(0, -1);
        this.u0 = (int) obtainStyledAttributes.getDimension(5, this.u0);
        this.v0 = (int) obtainStyledAttributes.getDimension(8, this.v0);
        this.A0 = (int) obtainStyledAttributes.getDimension(10, this.A0);
        this.p0 = obtainStyledAttributes.getInteger(2, this.p0);
        this.s0 = (int) obtainStyledAttributes.getDimension(9, this.s0);
        this.t0 = (int) obtainStyledAttributes.getDimension(6, this.s0);
        this.w0 = obtainStyledAttributes.getColor(7, this.w0);
        this.x0 = obtainStyledAttributes.getColor(4, this.w0);
        obtainStyledAttributes.recycle();
        setOrientation(0);
        post(new a());
    }

    public final void c() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            ((TextView) childAt).setText("0天");
            View childAt2 = getChildAt(2);
            if (childAt2 != null) {
                ((TextView) childAt2).setText("0时");
                View childAt3 = getChildAt(4);
                if (childAt3 != null) {
                    ((TextView) childAt3).setText("0分");
                    View childAt4 = getChildAt(6);
                    if (childAt4 != null) {
                        ((TextView) childAt4).setText("0秒");
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                }
                throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
            }
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }

    private final TextView b(int i) {
        TextView textView = new TextView(getContext());
        int i2 = this.q0;
        if (i2 != -1) {
            textView.setBackgroundResource(i2);
        } else {
            int i3 = this.r0;
            if (i3 != -1) {
                textView.setBackgroundColor(i3);
            }
        }
        textView.setLayoutParams(new LinearLayout.LayoutParams(i, -2));
        int i4 = this.v0;
        textView.setPadding(i4, i4, i4, i4);
        textView.setTextColor(this.w0);
        textView.setTextSize(0, this.s0);
        textView.setGravity(17);
        return textView;
    }

    public final void a(@NotNull String serverOldTime, @NotNull String endTime, long j) {
        Intrinsics.checkParameterIsNotNull(serverOldTime, "serverOldTime");
        Intrinsics.checkParameterIsNotNull(endTime, "endTime");
        post(new d(j, serverOldTime, endTime));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j) {
        if (j <= 0) {
            Function0<Unit> function0 = this.E0;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        this.C0 = new b(j, j, 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String b(long j) {
        if (String.valueOf(j).length() != 1) {
            return String.valueOf(j);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('0');
        sb.append(j);
        return sb.toString();
    }

    public final void b() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            ((TextView) childAt).setText("");
            View childAt2 = getChildAt(2);
            if (childAt2 != null) {
                ((TextView) childAt2).setText("");
                View childAt3 = getChildAt(4);
                if (childAt3 != null) {
                    ((TextView) childAt3).setText("");
                    View childAt4 = getChildAt(6);
                    if (childAt4 != null) {
                        ((TextView) childAt4).setText("");
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
                }
                throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
            }
            throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
    }
}
