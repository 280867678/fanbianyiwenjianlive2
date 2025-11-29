package com.tomatolive.library.p400ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MedalEntity;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.WearCenterSpeakPrefixListAdapter */
/* loaded from: classes5.dex */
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
        baseViewHolder.getView(C14375R.C14378id.rl_root).setSelected(this.pos == baseViewHolder.getAdapterPosition());
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_achieve_wear_speak_prefix), medalEntity.markUrl, C14375R.C14377drawable.fq_shape_default_cover_bg);
        baseViewHolder.setText(C14375R.C14378id.tv_prefix_desc, medalEntity.desc).setText(C14375R.C14378id.tv_prefix_endTime, getTimeStr(medalEntity));
    }

    private String getTimeStr(MedalEntity medalEntity) {
        return TextUtils.isEmpty(medalEntity.getEndTimeStr()) ? this.mContext.getString(C14375R.string.fq_achieve_get_achieve_forever_valid) : this.mContext.getString(C14375R.string.fq_achieve_wear_center_end_time, medalEntity.getEndTimeStr());
    }
}
