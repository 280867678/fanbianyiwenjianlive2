package com.cxw.hv_sgp.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_sgp.R$id;
import com.cxw.hv_sgp.R$layout;
import com.cxw.hv_sgp.bean.C1027T;
import com.cxw.hv_sgp.p022ui.activity.LabelDetailActivity;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.flexbox.FlexboxLayoutManager;

/* loaded from: classes5.dex */
public final class HomeAdapter extends BaseQuickAdapter<C1027T, BaseViewHolder> {

    /* loaded from: classes5.dex */
    public static final class OooO00o implements oOO {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                C1027T.Tag tag = (C1027T.Tag) item;
                HomeAdapter.this.OooOOo().startActivity(new Intent(HomeAdapter.this.OooOOo(), LabelDetailActivity.class).putExtra("LabelId", tag.getTag_id()).putExtra("LabelName", tag.getTag_title()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_sgp.bean.T.Tag");
        }
    }

    public HomeAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HomeAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.sgp_item_home_layout : i);
    }

    /* renamed from: Ooooooo */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1027T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        Glide.with(OooOOo()).load(t.getImg_url()).into((ImageView) baseViewHolder.getView(R$id.thumb));
        baseViewHolder.setText(R$id.time, t.getShow_time()).setText(R$id.title, t.getTitle()).setText(R$id.des, t.getSubtitle());
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.label);
        if (recyclerView.getLayoutManager() == null && recyclerView.getAdapter() == null) {
            final Context OooOOo = OooOOo();
            FlexboxLayoutManager homeAdapter$convert$layoutManager$1 = new FlexboxLayoutManager(this, OooOOo) { // from class: com.cxw.hv_sgp.adapter.HomeAdapter$convert$layoutManager$1
                @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            };
            homeAdapter$convert$layoutManager$1.setFlexDirection(0);
            homeAdapter$convert$layoutManager$1.setFlexWrap(1);
            homeAdapter$convert$layoutManager$1.setJustifyContent(0);
            LabelItemAdapter labelItemAdapter = new LabelItemAdapter(0, 1, null);
            CustomViewExtKt.OooO0Oo(recyclerView, homeAdapter$convert$layoutManager$1, labelItemAdapter, false, 4, null);
            labelItemAdapter.OooooOo(new OooO00o());
            labelItemAdapter.OoooOoo(t.getTags());
        }
    }

    public HomeAdapter(int i) {
        super(i, null, 2, null);
    }
}
