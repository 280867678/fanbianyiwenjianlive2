package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TipView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006)"}, m3940d2 = {"Lcom/niming/weipa/widget/TipView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ivArrowDown", "Landroid/widget/ImageView;", "getIvArrowDown", "()Landroid/widget/ImageView;", "setIvArrowDown", "(Landroid/widget/ImageView;)V", "showArrowDown", "", "getShowArrowDown", "()Z", "setShowArrowDown", "(Z)V", "textColor", "getTextColor", "()I", "setTextColor", "(I)V", "textContent", "", "getTextContent", "()Ljava/lang/String;", "setTextContent", "(Ljava/lang/String;)V", "tvTips", "Landroid/widget/TextView;", "getTvTips", "()Landroid/widget/TextView;", "setTvTips", "(Landroid/widget/TextView;)V", "setTip", "", "tip", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class TipView extends FrameLayout {
    @NotNull

    /* renamed from: a */
    private TextView f32914a;
    @NotNull

    /* renamed from: b */
    private ImageView f32915b;

    /* renamed from: c */
    private boolean f32916c;

    /* renamed from: d */
    private int f32917d;
    @NotNull

    /* renamed from: e */
    private String f32918e;

    /* renamed from: f */
    private HashMap f32919f;

    @JvmOverloads
    public TipView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public TipView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m6236a(int i) {
        if (this.f32919f == null) {
            this.f32919f = new HashMap();
        }
        View view = (View) this.f32919f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32919f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6237a() {
        HashMap hashMap = this.f32919f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ TipView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TipView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f32918e = "";
        this.f32917d = context.getResources().getColor(R.color.color_255_239_195);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.TipView, i, 0);
        this.f32916c = obtainStyledAttributes.getBoolean(0, false);
        this.f32917d = obtainStyledAttributes.getColor(1, context.getResources().getColor(R.color.color_255_239_195));
        String string = obtainStyledAttributes.getString(2);
        this.f32918e = string == null ? "" : string;
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_tip, (ViewGroup) this, true);
        View findViewById = inflate.findViewById(R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "inflate.findViewById(R.id.tvTips)");
        this.f32914a = (TextView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.ivArrowDown);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "inflate.findViewById(R.id.ivArrowDown)");
        this.f32915b = (ImageView) findViewById2;
        if (this.f32916c) {
            this.f32915b.setVisibility(0);
        } else {
            this.f32915b.setVisibility(4);
        }
        this.f32914a.setTextColor(this.f32917d);
        this.f32914a.setText(this.f32918e);
    }

    @NotNull
    public final TextView getTvTips() {
        return this.f32914a;
    }

    public final void setTvTips(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f32914a = textView;
    }

    @NotNull
    public final ImageView getIvArrowDown() {
        return this.f32915b;
    }

    public final void setIvArrowDown(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f32915b = imageView;
    }

    public final boolean getShowArrowDown() {
        return this.f32916c;
    }

    public final void setShowArrowDown(boolean z) {
        this.f32916c = z;
    }

    public final int getTextColor() {
        return this.f32917d;
    }

    public final void setTextColor(int i) {
        this.f32917d = i;
    }

    @NotNull
    public final String getTextContent() {
        return this.f32918e;
    }

    public final void setTextContent(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f32918e = str;
    }

    public final void setTip(@NotNull String tip) {
        Intrinsics.checkParameterIsNotNull(tip, "tip");
        this.f32914a.setText(tip);
    }
}
