package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseItemDraggableAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductVideoSelectDragAdapter */
/* loaded from: classes6.dex */
public class HJProductVideoSelectDragAdapter extends BaseItemDraggableAdapter<HJProductContentEntity, BaseViewHolder> {
    private boolean isImgUploadMode;

    public HJProductVideoSelectDragAdapter(int i, List<HJProductContentEntity> list, boolean z) {
        super(i, list);
        this.isImgUploadMode = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductContentEntity hJProductContentEntity) {
        GlideUtils.loadLocalImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_product_img), hJProductContentEntity.getUri() != null ? hJProductContentEntity.getUri() : hJProductContentEntity.path, 6, C6134R.C6138drawable.fq_ic_hj_cover_default_big);
        baseViewHolder.setText(C6134R.C6139id.tv_time, hJProductContentEntity.getDurationStr()).setVisible(C6134R.C6139id.tv_time, !this.isImgUploadMode);
        baseViewHolder.addOnClickListener(C6134R.C6139id.iv_del);
    }
}
