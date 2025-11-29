package com.cxw.hv_khsp.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.bean.ChoiceEntity;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes4.dex */
public final class CoverTitleAdapter extends BaseQuickAdapter<ChoiceEntity.ChoiceEntityItem.C1003P, BaseViewHolder> {
    public CoverTitleAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ CoverTitleAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.khsp_item_cover_title_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ChoiceEntity.ChoiceEntityItem.C1003P p) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(p, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.thumb);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = C1257bp.OooO0O0(baseViewHolder.getAdapterPosition() == 0 ? MatroskaExtractor.ID_PIXEL_HEIGHT : 120);
        C2122zs zsVar = C2122zs.OooO00o;
        imageView.setLayoutParams(layoutParams);
        View view = baseViewHolder.itemView;
        C1907tw.OooO0Oo(view, "holder.itemView");
        view.setLayoutParams(new GridLayoutManager.LayoutParams(-1, C1257bp.OooO0O0(baseViewHolder.getAdapterPosition() == 0 ? TbsListener.ErrorCode.DEXOAT_EXCEPTION : 160)));
        Glide.with(OooOOo()).load(p.getCover()).into(imageView);
        baseViewHolder.setText(R$id.title, p.getTitle());
    }

    public CoverTitleAdapter(int i) {
        super(i, null, 2, null);
    }
}
