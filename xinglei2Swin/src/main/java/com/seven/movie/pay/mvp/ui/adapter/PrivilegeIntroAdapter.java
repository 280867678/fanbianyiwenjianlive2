package com.seven.movie.pay.mvp.ui.adapter;

import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.PrivilegeIntro;

public class PrivilegeIntroAdapter extends HLWBaseAdapter<PrivilegeIntro, HLWBaseViewHolder> {
    public PrivilegeIntroAdapter() {
        super(R.layout.item_privilege_intro);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, PrivilegeIntro privilegeIntro) {
        if (privilegeIntro != null) {
            LinearLayout linearLayout = (LinearLayout) hLWBaseViewHolder.getView(R.id.ll_privilege_intro_container);
            if (privilegeIntro.getPrivilegeIntroCount() > 3) {
                LayoutParams layoutParams = (LayoutParams) linearLayout.getLayoutParams();
                layoutParams.height = ArmsUtils.dip2px(hLWBaseViewHolder.itemView.getContext(), (float) (((privilegeIntro.getPrivilegeIntroCount() - 2) * 26) + 108));
                linearLayout.setLayoutParams(layoutParams);
            }
            hLWBaseViewHolder.setImageResource(R.id.iv_privilege_intro_icon, privilegeIntro.getIconRes());
            hLWBaseViewHolder.setText(R.id.tv_privilege_intro_name, privilegeIntro.getName());
            hLWBaseViewHolder.setText(R.id.tv_privilege_intro_data, privilegeIntro.getPrivilegeIntro());
        }
    }
}
