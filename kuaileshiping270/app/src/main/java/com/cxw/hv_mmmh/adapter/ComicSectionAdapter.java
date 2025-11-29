package com.cxw.hv_mmmh.adapter;

import android.graphics.Color;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mmmh.R$id;
import com.cxw.hv_mmmh.bean.ComicSection;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1907tw;
import com.noober.background.drawable.DrawableCreator;
import com.noober.background.view.BLTextView;
import java.util.List;

/* loaded from: classes5.dex */
public final class ComicSectionAdapter extends BaseSectionQuickAdapter<ComicSection, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicSectionAdapter(int i, int i2, List<ComicSection> list) {
        super(i, i2, list);
        C1907tw.OooO0o0(list, "data");
    }

    /* renamed from: o00Oo0 */
    public void OooOO0O(BaseViewHolder baseViewHolder, ComicSection comicSection) {
        char c;
        StringBuilder sb;
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(comicSection, "item");
        BaseViewHolder text = baseViewHolder.setText(R$id.title, comicSection.getName());
        int i = R$id.chapter;
        if (comicSection.getNum() != 0) {
            sb = new StringBuilder();
            sb.append("更新至第");
            sb.append(comicSection.getNum());
            c = 35805;
        } else {
            sb = new StringBuilder();
            sb.append(comicSection.getPages());
            c = 22270;
        }
        sb.append(c);
        text.setText(i, sb.toString());
        Glide.with(OooOOo()).load(comicSection.getCover()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        BLTextView bLTextView = (BLTextView) baseViewHolder.getView(R$id.status);
        bLTextView.setText(C1907tw.OooO00o(comicSection.getEnd(), "Y") ? "完结" : "连载");
        DrawableCreator.Builder cornersRadius = new DrawableCreator.Builder().setCornersRadius(C1257bp.OooO0O0(4));
        cornersRadius.setSolidColor(Color.parseColor(C1907tw.OooO00o(comicSection.getEnd(), "Y") ? "#A69591" : "#E097AD"));
        bLTextView.setBackground(cornersRadius.build());
    }

    /* renamed from: o00Ooo */
    public void o0OoOo0(BaseViewHolder baseViewHolder, ComicSection comicSection) {
        C1907tw.OooO0o0(baseViewHolder, "helper");
        C1907tw.OooO0o0(comicSection, "item");
        baseViewHolder.setText(R$id.name, comicSection.getTitle());
    }
}
