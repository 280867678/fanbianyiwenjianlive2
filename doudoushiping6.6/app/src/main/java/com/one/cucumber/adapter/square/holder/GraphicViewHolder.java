package com.one.cucumber.adapter.square.holder;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.view.p036a.AbstractC1058c;
import cc.shinichi.library.view.p036a.AbstractC1059d;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.child.ImageChildAdapter;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes4.dex */
public class GraphicViewHolder extends AbstractSquareViewHolder {

    /* renamed from: d */
    private ImageChildAdapter f28659d = new ImageChildAdapter();

    /* renamed from: a */
    private TextView f28656a = (TextView) m40604d(C8607R.C8610id.tv_content);

    /* renamed from: b */
    private ImageView f28657b = (ImageView) m40604d(C8607R.C8610id.iv_image);

    /* renamed from: c */
    private RecyclerView f28658c = (RecyclerView) m40604d(C8607R.C8610id.recycler_image);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m41592a(Activity activity, View view, int i) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m41588b(Activity activity, View view, int i) {
    }

    public GraphicViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup) {
        super(adapter, viewGroup, C8607R.C8611layout.item_square_graphic);
        this.f28658c.setAdapter(this.f28659d);
        this.f28658c.setNestedScrollingEnabled(false);
        this.f28658c.setFocusable(false);
        this.f28658c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.adapter.square.holder.GraphicViewHolder.1

            /* renamed from: b */
            private final int f28661b;

            {
                this.f28661b = GraphicViewHolder.this.f28658c.getResources().getDimensionPixelOffset(C8607R.dimen.dp_2);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i = this.f28661b;
                rect.left = i;
                rect.right = i;
                rect.top = i * 2;
            }
        });
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder, com.one.cucumber.adapter.square.holder.BaseSquareViewHolder
    /* renamed from: a */
    public void mo41580a(final SquareBean squareBean, int i) {
        super.mo41580a(squareBean, i);
        this.f28656a.setText(C10708m.m36146b(squareBean.getTitle()));
        List<String> cover = squareBean.getCover();
        int i2 = 8;
        if (cover.size() == 1) {
            this.f28657b.setVisibility(0);
            this.f28658c.setVisibility(8);
            C8930b.m41333c(this.f28657b, cover.get(0));
            this.f28657b.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.GraphicViewHolder.2
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    GraphicViewHolder.this.m41591a(view.getContext(), squareBean, 0);
                }
            });
        } else {
            this.f28657b.setVisibility(8);
            this.f28658c.setVisibility(0);
            RecyclerView recyclerView = this.f28658c;
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), Math.min(3, cover.size())));
            this.f28659d.mo40618a((Collection) cover);
            this.f28659d.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.adapter.square.holder.GraphicViewHolder.3
                @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
                /* renamed from: a */
                public void mo38017a(View view, int i3, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                    GraphicViewHolder.this.m41591a(view.getContext(), squareBean, i3);
                }
            });
        }
        if (squareBean.getOriginalMovid() > 0) {
            i2 = 0;
        }
        m41607a(i2);
        m41601b(C8607R.string.text_watch_whole_movie);
    }

    @Override // com.one.cucumber.adapter.square.holder.AbstractSquareViewHolder
    /* renamed from: b */
    protected void mo41578b(SquareBean squareBean, int i) {
        if (squareBean.getOriginalMovid() > 0) {
            VideoPlayActivity.m37182a(m40605b(), squareBean.getOriginalMovid());
        } else {
            SquareDetailActivity.m38009a(m40605b(), squareBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41591a(Context context, SquareBean squareBean, int i) {
        ArrayList arrayList = new ArrayList();
        List<String> cover = squareBean.getCover();
        if (squareBean.getjCover() != null) {
            squareBean.getjCover().size();
            cover.size();
        }
        squareBean.getCover();
        for (int i2 = 0; i2 < cover.size(); i2++) {
            ImageInfo imageInfo = new ImageInfo();
            String str = cover.get(i2);
            String c = C10700h.m36195a().m36183c(str);
            imageInfo.setThumbnailUrl(C10680c.m36272p(c + str));
            imageInfo.setOriginUrl(C10680c.m36272p(c + str));
            arrayList.add(imageInfo);
        }
        ImagePreview.m70337a().m70333a(context).m70336a(i).m70326a(arrayList).m70332a(ImagePreview.LoadStrategy.Default).m70322b(C10723w.f36409h).m70315d(300).m70305g(false).m70308f(true).m70314d(true).m70311e(true).m70320b(true).m70309f(C8607R.C8609drawable.ic_action_close).m70325a(false).m70306g(C8607R.C8609drawable.icon_download_new).m70302h(true).m70312e(C8607R.C8609drawable.shape_indicator_bg).m70303h(C8607R.C8609drawable.load_failed).m70331a($$Lambda$GraphicViewHolder$wYelXQgHnlYkojaOb0fVA5wXedM.INSTANCE).m70330a($$Lambda$GraphicViewHolder$0shWlr95Vwefi_afYRJiglonwh8.INSTANCE).m70329a(new AbstractC1058c() { // from class: com.one.cucumber.adapter.square.holder.GraphicViewHolder.5
            @Override // cc.shinichi.library.view.p036a.AbstractC1058c
            /* renamed from: a */
            public void mo38014a(int i3) {
            }

            @Override // cc.shinichi.library.view.p036a.AbstractC1058c
            /* renamed from: a */
            public void mo38013a(int i3, float f, int i4) {
            }

            @Override // cc.shinichi.library.view.p036a.AbstractC1058c
            /* renamed from: b */
            public void mo38012b(int i3) {
            }
        }).m70334a(ImagePreview.f3002a, new AbstractC1059d() { // from class: com.one.cucumber.adapter.square.holder.GraphicViewHolder.4
            @Override // cc.shinichi.library.view.p036a.AbstractC1059d
            /* renamed from: a */
            public void mo38016a(View view) {
            }

            @Override // cc.shinichi.library.view.p036a.AbstractC1059d
            /* renamed from: a */
            public void mo38015a(View view, int i3) {
                ((ProgressBar) view.findViewById(C8607R.C8610id.sh_progress_view)).setProgress(i3);
                ((TextView) view.findViewById(C8607R.C8610id.sh_progress_text)).setText(i3 + "%");
            }
        }).m70338A();
    }
}
