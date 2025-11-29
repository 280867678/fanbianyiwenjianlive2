package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.WearCenterSpeakPrefixListAdapter */
/* loaded from: classes10.dex */
public class WearCenterSpeakPrefixListAdapter extends BaseQuickAdapter<MedalEntity, BaseViewHolder> {
    private int pos = -1;

    public WearCenterSpeakPrefixListAdapter(int i) {
        super(i);
    }

    public void setSelect(int i) {
        this.pos = i;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MedalEntity medalEntity) {
        baseViewHolder.getView(C6128R.C6133id.rl_root).setSelected(this.pos == baseViewHolder.getAdapterPosition());
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_achieve_wear_speak_prefix), medalEntity.markUrl, C6128R.C6132drawable.fq_shape_default_cover_bg);
        baseViewHolder.setText(C6128R.C6133id.tv_prefix_desc, medalEntity.desc).setText(C6128R.C6133id.tv_prefix_endTime, getTimeStr(medalEntity));
    }

    private String getTimeStr(MedalEntity medalEntity) {
        return TextUtils.isEmpty(medalEntity.getEndTimeStr()) ? this.mContext.getString(C6128R.string.fq_achieve_get_achieve_forever_valid) : this.mContext.getString(C6128R.string.fq_achieve_wear_center_end_time, medalEntity.getEndTimeStr());
    }
}
