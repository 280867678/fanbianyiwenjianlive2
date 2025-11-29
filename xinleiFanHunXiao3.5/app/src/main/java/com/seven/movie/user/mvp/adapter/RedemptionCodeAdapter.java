package com.seven.movie.user.mvp.adapter;

import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionCodep;

/* loaded from: classes6.dex */
public class RedemptionCodeAdapter extends HLWBaseAdapter<RedemptionCodep, HLWBaseViewHolder> {
    public RedemptionCodeAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, RedemptionCodep redemptionCodep) {
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_time, redemptionCodep.getModifyTime());
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_code, redemptionCodep.getCode());
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_info, redemptionCodep.getActivityAuthVoListStr());
    }
}
