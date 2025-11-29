package com.limit.cache.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.SheetFolder;
import com.p490wr.p491xf0493707.R;

/* loaded from: classes.dex */
public class SheetFolderAdapter extends BaseQuickAdapter<SheetFolder, BaseViewHolder> {

    /* renamed from: a */
    public boolean f22932a;

    public SheetFolderAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, SheetFolder sheetFolder) {
        baseViewHolder.setText(R.id.tv_name, sheetFolder.getTitle());
        baseViewHolder.setText(R.id.tv_num, sheetFolder.getVideo_num() + "部影片");
        baseViewHolder.setGone(R.id.iv_check, this.f22932a);
        baseViewHolder.setBackgroundRes(R.id.iv_check, sheetFolder.isCheck() ? R.drawable.icon_checked : R.drawable.icon_uncheck);
    }

    /* renamed from: b */
    public void m8611b(boolean z) {
        this.f22932a = z;
        notifyDataSetChanged();
    }
}
