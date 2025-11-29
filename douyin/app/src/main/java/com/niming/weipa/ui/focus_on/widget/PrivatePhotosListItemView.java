package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.c.a;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.utils.NumericFormatUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrivatePhotosListItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007J\b\u0010\f\u001a\u00020\tH\u0014¨\u0006\r"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/PrivatePhotosListItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/PhotosListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "showDiamondUI", "coins", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PrivatePhotosListItemView extends BaseView<PhotosListModel> {
    private HashMap o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivatePhotosListItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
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

    public final void b(int i) {
        if (i > 0) {
            View viewDiamondBg = a(R.id.viewDiamondBg);
            Intrinsics.checkExpressionValueIsNotNull(viewDiamondBg, "viewDiamondBg");
            viewDiamondBg.setVisibility(0);
            TextView tvDiamondNum = (TextView) a(R.id.tvDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
            tvDiamondNum.setVisibility(0);
            ImageView ivDiamond = (ImageView) a(R.id.ivDiamond);
            Intrinsics.checkExpressionValueIsNotNull(ivDiamond, "ivDiamond");
            ivDiamond.setVisibility(0);
            TextView tvDiamondNum2 = (TextView) a(R.id.tvDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum2, "tvDiamondNum");
            tvDiamondNum2.setText(String.valueOf(i));
            return;
        }
        View viewDiamondBg2 = a(R.id.viewDiamondBg);
        Intrinsics.checkExpressionValueIsNotNull(viewDiamondBg2, "viewDiamondBg");
        viewDiamondBg2.setVisibility(8);
        TextView tvDiamondNum3 = (TextView) a(R.id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum3, "tvDiamondNum");
        tvDiamondNum3.setVisibility(8);
        ImageView ivDiamond2 = (ImageView) a(R.id.ivDiamond);
        Intrinsics.checkExpressionValueIsNotNull(ivDiamond2, "ivDiamond");
        ivDiamond2.setVisibility(8);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_private_photo_detail;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvDetails = (TextView) a(R.id.tvDetails);
        Intrinsics.checkExpressionValueIsNotNull(tvDetails, "tvDetails");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvDetails.setText(((PhotosListModel) data).getSource_title());
        Context context = this.context;
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        a.e(context, ((PhotosListModel) data2).getCover(), (ImageView) a(R.id.ivCover));
        TextView tvHeartNum = (TextView) a(R.id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvHeartNum.setText(NumericFormatUtils.a(String.valueOf(((PhotosListModel) data3).getLike_count())));
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        b(((PhotosListModel) data4).getCoins());
    }
}
