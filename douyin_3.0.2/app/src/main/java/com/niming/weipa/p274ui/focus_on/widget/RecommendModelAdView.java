package com.niming.weipa.p274ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.lihang.ShadowLayout;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.BannerImageLoader;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.L;
import com.youth.banner.Banner;
import com.youth.banner.p311a.OnBannerListener;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendModelAdView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010\r\u001a\u00020\tH\u0014J\b\u0010\u000e\u001a\u00020\tH\u0014¨\u0006\u000f"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/RecommendModelAdView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initBanner", "", "arrayList", "Ljava/util/ArrayList;", "", "initView", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelAdView */
/* loaded from: classes2.dex */
public final class RecommendModelAdView extends BaseView<RecommendModel> {

    /* renamed from: a */
    private HashMap f27650a;

    /* renamed from: a */
    public View m8109a(int i) {
        if (this.f27650a == null) {
            this.f27650a = new HashMap();
        }
        View view = (View) this.f27650a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27650a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8110a() {
        HashMap hashMap = this.f27650a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_recommend_ad;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendModelAdView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ RecommendModel m8104b(RecommendModelAdView recommendModelAdView) {
        return (RecommendModel) recommendModelAdView.data;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        ArrayList<String> a = CommonExt.m6454a(new String[0]);
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        for (Ad2 item : ((RecommendModel) data).getAd_data()) {
            Intrinsics.checkExpressionValueIsNotNull(item, "item");
            a.add(item.getCover());
        }
        m8105a(a);
    }

    /* renamed from: a */
    private final void m8105a(ArrayList<String> arrayList) {
        if (arrayList.size() == 0) {
            ShadowLayout bannerContainer = (ShadowLayout) m8109a(C4800R.C4802id.bannerContainer);
            Intrinsics.checkExpressionValueIsNotNull(bannerContainer, "bannerContainer");
            bannerContainer.setVisibility(8);
            return;
        }
        ShadowLayout bannerContainer2 = (ShadowLayout) m8109a(C4800R.C4802id.bannerContainer);
        Intrinsics.checkExpressionValueIsNotNull(bannerContainer2, "bannerContainer");
        bannerContainer2.setVisibility(0);
        ((Banner) m8109a(C4800R.C4802id.banner)).m4089a(new BannerImageLoader());
        ((Banner) m8109a(C4800R.C4802id.banner)).m4090a(new C5064a());
        ((Banner) m8109a(C4800R.C4802id.banner)).m4079b(arrayList);
        ((Banner) m8109a(C4800R.C4802id.banner)).m4097a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendModelAdView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "position", "", "OnBannerClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.RecommendModelAdView$a */
    /* loaded from: classes2.dex */
    public static final class C5064a implements OnBannerListener {
        C5064a() {
        }

        @Override // com.youth.banner.p311a.OnBannerListener
        /* renamed from: a */
        public final void mo4049a(int i) {
            Context context = RecommendModelAdView.this.context;
            if (context != null) {
                RecommendModel data = RecommendModelAdView.m8104b(RecommendModelAdView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                Ad2 ad2 = data.getAd_data().get(i);
                Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad_data[position]");
                ActivityJumpUtil.m6492a((Activity) context, ad2.getLink(), false);
                L.m6387a("HomeAdapterHeaderView", "position = " + i);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }
}
