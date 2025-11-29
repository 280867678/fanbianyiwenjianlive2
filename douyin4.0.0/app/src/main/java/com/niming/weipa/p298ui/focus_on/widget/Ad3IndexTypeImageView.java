package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ad3IndexTypeImageView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad3IndexTypeImageView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.Ad3IndexTypeImageView */
/* loaded from: classes2.dex */
public final class Ad3IndexTypeImageView extends BaseView<RecommendModel> {

    /* renamed from: a */
    private HashMap f30307a;

    /* renamed from: a */
    public View m9704a(int i) {
        if (this.f30307a == null) {
            this.f30307a = new HashMap();
        }
        View view = (View) this.f30307a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30307a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9705a() {
        HashMap hashMap = this.f30307a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_index_type_image_ad;
    }

    /* compiled from: Ad3IndexTypeImageView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.Ad3IndexTypeImageView$a */
    /* loaded from: classes2.dex */
    static final class C5671a extends Lambda implements Function1<ImageView, Unit> {
        C5671a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9699a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9699a(ImageView imageView) {
            List<Ad2> ad_3_data;
            Ad2 ad2;
            String cover;
            RecommendModel a = Ad3IndexTypeImageView.m9703a(Ad3IndexTypeImageView.this);
            if (a != null && (ad_3_data = a.getAd_3_data()) != null && (ad2 = ad_3_data.get(0)) != null && (cover = ad2.getCover()) != null) {
                Context context = Ad3IndexTypeImageView.this.context;
                if (context != null) {
                    ActivityJumpUtil.m6610a((Activity) context, cover, false, false, 8, null);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad3IndexTypeImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public static final /* synthetic */ RecommendModel m9703a(Ad3IndexTypeImageView ad3IndexTypeImageView) {
        return (RecommendModel) ad3IndexTypeImageView.data;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            layoutParams2.m36549a(true);
            setLayoutParams(layoutParams2);
            C6545i.m6557a((ImageView) m9704a(C5205R.C5207id.iv_ad), 0L, new C5671a(), 1, null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        List<Ad2> ad_3_data;
        Ad2 ad2;
        List<Ad2> ad_3_data2;
        RecommendModel recommendModel = (RecommendModel) this.data;
        String str = null;
        Integer valueOf = (recommendModel == null || (ad_3_data2 = recommendModel.getAd_3_data()) == null) ? null : Integer.valueOf(ad_3_data2.size());
        if (valueOf == null) {
            ImageView iv_ad = (ImageView) m9704a(C5205R.C5207id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(iv_ad, "iv_ad");
            iv_ad.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            ImageView iv_ad2 = (ImageView) m9704a(C5205R.C5207id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(iv_ad2, "iv_ad");
            iv_ad2.setVisibility(8);
        } else {
            Context context = this.context;
            RecommendModel recommendModel2 = (RecommendModel) this.data;
            if (!(recommendModel2 == null || (ad_3_data = recommendModel2.getAd_3_data()) == null || (ad2 = ad_3_data.get(0)) == null)) {
                str = ad2.getCover();
            }
            ImageLoaderUtils.m11497g(context, str, (ImageView) m9704a(C5205R.C5207id.iv_ad));
        }
    }
}
