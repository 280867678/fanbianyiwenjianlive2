package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SmartEndTextView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010#\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0014J\u0014\u0010'\u001a\u00020\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\nR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006+"}, d2 = {"Lcom/niming/weipa/widget/SmartEndTextView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", FirebaseAnalytics.b.N, "", "mContainerWidth", "mExpandListener", "Lkotlin/Function0;", "", "mLineSpace", "", "mTipsWidth", "mTvConTextColor", "mTvConTextSize", "mTvContent", "Landroid/widget/TextView;", "mTvTips", "mTvTipsColor", "mTvTipsSize", "maxLine", "getMaxLine", "()I", "setMaxLine", "(I)V", "tipsText", "getTipsText", "()Ljava/lang/String;", "setTipsText", "(Ljava/lang/String;)V", "handleText", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setClickMore", "l", "setContentText", "text", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class SmartEndTextView extends FrameLayout {
    private Function0<Unit> A0;
    private HashMap B0;
    private int o0;
    @Nullable
    private String p0;
    private TextView q0;
    private TextView r0;
    private int s0;
    private int t0;
    private float u0;
    private float v0;
    private float w0;
    private String x0;
    private int y0;
    private int z0;

    /* compiled from: SmartEndTextView.kt */
    /* loaded from: classes2.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function0 function0 = SmartEndTextView.this.A0;
            if (function0 != null) {
                Unit unit = (Unit) function0.invoke();
            }
        }
    }

    /* compiled from: SmartEndTextView.kt */
    /* loaded from: classes2.dex */
    static final class b implements Runnable {
        final /* synthetic */ String p0;

        b(String str) {
            this.p0 = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SmartEndTextView.this.x0 = this.p0;
            SmartEndTextView smartEndTextView = SmartEndTextView.this;
            smartEndTextView.a(smartEndTextView.x0);
        }
    }

    @JvmOverloads
    public SmartEndTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public SmartEndTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SmartEndTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public View a(int i) {
        if (this.B0 == null) {
            this.B0 = new HashMap();
        }
        View view = (View) this.B0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.B0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.B0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final int getMaxLine() {
        return this.o0;
    }

    @Nullable
    public final String getTipsText() {
        return this.p0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        TextView textView = this.q0;
        if (textView == null) {
            Intrinsics.throwNpe();
        }
        setMeasuredDimension(measuredWidth, textView.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    public final void setClickMore(@NotNull Function0<Unit> l) {
        Intrinsics.checkParameterIsNotNull(l, "l");
        this.A0 = l;
    }

    public final void setContentText(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        post(new b(text));
    }

    public final void setMaxLine(int i) {
        this.o0 = i;
    }

    public final void setTipsText(@Nullable String str) {
        this.p0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmartEndTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TextView textView;
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.o0 = 1;
        this.s0 = ViewCompat.t;
        this.t0 = ViewCompat.t;
        this.u0 = 12.0f;
        this.v0 = 12.0f;
        LayoutInflater.from(context).inflate(R.layout.smart_text_view, (ViewGroup) this, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.niming.weipa.R.styleable.SmartEndTextView, i, 0);
        this.o0 = obtainStyledAttributes.getInteger(4, 1);
        this.p0 = obtainStyledAttributes.getString(5);
        this.x0 = obtainStyledAttributes.getString(0);
        this.s0 = obtainStyledAttributes.getColor(1, this.s0);
        this.t0 = obtainStyledAttributes.getColor(6, this.t0);
        this.u0 = obtainStyledAttributes.getDimension(2, this.u0);
        this.v0 = obtainStyledAttributes.getDimension(7, this.v0);
        this.w0 = obtainStyledAttributes.getDimension(3, this.w0);
        obtainStyledAttributes.recycle();
        this.q0 = (TextView) findViewById(R.id.textview_content);
        TextView textView2 = this.q0;
        if (textView2 != null) {
            textView2.setTextColor(this.s0);
        }
        TextView textView3 = this.q0;
        if (textView3 != null) {
            textView3.setTextSize(0, this.u0);
        }
        float f = this.w0;
        if (!(f == 0.0f || (textView = this.q0) == null)) {
            textView.setLineSpacing(f, 1.0f);
        }
        this.r0 = (TextView) findViewById(R.id.textview_tips);
        TextView textView4 = this.r0;
        if (textView4 != null) {
            textView4.setTextColor(this.t0);
        }
        TextView textView5 = this.r0;
        if (textView5 != null) {
            textView5.setTextSize(0, this.v0);
        }
        TextView textView6 = this.r0;
        if (textView6 != null) {
            textView6.setOnClickListener(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        String str2;
        boolean endsWith$default;
        if (TextUtils.isEmpty(str) || this.q0 == null) {
            setVisibility(8);
        } else if (this.r0 == null || TextUtils.isEmpty(this.p0)) {
            TextView textView = this.q0;
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText(str);
            textView.setMaxLines(this.o0);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            TextView textView2 = this.r0;
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setText(this.p0);
            TextView textView3 = this.q0;
            if (textView3 == null) {
                Intrinsics.throwNpe();
            }
            this.y0 = textView3.getMeasuredWidth();
            TextView textView4 = this.r0;
            if (textView4 == null) {
                Intrinsics.throwNpe();
            }
            this.z0 = textView4.getMeasuredWidth();
            TextView textView5 = this.q0;
            if (textView5 == null) {
                Intrinsics.throwNpe();
            }
            float measureText = textView5.getPaint().measureText("测");
            float f = (this.y0 * this.o0) - this.z0;
            TextView textView6 = this.q0;
            if (textView6 == null) {
                Intrinsics.throwNpe();
            }
            int measureText2 = (int) ((f - textView6.getPaint().measureText("...")) / measureText);
            if (str == null) {
                Intrinsics.throwNpe();
            }
            if (str.length() >= measureText2) {
                str2 = str.substring(0, measureText2);
                Intrinsics.checkExpressionValueIsNotNull(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            } else {
                str2 = str;
            }
            TextView textView7 = this.q0;
            if (textView7 == null) {
                Intrinsics.throwNpe();
            }
            endsWith$default = StringsKt__StringsJVMKt.endsWith$default(str, " ", false, 2, null);
            if (!endsWith$default) {
                str2 = str2 + "...";
            }
            textView7.setText(str2);
        }
    }
}
