package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.RankRecycleAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.rank.RankActressBean;
import com.one.cucumber.entity.rank.RankBean;
import com.one.cucumber.entity.rank.RankBigBean;
import com.one.cucumber.entity.rank.RankSmallBean;
import com.one.cucumber.entity.rank.RankTrendingBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.RankView;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import org.xutils.common.Callback;

/* renamed from: com.one.cucumber.ui.main.CommonRankFragment */
/* loaded from: classes4.dex */
public class CommonRankFragment extends BaseRecyclerViewFragment implements RankRecycleAdapter.AbstractC8705c, RankRecycleAdapter.AbstractC8706d {

    /* renamed from: j */
    private static String f32225j = "type";

    /* renamed from: d */
    private View f32229d;

    /* renamed from: e */
    private RecyclerView f32230e;

    /* renamed from: f */
    private AbstractC11536j f32231f;

    /* renamed from: g */
    private LinearLayout f32232g;

    /* renamed from: h */
    private TextView f32233h;

    /* renamed from: i */
    private TextView f32234i;

    /* renamed from: m */
    private RankRecycleAdapter f32237m;

    /* renamed from: t */
    private Callback.Cancelable[] f32244t;

    /* renamed from: a */
    private final int f32226a = 1;

    /* renamed from: b */
    private final int f32227b = 2;

    /* renamed from: c */
    private final int f32228c = 3;

    /* renamed from: k */
    private int f32235k = 1;

    /* renamed from: l */
    private int f32236l = 1;

    /* renamed from: n */
    private int f32238n = 1;

    /* renamed from: o */
    private int f32239o = 10;

    /* renamed from: p */
    private int f32240p = 3;

    /* renamed from: q */
    private int f32241q = 0;

    /* renamed from: r */
    private final int f32242r = 1001;

    /* renamed from: s */
    private int f32243s = 0;

    /* renamed from: a */
    private float m39650a(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 5.0f) {
            return 5.0f;
        }
        for (int i = 0; i < 6; i++) {
            float f2 = i;
            if (f == f2) {
                return f;
            }
            if (f - f2 < 0.0f) {
                return f2 - 0.5f;
            }
        }
        return f;
    }

    /* renamed from: a */
    public static CommonRankFragment m39649a(int i) {
        CommonRankFragment commonRankFragment = new CommonRankFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f32225j, i);
        commonRankFragment.setArguments(bundle);
        return commonRankFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f32235k = getArguments().getInt(f32225j, 1);
        }
        this.f32237m = new RankRecycleAdapter(getActivity());
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view = this.f32229d;
        if (view != null) {
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f32229d);
            }
        } else {
            this.f32229d = super.onCreateView(layoutInflater, viewGroup, bundle);
            initView();
            m39640b(this.f32238n, this.f32239o);
        }
        return this.f32229d;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f32237m = new RankRecycleAdapter(getActivity());
        this.f32230e.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f32230e.setAdapter(this.f32237m);
        this.f32231f.mo33336l(false);
        this.f32231f.mo33364c(false);
        int i = this.f32235k;
        if (i == 5 || i == 6) {
            this.f32231f.mo33373a((AbstractC11542e) null);
            this.f32231f.mo33353f(false);
            this.f32231f.mo33368b(false);
        }
        this.f32237m.setOnTabClickListener(this);
        this.f32237m.setOnItemClickListener(this);
        this.f32230e.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.cucumber.ui.main.CommonRankFragment.1
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                super.onScrolled(recyclerView, i2, i3);
                CommonRankFragment.this.f32243s += i3;
                int c = CommonRankFragment.this.f32237m.m41817c();
                if (c == -1) {
                    return;
                }
                if (CommonRankFragment.this.f32243s >= c) {
                    int i4 = CommonRankFragment.this.f32243s - c;
                    if (i4 <= 100) {
                        CommonRankFragment.this.f32232g.setAlpha(i4 / 100.0f);
                        return;
                    }
                    CommonRankFragment.this.f32232g.setAlpha(1.0f);
                    return;
                }
                CommonRankFragment.this.f32232g.setAlpha(0.0f);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                super.onScrollStateChanged(recyclerView, i2);
            }
        });
        String[] strArr = {getString(C8607R.string.rank_daily), getString(C8607R.string.rank_week)};
        String[] strArr2 = {getString(C8607R.string.rank_daily), getString(C8607R.string.rank_week), getString(C8607R.string.rank_month)};
        if (2 != this.f32235k) {
            strArr = strArr2;
        }
        this.f32237m.m41820a(new RankBean(strArr));
        this.f32237m.notifyDataSetChanged();
        this.f32244t = new Callback.Cancelable[strArr.length];
        int i2 = C8607R.string.rank_movie;
        switch (this.f32235k) {
            case 1:
                i2 = C8607R.string.rank_movie;
                break;
            case 2:
                i2 = C8607R.string.rank_new_film;
                break;
            case 3:
                i2 = C8607R.string.rank_lusir;
                break;
            case 4:
                i2 = C8607R.string.rank_tease;
                break;
            case 5:
                i2 = C8607R.string.rank_trending;
                break;
            case 6:
                i2 = C8607R.string.rank_actress;
                break;
        }
        this.f32233h.setText(getString(i2));
        this.f32234i.setText(getString(C8607R.string.rank_daily));
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_common_rank;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32230e = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f32231f = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f32232g = (LinearLayout) findViewById(C8607R.C8610id.ll_top);
        this.f32233h = (TextView) findViewById(C8607R.C8610id.tv_tablayout_top);
        this.f32234i = (TextView) findViewById(C8607R.C8610id.tv_tablayout_bottom);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    protected void loadMore() {
        super.loadMore();
        int i = this.f32238n;
        if (i < this.f32240p) {
            this.f32238n = i + 1;
            m39640b(this.f32238n, this.f32239o);
            return;
        }
        this.f32231f.mo33355f();
    }

    /* renamed from: b */
    private void m39640b(int i, int i2) {
        String str;
        switch (this.f32235k) {
            case 1:
                str = C8915i.C8916a.f29387a;
                break;
            case 2:
                str = C8915i.C8916a.f29388b;
                break;
            case 3:
                str = C8915i.C8916a.f29389c;
                break;
            case 4:
                str = C8915i.C8916a.f29390d;
                break;
            case 5:
                str = C8915i.C8916a.f29391e;
                break;
            case 6:
                str = C8915i.C8916a.f29392f;
                break;
            case 7:
                str = C8915i.C8916a.f29393g;
                break;
            case 8:
                str = C8915i.C8916a.f29394h;
                break;
            default:
                return;
        }
        int i3 = this.f32235k;
        boolean z = (i3 == 5 || i3 == 6) ? false : true;
        C8940b.m41306a(str, com.one.cucumber.entity.RankBean.class).m41254a(1).m41250a("type", Integer.valueOf(this.f32236l)).m41249a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i), z).m41249a(RequestParams.PAGE_SIZE, Integer.valueOf(i2), z).m41253a(new RequestCallback<com.one.cucumber.entity.RankBean>() { // from class: com.one.cucumber.ui.main.CommonRankFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void attach(Callback.Cancelable cancelable) {
                super.attach(cancelable);
                CommonRankFragment.this.f32244t[CommonRankFragment.this.f32236l - 1] = cancelable;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<com.one.cucumber.entity.RankBean> baseModel2, boolean z2) {
                CommonRankFragment.this.hideWaitingDialog();
                CommonRankFragment.this.f32231f.mo33363d();
                ArrayList<com.one.cucumber.entity.RankBean> arrayList = baseModel2.dataList;
                if (arrayList != null) {
                    CommonRankFragment.this.f32241q += arrayList.size();
                    CommonRankFragment.this.m39642a(arrayList);
                } else if (CommonRankFragment.this.f32241q >= baseModel2.count) {
                    CommonRankFragment.this.f32238n = 3;
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void cancel() {
                super.cancel();
                CommonRankFragment.this.f32237m.m41818b();
                CommonRankFragment.this.f32237m.notifyDataSetChanged();
                CommonRankFragment.this.f32231f.mo33328t(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39642a(ArrayList<com.one.cucumber.entity.RankBean> arrayList) {
        switch (this.f32235k) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 7:
                m39628d(arrayList);
                break;
            case 5:
                m39636b(arrayList);
                break;
            case 6:
                m39631c(arrayList);
                break;
        }
        this.f32237m.notifyDataSetChanged();
    }

    /* renamed from: b */
    private void m39636b(ArrayList<com.one.cucumber.entity.RankBean> arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            com.one.cucumber.entity.RankBean rankBean = arrayList.get(i);
            i++;
            rankBean.setRanking(((this.f32238n - 1) * 10) + i);
            this.f32237m.m41820a(m39639b(rankBean));
        }
    }

    /* renamed from: c */
    private void m39631c(ArrayList<com.one.cucumber.entity.RankBean> arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            com.one.cucumber.entity.RankBean rankBean = arrayList.get(i);
            i++;
            rankBean.setRanking(((this.f32238n - 1) * 10) + i);
            this.f32237m.m41820a(m39647a(rankBean));
        }
    }

    /* renamed from: d */
    private void m39628d(ArrayList<com.one.cucumber.entity.RankBean> arrayList) {
        int i = 0;
        int i2 = 1;
        if (this.f32238n == 1) {
            if (arrayList.size() >= 1) {
                com.one.cucumber.entity.RankBean rankBean = arrayList.get(0);
                rankBean.setRanking(1);
                this.f32237m.m41820a(m39634c(rankBean));
            }
            while (i2 < arrayList.size()) {
                com.one.cucumber.entity.RankBean rankBean2 = arrayList.get(i2);
                i2++;
                rankBean2.setRanking(i2);
                this.f32237m.m41820a(m39630d(rankBean2));
            }
            return;
        }
        while (i < arrayList.size()) {
            com.one.cucumber.entity.RankBean rankBean3 = arrayList.get(i);
            i++;
            rankBean3.setRanking(((this.f32238n - 1) * 10) + i);
            this.f32237m.m41820a(m39630d(rankBean3));
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        hideWaitingDialog();
        this.f32231f.mo33363d();
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1001) {
            ArrayList<com.one.cucumber.entity.RankBean> arrayList = (ArrayList) baseModel.obj;
            if (arrayList != null) {
                this.f32241q += arrayList.size();
                m39642a(arrayList);
            } else if (this.f32241q >= baseModel.count) {
                this.f32238n = 3;
            }
        }
    }

    @Override // com.one.cucumber.adapter.RankRecycleAdapter.AbstractC8706d
    /* renamed from: a */
    public void mo39643a(RankView rankView, int i) {
        this.f32237m.m41818b();
        this.f32237m.notifyDataSetChanged();
        this.f32231f.mo33328t(false);
        this.f32241q = 0;
        try {
            this.f32244t[this.f32236l - 1].cancel();
        } catch (Exception unused) {
        }
        int size = rankView.getSize();
        if (size == 2 || size == 3) {
            int i2 = i == 0 ? 1 : i == 1 ? 2 : 3;
            int i3 = i == 0 ? 1 : 2;
            if (size == 3) {
                i3 = i2;
            }
            this.f32236l = i3;
            m39651a();
            int i4 = C8607R.string.rank_daily;
            int i5 = this.f32236l;
            if (i5 == 1) {
                i4 = C8607R.string.rank_daily;
            } else if (i5 == 2) {
                i4 = C8607R.string.rank_week;
            } else if (i5 == 3) {
                i4 = C8607R.string.rank_month;
            }
            this.f32234i.setText(getString(i4));
            this.f32238n = 1;
            m39640b(this.f32238n, this.f32239o);
            return;
        }
        throw new RuntimeException("size = " + size);
    }

    /* renamed from: a */
    private RankActressBean m39647a(com.one.cucumber.entity.RankBean rankBean) {
        float a;
        String starLevel = rankBean.getStarLevel();
        float f = 0.0f;
        if (TextUtils.isEmpty(starLevel)) {
            a = 0.0f;
        } else {
            try {
                f = Float.parseFloat(starLevel);
            } catch (NumberFormatException unused) {
            }
            a = m39650a(f);
        }
        int ranking = rankBean.getRanking();
        String name = rankBean.getName();
        return new RankActressBean(ranking, name, rankBean.getMovNumber() + getString(C8607R.string.movie_count), a, rankBean.getPhotoUrl(), rankBean.getActorsId(), rankBean.getMyInviteCode());
    }

    /* renamed from: b */
    private RankTrendingBean m39639b(com.one.cucumber.entity.RankBean rankBean) {
        int i;
        int arrowState = rankBean.getArrowState();
        if (arrowState == 1) {
            i = C8607R.C8609drawable.ranked_icon_up;
        } else {
            i = arrowState == 2 ? C8607R.C8609drawable.ranked_icon_split : C8607R.C8609drawable.ranked_icon_down;
        }
        int i2 = i;
        int ranking = rankBean.getRanking();
        String keyWord = rankBean.getKeyWord();
        return new RankTrendingBean(ranking, keyWord, getString(C8607R.string.popularity_count) + C10724x.m36001a(rankBean.getPopularityNumber()), i2, rankBean.getKeyWord());
    }

    /* renamed from: c */
    private RankBigBean m39634c(com.one.cucumber.entity.RankBean rankBean) {
        RankBigBean copyToBig = m39630d(rankBean).copyToBig();
        copyToBig.setImg(rankBean.getUrl().getHorizontal_small());
        return copyToBig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
        if (r3 != 7) goto L22;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.one.cucumber.entity.rank.RankSmallBean m39630d(com.one.cucumber.entity.RankBean r12) {
        /*
            r11 = this;
            int r0 = r12.getArrowState()
            r1 = 2
            r2 = 1
            if (r0 != r2) goto Lc
            int r0 = com.one.cucumber.C8607R.C8609drawable.ranked_icon_up
        La:
            r6 = r0
            goto L14
        Lc:
            if (r0 != r1) goto L11
            int r0 = com.one.cucumber.C8607R.C8609drawable.ranked_icon_split
            goto La
        L11:
            int r0 = com.one.cucumber.C8607R.C8609drawable.ranked_icon_down
            goto La
        L14:
            com.one.cucumber.entity.rank.RankSmallBean r0 = new com.one.cucumber.entity.rank.RankSmallBean
            int r4 = r12.getRanking()
            java.lang.String r5 = r12.getName()
            com.one.cucumber.entity.RankBean$UrlBean r3 = r12.getUrl()
            java.lang.String r7 = r3.getHorizontal_small()
            int r8 = r12.getMovId()
            int r9 = r12.getVipFlag()
            com.one.cucumber.entity.AddressBean r10 = r12.getAddressBean()
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            int r3 = r11.f32235k
            if (r3 == r2) goto Lf6
            if (r3 == r1) goto Lae
            r1 = 3
            if (r3 == r1) goto L6a
            r1 = 4
            if (r3 == r1) goto L47
            r1 = 7
            if (r3 == r1) goto Lf6
            goto L10f
        L47:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = com.one.cucumber.C8607R.string.tease_count
            java.lang.String r2 = r11.getString(r2)
            r1.append(r2)
            int r12 = r12.getTucaoNumber()
            float r12 = (float) r12
            java.lang.String r12 = com.one.cucumber.utils.C10724x.m36001a(r12)
            r1.append(r12)
            java.lang.String r12 = r1.toString()
            r0.setLeftBottomText(r12)
            goto L10f
        L6a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = com.one.cucumber.C8607R.string.lu_sir_count
            java.lang.String r2 = r11.getString(r2)
            r1.append(r2)
            int r2 = r12.getPlayNumber()
            float r2 = (float) r2
            java.lang.String r2 = com.one.cucumber.utils.C10724x.m36001a(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.one.cucumber.entity.rank.RankBigBean r1 = r0.setLeftTopText(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r3 = com.one.cucumber.C8607R.string.collection_count
            java.lang.String r3 = r11.getString(r3)
            r2.append(r3)
            int r12 = r12.getCollectNumber()
            float r12 = (float) r12
            java.lang.String r12 = com.one.cucumber.utils.C10724x.m36001a(r12)
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            r1.setLeftBottomText(r12)
            goto L10f
        Lae:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = com.one.cucumber.C8607R.string.up_time_count
            java.lang.String r2 = r11.getString(r2)
            r1.append(r2)
            int r2 = r12.getReleaseTime()
            r1.append(r2)
            int r2 = com.one.cucumber.C8607R.string.inside_time
            java.lang.String r2 = r11.getString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.one.cucumber.entity.rank.RankBigBean r1 = r0.setLeftTopText(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r3 = com.one.cucumber.C8607R.string.play_count
            java.lang.String r3 = r11.getString(r3)
            r2.append(r3)
            int r12 = r12.getPlayNumber()
            float r12 = (float) r12
            java.lang.String r12 = com.one.cucumber.utils.C10724x.m36001a(r12)
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            r1.setLeftBottomText(r12)
            goto L10f
        Lf6:
            int r1 = r12.getPlayNumber()
            float r1 = (float) r1
            java.lang.String r1 = com.one.cucumber.utils.C10724x.m36001a(r1)
            com.one.cucumber.entity.rank.RankBigBean r1 = r0.setLeftBottomText(r1)
            int r12 = r12.getCollectNumber()
            float r12 = (float) r12
            java.lang.String r12 = com.one.cucumber.utils.C10724x.m36001a(r12)
            r1.setRightBottomText(r12)
        L10f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.p292ui.main.CommonRankFragment.m39630d(com.one.cucumber.entity.RankBean):com.one.cucumber.entity.rank.RankSmallBean");
    }

    @Override // com.one.cucumber.adapter.RankRecycleAdapter.AbstractC8705c
    /* renamed from: a */
    public void mo39648a(int i, int i2) {
        if (i == 2) {
            RankBigBean rankBigBean = (RankBigBean) this.f32237m.m41830a().get(i2);
            C8932e.m41311a(C9025c.C9032ae.f29789a, "榜单结果", "榜单结果", m39635c(), m39641b(), rankBigBean.getMovId() + C10724x.m35987d(rankBigBean.getTitle()));
            VideoPlayActivity.m37181a(getActivity(), rankBigBean.getMovId(), rankBigBean.getTitle(), rankBigBean.getAddressBean());
        } else if (i == 3) {
            RankSmallBean rankSmallBean = (RankSmallBean) this.f32237m.m41830a().get(i2);
            C8932e.m41311a(C9025c.C9032ae.f29789a, "榜单结果", "榜单结果", m39635c(), m39641b(), rankSmallBean.getMovId() + C10724x.m35987d(rankSmallBean.getTitle()));
            VideoPlayActivity.m37181a(getActivity(), rankSmallBean.getMovId(), rankSmallBean.getTitle(), rankSmallBean.getAddressBean());
        } else if (i == 4) {
            String keyWord = ((RankTrendingBean) this.f32237m.m41830a().get(i2)).getKeyWord();
            C8932e.m41311a(C9025c.C9032ae.f29789a, "榜单结果", "榜单结果", m39635c(), m39641b(), keyWord);
            SearchActivity.m38172a(getContext(), keyWord);
        } else if (i == 5) {
            RankActressBean rankActressBean = (RankActressBean) this.f32237m.m41830a().get(i2);
            C8932e.m41311a(C9025c.C9032ae.f29789a, "榜单结果", "榜单结果", m39635c(), m39641b(), rankActressBean.getStarId() + rankActressBean.getName());
            UserSpaceActivity.m38662a(getActivity(), rankActressBean.getMyInviteCode());
        }
    }

    /* renamed from: a */
    public void m39651a() {
        C8932e.m41311a(C9025c.C9032ae.f29789a, C9025c.C9032ae.C9033a.f29790a, C9025c.C9032ae.C9033a.f29791b, m39635c(), m39641b());
    }

    /* renamed from: b */
    private String m39641b() {
        int i = this.f32236l;
        return i != 1 ? i != 2 ? i != 3 ? "" : "月榜" : "周榜" : "日榜";
    }

    /* renamed from: c */
    private String m39635c() {
        switch (this.f32235k) {
            case 1:
                return "观影榜";
            case 2:
                return "新片榜";
            case 3:
                return "撸sir榜";
            case 4:
                return "吐槽榜";
            case 5:
                return "热搜榜";
            case 6:
                return "女优榜";
            default:
                return "";
        }
    }
}
