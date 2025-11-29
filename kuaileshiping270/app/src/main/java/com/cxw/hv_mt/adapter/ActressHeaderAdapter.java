package com.cxw.hv_mt.adapter;

import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.R$layout;
import com.cxw.hv_mt.bean.CoverTitleEntity;
import com.cxw.hv_mt.bean.PopularActressEntity;
import com.cxw.hv_mt.p020ui.activity.PlayVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO;

/* loaded from: classes5.dex */
public final class ActressHeaderAdapter extends BaseQuickAdapter<PopularActressEntity.Featured, BaseViewHolder> {

    /* loaded from: classes5.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ RecyclerView OooO00o;

        public OooO00o(RecyclerView recyclerView) {
            this.OooO00o = recyclerView;
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), PlayVideoActivity.class).putExtra("VideoId", ((CoverTitleEntity) item).getVideoId()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_mt.bean.CoverTitleEntity");
        }
    }

    public ActressHeaderAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActressHeaderAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mt_item_actress_header_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, PopularActressEntity.Featured featured) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(featured, "item");
        BaseViewHolder text = baseViewHolder.setText(R$id.name, featured.getContentName());
        int i = R$id.video_count;
        text.setText(i, (char) 20849 + featured.getVideoNum() + "部作品");
        RequestManager with = Glide.with(OooOOo());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZYImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + featured.getHeadImg()).into((ImageView) baseViewHolder.getView(R$id.header_img));
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f795rv);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mt.adapter.ActressHeaderAdapter$convert$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    C1907tw.OooO0o0(rect, "outRect");
                    C1907tw.OooO0o0(view, "view");
                    C1907tw.OooO0o0(recyclerView2, "parent");
                    C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                    rect.left = C1257bp.OooO0O0(2);
                    rect.right = C1257bp.OooO0O0(2);
                }
            });
        }
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3));
        }
        if (recyclerView.getAdapter() == null) {
            CoverTitleAdapter coverTitleAdapter = new CoverTitleAdapter(0, 1, null);
            coverTitleAdapter.Ooooooo(150);
            recyclerView.setAdapter(coverTitleAdapter);
            coverTitleAdapter.OoooOoo(OooOOoo().get(baseViewHolder.getAdapterPosition()).getVideoList());
            coverTitleAdapter.OooooOo(new OooO00o(recyclerView));
        }
    }

    public ActressHeaderAdapter(int i) {
        super(i, null, 2, null);
    }
}
