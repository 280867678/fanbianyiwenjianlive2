package com.tomatolive.library.p400ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.CarEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* renamed from: com.tomatolive.library.ui.adapter.CarMallAdapter */
/* loaded from: classes5.dex */
public class CarMallAdapter extends BaseQuickAdapter<CarEntity, BaseViewHolder> {
    public CarMallAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, CarEntity carEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_name, carEntity.name).setText(C14375R.C14378id.tv_tips, carEntity.brief).setText(C14375R.C14378id.tv_times, this.mContext.getString(C14375R.string.fq_count_day, "7")).setText(C14375R.C14378id.tv_money, AppUtils.formatMoneyUnitStr(this.mContext, carEntity.getWeekPrice(), false)).setVisible(C14375R.C14378id.iv_label, carEntity.isPrivatePermission()).setVisible(C14375R.C14378id.tv_week_star_car, carEntity.isWeekStarCar()).setVisible(C14375R.C14378id.tv_money, !carEntity.isWeekStarCar()).addOnClickListener(C14375R.C14378id.tv_money);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_img), carEntity.imgUrl, 6, RoundedCornersTransformation.CornerType.TOP, C14375R.C14377drawable.fq_ic_placeholder_corners);
    }
}
