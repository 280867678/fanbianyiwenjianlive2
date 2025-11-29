package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendedVideo3ChildView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0019H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/RecommendedVideo3ChildView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "getIvCover", "setIvCover", "ivLike", "tvLikeNum", "Landroid/widget/TextView;", "tvVideoTime", "tvVideoTitle", "viewInterval", "Landroid/view/View;", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendedVideo3ChildView */
/* loaded from: classes2.dex */
public final class RecommendedVideo3ChildView extends BaseAdapterView<VideoInfo2> {
    @NotNull

    /* renamed from: a */
    public ImageView f27677a;
    @NotNull

    /* renamed from: b */
    public ImageView f27678b;

    /* renamed from: c */
    private ImageView f27679c;

    /* renamed from: d */
    private TextView f27680d;

    /* renamed from: e */
    private TextView f27681e;

    /* renamed from: f */
    private TextView f27682f;

    /* renamed from: g */
    private View f27683g;

    /* renamed from: h */
    private HashMap f27684h;

    /* renamed from: a */
    public View m8065a(int i) {
        if (this.f27684h == null) {
            this.f27684h = new HashMap();
        }
        View view = (View) this.f27684h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27684h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8066a() {
        HashMap hashMap = this.f27684h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_long_video;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendedVideo3ChildView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final ImageView getIvCover() {
        ImageView imageView = this.f27677a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        return imageView;
    }

    public final void setIvCover(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f27677a = imageView;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.f27678b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f27678b = imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.iv_cover);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.iv_cover)");
        this.f27677a = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.ivAvatar)");
        this.f27678b = (ImageView) findViewById2;
        View findViewById3 = findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.tv_like_num)");
        this.f27680d = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.tvVideoTitle)");
        this.f27681e = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.tvVideoTime)");
        this.f27682f = (TextView) findViewById5;
        View findViewById6 = findViewById(R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "findViewById(R.id.iv_like)");
        this.f27679c = (ImageView) findViewById6;
        View findViewById7 = findViewById(R.id.viewInterval);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "findViewById(R.id.viewInterval)");
        this.f27683g = findViewById7;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        int i;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String cover = ((VideoInfo2) data).getCover();
        ImageView imageView = this.f27677a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        ImageLoaderUtils.m9143f(applicationContext, cover, imageView);
        TextView textView = this.f27680d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb = new StringBuilder();
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        int i2 = 0;
        if (((VideoInfo2) data2).getLike() < 0) {
            i = 0;
        } else {
            T data3 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            i = ((VideoInfo2) data3).getLike();
        }
        sb.append(String.valueOf(i));
        sb.append("");
        textView.setText(NumericFormatUtils.m6498a(sb.toString()));
        TextView textView2 = this.f27680d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb2 = new StringBuilder();
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        if (((VideoInfo2) data4).getLike() >= 0) {
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            i2 = ((VideoInfo2) data5).getLike();
        }
        sb2.append(String.valueOf(i2));
        sb2.append("");
        textView2.setText(NumericFormatUtils.m6498a(sb2.toString()));
        TextView textView3 = this.f27681e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        textView3.setText(((VideoInfo2) data6).getTitle());
        TextView textView4 = this.f27682f;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTime");
        }
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        textView4.setText(CommonUtil.m5598a(((VideoInfo2) data7).getDuration()));
        ImageView imageView2 = this.f27678b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        imageView2.setVisibility(8);
        View view = this.f27683g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewInterval");
        }
        view.setVisibility(8);
    }
}
