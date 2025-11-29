package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShortAdItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020\"H\u0014J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\"H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006'"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/ShortAdItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/Ad2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "ivLike", "getIvLike", "setIvLike", "llDiamondContainer", "Lcom/niming/weipa/widget/DiamondLabelView;", "getLlDiamondContainer", "()Lcom/niming/weipa/widget/DiamondLabelView;", "setLlDiamondContainer", "(Lcom/niming/weipa/widget/DiamondLabelView;)V", "tvLikeNum", "Landroid/widget/TextView;", "getTvLikeNum", "()Landroid/widget/TextView;", "setTvLikeNum", "(Landroid/widget/TextView;)V", "tvVideoTitle", "getTvVideoTitle", "setTvVideoTitle", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.ShortAdItemView */
/* loaded from: classes2.dex */
public class ShortAdItemView extends BaseAdapterView<Ad2> {
    @NotNull

    /* renamed from: a */
    public ImageView f31581a;
    @NotNull

    /* renamed from: b */
    public ImageView f31582b;
    @NotNull

    /* renamed from: c */
    public DiamondLabelView f31583c;
    @JvmPlatformAnnotations
    @Nullable

    /* renamed from: d */
    public ImageView f31584d;
    @NotNull

    /* renamed from: e */
    public TextView f31585e;
    @NotNull

    /* renamed from: f */
    public TextView f31586f;

    /* renamed from: g */
    private HashMap f31587g;

    /* renamed from: a */
    public View m7931a(int i) {
        if (this.f31587g == null) {
            this.f31587g = new HashMap();
        }
        View view = (View) this.f31587g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31587g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7932a() {
        HashMap hashMap = this.f31587g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_short_ad;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    public ShortAdItemView(@Nullable Context context) {
        super(context);
    }

    @NotNull
    public final ImageView getIvLike() {
        ImageView imageView = this.f31581a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
        }
        return imageView;
    }

    public final void setIvLike(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f31581a = imageView;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.f31582b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f31582b = imageView;
    }

    @NotNull
    public final DiamondLabelView getLlDiamondContainer() {
        DiamondLabelView diamondLabelView = this.f31583c;
        if (diamondLabelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDiamondContainer");
        }
        return diamondLabelView;
    }

    public final void setLlDiamondContainer(@NotNull DiamondLabelView diamondLabelView) {
        Intrinsics.checkParameterIsNotNull(diamondLabelView, "<set-?>");
        this.f31583c = diamondLabelView;
    }

    @NotNull
    public final TextView getTvLikeNum() {
        TextView textView = this.f31585e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        return textView;
    }

    public final void setTvLikeNum(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31585e = textView;
    }

    @NotNull
    public final TextView getTvVideoTitle() {
        TextView textView = this.f31586f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        return textView;
    }

    public final void setTvVideoTitle(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31586f = textView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f31584d = (ImageView) findViewById(R.id.iv_cover);
        View findViewById = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivAvatar)");
        this.f31582b = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tv_like_num)");
        this.f31585e = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.tvVideoTitle)");
        this.f31586f = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.iv_like)");
        this.f31581a = (ImageView) findViewById4;
        View findViewById5 = findViewById(R.id.llDiamondContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.llDiamondContainer)");
        this.f31583c = (DiamondLabelView) findViewById5;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        Ad2 ad2 = (Ad2) this.data;
        ImageLoaderUtils.m11497g(applicationContext, ad2 != null ? ad2.getCover() : null, this.f31584d);
        TextView textView = this.f31586f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        T t = this.data;
        if (t == 0) {
            Intrinsics.throwNpe();
        }
        textView.setText(((Ad2) t).getTitle());
    }
}
