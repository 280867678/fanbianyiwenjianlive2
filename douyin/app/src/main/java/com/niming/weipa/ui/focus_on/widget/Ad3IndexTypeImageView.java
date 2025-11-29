package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.utils.b;
import com.niming.weipa.utils.i;
import com.wechat.zeroone_twenty_five_0125.R;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad3IndexTypeImageView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RecommendModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class Ad3IndexTypeImageView extends BaseView<RecommendModel> {
    private HashMap o0;

    /* compiled from: Ad3IndexTypeImageView.kt */
    /* loaded from: classes2.dex */
    static final class a extends Lambda implements Function1<ImageView, Unit> {
        a() {
            super(1);
        }

        public final void a(ImageView imageView) {
            List<Ad2> ad_3_data;
            Ad2 ad2;
            String cover;
            String str;
            List<Ad2> ad_3_data2;
            Ad2 ad22;
            RecommendModel b2 = Ad3IndexTypeImageView.b(Ad3IndexTypeImageView.this);
            if (b2 != null && (ad_3_data = b2.getAd_3_data()) != null && (ad2 = ad_3_data.get(0)) != null && (cover = ad2.getCover()) != null) {
                Context context = ((BaseView) Ad3IndexTypeImageView.this).context;
                if (context != null) {
                    Activity activity = (Activity) context;
                    RecommendModel b3 = Ad3IndexTypeImageView.b(Ad3IndexTypeImageView.this);
                    if (b3 == null || (ad_3_data2 = b3.getAd_3_data()) == null || (ad22 = ad_3_data2.get(0)) == null || (str = ad22.getPosition()) == null) {
                        str = "";
                    }
                    b.a(activity, cover, false, false, str, 8, (Object) null);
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
    public Ad3IndexTypeImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ RecommendModel b(Ad3IndexTypeImageView ad3IndexTypeImageView) {
        return (RecommendModel) ad3IndexTypeImageView.data;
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
        return R.layout.item_view_index_type_image_ad;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            layoutParams2.a(true);
            setLayoutParams(layoutParams2);
            i.a((ImageView) a(com.niming.weipa.R.id.iv_ad), 0L, new a(), 1, null);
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
            ImageView iv_ad = (ImageView) a(com.niming.weipa.R.id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(iv_ad, "iv_ad");
            iv_ad.setVisibility(8);
        } else if (valueOf.intValue() == 0) {
            ImageView iv_ad2 = (ImageView) a(com.niming.weipa.R.id.iv_ad);
            Intrinsics.checkExpressionValueIsNotNull(iv_ad2, "iv_ad");
            iv_ad2.setVisibility(8);
        } else {
            Context context = this.context;
            RecommendModel recommendModel2 = (RecommendModel) this.data;
            if (!(recommendModel2 == null || (ad_3_data = recommendModel2.getAd_3_data()) == null || (ad2 = ad_3_data.get(0)) == null)) {
                str = ad2.getCover();
            }
            com.niming.weipa.c.a.e(context, str, (ImageView) a(com.niming.weipa.R.id.iv_ad));
        }
    }
}
