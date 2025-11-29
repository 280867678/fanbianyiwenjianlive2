package com.seven.movie.user.mvp.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonres.widget.BadgeView;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfop;
import com.seven.movie.user.mvp.model.entity.rep.FunctionListInfo;
import java.util.List;

/* loaded from: classes6.dex */
public class FunctionAdapter extends BaseQuickAdapter<FunctionInfop, BaseViewHolder> {
    public FunctionAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, FunctionInfop functionInfop) {
        BadgeView badgeView = (BadgeView) baseViewHolder.getView(C5753R.C5758id.bv_user_level);
        badgeView.setText(functionInfop.getShowTitleName());
        badgeView.setDescText(functionInfop.getDesc());
    }

    public int getNum(List<FunctionListInfo> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getFunctionId().equals("1")) {
                return list.get(i).getValidNum();
            }
        }
        return 0;
    }
}
