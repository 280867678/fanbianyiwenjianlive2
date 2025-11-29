package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: StateTextView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0015J\u001a\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0007R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/widget/StateTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mCheckedBgResid", "mCheckedText", "", "mCheckedTextColor", "mNoBackground", "", "mNormalBgResid", "mNormalText", "mNormalTextColor", "mState", "getState", "refreshState", "", "reverseState", "setSpecificalText", "normalText", "checkText", "setState", "state", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class StateTextView extends AppCompatTextView {

    /* renamed from: a */
    public static final C6596a f32894a = new C6596a(null);

    /* renamed from: k */
    private static final int f32895k = 1;

    /* renamed from: l */
    private static final int f32896l = 2;

    /* renamed from: b */
    private int f32897b;

    /* renamed from: c */
    private int f32898c;

    /* renamed from: e */
    private int f32899e;

    /* renamed from: f */
    private int f32900f;

    /* renamed from: g */
    private int f32901g;

    /* renamed from: h */
    private String f32902h;

    /* renamed from: i */
    private String f32903i;

    /* renamed from: j */
    private boolean f32904j;

    /* renamed from: m */
    private HashMap f32905m;

    @JvmOverloads
    public StateTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public StateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m6259a(int i) {
        if (this.f32905m == null) {
            this.f32905m = new HashMap();
        }
        View view = (View) this.f32905m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32905m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m6254d() {
        HashMap hashMap = this.f32905m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ StateTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StateTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f32897b = f32895k;
        this.f32898c = R.drawable.shape_normal_attention_bg;
        this.f32899e = R.drawable.shape_checked_attention_bg;
        this.f32900f = -1;
        this.f32901g = 10066329;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.StateTextView, i, 0);
        this.f32898c = obtainStyledAttributes.getResourceId(4, this.f32898c);
        this.f32899e = obtainStyledAttributes.getResourceId(0, this.f32899e);
        this.f32900f = obtainStyledAttributes.getColor(6, this.f32900f);
        this.f32901g = obtainStyledAttributes.getColor(2, this.f32901g);
        this.f32902h = obtainStyledAttributes.getString(5);
        this.f32903i = obtainStyledAttributes.getString(1);
        this.f32904j = obtainStyledAttributes.getBoolean(3, false);
        obtainStyledAttributes.recycle();
        m6253e();
    }

    /* compiled from: StateTextView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/widget/StateTextView$Companion;", "", "()V", "STATE_CHECKED", "", "getSTATE_CHECKED", "()I", "STATE_NORMAL", "getSTATE_NORMAL", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.StateTextView$a */
    /* loaded from: classes2.dex */
    public static final class C6596a {
        private C6596a() {
        }

        public /* synthetic */ C6596a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final int m6252a() {
            return StateTextView.f32895k;
        }

        /* renamed from: b */
        public final int m6251b() {
            return StateTextView.f32896l;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m6258a(StateTextView stateTextView, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "+加入";
        }
        if ((i & 2) != 0) {
            str2 = "已加入";
        }
        stateTextView.m6257a(str, str2);
    }

    /* renamed from: a */
    public final void m6257a(@NotNull String normalText, @NotNull String checkText) {
        Intrinsics.checkParameterIsNotNull(normalText, "normalText");
        Intrinsics.checkParameterIsNotNull(checkText, "checkText");
        if (!TextUtils.isEmpty(normalText)) {
            this.f32902h = normalText;
        }
        if (!TextUtils.isEmpty(checkText)) {
            this.f32903i = checkText;
        }
    }

    public final void setState(int i) {
        this.f32897b = i;
        m6253e();
    }

    /* renamed from: a */
    public final void m6260a() {
        int i = this.f32897b;
        int i2 = f32895k;
        if (i == i2) {
            i2 = f32896l;
        }
        setState(i2);
    }

    public final int getState() {
        return this.f32897b;
    }

    /* renamed from: e */
    private final void m6253e() {
        if (this.f32897b == f32895k) {
            String str = this.f32902h;
            if (str != null) {
                setText(str);
            }
            setTextColor(this.f32900f);
            if (!this.f32904j) {
                setBackgroundResource(this.f32898c);
                return;
            }
            return;
        }
        String str2 = this.f32903i;
        if (str2 != null) {
            setText(str2);
        }
        setTextColor(this.f32901g);
        if (!this.f32904j) {
            setBackgroundResource(this.f32899e);
        }
    }
}
