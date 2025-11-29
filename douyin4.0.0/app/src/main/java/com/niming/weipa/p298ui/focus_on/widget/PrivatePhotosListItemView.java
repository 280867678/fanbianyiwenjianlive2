package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrivatePhotosListItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007J\b\u0010\f\u001a\u00020\tH\u0014¨\u0006\r"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/PrivatePhotosListItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/PhotosListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "showDiamondUI", "coins", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.PrivatePhotosListItemView */
/* loaded from: classes2.dex */
public final class PrivatePhotosListItemView extends BaseView<PhotosListModel> {

    /* renamed from: a */
    private HashMap f30411a;

    /* renamed from: a */
    public void m9530a() {
        HashMap hashMap = this.f30411a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public View m9528b(int i) {
        if (this.f30411a == null) {
            this.f30411a = new HashMap();
        }
        View view = (View) this.f30411a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30411a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_private_photo_detail;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivatePhotosListItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvDetails = (TextView) m9528b(C5205R.C5207id.tvDetails);
        Intrinsics.checkExpressionValueIsNotNull(tvDetails, "tvDetails");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvDetails.setText(((PhotosListModel) data).getSource_title());
        Context context = this.context;
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        ImageLoaderUtils.m11497g(context, ((PhotosListModel) data2).getCover(), (ImageView) m9528b(C5205R.C5207id.ivCover));
        TextView tvHeartNum = (TextView) m9528b(C5205R.C5207id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvHeartNum.setText(NumericFormatUtils.m6673a(String.valueOf(((PhotosListModel) data3).getLike_count())));
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        m9529a(((PhotosListModel) data4).getCoins());
    }

    /* renamed from: a */
    public final void m9529a(int i) {
        if (i > 0) {
            View viewDiamondBg = m9528b(C5205R.C5207id.viewDiamondBg);
            Intrinsics.checkExpressionValueIsNotNull(viewDiamondBg, "viewDiamondBg");
            viewDiamondBg.setVisibility(0);
            TextView tvDiamondNum = (TextView) m9528b(C5205R.C5207id.tvDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
            tvDiamondNum.setVisibility(0);
            ImageView ivDiamond = (ImageView) m9528b(C5205R.C5207id.ivDiamond);
            Intrinsics.checkExpressionValueIsNotNull(ivDiamond, "ivDiamond");
            ivDiamond.setVisibility(0);
            TextView tvDiamondNum2 = (TextView) m9528b(C5205R.C5207id.tvDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum2, "tvDiamondNum");
            tvDiamondNum2.setText(String.valueOf(i));
            return;
        }
        View viewDiamondBg2 = m9528b(C5205R.C5207id.viewDiamondBg);
        Intrinsics.checkExpressionValueIsNotNull(viewDiamondBg2, "viewDiamondBg");
        viewDiamondBg2.setVisibility(8);
        TextView tvDiamondNum3 = (TextView) m9528b(C5205R.C5207id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum3, "tvDiamondNum");
        tvDiamondNum3.setVisibility(8);
        ImageView ivDiamond2 = (ImageView) m9528b(C5205R.C5207id.ivDiamond);
        Intrinsics.checkExpressionValueIsNotNull(ivDiamond2, "ivDiamond");
        ivDiamond2.setVisibility(8);
    }
}
