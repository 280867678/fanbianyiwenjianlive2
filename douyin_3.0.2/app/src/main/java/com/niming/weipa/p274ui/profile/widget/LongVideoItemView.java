package com.niming.weipa.p274ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LongVideoItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020(H\u0014J\u0010\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020 H\u0016J\b\u0010+\u001a\u00020(H\u0014R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u001f\u001a\u00020 X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006,"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/widget/LongVideoItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isMyself", "", "()Z", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "ivLike", "getIvLike", "setIvLike", "tvLikeNum", "Landroid/widget/TextView;", "getTvLikeNum", "()Landroid/widget/TextView;", "setTvLikeNum", "(Landroid/widget/TextView;)V", "tvVideoTime", "getTvVideoTime", "setTvVideoTime", "tvVideoTitle", "getTvVideoTitle", "setTvVideoTitle", "viewInterval", "Landroid/view/View;", "getViewInterval", "()Landroid/view/View;", "setViewInterval", "(Landroid/view/View;)V", "getViewRes", "", "initView", "", "onClick", "v", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.LongVideoItemView */
/* loaded from: classes2.dex */
public final class LongVideoItemView extends BaseAdapterView<VideoInfo2> {
    @NotNull

    /* renamed from: a */
    public ImageView f28425a;
    @NotNull

    /* renamed from: b */
    public ImageView f28426b;
    @JvmPlatformAnnotations
    @Nullable

    /* renamed from: c */
    public ImageView f28427c;
    @NotNull

    /* renamed from: d */
    public TextView f28428d;
    @NotNull

    /* renamed from: e */
    public TextView f28429e;
    @NotNull

    /* renamed from: f */
    public TextView f28430f;
    @NotNull

    /* renamed from: g */
    public View f28431g;

    /* renamed from: h */
    private HashMap f28432h;

    /* renamed from: a */
    public View m7164a(int i) {
        if (this.f28432h == null) {
            this.f28432h = new HashMap();
        }
        View view = (View) this.f28432h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28432h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7165a() {
        HashMap hashMap = this.f28432h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_long_video;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    public LongVideoItemView(@Nullable Context context) {
        super(context);
    }

    /* renamed from: b */
    public static final /* synthetic */ VideoInfo2 m7159b(LongVideoItemView longVideoItemView) {
        return (VideoInfo2) longVideoItemView.data;
    }

    @NotNull
    public final ImageView getIvLike() {
        ImageView imageView = this.f28425a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
        }
        return imageView;
    }

    public final void setIvLike(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28425a = imageView;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.f28426b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28426b = imageView;
    }

    @NotNull
    public final TextView getTvLikeNum() {
        TextView textView = this.f28428d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        return textView;
    }

    public final void setTvLikeNum(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28428d = textView;
    }

    @NotNull
    public final TextView getTvVideoTitle() {
        TextView textView = this.f28429e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        return textView;
    }

    public final void setTvVideoTitle(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28429e = textView;
    }

    @NotNull
    public final TextView getTvVideoTime() {
        TextView textView = this.f28430f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTime");
        }
        return textView;
    }

    public final void setTvVideoTime(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28430f = textView;
    }

    @NotNull
    public final View getViewInterval() {
        View view = this.f28431g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewInterval");
        }
        return view;
    }

    public final void setViewInterval(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f28431g = view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28427c = (ImageView) findViewById(R.id.iv_cover);
        View findViewById = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivAvatar)");
        this.f28426b = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tv_like_num)");
        this.f28428d = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.tvVideoTitle)");
        this.f28429e = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.tvVideoTime)");
        this.f28430f = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.iv_like)");
        this.f28425a = (ImageView) findViewById5;
        View findViewById6 = findViewById(R.id.viewInterval);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "findViewById(R.id.viewInterval)");
        this.f28431g = findViewById6;
        ImageView imageView = this.f28426b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        imageView.setOnClickListener(new View$OnClickListenerC5279a());
    }

    /* compiled from: LongVideoItemView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.LongVideoItemView$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5279a implements View.OnClickListener {
        View$OnClickListenerC5279a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FireBaseUtil.m6407a().m6404a("点击 长视频头像 进入个人界面");
            PersonalHomePageActivity.m7324a(LongVideoItemView.this.context, LongVideoItemView.m7159b(LongVideoItemView.this));
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        int i;
        int i2;
        VideoInfo2.UserBean user;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        VideoInfo2 videoInfo2 = (VideoInfo2) this.data;
        String str = null;
        ImageLoaderUtils.m9150b(applicationContext, videoInfo2 != null ? videoInfo2.getCover() : null, this.f28427c, ConvertUtils.m26054a(6.0f));
        TextView textView = this.f28428d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb = new StringBuilder();
        T t = this.data;
        if (t == 0) {
            Intrinsics.throwNpe();
        }
        if (((VideoInfo2) t).getLike() < 0) {
            i = 0;
        } else {
            T t2 = this.data;
            if (t2 == 0) {
                Intrinsics.throwNpe();
            }
            i = ((VideoInfo2) t2).getLike();
        }
        sb.append(String.valueOf(i));
        sb.append("");
        textView.setText(NumericFormatUtils.m6498a(sb.toString()));
        TextView textView2 = this.f28428d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb2 = new StringBuilder();
        T t3 = this.data;
        if (t3 == 0) {
            Intrinsics.throwNpe();
        }
        if (((VideoInfo2) t3).getLike() < 0) {
            i2 = 0;
        } else {
            T t4 = this.data;
            if (t4 == 0) {
                Intrinsics.throwNpe();
            }
            i2 = ((VideoInfo2) t4).getLike();
        }
        sb2.append(String.valueOf(i2));
        sb2.append("");
        textView2.setText(NumericFormatUtils.m6498a(sb2.toString()));
        TextView textView3 = this.f28429e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        T t5 = this.data;
        if (t5 == 0) {
            Intrinsics.throwNpe();
        }
        textView3.setText(((VideoInfo2) t5).getTitle());
        TextView textView4 = this.f28430f;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTime");
        }
        T t6 = this.data;
        if (t6 == 0) {
            Intrinsics.throwNpe();
        }
        textView4.setText(CommonUtil.m5598a(((VideoInfo2) t6).getDuration()));
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((VideoInfo2) data).isHiddenAvatar()) {
            ImageView imageView = this.f28426b;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            imageView.setVisibility(8);
            View view = this.f28431g;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewInterval");
            }
            view.setVisibility(8);
            return;
        }
        Context context2 = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        Context applicationContext2 = context2.getApplicationContext();
        VideoInfo2 videoInfo22 = (VideoInfo2) this.data;
        if (!(videoInfo22 == null || (user = videoInfo22.getUser()) == null)) {
            str = user.getAvatar();
        }
        ImageView imageView2 = this.f28426b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        ImageLoaderUtils.m9144e(applicationContext2, str, imageView2);
        ImageView imageView3 = this.f28426b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        imageView3.setVisibility(0);
        View view2 = this.f28431g;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewInterval");
        }
        view2.setVisibility(0);
    }

    /* renamed from: b */
    private final boolean m7160b() {
        T t = this.data;
        if (t == 0) {
            Intrinsics.throwNpe();
        }
        VideoInfo2.UserBean user = ((VideoInfo2) t).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data!!.user");
        return Intrinsics.areEqual(user.getCode(), CommonExt.m6452b().getCode());
    }
}
