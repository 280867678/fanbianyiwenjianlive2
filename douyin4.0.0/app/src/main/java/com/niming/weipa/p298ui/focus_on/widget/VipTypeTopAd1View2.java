package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p298ui.focus_on.adapter.BannerImageAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipTypeTopAd1View2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initBanner", "", "adList", "", "Lcom/niming/weipa/model/Ad2;", "update", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.r  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class VipTypeTopAd1View2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30519a;
    @NotNull

    /* renamed from: b */
    private Context f30520b;
    @NotNull

    /* renamed from: c */
    private View f30521c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeTopAd1View2(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30520b = context;
        this.f30521c = view;
    }

    /* renamed from: a */
    public final void m9320a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30520b = context;
    }

    /* renamed from: a */
    public final void m9319a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30521c = view;
    }

    @NotNull
    /* renamed from: b */
    public final Context m9315b() {
        return this.f30520b;
    }

    @NotNull
    /* renamed from: c */
    public final View m9314c() {
        return this.f30521c;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9321a() {
        RecommendModel recommendModel = this.f30519a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9317a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30519a = recommendModel;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        List<Ad2> ad_4_data;
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f30519a = recommendModel;
        RecommendModel recommendModel2 = this.f30519a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2 != null && (ad_4_data = recommendModel2.getAd_4_data()) != null) {
            m9316a((List<? extends Ad2>) ad_4_data);
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    /* renamed from: a */
    private final void m9316a(List<? extends Ad2> list) {
        ArrayList a = CommonExt.m6539a(new String[0]);
        RecommendModel recommendModel = this.f30519a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        List<Ad2> ad_4_data = recommendModel != null ? recommendModel.getAd_4_data() : null;
        if (ad_4_data != null) {
            for (Ad2 item : ad_4_data) {
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                a.add(item.getCover());
            }
        }
        if (a.size() == 0) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            Banner banner = (Banner) itemView.findViewById(C5205R.C5207id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner, "itemView.banner");
            banner.setVisibility(8);
            return;
        }
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        Banner banner2 = (Banner) itemView2.findViewById(C5205R.C5207id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner2, "itemView.banner");
        banner2.setVisibility(0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BannerImageAdapter(a, 0.0f, 2, null);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        Banner banner3 = (Banner) itemView3.findViewById(C5205R.C5207id.banner);
        if (banner3 != null) {
            banner3.addOnPageChangeListener(new C5770a(list, objectRef));
            View itemView4 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
            TextView textView = (TextView) itemView4.findViewById(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTitle");
            textView.setText(((Ad2) list.get(0)).getTitle());
            Context context = this.f30520b;
            if (context != null) {
                banner3.addBannerLifecycleObserver((FragmentActivity) context);
                banner3.setIndicator(new CircleIndicator(this.f30520b));
                banner3.setAdapter((BannerImageAdapter) objectRef.element);
                banner3.setOnBannerListener(new C5771b(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    /* compiled from: VipTypeTopAd1View2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View2$initBanner$1$1", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.r$a */
    /* loaded from: classes2.dex */
    public static final class C5770a implements OnPageChangeListener {

        /* renamed from: b */
        final /* synthetic */ List f30523b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30524c;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        C5770a(List list, Ref.ObjectRef objectRef) {
            this.f30523b = list;
            this.f30524c = objectRef;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            View itemView = VipTypeTopAd1View2.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTitle");
            textView.setText(((Ad2) this.f30523b.get(i)).getTitle());
        }
    }

    /* compiled from: VipTypeTopAd1View2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View2$initBanner$1$2", "Lcom/youth/banner/listener/OnBannerListener;", "", "OnBannerClick", "", "str", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.r$b */
    /* loaded from: classes2.dex */
    public static final class C5771b implements OnBannerListener<String> {

        /* renamed from: b */
        final /* synthetic */ List f30526b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30527c;

        C5771b(List list, Ref.ObjectRef objectRef) {
            this.f30526b = list;
            this.f30527c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Context b = VipTypeTopAd1View2.this.m9315b();
            if (b != null) {
                Activity activity = (Activity) b;
                Ad2 ad2 = VipTypeTopAd1View2.this.m9321a().getAd_4_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad_4_data[position]");
                String link = ad2.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.ad_4_data[position].link");
                ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }
}
