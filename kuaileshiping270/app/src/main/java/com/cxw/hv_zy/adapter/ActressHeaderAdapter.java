package com.cxw.hv_zy.adapter;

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
import com.cxw.hv_zy.R$id;
import com.cxw.hv_zy.R$layout;
import com.cxw.hv_zy.bean.ActressInfoEntity;
import com.cxw.hv_zy.bean.Video;
import com.cxw.hv_zy.p028ui.PlayVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO;

/* loaded from: classes6.dex */
public final class ActressHeaderAdapter extends BaseQuickAdapter<ActressInfoEntity.Featured, BaseViewHolder> {

    /* loaded from: classes6.dex */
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
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), PlayVideoActivity.class).putExtra("VideoId", ((Video) item).getVideoId()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_zy.bean.Video");
        }
    }

    public ActressHeaderAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ActressHeaderAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zy_item_actress_header_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ActressInfoEntity.Featured featured) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(featured, "item");
        BaseViewHolder text = baseViewHolder.setText(R$id.name, featured.getContentName());
        int i = R$id.video_count;
        text.setText(i, (char) 20849 + featured.getVideoNum() + "部作品");
        RequestManager with = Glide.with(OooOOo());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZYImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + featured.getHeadImg()).into((ImageView) baseViewHolder.getView(R$id.header_img));
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f1108rv);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_zy.adapter.ActressHeaderAdapter$convert$1$1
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
            VideosAdapter videosAdapter = new VideosAdapter(0, 1, null);
            recyclerView.setAdapter(videosAdapter);
            videosAdapter.OoooOoo(OooOOoo().get(baseViewHolder.getAdapterPosition()).getVideoList());
            videosAdapter.OooooOo(new OooO00o(recyclerView));
        }
    }

    public ActressHeaderAdapter(int i) {
        super(i, null, 2, null);
    }
}
