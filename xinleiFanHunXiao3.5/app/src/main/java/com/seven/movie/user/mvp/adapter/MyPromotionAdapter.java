package com.seven.movie.user.mvp.adapter;

import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.user.C5753R;

/* loaded from: classes6.dex */
public class MyPromotionAdapter extends HLWBaseAdapter<Promotionp, HLWBaseViewHolder> {
    public MyPromotionAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, Promotionp promotionp) {
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_name, StringUtils.emptyString(promotionp.getInvitationCode()));
        hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_mobile, StringUtils.emptyString(promotionp.getCellphone(), "尚未注册"));
        if (getTime(promotionp.getRegisterTime()) == 0) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_time, "");
        } else {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_user_time, TimeUtils.getHLWTime(getTime(promotionp.getRegisterTime())));
        }
    }

    public long getTime(String str) {
        long j;
        try {
            j = Long.valueOf(str).longValue();
        } catch (Exception unused) {
            j = 0;
        }
        return j * 1000;
    }
}
