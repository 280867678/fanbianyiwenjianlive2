package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.utils.b;
import com.niming.weipa.utils.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ad3IndexTypeImageView2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad3IndexTypeImageView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "update", "", "t", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c extends d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public RecommendModel f8703a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Context f8704b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private View f8705c;

    /* compiled from: Ad3IndexTypeImageView2.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function1<ImageView, Unit> {
        a() {
            super(1);
        }

        public final void a(ImageView imageView) {
            List<Ad2> ad_3_data;
            Ad2 ad2;
            String link;
            String str;
            List<Ad2> ad_3_data2;
            Ad2 ad22;
            RecommendModel b2 = c.this.b();
            if (b2 != null && (ad_3_data = b2.getAd_3_data()) != null && (ad2 = ad_3_data.get(0)) != null && (link = ad2.getLink()) != null) {
                Context a2 = c.this.a();
                if (a2 != null) {
                    Activity activity = (Activity) a2;
                    RecommendModel b3 = c.this.b();
                    if (b3 == null || (ad_3_data2 = b3.getAd_3_data()) == null || (ad22 = ad_3_data2.get(0)) == null || (str = ad22.getPosition()) == null) {
                        str = "";
                    }
                    b.a(activity, link, false, false, str, 8, (Object) null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f8704b = context;
        this.f8705c = view;
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        i.a((ImageView) itemView.findViewById(R.id.iv_ad), 0L, new a(), 1, null);
    }

    @NotNull
    public final Context a() {
        return this.f8704b;
    }

    @NotNull
    public final RecommendModel b() {
        RecommendModel recommendModel = this.f8703a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    @NotNull
    public final View c() {
        return this.f8705c;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f8704b = context;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f8705c = view;
    }

    public final void a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f8703a = recommendModel;
    }

    public void a(@NotNull RecommendBinderModel t) {
        List<Ad2> ad_3_data;
        Ad2 ad2;
        List<Ad2> ad_3_data2;
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f8703a = recommendModel;
        RecommendModel recommendModel2 = this.f8703a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        String str = null;
        Integer valueOf = (recommendModel2 == null || (ad_3_data2 = recommendModel2.getAd_3_data()) == null) ? null : Integer.valueOf(ad_3_data2.size());
        if (valueOf == null) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            ImageView imageView = (ImageView) itemView.findViewById(R.id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.iv_ad");
            imageView.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            View itemView2 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            ImageView imageView2 = (ImageView) itemView2.findViewById(R.id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.iv_ad");
            imageView2.setVisibility(8);
        } else {
            Context context = this.f8704b;
            RecommendModel recommendModel3 = this.f8703a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (!(recommendModel3 == null || (ad_3_data = recommendModel3.getAd_3_data()) == null || (ad2 = ad_3_data.get(0)) == null)) {
                str = ad2.getCover();
            }
            View itemView3 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
            com.niming.weipa.c.a.e(context, str, (ImageView) itemView3.findViewById(R.id.iv_ad));
        }
    }
}
