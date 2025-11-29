package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p298ui.focus_on.adapter.BannerImageAdapter;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010\r\u001a\u00020\tH\u0014J\b\u0010\u000e\u001a\u00020\tH\u0014¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initBanner", "", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initView", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeTopAd1View */
/* loaded from: classes2.dex */
public final class VipTypeTopAd1View extends BaseView<RecommendModel> {

    /* renamed from: a */
    private HashMap f30416a;

    /* renamed from: a */
    public View m9516a(int i) {
        if (this.f30416a == null) {
            this.f30416a = new HashMap();
        }
        View view = (View) this.f30416a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30416a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9517a() {
        HashMap hashMap = this.f30416a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_vip_type_top_ad;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeTopAd1View(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m9511b(VipTypeTopAd1View vipTypeTopAd1View) {
        return (RecommendModel) vipTypeTopAd1View.data;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        List<Ad2> ad_4_data;
        RecommendModel recommendModel = (RecommendModel) this.data;
        if (recommendModel != null && (ad_4_data = recommendModel.getAd_4_data()) != null) {
            m9512a(ad_4_data);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    /* renamed from: a */
    private final void m9512a(List<? extends Ad2> list) {
        ArrayList a = CommonExt.m6539a(new String[0]);
        RecommendModel recommendModel = (RecommendModel) this.data;
        List<Ad2> ad_4_data = recommendModel != null ? recommendModel.getAd_4_data() : null;
        if (ad_4_data != null) {
            for (Ad2 item : ad_4_data) {
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                a.add(item.getCover());
            }
        }
        if (a.size() == 0) {
            Banner banner = (Banner) m9516a(C5205R.C5207id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
            banner.setVisibility(8);
            return;
        }
        Banner banner2 = (Banner) m9516a(C5205R.C5207id.banner);
        Intrinsics.checkExpressionValueIsNotNull(banner2, "banner");
        banner2.setVisibility(0);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BannerImageAdapter(a, 0.0f, 2, null);
        Banner banner3 = (Banner) m9516a(C5205R.C5207id.banner);
        if (banner3 != null) {
            banner3.addOnPageChangeListener(new C5725a(list, objectRef));
            TextView tvTitle = (TextView) m9516a(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) list.get(0)).getTitle());
            Context context = this.context;
            if (context != null) {
                banner3.addBannerLifecycleObserver((FragmentActivity) context);
                banner3.setIndicator(new CircleIndicator(this.context));
                banner3.setAdapter((BannerImageAdapter) objectRef.element);
                banner3.setOnBannerListener(new C5726b(list, objectRef));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    /* compiled from: VipTypeTopAd1View.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View$initBanner$1$1", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeTopAd1View$a */
    /* loaded from: classes2.dex */
    public static final class C5725a implements OnPageChangeListener {

        /* renamed from: b */
        final /* synthetic */ List f30418b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30419c;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        C5725a(List list, Ref.ObjectRef objectRef) {
            this.f30418b = list;
            this.f30419c = objectRef;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView tvTitle = (TextView) VipTypeTopAd1View.this.m9516a(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setText(((Ad2) this.f30418b.get(i)).getTitle());
        }
    }

    /* compiled from: VipTypeTopAd1View.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/VipTypeTopAd1View$initBanner$1$2", "Lcom/youth/banner/listener/OnBannerListener;", "", "OnBannerClick", "", "str", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeTopAd1View$b */
    /* loaded from: classes2.dex */
    public static final class C5726b implements OnBannerListener<String> {

        /* renamed from: b */
        final /* synthetic */ List f30421b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f30422c;

        C5726b(List list, Ref.ObjectRef objectRef) {
            this.f30421b = list;
            this.f30422c = objectRef;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Context context = VipTypeTopAd1View.this.context;
            if (context != null) {
                Activity activity = (Activity) context;
                RecommendModel data = VipTypeTopAd1View.m9511b(VipTypeTopAd1View.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                Ad2 ad2 = data.getAd_4_data().get(i);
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
