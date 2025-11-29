package com.seven.movie.user.mvp.adapter;

import android.text.Html;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.rep.EveryDayTaskp;

/* loaded from: classes6.dex */
public class EveryDayTaskAdapter extends BaseQuickAdapter<EveryDayTaskp, BaseViewHolder> {
    public EveryDayTaskAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, EveryDayTaskp everyDayTaskp) {
        String str;
        if (everyDayTaskp.getCount() == -1) {
            str = StringUtils.emptyString(everyDayTaskp.getTitle()) + "<font color='#FA1D67'>+无限</font>,次数不累计";
        } else {
            str = StringUtils.emptyString(everyDayTaskp.getTitle()) + "<font color='#FA1D67'>+" + everyDayTaskp.getCount() + "</font>,次数不累计";
        }
        baseViewHolder.setText(C5753R.C5758id.tv_user_task, Html.fromHtml(str));
    }
}
