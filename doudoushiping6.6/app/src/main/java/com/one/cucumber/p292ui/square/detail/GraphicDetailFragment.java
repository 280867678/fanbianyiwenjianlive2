package com.one.cucumber.p292ui.square.detail;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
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
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10723w;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.square.detail.GraphicDetailFragment */
/* loaded from: classes4.dex */
public class GraphicDetailFragment extends BaseSquareDetailFragment {

    /* renamed from: a */
    private TextView f34150a;

    /* renamed from: b */
    private ImageView f34151b;

    /* renamed from: c */
    private RecyclerView f34152c;

    /* renamed from: d */
    private ImageChildAdapter f34153d = new ImageChildAdapter();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m38022a(Activity activity, View view, int i) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m38018b(Activity activity, View view, int i) {
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_square_graphic_detail;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
        super.mo37964b(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        super.mo37949g();
        this.f34150a = (TextView) m41497c(C8607R.C8610id.tv_content);
        this.f34151b = (ImageView) m41497c(C8607R.C8610id.iv_image);
        this.f34152c = (RecyclerView) m41497c(C8607R.C8610id.recycler_image);
        this.f34152c.setAdapter(this.f34153d);
        this.f34152c.setNestedScrollingEnabled(false);
        this.f34152c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.square.detail.GraphicDetailFragment.1

            /* renamed from: b */
            private final int f34155b;

            {
                this.f34155b = GraphicDetailFragment.this.f34152c.getResources().getDimensionPixelOffset(C8607R.dimen.dp_2);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i = this.f34155b;
                rect.left = i;
                rect.right = i;
                rect.top = i * 2;
            }
        });
    }

    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment
    /* renamed from: a */
    protected void mo37995a(@AbstractC0208af SquareBean squareBean) {
        this.f34150a.setText(C10708m.m36146b(squareBean.getTitle()));
        List<String> cover = squareBean.getCover();
        if (cover.size() == 1) {
            this.f34151b.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.f34151b.getLayoutParams();
            layoutParams.height = getResources().getDisplayMetrics().widthPixels;
            this.f34151b.setLayoutParams(layoutParams);
            this.f34152c.setVisibility(8);
            C8930b.m41333c(this.f34151b, cover.get(0));
            this.f34151b.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.square.detail.GraphicDetailFragment.2
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    GraphicDetailFragment.this.m38021a(view.getContext(), GraphicDetailFragment.this.m38052o(), 0);
                }
            });
            return;
        }
        this.f34151b.setVisibility(8);
        this.f34152c.setVisibility(0);
        RecyclerView recyclerView = this.f34152c;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), Math.min(3, cover.size())));
        this.f34153d.mo40618a((Collection) cover);
        this.f34153d.setOnItemClickListener(new ListRecyclerAdapter.AbstractC9263c() { // from class: com.one.cucumber.ui.square.detail.GraphicDetailFragment.3
            @Override // com.one.cucumber.recycler.ListRecyclerAdapter.AbstractC9263c
            /* renamed from: a */
            public void mo38017a(View view, int i, ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
                GraphicDetailFragment.this.m38021a(view.getContext(), GraphicDetailFragment.this.m38052o(), i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m38021a(Context context, SquareBean squareBean, int i) {
        ArrayList arrayList = new ArrayList();
        List<String> cover = squareBean.getCover();
        if (squareBean.getjCover() != null) {
            squareBean.getjCover().size();
            cover.size();
        }
        List<String> cover2 = squareBean.getCover();
        for (int i2 = 0; i2 < cover.size(); i2++) {
            ImageInfo imageInfo = new ImageInfo();
            String c = C10700h.m36195a().m36183c(cover.get(i2));
            imageInfo.setThumbnailUrl(C10680c.m36272p(c + cover.get(i2)));
            imageInfo.setOriginUrl(C10680c.m36272p(c + cover2.get(i2)));
            arrayList.add(imageInfo);
        }
        ImagePreview.m70337a().m70333a(context).m70336a(i).m70326a(arrayList).m70332a(ImagePreview.LoadStrategy.Default).m70322b(C10723w.f36409h).m70315d(300).m70305g(false).m70308f(true).m70314d(true).m70311e(true).m70320b(true).m70309f(C8607R.C8609drawable.ic_action_close).m70325a(false).m70306g(C8607R.C8609drawable.icon_download_new).m70302h(true).m70312e(C8607R.C8609drawable.shape_indicator_bg).m70303h(C8607R.C8609drawable.load_failed).m70331a($$Lambda$GraphicDetailFragment$JDkOVWSzCI8vVEDPuSMTQ1LqM.INSTANCE).m70330a($$Lambda$GraphicDetailFragment$i6fJkM_0T54jlVobzdrwWzBEB4k.INSTANCE).m70329a(new AbstractC1058c() { // from class: com.one.cucumber.ui.square.detail.GraphicDetailFragment.5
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
        }).m70334a(ImagePreview.f3002a, new AbstractC1059d() { // from class: com.one.cucumber.ui.square.detail.GraphicDetailFragment.4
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
