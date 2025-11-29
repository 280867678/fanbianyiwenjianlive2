package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetFolder;
import com.p486fq.p000x2d5a7ca1.R;

/* loaded from: classes.dex */
public class SheetFolderAdapter extends BaseQuickAdapter<SheetFolder, BaseViewHolder> {

    /* renamed from: a */
    public boolean f20572a;

    public SheetFolderAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetFolder sheetFolder) {
        baseViewHolder.setText(R.id.tv_name, sheetFolder.getTitle());
        baseViewHolder.setText(R.id.tv_num, sheetFolder.getVideo_num() + "部影片");
        baseViewHolder.setGone(R.id.iv_check, this.f20572a);
        baseViewHolder.setBackgroundRes(R.id.iv_check, sheetFolder.isCheck() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
    }

    /* renamed from: b */
    public void mo19301b(boolean z) {
        this.f20572a = z;
        notifyDataSetChanged();
    }
}
