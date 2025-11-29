package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.ui.focus_on.adapter.c;
import com.niming.weipa.utils.j;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipTypeTopAd1View.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010\r\u001a\u00020\tH\u0014J\b\u0010\u000e\u001a\u00020\tH\u0014¨\u0006\u000f"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initBanner", "", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initView", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VipTypeTopAd1View extends BaseView<RecommendModel> {
    private HashMap o0;

    /* compiled from: VipTypeTopAd1View.kt */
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
            TextView tvTitle = (TextView) VipTypeTopAd1View.this.a(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) this.p0.get(i)).getTitle());
        }
    }

    /* compiled from: VipTypeTopAd1View.kt */
    /* loaded from: classes2.dex */
    public static final class b implements OnBannerListener<String> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f8685b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8686c;

        b(List list, Ref.ObjectRef objectRef) {
            this.f8685b = list;
            this.f8686c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Context context = ((BaseView) VipTypeTopAd1View.this).context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = VipTypeTopAd1View.b(VipTypeTopAd1View.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                Ad2 ad2 = data.getAd_4_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad_4_data[position]");
                String link = ad2.getLink();
                Intrinsics.checkExpressionValueIsNotNull(link, "data.ad_4_data[position].link");
                RecommendModel data2 = VipTypeTopAd1View.b(VipTypeTopAd1View.this);
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                Ad2 ad22 = data2.getAd_4_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(ad22, "data.ad_4_data[position]");
                com.niming.weipa.utils.b.a(activity, link, false, false, ad22.getPosition(), 8, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeTopAd1View(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ RecommendModel b(VipTypeTopAd1View vipTypeTopAd1View) {
        return (RecommendModel) vipTypeTopAd1View.data;
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_vip_type_top_ad;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        List<Ad2> ad_4_data;
        RecommendModel recommendModel = (RecommendModel) this.data;
        if (recommendModel != null && (ad_4_data = recommendModel.getAd_4_data()) != null) {
            a(ad_4_data);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    private final void a(List<? extends Ad2> list) {
        ArrayList a2 = j.a(new String[0]);
        RecommendModel recommendModel = (RecommendModel) this.data;
        List<Ad2> ad_4_data = recommendModel != null ? recommendModel.getAd_4_data() : null;
        if (ad_4_data != null) {
            for (Ad2 item : ad_4_data) {
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                a2.add(item.getCover());
            }
        }
        if (a2.size() == 0) {
            Banner banner = (Banner) a(R.id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
            banner.setVisibility(8);
            return;
        }
        Banner banner2 = (Banner) a(R.id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner2, "banner");
        banner2.setVisibility(0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new c(a2, 0.0f, 2, null);
        Banner banner3 = (Banner) a(R.id.banner);
        if (banner3 != null) {
            banner3.addOnPageChangeListener(new a(list, objectRef));
            TextView tvTitle = (TextView) a(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) list.get(0)).getTitle());
            Context context = this.context;
            if (context != null) {
                banner3.addBannerLifecycleObserver((FragmentActivity) context);
                banner3.setIndicator(new CircleIndicator(this.context));
                banner3.setAdapter((c) objectRef.element);
                banner3.setOnBannerListener(new b(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }
}
