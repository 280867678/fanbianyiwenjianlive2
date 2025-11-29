package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: StateTextView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\u001a\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0007R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/niming/weipa/widget/StateTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mCheckedBgResid", "mCheckedText", "", "mCheckedTextColor", "mNoBackground", "", "mNormalBgResid", "mNormalText", "mNormalTextColor", "mState", "getState", "refreshState", "", "reverseState", "setSpecificalText", "normalText", "checkText", "setState", "state", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class StateTextView extends AppCompatTextView {
    private HashMap A0;
    private int s0;
    private int t0;
    private int u0;
    private int v0;
    private int w0;
    private String x0;
    private String y0;
    private boolean z0;
    public static final a D0 = new a(null);
    private static final int B0 = 1;
    private static final int C0 = 2;

    /* compiled from: StateTextView.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final int a() {
            return StateTextView.C0;
        }

        public final int b() {
            return StateTextView.B0;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmOverloads
    public StateTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public StateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ StateTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ void a(StateTextView stateTextView, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "+加入";
        }
        if ((i & 2) != 0) {
            str2 = "已加入";
        }
        stateTextView.a(str, str2);
    }

    private final void i() {
        if (this.s0 == B0) {
            String str = this.x0;
            if (str != null) {
                setText(str);
            }
            setTextColor(this.v0);
            if (!this.z0) {
                setBackgroundResource(this.t0);
                return;
            }
            return;
        }
        String str2 = this.y0;
        if (str2 != null) {
            setText(str2);
        }
        setTextColor(this.w0);
        if (!this.z0) {
            setBackgroundResource(this.u0);
        }
    }

    public View a(int i) {
        if (this.A0 == null) {
            this.A0 = new HashMap();
        }
        View view = (View) this.A0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.A0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void e() {
        HashMap hashMap = this.A0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void f() {
        int i = this.s0;
        int i2 = B0;
        if (i == i2) {
            i2 = C0;
        }
        setState(i2);
    }

    public final int getState() {
        return this.s0;
    }

    public final void setState(int i) {
        this.s0 = i;
        i();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.s0 = B0;
        this.t0 = R.drawable.shape_normal_attention_bg;
        this.u0 = R.drawable.shape_checked_attention_bg;
        this.v0 = -1;
        this.w0 = 10066329;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.niming.weipa.R.styleable.StateTextView, i, 0);
        this.t0 = obtainStyledAttributes.getResourceId(4, this.t0);
        this.u0 = obtainStyledAttributes.getResourceId(0, this.u0);
        this.v0 = obtainStyledAttributes.getColor(6, this.v0);
        this.w0 = obtainStyledAttributes.getColor(2, this.w0);
        this.x0 = obtainStyledAttributes.getString(5);
        this.y0 = obtainStyledAttributes.getString(1);
        this.z0 = obtainStyledAttributes.getBoolean(3, false);
        obtainStyledAttributes.recycle();
        i();
    }

    public final void a(@NotNull String normalText, @NotNull String checkText) {
        Intrinsics.checkParameterIsNotNull(normalText, "normalText");
        Intrinsics.checkParameterIsNotNull(checkText, "checkText");
        if (!TextUtils.isEmpty(normalText)) {
            this.x0 = normalText;
        }
        if (!TextUtils.isEmpty(checkText)) {
            this.y0 = checkText;
        }
    }
}
