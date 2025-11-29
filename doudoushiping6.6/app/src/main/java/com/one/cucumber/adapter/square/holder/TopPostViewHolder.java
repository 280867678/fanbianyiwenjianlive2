package com.one.cucumber.adapter.square.holder;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.SquareAdapter;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;

/* loaded from: classes4.dex */
public class TopPostViewHolder extends BaseSquareViewHolder {

    /* renamed from: a */
    private ImageView f28690a = (ImageView) m40604d(C8607R.C8610id.iv_image);

    /* renamed from: b */
    private TextView f28691b = (TextView) m40604d(C8607R.C8610id.tv_content);

    /* renamed from: c */
    private TextView f28692c = (TextView) m40604d(C8607R.C8610id.tv_topic);

    /* renamed from: d */
    private TextView f28693d = (TextView) m40604d(C8607R.C8610id.tv_comment_count);

    /* renamed from: e */
    private LinearLayout f28694e = (LinearLayout) m40604d(C8607R.C8610id.layout_favorite);

    /* renamed from: f */
    private ImageView f28695f = (ImageView) m40604d(C8607R.C8610id.iv_favorite);

    /* renamed from: g */
    private TextView f28696g = (TextView) m40604d(C8607R.C8610id.tv_favorite_count);

    /* renamed from: h */
    private ImageView f28697h = (ImageView) m40604d(C8607R.C8610id.iv_video_mark);

    /* renamed from: i */
    private LinearLayout f28698i = (LinearLayout) m40604d(C8607R.C8610id.layout_graphic_mark);

    /* renamed from: j */
    private TextView f28699j = (TextView) m40604d(C8607R.C8610id.tv_graphic_count);

    /* renamed from: k */
    private TextView f28700k = (TextView) m40604d(C8607R.C8610id.tv_gif_mark);

    public TopPostViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup) {
        super(adapter, viewGroup, C8607R.C8611layout.item_square_top_post);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0104  */
    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo41580a(com.one.cucumber.entity.SquareBean r9, final int r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.adapter.square.holder.TopPostViewHolder.mo41580a(com.one.cucumber.entity.SquareBean, int):void");
    }

    @Override // com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public boolean mo41579a(SquareBean squareBean, Object obj, final int i) {
        if (!TextUtils.equals(SquareAdapter.C8783a.f28569b, obj.toString())) {
            return false;
        }
        final SquareBean squareBean2 = (SquareBean) squareBean.getData();
        if (squareBean2.isHasFavo()) {
            this.f28696g.setText(C10724x.m35986e(squareBean2.getFavoCnt() + 1));
            this.f28695f.setImageResource(C8607R.C8609drawable.common_icon_collect_selected);
            this.f28694e.setOnClickListener(null);
        } else {
            this.f28696g.setText(C10724x.m35986e(squareBean2.getFavoCnt()));
            this.f28695f.setImageResource(C8607R.C8609drawable.common_icon_collect_normal);
            this.f28694e.setOnClickListener(new AbstractView$OnClickListenerC10675b(1000L) { // from class: com.one.cucumber.adapter.square.holder.TopPostViewHolder.4
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    TopPostViewHolder.this.m41597d(squareBean2, i);
                }
            });
        }
        return true;
    }
}
