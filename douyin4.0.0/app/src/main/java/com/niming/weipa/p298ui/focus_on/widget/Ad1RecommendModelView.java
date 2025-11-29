package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequests;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.p298ui.focus_on.adapter.BannerImageAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.ResizableImageView;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Ad1RecommendModelView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad1RecommendModelView;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initBanner", "", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initTopBg", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Ad1RecommendModelView extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30435a;
    @NotNull

    /* renamed from: b */
    private Context f30436b;
    @NotNull

    /* renamed from: c */
    private View f30437c;

    /* compiled from: Ad1RecommendModelView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/niming/weipa/widget/ResizableImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.a$1 */
    /* loaded from: classes2.dex */
    static final class C57341 extends Lambda implements Function1<ResizableImageView, Unit> {
        C57341() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ResizableImageView resizableImageView) {
            m9482a(resizableImageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9482a(ResizableImageView resizableImageView) {
            TabListModel tabListModel = Ad1RecommendModelView.this.m9491a().getTabListModel();
            Intrinsics.checkExpressionValueIsNotNull(tabListModel, "data.tabListModel");
            if (!TextUtils.isEmpty(tabListModel.getCover_link())) {
                Context b = Ad1RecommendModelView.this.m9485b();
                if (b != null) {
                    Activity activity = (Activity) b;
                    TabListModel tabListModel2 = Ad1RecommendModelView.this.m9491a().getTabListModel();
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "data.tabListModel");
                    String cover_link = tabListModel2.getCover_link();
                    Intrinsics.checkExpressionValueIsNotNull(cover_link, "data.tabListModel.cover_link");
                    ActivityJumpUtil.m6610a(activity, cover_link, false, false, 12, null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad1RecommendModelView(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30436b = context;
        this.f30437c = view;
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        C6545i.m6557a((ResizableImageView) itemView.findViewById(C5205R.C5207id.ivAdBg), 0L, new C57341(), 1, null);
    }

    /* renamed from: a */
    public final void m9490a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30436b = context;
    }

    /* renamed from: a */
    public final void m9489a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30437c = view;
    }

    @NotNull
    /* renamed from: b */
    public final Context m9485b() {
        return this.f30436b;
    }

    @NotNull
    /* renamed from: c */
    public final View m9484c() {
        return this.f30437c;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9491a() {
        RecommendModel recommendModel = this.f30435a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9487a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30435a = recommendModel;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        RecommendModel recommendModel = data.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "data.recommendModel");
        this.f30435a = recommendModel;
        RecommendModel recommendModel2 = this.f30435a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        List<Ad2> ad_1_data = recommendModel2.getAd_1_data();
        if (ad_1_data != null) {
            m9486a((List<? extends Ad2>) ad_1_data);
        }
        m9483d();
    }

    /* renamed from: d */
    private final void m9483d() {
        TabListModel tabListModel;
        TabListModel tabListModel2;
        RecommendModel recommendModel = this.f30435a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        String str = null;
        if ((recommendModel != null ? recommendModel.getTabListModel() : null) != null) {
            RecommendModel recommendModel2 = this.f30435a;
            if (recommendModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (TextUtils.isEmpty((recommendModel2 == null || (tabListModel2 = recommendModel2.getTabListModel()) == null) ? null : tabListModel2.getCover())) {
                ResizableImageView resizableImageView = (ResizableImageView) this.f30437c.findViewById(C5205R.C5207id.ivAdBg);
                Intrinsics.checkExpressionValueIsNotNull(resizableImageView, "view.ivAdBg");
                resizableImageView.setVisibility(8);
                View findViewById = this.f30437c.findViewById(C5205R.C5207id.viewBanner);
                Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.viewBanner");
                findViewById.setVisibility(0);
                RecommendModel recommendModel3 = this.f30435a;
                if (recommendModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                if (recommendModel3.getAd_1_data() != null) {
                    RecommendModel recommendModel4 = this.f30435a;
                    if (recommendModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("data");
                    }
                    if (recommendModel4.getAd_1_data().size() != 0) {
                        return;
                    }
                }
                View itemView = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
                ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                if (layoutParams != null) {
                    StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                    layoutParams2.height = 1;
                    layoutParams2.topMargin = 0;
                    layoutParams2.bottomMargin = 0;
                    View itemView2 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
                    itemView2.setLayoutParams(layoutParams2);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            }
            View findViewById2 = this.f30437c.findViewById(C5205R.C5207id.viewBanner);
            Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.viewBanner");
            findViewById2.setVisibility(8);
            ResizableImageView resizableImageView2 = (ResizableImageView) this.f30437c.findViewById(C5205R.C5207id.ivAdBg);
            Intrinsics.checkExpressionValueIsNotNull(resizableImageView2, "view.ivAdBg");
            resizableImageView2.setVisibility(0);
            GlideRequests c = GlideApp.m12024c(this.f30436b);
            RecommendModel recommendModel5 = this.f30435a;
            if (recommendModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (!(recommendModel5 == null || (tabListModel = recommendModel5.getTabListModel()) == null)) {
                str = tabListModel.getCover();
            }
            Intrinsics.checkExpressionValueIsNotNull(c.mo11805b(str).m28499a((ImageView) ((ResizableImageView) this.f30437c.findViewById(C5205R.C5207id.ivAdBg))), "GlideApp.with(context)\n …       .into(view.ivAdBg)");
        }
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    /* renamed from: a */
    private final void m9486a(List<? extends Ad2> list) {
        ArrayList a = CommonExt.m6539a(new String[0]);
        for (Ad2 ad2 : list) {
            String cover = ad2.getCover();
            if (cover != null) {
                a.add(cover);
            }
        }
        if (a.size() == 0) {
            Banner banner = (Banner) this.f30437c.findViewById(C5205R.C5207id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner, "view.banner");
            banner.setVisibility(8);
            View findViewById = this.f30437c.findViewById(C5205R.C5207id.viewBannerShow);
            Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.viewBannerShow");
            findViewById.setVisibility(8);
            TextView textView = (TextView) this.f30437c.findViewById(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "view.tvTitle");
            textView.setVisibility(8);
            return;
        }
        Banner banner2 = (Banner) this.f30437c.findViewById(C5205R.C5207id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner2, "view.banner");
        banner2.setVisibility(0);
        View findViewById2 = this.f30437c.findViewById(C5205R.C5207id.viewBannerShow);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.viewBannerShow");
        findViewById2.setVisibility(0);
        TextView textView2 = (TextView) this.f30437c.findViewById(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "view.tvTitle");
        textView2.setVisibility(0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BannerImageAdapter(a, 0.0f, 2, null);
        Banner banner3 = (Banner) this.f30437c.findViewById(C5205R.C5207id.banner);
        if (banner3 != null) {
            banner3.addOnPageChangeListener(new C5735a(list, objectRef));
            TextView textView3 = (TextView) this.f30437c.findViewById(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView3, "view.tvTitle");
            textView3.setText(((Ad2) list.get(0)).getTitle());
            Context context = this.f30436b;
            if (context != null) {
                banner3.addBannerLifecycleObserver((FragmentActivity) context);
                banner3.setIndicator(new CircleIndicator(this.f30436b));
                banner3.setAdapter((BannerImageAdapter) objectRef.element);
                banner3.setOnBannerListener(new C5736b(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    /* compiled from: Ad1RecommendModelView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/Ad1RecommendModelView$initBanner$2$1", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.a$a */
    /* loaded from: classes2.dex */
    public static final class C5735a implements OnPageChangeListener {

        /* renamed from: b */
        final /* synthetic */ List f30439b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30440c;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        C5735a(List list, Ref.ObjectRef objectRef) {
            this.f30439b = list;
            this.f30440c = objectRef;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView textView = (TextView) Ad1RecommendModelView.this.m9484c().findViewById(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "view.tvTitle");
            textView.setText(((Ad2) this.f30439b.get(i)).getTitle());
        }
    }

    /* compiled from: Ad1RecommendModelView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/Ad1RecommendModelView$initBanner$2$2", "Lcom/youth/banner/listener/OnBannerListener;", "", "OnBannerClick", "", "str", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.a$b */
    /* loaded from: classes2.dex */
    public static final class C5736b implements OnBannerListener<String> {

        /* renamed from: b */
        final /* synthetic */ List f30442b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30443c;

        C5736b(List list, Ref.ObjectRef objectRef) {
            this.f30442b = list;
            this.f30443c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            String link = ((Ad2) this.f30442b.get(i)).getLink();
            if (link != null) {
                Context b = Ad1RecommendModelView.this.m9485b();
                if (b != null) {
                    ActivityJumpUtil.m6610a((Activity) b, link, false, false, 8, null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }
    }
}
