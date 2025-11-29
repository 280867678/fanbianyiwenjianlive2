package com.one.cucumber.adapter.square.holder;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.utils.C10708m;

/* loaded from: classes4.dex */
public class EssayViewHolder extends AbstractSquareViewHolder {

    /* renamed from: a */
    private TextView f28650a = (TextView) m40604d(C8607R.C8610id.tv_title);

    /* renamed from: b */
    private TextView f28651b = (TextView) m40604d(C8607R.C8610id.tv_content);

    /* renamed from: c */
    private LinearLayout f28652c = (LinearLayout) m40604d(C8607R.C8610id.layout_more);

    /* renamed from: d */
    private int f28653d;

    public EssayViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup) {
        super(adapter, viewGroup, C8607R.C8611layout.item_square_essay);
        this.f28653d = 0;
        this.f28653d = m40607a().getDisplayMetrics().widthPixels - m40607a().getDimensionPixelOffset(C8607R.dimen.dp_20);
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder, com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public void mo41580a(SquareBean squareBean, int i) {
        super.mo41580a(squareBean, i);
        this.f28650a.setText(C10708m.m36146b(squareBean.getTitle()));
        this.f28651b.setText(C10708m.m36146b(squareBean.getContent()));
        if (new StaticLayout(this.f28651b.getText(), this.f28651b.getPaint(), this.f28653d, Layout.Alignment.ALIGN_NORMAL, 0.0f, 0.0f, false).getLineCount() > this.f28651b.getMaxLines()) {
            this.f28652c.setVisibility(0);
        } else {
            this.f28652c.setVisibility(8);
        }
    }
}
