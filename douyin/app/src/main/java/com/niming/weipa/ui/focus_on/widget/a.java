package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.framework.image.d;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.utils.i;
import com.niming.weipa.utils.j;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad1RecommendModelView;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initBanner", "", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initTopBg", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public RecommendModel f8693a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Context f8694b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private View f8695c;

    /* compiled from: Ad1RecommendModelView.kt */
    /* renamed from: com.niming.weipa.ui.focus_on.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static final class C0310a extends Lambda implements Function1<ResizableImageView, Unit> {
        C0310a() {
            super(1);
        }

        public final void a(ResizableImageView resizableImageView) {
            TabListModel tabListModel = a.this.b().getTabListModel();
            Intrinsics.checkExpressionValueIsNotNull(tabListModel, "data.tabListModel");
            if (!TextUtils.isEmpty(tabListModel.getCover_link())) {
                Context a2 = a.this.a();
                if (a2 != null) {
                    Activity activity = (Activity) a2;
                    TabListModel tabListModel2 = a.this.b().getTabListModel();
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "data.tabListModel");
                    String cover_link = tabListModel2.getCover_link();
                    Intrinsics.checkExpressionValueIsNotNull(cover_link, "data.tabListModel.cover_link");
                    TabListModel tabListModel3 = a.this.b().getTabListModel();
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "data.tabListModel");
                    com.niming.weipa.utils.b.a(activity, cover_link, false, false, tabListModel3.getPosition(), 12, (Object) null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ResizableImageView resizableImageView) {
            a(resizableImageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: Ad1RecommendModelView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements OnPageChangeListener {
        final /* synthetic */ List p0;
        final /* synthetic */ Ref.ObjectRef q0;

        b(List list, Ref.ObjectRef objectRef) {
            this.p0 = list;
            this.q0 = objectRef;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView textView = (TextView) a.this.c().findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "view.tvTitle");
            textView.setText(((Ad2) this.p0.get(i)).getTitle());
        }
    }

    /* compiled from: Ad1RecommendModelView.kt */
    /* loaded from: classes2.dex */
    public static final class c implements OnBannerListener<String> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f8697b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8698c;

        c(List list, Ref.ObjectRef objectRef) {
            this.f8697b = list;
            this.f8698c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            String str2;
            String link = ((Ad2) this.f8697b.get(i)).getLink();
            if (link != null) {
                Context a2 = a.this.a();
                if (a2 != null) {
                    Activity activity = (Activity) a2;
                    Ad2 ad2 = (Ad2) this.f8697b.get(i);
                    if (ad2 == null || (str2 = ad2.getPosition()) == null) {
                        str2 = "";
                    }
                    com.niming.weipa.utils.b.a(activity, link, false, false, str2, 8, (Object) null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f8694b = context;
        this.f8695c = view;
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        i.a((ResizableImageView) itemView.findViewById(R.id.ivAdBg), 0L, new C0310a(), 1, null);
    }

    private final void d() {
        TabListModel tabListModel;
        TabListModel tabListModel2;
        RecommendModel recommendModel = this.f8693a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        String str = null;
        if ((recommendModel != null ? recommendModel.getTabListModel() : null) != null) {
            RecommendModel recommendModel2 = this.f8693a;
            if (recommendModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (TextUtils.isEmpty((recommendModel2 == null || (tabListModel2 = recommendModel2.getTabListModel()) == null) ? null : tabListModel2.getCover())) {
                ResizableImageView resizableImageView = (ResizableImageView) this.f8695c.findViewById(R.id.ivAdBg);
                Intrinsics.checkExpressionValueIsNotNull(resizableImageView, "view.ivAdBg");
                resizableImageView.setVisibility(8);
                View findViewById = this.f8695c.findViewById(R.id.viewBanner);
                Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.viewBanner");
                findViewById.setVisibility(0);
                RecommendModel recommendModel3 = this.f8693a;
                if (recommendModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                if (recommendModel3.getAd_1_data() != null) {
                    RecommendModel recommendModel4 = this.f8693a;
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
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = 1;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
                    View itemView2 = this.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
                    itemView2.setLayoutParams(layoutParams2);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            }
            View findViewById2 = this.f8695c.findViewById(R.id.viewBanner);
            Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.viewBanner");
            findViewById2.setVisibility(8);
            ResizableImageView resizableImageView2 = (ResizableImageView) this.f8695c.findViewById(R.id.ivAdBg);
            Intrinsics.checkExpressionValueIsNotNull(resizableImageView2, "view.ivAdBg");
            resizableImageView2.setVisibility(0);
            d c2 = com.niming.framework.image.a.c(this.f8694b);
            RecommendModel recommendModel5 = this.f8693a;
            if (recommendModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (!(recommendModel5 == null || (tabListModel = recommendModel5.getTabListModel()) == null)) {
                str = tabListModel.getCover();
            }
            Intrinsics.checkExpressionValueIsNotNull(c2.a(str).a((ImageView) ((ResizableImageView) this.f8695c.findViewById(R.id.ivAdBg))), "GlideApp.with(context)\n …       .into(view.ivAdBg)");
        }
    }

    @NotNull
    public final Context a() {
        return this.f8694b;
    }

    @NotNull
    public final RecommendModel b() {
        RecommendModel recommendModel = this.f8693a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    @NotNull
    public final View c() {
        return this.f8695c;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f8694b = context;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f8695c = view;
    }

    public final void a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f8693a = recommendModel;
    }

    public void a(@NotNull RecommendBinderModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        RecommendModel recommendModel = data.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "data.recommendModel");
        this.f8693a = recommendModel;
        RecommendModel recommendModel2 = this.f8693a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        List<Ad2> ad_1_data = recommendModel2.getAd_1_data();
        if (ad_1_data != null) {
            a((List<? extends Ad2>) ad_1_data);
        }
        d();
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    private final void a(List<? extends Ad2> list) {
        ArrayList a2 = j.a(new String[0]);
        for (Ad2 ad2 : list) {
            String cover = ad2.getCover();
            if (cover != null) {
                a2.add(cover);
            }
        }
        if (a2.size() == 0) {
            Banner banner = (Banner) this.f8695c.findViewById(R.id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner, "view.banner");
            banner.setVisibility(8);
            View findViewById = this.f8695c.findViewById(R.id.viewBannerShow);
            Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.viewBannerShow");
            findViewById.setVisibility(8);
            TextView textView = (TextView) this.f8695c.findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "view.tvTitle");
            textView.setVisibility(8);
            return;
        }
        Banner banner2 = (Banner) this.f8695c.findViewById(R.id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner2, "view.banner");
        banner2.setVisibility(0);
        View findViewById2 = this.f8695c.findViewById(R.id.viewBannerShow);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.viewBannerShow");
        findViewById2.setVisibility(0);
        TextView textView2 = (TextView) this.f8695c.findViewById(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView2, "view.tvTitle");
        textView2.setVisibility(0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new com.niming.weipa.ui.focus_on.adapter.c(a2, 0.0f, 2, null);
        Banner banner3 = (Banner) this.f8695c.findViewById(R.id.banner);
        if (banner3 != null) {
            banner3.addOnPageChangeListener(new b(list, objectRef));
            TextView textView3 = (TextView) this.f8695c.findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView3, "view.tvTitle");
            textView3.setText(((Ad2) list.get(0)).getTitle());
            Context context = this.f8694b;
            if (context != null) {
                banner3.addBannerLifecycleObserver((FragmentActivity) context);
                banner3.setIndicator(new CircleIndicator(this.f8694b));
                banner3.setAdapter((com.niming.weipa.ui.focus_on.adapter.c) objectRef.element);
                banner3.setOnBannerListener(new c(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }
}
