package com.slzhibo.library.p115ui.adapter;

import android.content.Context;
import android.text.Html;
import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MyCarEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;

/* renamed from: com.slzhibo.library.ui.adapter.MyCarAdapter */
/* loaded from: classes6.dex */
public class MyCarAdapter extends BaseQuickAdapter<MyCarEntity, BaseViewHolder> {
    public MyCarAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyCarEntity myCarEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_name, myCarEntity.name).setText(C6134R.C6139id.tv_tips, myCarEntity.brief).setText(C6134R.C6139id.tv_times, Html.fromHtml(this.mContext.getString(C6134R.string.fq_remainder_day_tips, myCarEntity.remainDay))).setText(C6134R.C6139id.tv_money, formatEquipageStr(myCarEntity)).setVisible(C6134R.C6139id.iv_label, myCarEntity.isPrivatePermission()).addOnClickListener(C6134R.C6139id.tv_money).getView(C6134R.C6139id.tv_money).setSelected(myCarEntity.isEquipage());
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_img), myCarEntity.imgUrl, 6, C6134R.C6138drawable.fq_ic_placeholder_corners, RoundedCornersTransformation.CornerType.TOP, false);
    }

    private String formatEquipageStr(MyCarEntity myCarEntity) {
        Context context;
        int i;
        if (myCarEntity.isEquipage()) {
            context = this.mContext;
            i = C6134R.string.fq_equipage_yes;
        } else {
            context = this.mContext;
            i = C6134R.string.fq_now_equipage;
        }
        return context.getString(i);
    }
}
