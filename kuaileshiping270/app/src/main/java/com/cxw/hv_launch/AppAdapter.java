package com.cxw.hv_launch;

import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_launch.bean.AppsEntity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class AppAdapter extends BaseQuickAdapter<AppsEntity, BaseViewHolder> {
    public AppAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ AppAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.item_apps_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, AppsEntity appsEntity) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(appsEntity, "item");
        baseViewHolder.setText(R$id.name, appsEntity.getName());
        Glide.with(OooOOo()).load(Integer.valueOf(appsEntity.getImg())).into((ImageView) baseViewHolder.getView(R$id.icon));
    }

    public AppAdapter(int i) {
        super(i, null, 2, null);
    }
}
