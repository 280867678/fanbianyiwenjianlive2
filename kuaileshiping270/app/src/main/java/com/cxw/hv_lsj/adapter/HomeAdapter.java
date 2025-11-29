package com.cxw.hv_lsj.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.PropertyJZMediaExo;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_lsj.R$id;
import com.cxw.hv_lsj.R$layout;
import com.cxw.hv_lsj.R$mipmap;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.p014ui.activity.LabelDetailActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.flexbox.FlexboxLayoutManager;

/* loaded from: classes4.dex */
public final class HomeAdapter extends BaseQuickAdapter<C1005T, BaseViewHolder> {

    /* loaded from: classes4.dex */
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
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), LabelDetailActivity.class).putExtra("LabelName", (String) item));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
    }

    public HomeAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ HomeAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.lsj_item_home_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, C1005T t) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(t, "item");
        TikTokPlayer tikTokPlayer = (TikTokPlayer) baseViewHolder.getView(R$id.vod);
        tikTokPlayer.setUp("https://app.clapid.me/api/m3u8/decode/dynamic?path=" + t.getVideoUrl(), "", 0, PropertyJZMediaExo.class);
        RequestManager with = Glide.with(tikTokPlayer.getContext());
        with.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "LsjImgUrl", null, 2, null) + t.getCoverImg().get(0)).into(tikTokPlayer.posterImageView);
        final RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.tag);
        if (recyclerView.getLayoutManager() == null) {
            final Context context = recyclerView.getContext();
            FlexboxLayoutManager homeAdapter$convert$1$2$1 = new FlexboxLayoutManager(context) { // from class: com.cxw.hv_lsj.adapter.HomeAdapter$convert$1$2$1
                @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            };
            homeAdapter$convert$1$2$1.setFlexDirection(0);
            homeAdapter$convert$1$2$1.setFlexWrap(1);
            homeAdapter$convert$1$2$1.setJustifyContent(0);
            C2122zs zsVar = C2122zs.OooO00o;
            recyclerView.setLayoutManager(homeAdapter$convert$1$2$1);
        }
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lsj.adapter.HomeAdapter$convert$1$2$3
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    C1907tw.OooO0o0(rect, "outRect");
                    C1907tw.OooO0o0(view, "view");
                    C1907tw.OooO0o0(recyclerView2, "parent");
                    C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                    if (recyclerView2.getChildAdapterPosition(view) != 0) {
                        rect.left = C1448h.OooO0O0(RecyclerView.this, 6);
                    }
                }
            });
        }
        if (recyclerView.getAdapter() == null) {
            HomeVideoLabelAdapter homeVideoLabelAdapter = new HomeVideoLabelAdapter(0, 1, null);
            recyclerView.setAdapter(homeVideoLabelAdapter);
            homeVideoLabelAdapter.OoooOoo(t.getTagTitles());
            homeVideoLabelAdapter.OooooOo(new OooO00o(recyclerView));
        }
        baseViewHolder.setText(R$id.vod_title, t.getTitle());
        int i = R$id.nick_name;
        baseViewHolder.setText(i, '@' + t.getNickName());
        RequestManager with2 = Glide.with(OooOOo());
        with2.load("Lsj" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "LsjImgUrl", null, 2, null) + t.getLogo()).apply((BaseRequestOptions<?>) new RequestOptions().placeholder(R$mipmap.lsj_ic_cir_app)).into((ImageView) baseViewHolder.getView(R$id.f552ci));
    }

    public HomeAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.f552ci);
    }
}
