package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.focus_on.widget.d;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.i;
import com.niming.weipa.widget.DiamondLabelView;
import com.shuyu.gsyvideoplayer.k.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LongVideoWaterFallItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/LongVideoWaterFallItemView;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "itemView", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/VideoInfo2;", "getData", "()Lcom/niming/weipa/model/VideoInfo2;", "setData", "(Lcom/niming/weipa/model/VideoInfo2;)V", "update", "", "d", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class g extends d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public VideoInfo2 f9036a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Context f9037b;

    /* compiled from: LongVideoWaterFallItemView.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function1<View, Unit> {
        a() {
            super(1);
        }

        public final void a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            VideoDetailActivity.a.a(VideoDetailActivity.C0, g.this.a(), g.this.b(), 0, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull Context context, @NotNull View itemView) {
        super(itemView);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        this.f9037b = context;
        i.a(itemView, 0L, new a(), 1, null);
    }

    @NotNull
    public final Context a() {
        return this.f9037b;
    }

    @NotNull
    public final VideoInfo2 b() {
        VideoInfo2 videoInfo2 = this.f9036a;
        if (videoInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return videoInfo2;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f9037b = context;
    }

    public final void a(@NotNull VideoInfo2 videoInfo2) {
        Intrinsics.checkParameterIsNotNull(videoInfo2, "<set-?>");
        this.f9036a = videoInfo2;
    }

    public void a(@NotNull RecommendBinderModel d2) {
        int i;
        int i2;
        VideoInfo2.UserBean user;
        Intrinsics.checkParameterIsNotNull(d2, "d");
        VideoInfo2 videoInfo2 = d2.getVideoInfo2();
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "d.videoInfo2");
        this.f9036a = videoInfo2;
        Context applicationContext = this.f9037b.getApplicationContext();
        VideoInfo2 videoInfo22 = this.f9036a;
        if (videoInfo22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        String str = null;
        String cover = videoInfo22 != null ? videoInfo22.getCover() : null;
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        com.niming.weipa.c.a.e(applicationContext, cover, (ImageView) itemView.findViewById(R.id.iv_cover));
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        TextView textView = (TextView) itemView2.findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tv_like_num");
        StringBuilder sb = new StringBuilder();
        VideoInfo2 videoInfo23 = this.f9036a;
        if (videoInfo23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo23 == null) {
            Intrinsics.throwNpe();
        }
        boolean z = false;
        if (videoInfo23.getHot() < 0) {
            i = 0;
        } else {
            VideoInfo2 videoInfo24 = this.f9036a;
            if (videoInfo24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (videoInfo24 == null) {
                Intrinsics.throwNpe();
            }
            i = videoInfo24.getHot();
        }
        sb.append(String.valueOf(i));
        sb.append("");
        textView.setText(NumericFormatUtils.a(sb.toString()));
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        TextView textView2 = (TextView) itemView3.findViewById(R.id.tv_play_num);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tv_play_num");
        StringBuilder sb2 = new StringBuilder();
        VideoInfo2 videoInfo25 = this.f9036a;
        if (videoInfo25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo25 == null) {
            Intrinsics.throwNpe();
        }
        if (videoInfo25.getPlay() < 0) {
            i2 = 0;
        } else {
            VideoInfo2 videoInfo26 = this.f9036a;
            if (videoInfo26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (videoInfo26 == null) {
                Intrinsics.throwNpe();
            }
            i2 = videoInfo26.getPlay();
        }
        sb2.append(String.valueOf(i2));
        sb2.append("");
        textView2.setText(NumericFormatUtils.a(sb2.toString()));
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        TextView textView3 = (TextView) itemView4.findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tvVideoTitle");
        VideoInfo2 videoInfo27 = this.f9036a;
        if (videoInfo27 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo27 == null) {
            Intrinsics.throwNpe();
        }
        textView3.setText(videoInfo27.getTitle());
        View itemView5 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
        TextView textView4 = (TextView) itemView5.findViewById(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(textView4, "itemView.tvVideoTime");
        VideoInfo2 videoInfo28 = this.f9036a;
        if (videoInfo28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo28 == null) {
            Intrinsics.throwNpe();
        }
        textView4.setText(b.a(videoInfo28.getDuration()));
        VideoInfo2 videoInfo29 = this.f9036a;
        if (videoInfo29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo29.isHiddenAvatar()) {
            View itemView6 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView6, "itemView");
            ImageView imageView = (ImageView) itemView6.findViewById(R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivAvatar");
            imageView.setVisibility(8);
            View itemView7 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView7, "itemView");
            View findViewById = itemView7.findViewById(R.id.viewInterval);
            Intrinsics.checkExpressionValueIsNotNull(findViewById, "itemView.viewInterval");
            findViewById.setVisibility(8);
        } else {
            Context applicationContext2 = this.f9037b.getApplicationContext();
            VideoInfo2 videoInfo210 = this.f9036a;
            if (videoInfo210 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (!(videoInfo210 == null || (user = videoInfo210.getUser()) == null)) {
                str = user.getAvatar();
            }
            View itemView8 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
            com.niming.weipa.c.a.a(applicationContext2, str, (ImageView) itemView8.findViewById(R.id.ivAvatar));
            View itemView9 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView9, "itemView");
            ImageView imageView2 = (ImageView) itemView9.findViewById(R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.ivAvatar");
            imageView2.setVisibility(0);
            View itemView10 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView10, "itemView");
            View findViewById2 = itemView10.findViewById(R.id.viewInterval);
            Intrinsics.checkExpressionValueIsNotNull(findViewById2, "itemView.viewInterval");
            findViewById2.setVisibility(0);
        }
        View itemView11 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView11, "itemView");
        DiamondLabelView diamondLabelView = (DiamondLabelView) itemView11.findViewById(R.id.llDiamondContainer);
        VideoInfo2 videoInfo211 = this.f9036a;
        if (videoInfo211 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        int coins = videoInfo211.getCoins();
        VideoInfo2 videoInfo212 = this.f9036a;
        if (videoInfo212 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo212.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.a(coins, z);
        VideoInfo2 videoInfo213 = this.f9036a;
        if (videoInfo213 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo213.getUser() != null) {
            VideoInfo2 videoInfo214 = this.f9036a;
            if (videoInfo214 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            VideoInfo2.UserBean user2 = videoInfo214.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            if (!TextUtils.isEmpty(user2.getNick())) {
                View itemView12 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView12, "itemView");
                TextView textView5 = (TextView) itemView12.findViewById(R.id.tvNickname);
                Intrinsics.checkExpressionValueIsNotNull(textView5, "itemView.tvNickname");
                VideoInfo2 videoInfo215 = this.f9036a;
                if (videoInfo215 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                VideoInfo2.UserBean user3 = videoInfo215.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user3, "data.user");
                textView5.setText(user3.getNick());
                return;
            }
        }
        View itemView13 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView13, "itemView");
        TextView textView6 = (TextView) itemView13.findViewById(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(textView6, "itemView.tvNickname");
        textView6.setText("");
    }
}
