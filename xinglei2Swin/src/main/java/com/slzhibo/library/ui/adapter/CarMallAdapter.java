package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;

public class CarMallAdapter extends BaseQuickAdapter<CarEntity, BaseViewHolder> {
    public CarMallAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, CarEntity carEntity) {
        BaseViewHolder baseViewHolder2 = baseViewHolder;
        CarEntity carEntity2 = carEntity;
        baseViewHolder2.setText(R.id.tv_name, carEntity2.name).setText(R.id.tv_tips, carEntity2.brief).setText(R.id.tv_times, this.mContext.getString(R.string.fq_count_day, new Object[]{"7"})).setText(R.id.tv_money, AppUtils.formatMoneyUnitStr(this.mContext, carEntity.getWeekPrice(), false)).setVisible(R.id.iv_label, carEntity.isPrivatePermission()).setVisible(R.id.tv_week_star_car, carEntity.isWeekStarCar()).setVisible(R.id.tv_money, carEntity.isWeekStarCar() ^ true).addOnClickListener(new int[]{R.id.tv_money});
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder2.getView(R.id.iv_img), carEntity2.imgUrl, 6, R.drawable.fq_ic_placeholder_corners, CornerType.TOP, false);
    }
}
