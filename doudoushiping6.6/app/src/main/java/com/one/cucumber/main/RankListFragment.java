package com.one.cucumber.main;

import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.RankBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.main.RankListFragment;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.widget.GridItemDecoration;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p026c.p027a.C1002b;

/* loaded from: classes4.dex */
public class RankListFragment extends BaseRecyclerViewFragment {

    /* renamed from: d */
    private static final String f30437d = "lazy";

    /* renamed from: a */
    private View f30438a;

    /* renamed from: b */
    private boolean f30439b;

    /* renamed from: g */
    private C9191d f30443g;

    /* renamed from: i */
    private Gloading.Holder f30445i;

    /* renamed from: c */
    private boolean f30440c = true;

    /* renamed from: e */
    private Map<Integer, C9188a> f30441e = new HashMap();

    /* renamed from: f */
    private int f30442f = 6;

    /* renamed from: h */
    private int[] f30444h = {1, 5, 2, 3, 6, 4};

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
    }

    /* renamed from: d */
    static /* synthetic */ int m40912d(RankListFragment rankListFragment) {
        int i = rankListFragment.f30442f;
        rankListFragment.f30442f = i - 1;
        return i;
    }

    /* renamed from: a */
    public static RankListFragment m40916a(boolean z) {
        RankListFragment rankListFragment = new RankListFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f30437d, z);
        rankListFragment.setArguments(bundle);
        return rankListFragment;
    }

    /* renamed from: a */
    public static RankListFragment m40919a() {
        return m40916a(true);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f30439b = arguments != null && arguments.getBoolean(f30437d);
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view = this.f30438a;
        if (view != null) {
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f30438a);
            }
        } else {
            this.f30438a = super.onCreateView(layoutInflater, viewGroup, bundle);
            this.f30445i = Gloading.getDefault().wrap(this.f30438a).withRetry(new Runnable() { // from class: com.one.cucumber.main.-$$Lambda$imOl5pTpv7_vvWsPbwp-XEBd7VI
                @Override // java.lang.Runnable
                public final void run() {
                    RankListFragment.this.refresh();
                }
            });
            initView();
            if (!this.f30439b) {
                refresh();
            } else if (this.f30440c && this.isVisibleToUser) {
                refresh();
            }
        }
        return this.f30445i.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (this.f30439b) {
            refresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f30445i.showLoading();
        this.f30442f = 6;
        for (int i : this.f30444h) {
            m40918a(i);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        super.initView();
        this.f30443g = new C9191d(C8607R.C8611layout.item_home_rank);
        this.recyclerView.addItemDecoration(new GridItemDecoration.C10933a(getActivity()).m35328d(C8607R.dimen.dimen_20).m35329c(C8607R.dimen.dimen_1).m35333a(C8607R.color.background).m35332a(true).m35335a());
        this.recyclerView.setAdapter(this.f30443g);
        this.refreshLayout.mo33368b(false);
        this.refreshLayout.mo33353f(false);
    }

    /* renamed from: a */
    private void m40918a(final int i) {
        String str;
        switch (i) {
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
            default:
                return;
        }
        boolean z = (i == 5 || i == 6) ? false : true;
        C8940b.m41306a(str, RankBean.class).m41254a(1).m41250a("type", (Object) 1).m41249a(ShortVideoSecondLevelActivity.f35061e, 1, z).m41249a(RequestParams.PAGE_SIZE, 10, z).m41253a(new RequestCallback<RankBean>() { // from class: com.one.cucumber.main.RankListFragment.1
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<RankBean> baseModel2, boolean z2) {
                ArrayList<RankBean> arrayList = baseModel2.dataList;
                int i2 = 0;
                while (i2 < arrayList.size()) {
                    i2++;
                    arrayList.get(i2).setRanking(i2);
                }
                arrayList.add(null);
                RankListFragment.this.f30441e.put(Integer.valueOf(i), new C9188a(i, arrayList));
                if (RankListFragment.this.f30441e.size() == RankListFragment.this.f30442f) {
                    RankListFragment.this.m40915b();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                RankListFragment.m40912d(RankListFragment.this);
                if (RankListFragment.this.f30441e.size() == RankListFragment.this.f30442f && RankListFragment.this.f30442f != 0) {
                    RankListFragment.this.m40915b();
                } else if (RankListFragment.this.f30442f == 0) {
                    RankListFragment.this.f30445i.showNetError();
                }
                C1002b.m70391a("asdjkqwgic").mo70346e("%s", Integer.valueOf(RankListFragment.this.f30442f));
            }
        });
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_list_rank;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.ll_search);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40915b() {
        this.refreshLayout.mo33366c();
        this.refreshLayout.mo33368b(false);
        this.refreshLayout.mo33353f(false);
        ArrayList arrayList = new ArrayList();
        if (this.f30441e.get(1) != null) {
            arrayList.add(this.f30441e.get(1));
        }
        if (this.f30441e.get(5) != null) {
            arrayList.add(this.f30441e.get(5));
        }
        if (this.f30441e.get(2) != null) {
            arrayList.add(this.f30441e.get(2));
        }
        if (this.f30441e.get(3) != null && !C10680c.m36258z()) {
            arrayList.add(this.f30441e.get(3));
        }
        if (this.f30441e.get(6) != null && !C10680c.m36258z()) {
            arrayList.add(this.f30441e.get(6));
        }
        if (this.f30441e.get(4) != null) {
            arrayList.add(this.f30441e.get(4));
        }
        this.f30443g.setNewData(arrayList);
        this.f30445i.showLoadSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.main.RankListFragment$d */
    /* loaded from: classes4.dex */
    public class C9191d extends BaseQuickAdapter<C9188a, BaseViewHolder> {
        C9191d(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, final C9188a aVar) {
            String str;
            switch (aVar.f30448a) {
                case 1:
                    str = RankListFragment.this.getString(C8607R.string.rank_movie);
                    break;
                case 2:
                    str = RankListFragment.this.getString(C8607R.string.rank_new_film);
                    break;
                case 3:
                    str = RankListFragment.this.getString(C8607R.string.rank_lusir);
                    break;
                case 4:
                    str = RankListFragment.this.getString(C8607R.string.rank_tease);
                    break;
                case 5:
                    str = RankListFragment.this.getString(C8607R.string.rank_trending);
                    break;
                case 6:
                    str = RankListFragment.this.getString(C8607R.string.rank_actress);
                    break;
                default:
                    return;
            }
            baseViewHolder.setText(C8607R.C8610id.tv_title, str);
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C8607R.C8610id.recyclerView);
            recyclerView.setLayoutManager(new LinearLayoutManager(RankListFragment.this.getContext(), 0, false));
            GridItemDecoration a = new GridItemDecoration.C10933a(RankListFragment.this.getActivity()).m35328d(C8607R.dimen.dimen_1).m35329c(C8607R.dimen.dp_0).m35333a(C8607R.color.background).m35332a(false).m35335a();
            if (recyclerView.getItemDecorationCount() <= 0) {
                recyclerView.addItemDecoration(a);
            }
            C9189b bVar = new C9189b(C8607R.C8611layout.item_home_rank_detail);
            recyclerView.setAdapter(bVar);
            ArrayList arrayList = new ArrayList();
            Iterator<RankBean> it2 = aVar.f30449b.iterator();
            while (it2.hasNext()) {
                arrayList.add(new C9190c(aVar.f30448a, it2.next()));
            }
            bVar.addData((Collection) arrayList);
            baseViewHolder.getView(C8607R.C8610id.iv_more).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.-$$Lambda$RankListFragment$d$qLaaMFfVQoy0kqI850J5NgMB_LM
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankListFragment.C9191d.this.m40905a(aVar, view);
                }
            });
            bVar.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.main.-$$Lambda$RankListFragment$d$jLDzQD160Mg30WbD6y_grjoiARc
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    RankListFragment.C9191d.this.m40904a(aVar, baseQuickAdapter, view, i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40905a(C9188a aVar, View view) {
            RankActivity.m40920a(RankListFragment.this.getContext(), aVar.f30448a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40904a(C9188a aVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            C9190c cVar = (C9190c) baseQuickAdapter.getData().get(i);
            if (cVar.f30453b == null) {
                RankActivity.m40920a(RankListFragment.this.getContext(), aVar.f30448a);
                return;
            }
            switch (cVar.f30452a) {
                case 1:
                case 2:
                case 3:
                case 4:
                    VideoPlayActivity.m37181a(RankListFragment.this.getActivity(), cVar.f30453b.getMovId(), cVar.f30453b.getName(), cVar.f30453b.getAddressBean());
                    return;
                case 5:
                    SearchActivity.m38172a(RankListFragment.this.getContext(), cVar.f30453b.getKeyWord());
                    return;
                case 6:
                    UserSpaceActivity.m38662a(RankListFragment.this.getActivity(), cVar.f30453b.getMyInviteCode());
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.main.RankListFragment$b */
    /* loaded from: classes4.dex */
    public class C9189b extends BaseQuickAdapter<C9190c, BaseViewHolder> {
        /* renamed from: a */
        private float m40910a(float f) {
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

        public C9189b(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't wrap try/catch for region: R(13:11|(1:20)(1:(2:15|(1:17)(1:18))(1:19))|21|(3:56|23|24)|25|(1:27)(1:(1:29)(1:30))|31|(2:54|32)|(4:(10:34|35|52|36|50|38|(1:40)|58|41|(2:43|44)(1:60))|58|41|(0)(0))|37|50|38|(0)) */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0210 A[Catch: Exception -> 0x021b, TRY_LEAVE, TryCatch #0 {Exception -> 0x021b, blocks: (B:38:0x0206, B:40:0x0210), top: B:50:0x0206 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0225 A[Catch: Exception -> 0x0232, TRY_LEAVE, TryCatch #4 {Exception -> 0x0232, blocks: (B:41:0x021b, B:43:0x0225), top: B:58:0x021b }] */
        /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void convert(com.chad.library.adapter.base.BaseViewHolder r19, com.one.cucumber.main.RankListFragment.C9190c r20) {
            /*
                Method dump skipped, instructions count: 563
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.main.RankListFragment.C9189b.convert(com.chad.library.adapter.base.BaseViewHolder, com.one.cucumber.main.RankListFragment$c):void");
        }

        /* renamed from: a */
        private void m40908a(int i, BaseViewHolder baseViewHolder) {
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                    baseViewHolder.setVisible(C8607R.C8610id.tv_num, true).setVisible(C8607R.C8610id.tv_trending, false).setVisible(C8607R.C8610id.tv_popularity, false).setVisible(C8607R.C8610id.tv_play_times, true).setVisible(C8607R.C8610id.tv_time, true).setGone(C8607R.C8610id.tv_title, true).setVisible(C8607R.C8610id.iv_mask, true).setVisible(C8607R.C8610id.iv_cover, true).setVisible(C8607R.C8610id.iv_arrow, false).setVisible(C8607R.C8610id.rating_bar, false).setVisible(C8607R.C8610id.tv_name, false);
                    return;
                case 5:
                    baseViewHolder.setVisible(C8607R.C8610id.tv_num, true).setVisible(C8607R.C8610id.tv_trending, true).setVisible(C8607R.C8610id.tv_popularity, true).setVisible(C8607R.C8610id.tv_play_times, false).setVisible(C8607R.C8610id.tv_time, false).setGone(C8607R.C8610id.tv_title, false).setVisible(C8607R.C8610id.iv_mask, false).setVisible(C8607R.C8610id.iv_cover, true).setVisible(C8607R.C8610id.iv_arrow, true).setVisible(C8607R.C8610id.rating_bar, false).setVisible(C8607R.C8610id.tv_name, false);
                    return;
                case 6:
                    baseViewHolder.setGone(C8607R.C8610id.ll_info, false);
                    baseViewHolder.setGone(C8607R.C8610id.cv_more, false);
                    baseViewHolder.setGone(C8607R.C8610id.cv_actor, true);
                    baseViewHolder.setGone(C8607R.C8610id.tv_title, false);
                    return;
                default:
                    return;
            }
        }

        /* renamed from: a */
        private int m40909a(int i) {
            if (i == 1) {
                return C8607R.C8609drawable.ranked_no1_label;
            }
            if (i == 2) {
                return C8607R.C8609drawable.ranked_no2_label;
            }
            if (i == 3) {
                return C8607R.C8609drawable.ranked_no3_label;
            }
            return C8607R.C8609drawable.ranked_default_label;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.main.RankListFragment$a */
    /* loaded from: classes4.dex */
    public class C9188a {

        /* renamed from: a */
        int f30448a;

        /* renamed from: b */
        ArrayList<RankBean> f30449b;

        public C9188a(int i, ArrayList<RankBean> arrayList) {
            this.f30448a = i;
            this.f30449b = arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.main.RankListFragment$c */
    /* loaded from: classes4.dex */
    public class C9190c {

        /* renamed from: a */
        int f30452a;

        /* renamed from: b */
        RankBean f30453b;

        public C9190c(int i, RankBean rankBean) {
            this.f30452a = i;
            this.f30453b = rankBean;
        }
    }
}
