package com.niming.weipa.p298ui.profile.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.focus_on.widget.BaseViewHolderViewHolder;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LongAdWaterFallItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/LongAdWaterFallItemView;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "itemView", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/VideoInfo2;", "getData", "()Lcom/niming/weipa/model/VideoInfo2;", "setData", "(Lcom/niming/weipa/model/VideoInfo2;)V", "update", "", "d", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LongAdWaterFallItemView extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public VideoInfo2 f31626a;
    @NotNull

    /* renamed from: b */
    private Context f31627b;

    /* compiled from: LongAdWaterFallItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.f$1 */
    /* loaded from: classes2.dex */
    static final class C61571 extends Lambda implements Function1<View, Unit> {
        C61571() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m7881a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7881a(@NotNull View it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            Context b = LongAdWaterFallItemView.this.m7882b();
            if (b != null) {
                Activity activity = (Activity) b;
                Ad2 ad2 = LongAdWaterFallItemView.this.m7886a().getAd2();
                Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad2");
                String link = ad2.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.ad2.link");
                ActivityJumpUtil.m6610a(activity, link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongAdWaterFallItemView(@NotNull Context context, @NotNull View itemView) {
        super(itemView);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
        this.f31627b = context;
        C6545i.m6557a(itemView, 0L, new C61571(), 1, null);
    }

    /* renamed from: a */
    public final void m7885a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f31627b = context;
    }

    @NotNull
    /* renamed from: b */
    public final Context m7882b() {
        return this.f31627b;
    }

    @NotNull
    /* renamed from: a */
    public final VideoInfo2 m7886a() {
        VideoInfo2 videoInfo2 = this.f31626a;
        if (videoInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return videoInfo2;
    }

    /* renamed from: a */
    public final void m7883a(@NotNull VideoInfo2 videoInfo2) {
        Intrinsics.checkParameterIsNotNull(videoInfo2, "<set-?>");
        this.f31626a = videoInfo2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel d) {
        Intrinsics.checkParameterIsNotNull(d, "d");
        VideoInfo2 videoInfo2 = d.getVideoInfo2();
        Intrinsics.checkExpressionValueIsNotNull(videoInfo2, "d.videoInfo2");
        this.f31626a = videoInfo2;
        VideoInfo2 videoInfo22 = this.f31626a;
        if (videoInfo22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (videoInfo22.isAd()) {
            Context context = this.f31627b;
            VideoInfo2 videoInfo23 = this.f31626a;
            if (videoInfo23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            Ad2 ad2 = videoInfo23.getAd2();
            Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad2");
            String cover = ad2.getCover();
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            ImageLoaderUtils.m11497g(context, cover, (ImageView) itemView.findViewById(C5205R.C5207id.iv_cover));
            View itemView2 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            TextView textView = (TextView) itemView2.findViewById(C5205R.C5207id.tvVideoTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvVideoTitle");
            VideoInfo2 videoInfo24 = this.f31626a;
            if (videoInfo24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            Ad2 ad22 = videoInfo24.getAd2();
            Intrinsics.checkExpressionValueIsNotNull(ad22, "data.ad2");
            textView.setText(ad22.getTitle());
        }
    }
}
