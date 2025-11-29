package com.tomatolive.library.p400ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MenuEntity;

/* renamed from: com.tomatolive.library.ui.adapter.WeekStarRewardAdapter */
/* loaded from: classes5.dex */
public class WeekStarRewardAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public WeekStarRewardAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_tips, menuEntity.menuTitle).setImageResource(C14375R.C14378id.iv_img, menuEntity.menuIcon);
    }
}
