package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.ui.focus_on.adapter.c;
import com.niming.weipa.utils.j;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initBanner", "", "adList", "", "Lcom/niming/weipa/model/Ad2;", "update", "t", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class r extends d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public RecommendModel f8742a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Context f8743b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private View f8744c;

    /* compiled from: VipTypeTopAd1View2.kt */
    /* loaded from: classes2.dex */
    public static final class a implements OnPageChangeListener {
        final /* synthetic */ List p0;
        final /* synthetic */ Ref.ObjectRef q0;

        a(List list, Ref.ObjectRef objectRef) {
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
            View itemView = r.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTitle");
            textView.setText(((Ad2) this.p0.get(i)).getTitle());
        }
    }

    /* compiled from: VipTypeTopAd1View2.kt */
    /* loaded from: classes2.dex */
    public static final class b implements OnBannerListener<String> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f8746b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8747c;

        b(List list, Ref.ObjectRef objectRef) {
            this.f8746b = list;
            this.f8747c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Context a2 = r.this.a();
            if (a2 != null) {
                Activity activity = (Activity) a2;
                Ad2 ad2 = r.this.b().getAd_4_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad_4_data[position]");
                String link = ad2.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.ad_4_data[position].link");
                Ad2 ad22 = r.this.b().getAd_4_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(ad22, "data.ad_4_data[position]");
                com.niming.weipa.utils.b.a(activity, link, false, false, ad22.getPosition(), 8, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f8743b = context;
        this.f8744c = view;
    }

    @NotNull
    public final Context a() {
        return this.f8743b;
    }

    @NotNull
    public final RecommendModel b() {
        RecommendModel recommendModel = this.f8742a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    @NotNull
    public final View c() {
        return this.f8744c;
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f8743b = context;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f8744c = view;
    }

    public final void a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f8742a = recommendModel;
    }

    public void a(@NotNull RecommendBinderModel t) {
        List<Ad2> ad_4_data;
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f8742a = recommendModel;
        RecommendModel recommendModel2 = this.f8742a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2 != null && (ad_4_data = recommendModel2.getAd_4_data()) != null) {
            a((List<? extends Ad2>) ad_4_data);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    private final void a(List<? extends Ad2> list) {
        ArrayList a2 = j.a(new String[0]);
        RecommendModel recommendModel = this.f8742a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        List<Ad2> ad_4_data = recommendModel != null ? recommendModel.getAd_4_data() : null;
        if (ad_4_data != null) {
            for (Ad2 item : ad_4_data) {
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                a2.add(item.getCover());
            }
        }
        if (a2.size() == 0) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            Banner banner = (Banner) itemView.findViewById(R.id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner, "itemView.banner");
            banner.setVisibility(8);
            return;
        }
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        Banner banner2 = (Banner) itemView2.findViewById(R.id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner2, "itemView.banner");
        banner2.setVisibility(0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new c(a2, 0.0f, 2, null);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        Banner banner3 = (Banner) itemView3.findViewById(R.id.banner);
        if (banner3 != null) {
            banner3.addOnPageChangeListener(new a(list, objectRef));
            View itemView4 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
            TextView textView = (TextView) itemView4.findViewById(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTitle");
            textView.setText(((Ad2) list.get(0)).getTitle());
            Context context = this.f8743b;
            if (context != null) {
                banner3.addBannerLifecycleObserver((FragmentActivity) context);
                banner3.setIndicator(new CircleIndicator(this.f8743b));
                banner3.setAdapter((c) objectRef.element);
                banner3.setOnBannerListener(new b(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }
}
