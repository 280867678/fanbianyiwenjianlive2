package com.cxw.hv_hhlz.adapter;

import android.graphics.Color;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_hhlz.R$id;
import com.cxw.hv_hhlz.R$layout;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.google.android.exoplayer2.util.oOOo0000;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;

/* loaded from: classes4.dex */
public final class HotWordAdapter extends BaseQuickAdapter<String, BaseViewHolder> implements oOOo0000 {
    public HotWordAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HotWordAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.hhlz_item_hot_word_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, String str) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(str, "item");
        BLTextView bLTextView = (BLTextView) baseViewHolder.getView(R$id.index);
        baseViewHolder.setText(R$id.hot_word, str).setText(R$id.index, String.valueOf(baseViewHolder.getAdapterPosition()));
        DrawableCreator.Builder cornersRadius = new DrawableCreator.Builder().setCornersRadius(animationInterpolatorC1650mr.OooO0OO(4.0f));
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (adapterPosition == 0) {
            cornersRadius.setSolidColor(Color.parseColor("#E15755"));
        } else if (adapterPosition == 1) {
            cornersRadius.setSolidColor(Color.parseColor("#FD7C56"));
        } else if (adapterPosition != 2) {
            cornersRadius.setSolidColor(Color.parseColor("#B2B2B2"));
        } else {
            cornersRadius.setSolidColor(Color.parseColor("#DCB587"));
        }
        bLTextView.setBackground(cornersRadius.build());
    }

    public HotWordAdapter(int i) {
        super(i, null, 2, null);
    }
}
