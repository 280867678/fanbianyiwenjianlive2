package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ad3IndexTypeImageView2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad3IndexTypeImageView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "update", "", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Ad3IndexTypeImageView2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30448a;
    @NotNull

    /* renamed from: b */
    private Context f30449b;
    @NotNull

    /* renamed from: c */
    private View f30450c;

    /* compiled from: Ad3IndexTypeImageView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.c$1 */
    /* loaded from: classes2.dex */
    static final class C57371 extends Lambda implements Function1<ImageView, Unit> {
        C57371() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9463a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9463a(ImageView imageView) {
            List<Ad2> ad_3_data;
            Ad2 ad2;
            String link;
            RecommendModel a = Ad3IndexTypeImageView2.this.m9470a();
            if (a != null && (ad_3_data = a.getAd_3_data()) != null && (ad2 = ad_3_data.get(0)) != null && (link = ad2.getLink()) != null) {
                Context b = Ad3IndexTypeImageView2.this.m9465b();
                if (b != null) {
                    ActivityJumpUtil.m6610a((Activity) b, link, false, false, 8, null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad3IndexTypeImageView2(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30449b = context;
        this.f30450c = view;
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        C6545i.m6557a((ImageView) itemView.findViewById(C5205R.C5207id.iv_ad), 0L, new C57371(), 1, null);
    }

    /* renamed from: a */
    public final void m9469a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30449b = context;
    }

    /* renamed from: a */
    public final void m9468a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30450c = view;
    }

    @NotNull
    /* renamed from: b */
    public final Context m9465b() {
        return this.f30449b;
    }

    @NotNull
    /* renamed from: c */
    public final View m9464c() {
        return this.f30450c;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9470a() {
        RecommendModel recommendModel = this.f30448a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9466a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30448a = recommendModel;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        List<Ad2> ad_3_data;
        Ad2 ad2;
        List<Ad2> ad_3_data2;
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f30448a = recommendModel;
        RecommendModel recommendModel2 = this.f30448a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        String str = null;
        Integer valueOf = (recommendModel2 == null || (ad_3_data2 = recommendModel2.getAd_3_data()) == null) ? null : Integer.valueOf(ad_3_data2.size());
        if (valueOf == null) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            ImageView imageView = (ImageView) itemView.findViewById(C5205R.C5207id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.iv_ad");
            imageView.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            View itemView2 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            ImageView imageView2 = (ImageView) itemView2.findViewById(C5205R.C5207id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.iv_ad");
            imageView2.setVisibility(8);
        } else {
            Context context = this.f30449b;
            RecommendModel recommendModel3 = this.f30448a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (!(recommendModel3 == null || (ad_3_data = recommendModel3.getAd_3_data()) == null || (ad2 = ad_3_data.get(0)) == null)) {
                str = ad2.getCover();
            }
            View itemView3 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
            ImageLoaderUtils.m11497g(context, str, (ImageView) itemView3.findViewById(C5205R.C5207id.iv_ad));
        }
    }
}
