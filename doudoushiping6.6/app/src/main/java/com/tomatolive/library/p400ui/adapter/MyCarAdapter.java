package com.tomatolive.library.p400ui.adapter;

import android.content.Context;
import android.text.Html;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MyCarEntity;
import com.tomatolive.library.utils.GlideUtils;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* renamed from: com.tomatolive.library.ui.adapter.MyCarAdapter */
/* loaded from: classes5.dex */
public class MyCarAdapter extends BaseQuickAdapter<MyCarEntity, BaseViewHolder> {
    public MyCarAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MyCarEntity myCarEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_name, myCarEntity.name).setText(C14375R.C14378id.tv_tips, myCarEntity.brief).setText(C14375R.C14378id.tv_times, Html.fromHtml(this.mContext.getString(C14375R.string.fq_remainder_day_tips, myCarEntity.remainDay))).setText(C14375R.C14378id.tv_money, formatEquipageStr(myCarEntity)).setVisible(C14375R.C14378id.iv_label, myCarEntity.isPrivatePermission()).addOnClickListener(C14375R.C14378id.tv_money).getView(C14375R.C14378id.tv_money).setSelected(myCarEntity.isEquipage());
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_img), myCarEntity.imgUrl, 6, RoundedCornersTransformation.CornerType.TOP, C14375R.C14377drawable.fq_ic_placeholder_corners);
    }

    private String formatEquipageStr(MyCarEntity myCarEntity) {
        Context context;
        int i;
        if (myCarEntity.isEquipage()) {
            context = this.mContext;
            i = C14375R.string.fq_equipage_yes;
        } else {
            context = this.mContext;
            i = C14375R.string.fq_now_equipage;
        }
        return context.getString(i);
    }
}
