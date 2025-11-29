package com.cxw.hv_mmsh.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.PropertyJZMediaExo;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_mmsh.R$id;
import com.cxw.hv_mmsh.R$layout;
import com.cxw.hv_mmsh.bean.Video;
import com.cxw.hv_mmsh.p019ui.activity.LabelActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.flexbox.FlexboxLayoutManager;

/* loaded from: classes5.dex */
public final class TikTokAdapter extends BaseQuickAdapter<Video, BaseViewHolder> {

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
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), LabelActivity.class).putExtra("LabelName", (String) item));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
    }

    public TikTokAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ TikTokAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.mmsp_item_tik_tok_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, Video video) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(video, "item");
        TikTokPlayer tikTokPlayer = (TikTokPlayer) baseViewHolder.getView(R$id.tik_tok);
        tikTokPlayer.setUp("https://api.moapi1.club/api/m3u8/decode?path=" + video.getVideoUrl(), "", 0, PropertyJZMediaExo.class);
        RequestManager with = Glide.with(OooOOo());
        with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "MmSpImgUrl", null, 2, null) + video.getCoverImg().get(0)).into(tikTokPlayer.posterImageView);
        BaseViewHolder text = baseViewHolder.setText(R$id.vod_title, video.getTitle());
        int i = R$id.nick_name;
        text.setText(i, '@' + video.getNickName());
        final RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.label);
        if (recyclerView.getLayoutManager() == null) {
            final Context context = recyclerView.getContext();
            FlexboxLayoutManager tikTokAdapter$convert$1$1 = new FlexboxLayoutManager(context) { // from class: com.cxw.hv_mmsh.adapter.TikTokAdapter$convert$1$1
                @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            };
            tikTokAdapter$convert$1$1.setFlexDirection(0);
            tikTokAdapter$convert$1$1.setFlexWrap(1);
            tikTokAdapter$convert$1$1.setJustifyContent(0);
            C2122zs zsVar = C2122zs.OooO00o;
            recyclerView.setLayoutManager(tikTokAdapter$convert$1$1);
        }
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_mmsh.adapter.TikTokAdapter$convert$1$3
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    C1907tw.OooO0o0(rect, "outRect");
                    C1907tw.OooO0o0(view, "view");
                    C1907tw.OooO0o0(recyclerView2, "parent");
                    C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                    if (recyclerView2.getChildAdapterPosition(view) != 0) {
                        rect.left = C1448h.OooO0O0(RecyclerView.this, 4);
                    }
                }
            });
        }
        if (recyclerView.getAdapter() == null) {
            LabelAdapter labelAdapter = new LabelAdapter(0, 1, null);
            recyclerView.setAdapter(labelAdapter);
            labelAdapter.OoooOoo(video.getTagTitles());
            labelAdapter.OooooOo(new OooO00o(recyclerView));
        }
    }

    public TikTokAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.header_img);
    }
}
