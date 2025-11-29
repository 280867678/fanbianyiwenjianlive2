package com.cxw.hv_khsp.adapter;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.R$id;
import com.cxw.hv_khsp.R$layout;
import com.cxw.hv_khsp.bean.ChoiceEntity;
import com.cxw.hv_khsp.p012ui.activity.InfoFlowActivity;
import com.cxw.hv_khsp.p012ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;

/* loaded from: classes4.dex */
public final class ChoiceAdapter extends BaseQuickAdapter<ChoiceEntity.ChoiceEntityItem, BaseViewHolder> {

    /* loaded from: classes4.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ RecyclerView OooO00o;
        public final /* synthetic */ ChoiceEntity.ChoiceEntityItem OooO0O0;

        public OooO00o(RecyclerView recyclerView, ChoiceEntity.ChoiceEntityItem choiceEntityItem) {
            this.OooO00o = recyclerView;
            this.OooO0O0 = choiceEntityItem;
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), PlayVideoActivity.class).putExtra("ChannelId", this.OooO0O0.getChannelId()).putExtra("VideoId", ((ChoiceEntity.ChoiceEntityItem.C1003P) item).getId()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_khsp.bean.ChoiceEntity.ChoiceEntityItem.P");
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public final /* synthetic */ ChoiceEntity.ChoiceEntityItem OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(ChoiceEntity.ChoiceEntityItem choiceEntityItem) {
            super(1);
            this.OooO0o0 = choiceEntityItem;
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ChoiceAdapter.this.OooOOo().startActivity(new Intent(ChoiceAdapter.this.OooOOo(), InfoFlowActivity.class).putExtra("ChannelId", this.OooO0o0.getChannelId()).putExtra("Title", this.OooO0o0.getName()));
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    public ChoiceAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ChoiceAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.khsp_item_choice_layout : i);
    }

    /* renamed from: Ooooooo */
    public void OooOO0O(BaseViewHolder baseViewHolder, ChoiceEntity.ChoiceEntityItem choiceEntityItem) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(choiceEntityItem, "item");
        baseViewHolder.setText(R$id.title, choiceEntityItem.getName());
        C1768q.OooO0O0(baseViewHolder.getView(R$id.title_layout), 0L, new OooO0O0(choiceEntityItem), 1, null);
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f392rv);
        if (recyclerView.getAdapter() == null) {
            CoverTitleAdapter coverTitleAdapter = new CoverTitleAdapter(0, 1, null);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), 2);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.cxw.hv_khsp.adapter.ChoiceAdapter$convert$2$1$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    return i == 0 ? 2 : 1;
                }
            });
            C2122zs zsVar = C2122zs.OooO00o;
            CustomViewExtKt.OooO0Oo(recyclerView, gridLayoutManager, coverTitleAdapter, false, 4, null);
            coverTitleAdapter.OoooOoo(C1832rt.OooOo0O(choiceEntityItem.getPList(), 5));
            coverTitleAdapter.OooooOo(new OooO00o(recyclerView, choiceEntityItem));
        }
    }

    public ChoiceAdapter(int i) {
        super(i, null, 2, null);
    }
}
