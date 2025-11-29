package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LabelHeaderLayout.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0014\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0017"}, m3940d2 = {"Lcom/niming/weipa/widget/LabelHeaderLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "imageHeight", "", "getImageHeight", "()F", "setImageHeight", "(F)V", "imagePadding", "getImagePadding", "setImagePadding", "setHeaderIcons", "", "icons", "", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class LabelHeaderLayout extends FrameLayout {

    /* renamed from: a */
    private float f32830a;

    /* renamed from: b */
    private float f32831b;

    /* renamed from: c */
    private HashMap f32832c;

    @JvmOverloads
    public LabelHeaderLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public LabelHeaderLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m6319a(int i) {
        if (this.f32832c == null) {
            this.f32832c = new HashMap();
        }
        View view = (View) this.f32832c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32832c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6320a() {
        HashMap hashMap = this.f32832c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ LabelHeaderLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LabelHeaderLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f32830a = SizeUtils.m30309a(26.5f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.LabelHeaderLayout, i, 0);
        this.f32830a = obtainStyledAttributes.getDimension(0, SizeUtils.m30309a(26.5f));
        this.f32831b = obtainStyledAttributes.getDimension(1, 0.0f);
        obtainStyledAttributes.recycle();
    }

    public final float getImageHeight() {
        return this.f32830a;
    }

    public final void setImageHeight(float f) {
        this.f32830a = f;
    }

    public final float getImagePadding() {
        return this.f32831b;
    }

    public final void setImagePadding(float f) {
        this.f32831b = f;
    }

    public final void setHeaderIcons(@NotNull List<String> icons) {
        Intrinsics.checkParameterIsNotNull(icons, "icons");
        removeAllViews();
        int i = 0;
        ArrayList<String> a = CommonExt.m6539a(new String[0]);
        a.addAll(icons);
        for (String str : a) {
            ImageView imageView = new ImageView(getContext());
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            imageView.setBackground(context.getResources().getDrawable(R.drawable.shape_white_circle));
            float f = this.f32831b;
            imageView.setPadding((int) f, (int) f, (int) f, (int) f);
            float f2 = this.f32830a;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) f2, (int) f2);
            float f3 = (i * this.f32830a) / 2;
            Log.d("ChooseTopicItemView", "item2 = " + str + " paddingStart = " + f3);
            layoutParams.setMarginStart((int) f3);
            imageView.setLayoutParams(layoutParams);
            addView(imageView);
            ImageLoaderUtils.m11498f(getContext(), str, imageView);
            i++;
        }
    }
}
