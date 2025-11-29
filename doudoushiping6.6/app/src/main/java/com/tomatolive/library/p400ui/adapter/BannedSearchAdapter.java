package com.tomatolive.library.p400ui.adapter;

import android.text.Html;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.MenuEntity;

/* renamed from: com.tomatolive.library.ui.adapter.BannedSearchAdapter */
/* loaded from: classes5.dex */
public class BannedSearchAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public BannedSearchAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_keyword, Html.fromHtml(this.mContext.getString(C14375R.string.fq_my_live_search_key_desc, menuEntity.getMenuTitle())));
    }
}
