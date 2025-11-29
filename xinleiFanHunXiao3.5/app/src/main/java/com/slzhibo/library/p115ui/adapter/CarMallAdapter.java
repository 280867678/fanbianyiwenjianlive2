package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;

/* renamed from: com.slzhibo.library.ui.adapter.CarMallAdapter */
/* loaded from: classes6.dex */
public class CarMallAdapter extends BaseQuickAdapter<CarEntity, BaseViewHolder> {
    public CarMallAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, CarEntity carEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_name, carEntity.name).setText(C6134R.C6139id.tv_tips, carEntity.brief).setText(C6134R.C6139id.tv_times, this.mContext.getString(C6134R.string.fq_count_day, "7")).setText(C6134R.C6139id.tv_money, AppUtils.formatMoneyUnitStr(this.mContext, carEntity.getWeekPrice(), false)).setVisible(C6134R.C6139id.iv_label, carEntity.isPrivatePermission()).setVisible(C6134R.C6139id.tv_week_star_car, carEntity.isWeekStarCar()).setVisible(C6134R.C6139id.tv_money, !carEntity.isWeekStarCar()).addOnClickListener(C6134R.C6139id.tv_money);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_img), carEntity.imgUrl, 6, C6134R.C6138drawable.fq_ic_placeholder_corners, RoundedCornersTransformation.CornerType.TOP, false);
    }
}
