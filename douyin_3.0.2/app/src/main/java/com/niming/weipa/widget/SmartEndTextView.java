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
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lili.dwalulu.R;
import com.niming.weipa.C4800R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SmartEndTextView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010#\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0014J\u0014\u0010'\u001a\u00020\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\nR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006+"}, m3936d2 = {"Lcom/niming/weipa/widget/SmartEndTextView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", FirebaseAnalytics.C4012b.f22900N, "", "mContainerWidth", "mExpandListener", "Lkotlin/Function0;", "", "mLineSpace", "", "mTipsWidth", "mTvConTextColor", "mTvConTextSize", "mTvContent", "Landroid/widget/TextView;", "mTvTips", "mTvTipsColor", "mTvTipsSize", "maxLine", "getMaxLine", "()I", "setMaxLine", "(I)V", "tipsText", "getTipsText", "()Ljava/lang/String;", "setTipsText", "(Ljava/lang/String;)V", "handleText", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setClickMore", "l", "setContentText", MimeTypes.f18429c, "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class SmartEndTextView extends FrameLayout {

    /* renamed from: a */
    private int f29315a;
    @Nullable

    /* renamed from: b */
    private String f29316b;

    /* renamed from: c */
    private TextView f29317c;

    /* renamed from: d */
    private TextView f29318d;

    /* renamed from: e */
    private int f29319e;

    /* renamed from: f */
    private int f29320f;

    /* renamed from: g */
    private float f29321g;

    /* renamed from: h */
    private float f29322h;

    /* renamed from: i */
    private float f29323i;

    /* renamed from: j */
    private String f29324j;

    /* renamed from: k */
    private int f29325k;

    /* renamed from: l */
    private int f29326l;

    /* renamed from: m */
    private Functions<Unit> f29327m;

    /* renamed from: n */
    private HashMap f29328n;

    @JvmOverloads
    public SmartEndTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public SmartEndTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m6271a(int i) {
        if (this.f29328n == null) {
            this.f29328n = new HashMap();
        }
        View view = (View) this.f29328n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29328n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6272a() {
        HashMap hashMap = this.f29328n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ SmartEndTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmartEndTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TextView textView;
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f29315a = 1;
        this.f29319e = ViewCompat.f3799s;
        this.f29320f = ViewCompat.f3799s;
        this.f29321g = 12.0f;
        this.f29322h = 12.0f;
        LayoutInflater.from(context).inflate(R.layout.smart_text_view, (ViewGroup) this, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.SmartEndTextView, i, 0);
        this.f29315a = obtainStyledAttributes.getInteger(4, 1);
        this.f29316b = obtainStyledAttributes.getString(5);
        this.f29324j = obtainStyledAttributes.getString(0);
        this.f29319e = obtainStyledAttributes.getColor(1, this.f29319e);
        this.f29320f = obtainStyledAttributes.getColor(6, this.f29320f);
        this.f29321g = obtainStyledAttributes.getDimension(2, this.f29321g);
        this.f29322h = obtainStyledAttributes.getDimension(7, this.f29322h);
        this.f29323i = obtainStyledAttributes.getDimension(3, this.f29323i);
        obtainStyledAttributes.recycle();
        this.f29317c = (TextView) findViewById(R.id.textview_content);
        TextView textView2 = this.f29317c;
        if (textView2 != null) {
            textView2.setTextColor(this.f29319e);
        }
        TextView textView3 = this.f29317c;
        if (textView3 != null) {
            textView3.setTextSize(0, this.f29321g);
        }
        float f = this.f29323i;
        if (!(f == 0.0f || (textView = this.f29317c) == null)) {
            textView.setLineSpacing(f, 1.0f);
        }
        this.f29318d = (TextView) findViewById(R.id.textview_tips);
        TextView textView4 = this.f29318d;
        if (textView4 != null) {
            textView4.setTextColor(this.f29320f);
        }
        TextView textView5 = this.f29318d;
        if (textView5 != null) {
            textView5.setTextSize(0, this.f29322h);
        }
        TextView textView6 = this.f29318d;
        if (textView6 != null) {
            textView6.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.widget.SmartEndTextView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Functions function0 = SmartEndTextView.this.f29327m;
                    if (function0 != null) {
                        Unit unit = (Unit) function0.invoke();
                    }
                }
            });
        }
    }

    public final int getMaxLine() {
        return this.f29315a;
    }

    public final void setMaxLine(int i) {
        this.f29315a = i;
    }

    @Nullable
    public final String getTipsText() {
        return this.f29316b;
    }

    public final void setTipsText(@Nullable String str) {
        this.f29316b = str;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        TextView textView = this.f29317c;
        if (textView == null) {
            Intrinsics.throwNpe();
        }
        setMeasuredDimension(measuredWidth, textView.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    /* compiled from: SmartEndTextView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3936d2 = {"<anonymous>", "", "run"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.SmartEndTextView$a */
    /* loaded from: classes2.dex */
    static final class RunnableC5542a implements Runnable {

        /* renamed from: b */
        final /* synthetic */ String f29331b;

        RunnableC5542a(String str) {
            this.f29331b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SmartEndTextView.this.f29324j = this.f29331b;
            SmartEndTextView smartEndTextView = SmartEndTextView.this;
            smartEndTextView.m6267a(smartEndTextView.f29324j);
        }
    }

    public final void setContentText(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        post(new RunnableC5542a(text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m6267a(String str) {
        String str2;
        String str3;
        String str4 = str;
        if (TextUtils.isEmpty(str4) || this.f29317c == null) {
            setVisibility(8);
        } else if (this.f29318d == null || TextUtils.isEmpty(this.f29316b)) {
            TextView textView = this.f29317c;
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText(str4);
            textView.setMaxLines(this.f29315a);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            TextView textView2 = this.f29318d;
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setText(this.f29316b);
            TextView textView3 = this.f29317c;
            if (textView3 == null) {
                Intrinsics.throwNpe();
            }
            this.f29325k = textView3.getMeasuredWidth();
            TextView textView4 = this.f29318d;
            if (textView4 == null) {
                Intrinsics.throwNpe();
            }
            this.f29326l = textView4.getMeasuredWidth();
            TextView textView5 = this.f29317c;
            if (textView5 == null) {
                Intrinsics.throwNpe();
            }
            float measureText = textView5.getPaint().measureText("测");
            float f = (this.f29325k * this.f29315a) - this.f29326l;
            TextView textView6 = this.f29317c;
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
            TextView textView7 = this.f29317c;
            if (textView7 == null) {
                Intrinsics.throwNpe();
            }
            if (StringsKt.endsWith$default(str, " ", false, 2, (Object) null)) {
                str3 = str2;
            } else {
                str3 = str2 + "...";
            }
            textView7.setText(str3);
        }
    }

    public final void setClickMore(@NotNull Functions<Unit> l) {
        Intrinsics.checkParameterIsNotNull(l, "l");
        this.f29327m = l;
    }
}
