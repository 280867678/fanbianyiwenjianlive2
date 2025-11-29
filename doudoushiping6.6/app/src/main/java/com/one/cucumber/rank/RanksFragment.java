package com.one.cucumber.rank;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.constraint.ConstraintLayout;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.rank.RankBeans;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.widget.adapter.RankAdapter;
import com.one.cucumber.widget.rank.CarouselLayoutManager;
import com.one.cucumber.widget.rank.CenterSnapHelper;
import com.one.cucumber.widget.rank.ViewPagerLayoutManager;
import com.zhihu.matisse.internal.p455a.C17393g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class RanksFragment extends BaseFragment {

    /* renamed from: a */
    private static final String f30758a = "data";

    /* renamed from: b */
    private static final String f30759b = "type";

    /* renamed from: c */
    private int f30760c;

    /* renamed from: d */
    private List<RankBeans.ResultBean> f30761d;

    /* renamed from: e */
    private RecyclerView f30762e;

    /* renamed from: f */
    private TextView f30763f;

    /* renamed from: g */
    private TextView f30764g;

    /* renamed from: h */
    private TextView f30765h;

    /* renamed from: i */
    private ConstraintLayout f30766i;

    /* renamed from: j */
    private RankAdapter f30767j;

    /* renamed from: a */
    public static RanksFragment m40637a(List<RankBeans.ResultBean> list, int i) {
        RanksFragment ranksFragment = new RanksFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("data", (Serializable) list);
        bundle.putInt("type", i);
        ranksFragment.setArguments(bundle);
        return ranksFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f30761d = (List) getArguments().getSerializable("data");
            this.f30760c = getArguments().getInt("type");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        int i = this.f30760c;
        if (i == 1 || i == 2) {
            this.f30766i.setVisibility(0);
            if (this.f30767j == null) {
                this.f30767j = new RankAdapter(this.f30761d);
                this.f30762e.setAdapter(this.f30767j);
                this.f30767j.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.rank.-$$Lambda$RanksFragment$GBKl5Tzb4-iEagCWGV-h-mRst1s
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                        RanksFragment.this.m40633d(baseQuickAdapter, view, i2);
                    }
                });
                if (this.f30762e.getLayoutManager() == null) {
                    CarouselLayoutManager carouselLayoutManager = new CarouselLayoutManager(this.mContext, (int) C17393g.m18468a(this.mContext, 5.0f));
                    carouselLayoutManager.m34677a(new ViewPagerLayoutManager.AbstractC11102b() { // from class: com.one.cucumber.rank.-$$Lambda$RanksFragment$HmT4p37K9RwSgaGFPtzeIK4S-Fs
                        @Override // com.one.cucumber.widget.rank.ViewPagerLayoutManager.AbstractC11102b
                        public final void onScroll(int i2, float f) {
                            RanksFragment.this.m40640a(i2, f);
                        }
                    });
                    this.f30762e.setLayoutManager(carouselLayoutManager);
                    new CenterSnapHelper().m34731a(this.f30762e);
                }
            }
        } else if (i == 3) {
            RankSearchAdapter rankSearchAdapter = new RankSearchAdapter(this.f30761d);
            this.f30762e.setAdapter(rankSearchAdapter);
            rankSearchAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.rank.-$$Lambda$RanksFragment$f8W1Y83TW33vJIaWpNwivVxNpbc
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    RanksFragment.this.m40634c(baseQuickAdapter, view, i2);
                }
            });
            m40641a();
            this.f30762e.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        } else if (i == 4) {
            RankHotAdapter rankHotAdapter = new RankHotAdapter(this.f30761d);
            this.f30762e.setAdapter(rankHotAdapter);
            rankHotAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.rank.-$$Lambda$RanksFragment$RIf9QHbWUwvv2sA6QCO5jI6l49U
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    RanksFragment.this.m40636b(baseQuickAdapter, view, i2);
                }
            });
            this.f30762e.setLayoutManager(linearLayoutManager);
        } else if (i == 5) {
            RankAVAdapter rankAVAdapter = new RankAVAdapter(this.f30761d);
            this.f30762e.setAdapter(rankAVAdapter);
            rankAVAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.rank.-$$Lambda$RanksFragment$rmBsgVTAGGKL1723Cb0ky-02oIA
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    RanksFragment.this.m40639a(baseQuickAdapter, view, i2);
                }
            });
            m40641a();
            this.f30762e.setLayoutManager(linearLayoutManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m40633d(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        RankBeans.ResultBean resultBean = this.f30761d.get(i);
        VideoPlayActivity.m37181a(this.mContext, resultBean.getMovId(), resultBean.getName(), resultBean.getAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m40640a(int i, float f) {
        final RankBeans.ResultBean resultBean = this.f30761d.get(i);
        this.f30763f.setText(resultBean.getName());
        TextView textView = this.f30765h;
        textView.setText(resultBean.getDisNumber() + "");
        TextView textView2 = this.f30764g;
        textView2.setText(resultBean.getCollectNumber() + "");
        this.f30763f.setAlpha(f);
        this.f30765h.setAlpha(f);
        this.f30764g.setAlpha(f);
        this.f30766i.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.rank.-$$Lambda$RanksFragment$IIyDB904BHKwrkBuIArALLX2tQw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RanksFragment.this.m40635b(resultBean, view);
            }
        });
        this.f30764g.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.rank.-$$Lambda$RanksFragment$mm02v-mCGC5G7jAQlEBZjdFRATA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RanksFragment.this.m40638a(resultBean, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m40635b(RankBeans.ResultBean resultBean, View view) {
        VideoPlayActivity.m37181a(this.mContext, resultBean.getMovId(), resultBean.getName(), resultBean.getAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m40638a(final RankBeans.ResultBean resultBean, View view) {
        if (resultBean.isHasFavor()) {
            VideoPlayActivity.m37181a(this.mContext, resultBean.getMovId(), resultBean.getName(), resultBean.getAddress());
        } else if (C10537c.m36867b(this.mContext)) {
            Drawable drawable = getResources().getDrawable(C8607R.C8609drawable.common_icon_collect_selected);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f30764g.setCompoundDrawables(drawable, null, null, null);
            HashMap hashMap = new HashMap();
            hashMap.put("movId", Integer.valueOf(resultBean.getMovId()));
            C9314l.m40421a(this.mContext, C8915i.f29107C, new TypeToken<HttpResult<ArrayList<Object>>>() { // from class: com.one.cucumber.rank.RanksFragment.2
            }.getType(), false, (Map<String, Object>) hashMap, false, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<Object>>() { // from class: com.one.cucumber.rank.RanksFragment.1
                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35062a() {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: b */
                public void mo35059b(HttpResult<ArrayList<Object>> httpResult) {
                }

                @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
                /* renamed from: a */
                public void mo35061a(HttpResult<ArrayList<Object>> httpResult) {
                    resultBean.setHasFavor(true);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m40634c(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        SearchActivity.m38172a(getContext(), this.f30761d.get(i).getKeyWord());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m40636b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserSpaceActivity.m38662a(getActivity(), this.f30761d.get(i).getMyInviteCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m40639a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        UserSpaceActivity.m38662a(getActivity(), this.f30761d.get(i).getMyInviteCode());
    }

    /* renamed from: a */
    private void m40641a() {
        int a = (int) C17393g.m18468a(this.mContext, 7.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(a, a, a, a);
        this.f30762e.setLayoutParams(layoutParams);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_ranks;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30762e = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f30763f = (TextView) findViewById(C8607R.C8610id.tv_rank_name);
        this.f30765h = (TextView) findViewById(C8607R.C8610id.tv_comment);
        this.f30764g = (TextView) findViewById(C8607R.C8610id.tv_favor);
        this.f30766i = (ConstraintLayout) findViewById(C8607R.C8610id.cl_item);
    }
}
