package com.slzhibo.library.p115ui.adapter;

import android.text.Html;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.BannedSearchAdapter */
/* loaded from: classes6.dex */
public class BannedSearchAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
    public BannedSearchAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_keyword, Html.fromHtml(this.mContext.getString(C6134R.string.fq_my_live_search_key_desc, menuEntity.getMenuTitle())));
    }
}
