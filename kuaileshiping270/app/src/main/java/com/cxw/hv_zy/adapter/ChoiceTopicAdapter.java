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
import com.cxw.hv_zy.bean.ChoiceTopicEntity;
import com.cxw.hv_zy.bean.Video;
import com.cxw.hv_zy.p028ui.PlayVideoActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1801qy;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;

/* loaded from: classes6.dex */
public final class ChoiceTopicAdapter extends BaseQuickAdapter<ChoiceTopicEntity.Data, BaseViewHolder> {

    /* loaded from: classes6.dex */
    public static final class OooO00o implements oOO {
        public final /* synthetic */ RecyclerView OooO00o;

        public OooO00o(RecyclerView recyclerView, ChoiceTopicEntity.Data data) {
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

    public ChoiceTopicAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ChoiceTopicAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.zy_item_choice_topic_layout : i);
    }

    /* renamed from: OoooooO */
    public void OooOO0O(BaseViewHolder baseViewHolder, ChoiceTopicEntity.Data data) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(data, "item");
        BaseViewHolder text = baseViewHolder.setText(R$id.title, data.getChoiceTitle());
        int i = R$id.time;
        BaseViewHolder text2 = text.setText(i, ((String) C1801qy.OoooO0(data.getUpdatedAt(), new String[]{"T"}, false, 0, 6, null).get(0)) + "更新").setText(R$id.topic_title, data.getChoiceTitle());
        int i2 = R$id.count;
        StringBuilder sb = new StringBuilder();
        sb.append((char) 20849);
        sb.append(data.getVideoNum());
        sb.append((char) 37096);
        text2.setText(i2, sb.toString());
        RequestManager with = Glide.with(OooOOo());
        with.load("Mt" + C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZYImgUrl", null, 2, null) + WebvttCueParser.CHAR_SLASH + data.getCoverImg()).into((ImageView) baseViewHolder.getView(R$id.topic_bg));
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.f1108rv);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_zy.adapter.ChoiceTopicAdapter$convert$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                    C1907tw.OooO0o0(rect, "outRect");
                    C1907tw.OooO0o0(view, "view");
                    C1907tw.OooO0o0(recyclerView2, "parent");
                    C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                    rect.right = C1257bp.OooO0O0(2);
                    rect.left = C1257bp.OooO0O0(2);
                }
            });
        }
        if (recyclerView.getLayoutManager() == null) {
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3));
        }
        if (recyclerView.getAdapter() == null) {
            VideosAdapter videosAdapter = new VideosAdapter(0, 1, null);
            videosAdapter.OoooOoo(data.getVideoList());
            videosAdapter.OooooOo(new OooO00o(recyclerView, data));
            C2122zs zsVar = C2122zs.OooO00o;
            recyclerView.setAdapter(videosAdapter);
        }
    }

    public ChoiceTopicAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.top);
    }
}
