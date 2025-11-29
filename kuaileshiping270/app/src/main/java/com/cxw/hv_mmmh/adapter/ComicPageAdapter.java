package com.cxw.hv_mmmh.adapter;

import android.graphics.Color;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.R$layout;
import com.cxw.hv_mmmh.bean.Comic;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.animationInterpolatorC1650mr;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;

/* loaded from: classes5.dex */
public final class ComicPageAdapter extends BaseQuickAdapter<Comic, BaseViewHolder> {
    public ComicPageAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ComicPageAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mmmh_item_base_section_content_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Comic comic) {
        char c;
        StringBuilder sb;
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(comic, "item");
        BaseViewHolder text = baseViewHolder.setText(R$id.title, comic.getName());
        int i = R$id.chapter;
        if (comic.getMax_chapter() != 0) {
            sb = new StringBuilder();
            sb.append("更新至第");
            sb.append(comic.getPages());
            c = 35805;
        } else {
            sb = new StringBuilder();
            sb.append(comic.getPages());
            c = 22270;
        }
        sb.append(c);
        text.setText(i, sb.toString());
        RequestManager with = Glide.with(OooOOo());
        with.load("https://d.aisxdz.cn" + comic.getCover_path()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        BLTextView bLTextView = (BLTextView) baseViewHolder.getView(R$id.status);
        bLTextView.setText(C1907tw.OooO00o(comic.getSeries_stamp(), "Y") ? "完结" : "连载");
        DrawableCreator.Builder cornersRadius = new DrawableCreator.Builder().setCornersRadius(animationInterpolatorC1650mr.OooO0OO(4.0f));
        cornersRadius.setSolidColor(Color.parseColor(C1907tw.OooO00o(comic.getSeries_stamp(), "Y") ? "#A69591" : "#E097AD"));
        bLTextView.setBackground(cornersRadius.build());
    }

    public ComicPageAdapter(int i) {
        super(i, null, 2, null);
    }
}
