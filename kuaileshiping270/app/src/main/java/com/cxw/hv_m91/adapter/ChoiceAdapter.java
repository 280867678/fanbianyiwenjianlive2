package com.cxw.hv_m91.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cxw.comment.video.JZMediaExo;
import com.cxw.comment.video.TikTokPlayer;
import com.cxw.hv_m91.R$id;
import com.cxw.hv_m91.R$layout;
import com.cxw.hv_m91.p016ui.activity.LabelByIdVideosActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1989w4;
import com.google.android.exoplayer2.util.C2090yw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.oOOo0000;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class ChoiceAdapter extends BaseQuickAdapter<C1989w4.OooO00o, BaseViewHolder> implements oOOo0000 {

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
                C1989w4.OooO00o.C3038OooO00o oooO00o = (C1989w4.OooO00o.C3038OooO00o) item;
                this.OooO00o.getContext().startActivity(new Intent(this.OooO00o.getContext(), LabelByIdVideosActivity.class).putExtra("LabelId", oooO00o.OooO00o()).putExtra("Name", oooO00o.OooO0O0()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_m91.bean.ChoiceEntity.Item.Label");
        }
    }

    public ChoiceAdapter() {
        this(0, 1, null);
    }

    public /* synthetic */ ChoiceAdapter(int i, int i2, C1728ow owVar) {
        this((i2 & 1) != 0 ? R$layout.m91_item_choice_short_video_layout : i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void OooOO0O(BaseViewHolder baseViewHolder, C1989w4.OooO00o oooO00o) {
        OoooooO(baseViewHolder, oooO00o);
        throw null;
    }

    public void OoooooO(BaseViewHolder baseViewHolder, C1989w4.OooO00o oooO00o) {
        C1907tw.OooO0o0(baseViewHolder, "holder");
        C1907tw.OooO0o0(oooO00o, "item");
        TikTokPlayer tikTokPlayer = (TikTokPlayer) baseViewHolder.getView(R$id.vod);
        C2090yw ywVar = C2090yw.OooO00o;
        StringBuilder sb = new StringBuilder();
        Context context = tikTokPlayer.getContext();
        C1907tw.OooO0Oo(context, "context");
        File filesDir = context.getFilesDir();
        C1907tw.OooO0Oo(filesDir, "context.filesDir");
        sb.append(filesDir.getPath());
        sb.append("/Sv/");
        sb.append("hv.m3u8");
        String format = String.format("http://127.0.0.1:%s%s", Arrays.copyOf(new Object[]{9682, sb.toString()}, 2));
        C1907tw.OooO0Oo(format, "java.lang.String.format(format, *args)");
        tikTokPlayer.setUp(format, "", 0, JZMediaExo.class);
        RequestManager with = Glide.with(tikTokPlayer.getContext());
        with.load("M91" + oooO00o.OooO00o()).into(tikTokPlayer.posterImageView);
        final RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.tag);
        if (recyclerView.getLayoutManager() == null) {
            final Context context2 = recyclerView.getContext();
            FlexboxLayoutManager choiceAdapter$convert$1$2$1 = new FlexboxLayoutManager(context2) { // from class: com.cxw.hv_m91.adapter.ChoiceAdapter$convert$1$2$1
                @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            };
            choiceAdapter$convert$1$2$1.setFlexDirection(0);
            choiceAdapter$convert$1$2$1.setFlexWrap(1);
            choiceAdapter$convert$1$2$1.setJustifyContent(0);
            C2122zs zsVar = C2122zs.OooO00o;
            recyclerView.setLayoutManager(choiceAdapter$convert$1$2$1);
        }
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_m91.adapter.ChoiceAdapter$convert$1$2$3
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
            LabelAdapter labelAdapter = new LabelAdapter(0, 1, null);
            recyclerView.setAdapter(labelAdapter);
            labelAdapter.OoooOoo(oooO00o.OooO0OO());
            labelAdapter.OooooOo(new OooO00o(recyclerView));
        }
        baseViewHolder.setText(R$id.vod_title, oooO00o.OooO0Oo());
        new StringBuilder().append('@');
        oooO00o.OooO0o0().OooO0O0();
        throw null;
    }

    public ChoiceAdapter(int i) {
        super(i, null, 2, null);
        OooO0OO(R$id.nick_name);
    }
}
