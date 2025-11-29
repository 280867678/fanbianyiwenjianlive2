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
import com.niming.weipa.C4800R;
import com.niming.weipa.utils.CommonExt;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CountDownView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0013H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020$H\u0002J\b\u0010-\u001a\u00020\u0013H\u0014J\u0006\u0010.\u001a\u00020\u0013J\u0006\u0010/\u001a\u00020\u0013J\u0014\u00100\u001a\u00020\u00132\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u001e\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020$J\u0006\u00106\u001a\u00020\u0013R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u00067"}, m3936d2 = {"Lcom/niming/weipa/widget/CountDownView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBgColor", "mBgResId", "mCountDownTimer", "Landroid/os/CountDownTimer;", "mDividerPadding", "mDividerTextSize", "mDivierWidth", "mHiddenMode", "mOnFinishListener", "Lkotlin/Function0;", "", "mShowMode", "mTextpadding", "mTimeBlockCount", "mTimeBlockWidth", "mTimeBlockWidthSpec", "mTimeDividerColor", "mTimeTextColor", "mTimeTextSize", "sdf", "Ljava/text/SimpleDateFormat;", "getSdf", "()Ljava/text/SimpleDateFormat;", "sdf$delegate", "Lkotlin/Lazy;", "calculateTime", "remainTimeMillis", "", "createChild", "createDivider", "Landroid/widget/TextView;", "createTimeBlock", "width", "getTwoDigits", "", "origin", "onDetachedFromWindow", "resetToEmpty", "resetToZero", "setOnFinishListener", "l", "setTimeDiff", "serverOldTime", "endTime", "wait_time", "stop", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class CountDownView extends LinearLayout {

    /* renamed from: a */
    static final /* synthetic */ KProperty[] f29244a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CountDownView.class), "sdf", "getSdf()Ljava/text/SimpleDateFormat;"))};

    /* renamed from: b */
    private int f29245b;

    /* renamed from: c */
    private int f29246c;

    /* renamed from: d */
    private int f29247d;

    /* renamed from: e */
    private int f29248e;

    /* renamed from: f */
    private int f29249f;

    /* renamed from: g */
    private int f29250g;

    /* renamed from: h */
    private int f29251h;

    /* renamed from: i */
    private int f29252i;

    /* renamed from: j */
    private int f29253j;

    /* renamed from: k */
    private int f29254k;

    /* renamed from: l */
    private int f29255l;

    /* renamed from: m */
    private int f29256m;

    /* renamed from: n */
    private int f29257n;

    /* renamed from: o */
    private int f29258o;

    /* renamed from: p */
    private CountDownTimer f29259p;

    /* renamed from: q */
    private final Lazy f29260q;

    /* renamed from: r */
    private Functions<Unit> f29261r;

    /* renamed from: s */
    private HashMap f29262s;

    @JvmOverloads
    public CountDownView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SimpleDateFormat getSdf() {
        Lazy lazy = this.f29260q;
        KProperty kProperty = f29244a[0];
        return (SimpleDateFormat) lazy.getValue();
    }

    /* renamed from: a */
    public View m6312a(int i) {
        if (this.f29262s == null) {
            this.f29262s = new HashMap();
        }
        View view = (View) this.f29262s.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29262s.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m6299d() {
        HashMap hashMap = this.f29262s;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ CountDownView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountDownView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f29245b = 1;
        this.f29246c = 2;
        this.f29247d = -1;
        this.f29248e = -1;
        this.f29249f = 20;
        this.f29250g = 12;
        this.f29253j = ViewCompat.f3799s;
        this.f29254k = ViewCompat.f3799s;
        this.f29255l = 4;
        this.f29260q = LazyKt.lazy(C5536b.f29270a);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.CountDownView, i, 0);
        this.f29245b = obtainStyledAttributes.getInteger(3, this.f29245b);
        this.f29247d = obtainStyledAttributes.getResourceId(1, -1);
        this.f29248e = obtainStyledAttributes.getColor(0, -1);
        this.f29251h = (int) obtainStyledAttributes.getDimension(5, this.f29251h);
        this.f29252i = (int) obtainStyledAttributes.getDimension(8, this.f29252i);
        this.f29257n = (int) obtainStyledAttributes.getDimension(10, this.f29257n);
        this.f29246c = obtainStyledAttributes.getInteger(2, this.f29246c);
        this.f29249f = (int) obtainStyledAttributes.getDimension(9, this.f29249f);
        this.f29250g = (int) obtainStyledAttributes.getDimension(6, this.f29249f);
        this.f29253j = obtainStyledAttributes.getColor(7, this.f29253j);
        this.f29254k = obtainStyledAttributes.getColor(4, this.f29253j);
        obtainStyledAttributes.recycle();
        setOrientation(0);
        post(new Runnable() { // from class: com.niming.weipa.widget.CountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                CountDownView.this.m6298e();
            }
        });
    }

    /* compiled from: CountDownView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3936d2 = {"<anonymous>", "Ljava/text/SimpleDateFormat;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.CountDownView$b */
    /* loaded from: classes2.dex */
    static final class C5536b extends Lambda implements Functions<SimpleDateFormat> {

        /* renamed from: a */
        public static final C5536b f29270a = new C5536b();

        C5536b() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final SimpleDateFormat invoke() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("gmt"));
            return simpleDateFormat;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m6298e() {
        m6297f();
        int i = this.f29255l;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.f29257n;
            if (i3 <= 0 || i3 >= this.f29256m) {
                i3 = this.f29256m;
            }
            TextView b = m6305b(i3);
            if (i2 < this.f29255l - 1) {
                TextView f = m6297f();
                addView(b);
                addView(f);
            } else {
                addView(b);
            }
        }
    }

    /* renamed from: b */
    private final TextView m6305b(int i) {
        TextView textView = new TextView(getContext());
        int i2 = this.f29247d;
        if (i2 != -1) {
            textView.setBackgroundResource(i2);
        } else {
            int i3 = this.f29248e;
            if (i3 != -1) {
                textView.setBackgroundColor(i3);
            }
        }
        textView.setLayoutParams(new LinearLayout.LayoutParams(i, -2));
        int i4 = this.f29252i;
        textView.setPadding(i4, i4, i4, i4);
        textView.setTextColor(this.f29253j);
        textView.setTextSize(0, this.f29249f);
        textView.setGravity(17);
        return textView;
    }

    /* renamed from: f */
    private final TextView m6297f() {
        TextView textView = new TextView(getContext());
        textView.setTextColor(this.f29254k);
        textView.setTextSize(0, this.f29250g);
        textView.setText(":");
        textView.setBackgroundColor(0);
        textView.setGravity(17);
        TextPaint paint = textView.getPaint();
        Intrinsics.checkExpressionValueIsNotNull(paint, "paint");
        paint.setFakeBoldText(true);
        int i = this.f29251h;
        textView.setPadding(i, 0, i, 0);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.f29258o = (int) (textView.getPaint().measureText(":") + (this.f29251h * 2));
        this.f29256m = (((getMeasuredWidth() - ((this.f29255l - 1) * this.f29258o)) - getPaddingLeft()) - getPaddingRight()) / this.f29255l;
        return textView;
    }

    /* renamed from: a */
    public final void m6307a(@NotNull String serverOldTime, @NotNull String endTime, long j) {
        Intrinsics.checkParameterIsNotNull(serverOldTime, "serverOldTime");
        Intrinsics.checkParameterIsNotNull(endTime, "endTime");
        post(new RunnableC5537c(j, serverOldTime, endTime));
    }

    /* compiled from: CountDownView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3936d2 = {"<anonymous>", "", "run"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.CountDownView$c */
    /* loaded from: classes2.dex */
    static final class RunnableC5537c implements Runnable {

        /* renamed from: b */
        final /* synthetic */ long f29272b;

        /* renamed from: c */
        final /* synthetic */ String f29273c;

        /* renamed from: d */
        final /* synthetic */ String f29274d;

        RunnableC5537c(long j, String str, String str2) {
            this.f29272b = j;
            this.f29273c = str;
            this.f29274d = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j;
            try {
                if (this.f29272b == -1) {
                    Calendar instance = Calendar.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(instance, "Calendar.getInstance()");
                    j = instance.getTimeInMillis();
                } else {
                    Date parse = CountDownView.this.getSdf().parse(this.f29273c);
                    Intrinsics.checkExpressionValueIsNotNull(parse, "sdf.parse(serverOldTime)");
                    j = parse.getTime() + this.f29272b;
                }
                Date parse2 = CountDownView.this.getSdf().parse(this.f29274d);
                Intrinsics.checkExpressionValueIsNotNull(parse2, "sdf.parse(endTime)");
                CountDownView.this.m6311a(parse2.getTime() - j);
            } catch (Throwable unused) {
                Functions function0 = CountDownView.this.f29261r;
                if (function0 != null) {
                    Unit unit = (Unit) function0.invoke();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6311a(long j) {
        if (j <= 0) {
            Functions<Unit> function0 = this.f29261r;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        this.f29259p = new CountDownTimerC5535a(j, j, 1000L).start();
    }

    /* compiled from: CountDownView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007¨\u0006\u0016"}, m3936d2 = {"com/niming/weipa/widget/CountDownView$calculateTime$1", "Landroid/os/CountDownTimer;", "d", "", "getD", "()I", "setD", "(I)V", "h", "getH", "setH", "m", "getM", "setM", "s", "getS", "setS", "onFinish", "", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.CountDownView$a */
    /* loaded from: classes2.dex */
    public static final class CountDownTimerC5535a extends CountDownTimer {

        /* renamed from: b */
        final /* synthetic */ long f29265b;

        /* renamed from: c */
        private int f29266c = 1000;

        /* renamed from: d */
        private int f29267d = this.f29266c * 60;

        /* renamed from: e */
        private int f29268e = this.f29267d * 60;

        /* renamed from: f */
        private int f29269f = this.f29268e * 24;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5535a(long j, long j2, long j3) {
            super(j2, j3);
            this.f29265b = j;
        }

        /* renamed from: a */
        public final int m6296a() {
            return this.f29266c;
        }

        /* renamed from: a */
        public final void m6295a(int i) {
            this.f29266c = i;
        }

        /* renamed from: b */
        public final int m6294b() {
            return this.f29267d;
        }

        /* renamed from: b */
        public final void m6293b(int i) {
            this.f29267d = i;
        }

        /* renamed from: c */
        public final int m6292c() {
            return this.f29268e;
        }

        /* renamed from: c */
        public final void m6291c(int i) {
            this.f29268e = i;
        }

        /* renamed from: d */
        public final int m6290d() {
            return this.f29269f;
        }

        /* renamed from: d */
        public final void m6289d(int i) {
            this.f29269f = i;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Functions function0 = CountDownView.this.f29261r;
            if (function0 != null) {
                Unit unit = (Unit) function0.invoke();
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            long j2;
            int i = this.f29269f;
            long j3 = j / i;
            int i2 = this.f29268e;
            long j4 = (j - (i * j3)) / i2;
            int i3 = this.f29267d;
            long j5 = (((j - (i * j3)) - (i2 * j4)) - (i3 * (((j - (i * j3)) - (i2 * j4)) / i3))) / this.f29266c;
            if (CountDownView.this.getChildCount() <= 6) {
                CommonExt.m6457a("--childcount is " + CountDownView.this.getChildCount());
                CountDownView.this.m6301c();
                return;
            }
            View childAt = CountDownView.this.getChildAt(0);
            if (!(childAt instanceof TextView)) {
                childAt = null;
            }
            TextView textView = (TextView) childAt;
            if (textView != null) {
                textView.setText(CountDownView.this.m6304b(j3) + (char) 22825);
            }
            View childAt2 = CountDownView.this.getChildAt(2);
            if (!(childAt2 instanceof TextView)) {
                childAt2 = null;
            }
            TextView textView2 = (TextView) childAt2;
            if (textView2 != null) {
                textView2.setText(CountDownView.this.m6304b(j4) + (char) 26102);
            }
            View childAt3 = CountDownView.this.getChildAt(4);
            if (!(childAt3 instanceof TextView)) {
                childAt3 = null;
            }
            TextView textView3 = (TextView) childAt3;
            if (textView3 != null) {
                textView3.setText(CountDownView.this.m6304b(j2) + (char) 20998);
            }
            View childAt4 = CountDownView.this.getChildAt(6);
            if (!(childAt4 instanceof TextView)) {
                childAt4 = null;
            }
            TextView textView4 = (TextView) childAt4;
            if (textView4 != null) {
                textView4.setText(CountDownView.this.m6304b(j5) + (char) 31186);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final String m6304b(long j) {
        if (String.valueOf(j).length() != 1) {
            return String.valueOf(j);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('0');
        sb.append(j);
        return sb.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m6301c();
    }

    public final void setOnFinishListener(@NotNull Functions<Unit> l) {
        Intrinsics.checkParameterIsNotNull(l, "l");
        this.f29261r = l;
    }

    /* renamed from: a */
    public final void m6313a() {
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

    /* renamed from: b */
    public final void m6306b() {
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

    /* renamed from: c */
    public final void m6301c() {
        CountDownTimer countDownTimer = this.f29259p;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f29259p = null;
    }
}
