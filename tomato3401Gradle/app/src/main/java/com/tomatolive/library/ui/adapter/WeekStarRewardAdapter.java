package com.tomatolive.library.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.R$id;
import com.tomatolive.library.model.MenuEntity;

/* loaded from: classes4.dex */
public class WeekStarRewardAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public WeekStarRewardAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(R$id.tv_tips, menuEntity.menuTitle).setImageResource(R$id.iv_img, menuEntity.menuIcon);
    }
}
