package com.one.cucumber.p292ui.main;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Message;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8779g;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.entity.main.PaySortBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.main.CommonGridRecyclerViewFragment;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.search.SearchActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.utils.C10621ae;
import com.one.cucumber.utils.C10706l;
import com.one.cucumber.utils.C10724x;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import com.zhouwei.mzbanner.MZBannerView;
import com.zhouwei.mzbanner.p458a.AbstractC17441a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.ui.main.TabFragment */
/* loaded from: classes4.dex */
public class TabFragment extends BaseFragment {

    /* renamed from: a */
    private static final int f32715a = 1;

    /* renamed from: b */
    private static final String f32716b = "id";

    /* renamed from: c */
    private static final String f32717c = "name";

    /* renamed from: d */
    private static final String f32718d = "lazy";

    /* renamed from: e */
    private LinearLayout f32719e;

    /* renamed from: f */
    private RelativeLayout f32720f;

    /* renamed from: g */
    private TextView f32721g;

    /* renamed from: h */
    private ImageView f32722h;

    /* renamed from: i */
    private ArrayList<PaySortBean> f32723i;

    /* renamed from: j */
    private BaseQuickAdapter<PaySortBean, BaseViewHolder> f32724j;

    /* renamed from: k */
    private AbstractC11536j f32725k;

    /* renamed from: l */
    private LinearLayout f32726l;

    /* renamed from: m */
    private int f32727m;

    /* renamed from: n */
    private String f32728n;

    /* renamed from: p */
    private int f32730p;

    /* renamed from: q */
    private int f32731q;

    /* renamed from: r */
    private MZBannerView f32732r;

    /* renamed from: s */
    private int f32733s;

    /* renamed from: u */
    private List<MovBean> f32735u;

    /* renamed from: v */
    private Gloading.Holder f32736v;

    /* renamed from: o */
    private int f32729o = 2;

    /* renamed from: t */
    private boolean f32734t = true;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_pay_tab;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.rl_sort, C8607R.C8610id.layout_search);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32719e = (LinearLayout) findViewById(C8607R.C8610id.ll_search);
        this.f32720f = (RelativeLayout) findViewById(C8607R.C8610id.rl_sort);
        this.f32721g = (TextView) findViewById(C8607R.C8610id.tv_sort);
        this.f32722h = (ImageView) findViewById(C8607R.C8610id.iv_sort);
        this.f32725k = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f32726l = (LinearLayout) findViewById(C8607R.C8610id.ll_content);
        this.f32732r = (MZBannerView) findViewById(C8607R.C8610id.banner);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.rl_sort) {
            m39229b();
        } else if (id == C8607R.C8610id.layout_search) {
            SearchActivity.m38174a(this.mContext);
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f32727m = getArguments().getInt("id");
            this.f32728n = getArguments().getString("name");
            this.f32734t = getArguments().getBoolean(f32718d, true);
        }
        m39237a();
    }

    /* renamed from: a */
    public static TabFragment m39236a(int i) {
        TabFragment tabFragment = new TabFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        tabFragment.setArguments(bundle);
        return tabFragment;
    }

    /* renamed from: a */
    public static TabFragment m39234a(int i, String str, boolean z) {
        TabFragment tabFragment = new TabFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        bundle.putString("name", str);
        bundle.putBoolean(f32718d, z);
        tabFragment.setArguments(bundle);
        return tabFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f32732r.m18283a();
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        this.f32732r.m18276b();
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        setTopFocus(onCreateView);
        if (this.f32727m == -1) {
            this.f32719e.setVisibility(8);
        }
        this.f32732r.setIndicatorRes(C8607R.C8609drawable.shape_indicator_unselected, C8607R.C8609drawable.shape_indicator_selected);
        this.f32732r.setBannerPageClickListener(new MZBannerView.AbstractC17433a() { // from class: com.one.cucumber.ui.main.TabFragment.1
            @Override // com.zhouwei.mzbanner.MZBannerView.AbstractC17433a
            /* renamed from: a */
            public void mo18252a(View view, int i) {
                MovBean movBean = (MovBean) TabFragment.this.f32735u.get(i);
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30055d, TabFragment.this.f32728n, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
                VideoPlayActivity.m37181a(TabFragment.this.mContext, movBean.getId(), movBean.getMovName(), movBean.getAddress());
            }
        });
        this.f32725k.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.TabFragment.3
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(AbstractC11536j jVar) {
                jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.main.TabFragment.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TabFragment.this.m39227c();
                    }
                }, 500L);
            }
        });
        this.f32725k.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.main.TabFragment.4
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(AbstractC11536j jVar) {
                TabFragment.this.m39225d();
            }
        });
        if (!this.f32734t) {
            m39227c();
        }
        this.f32736v = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.TabFragment.5
            @Override // java.lang.Runnable
            public void run() {
            }
        });
        this.f32736v.showLoading();
        return this.f32736v.getWrapper();
    }

    /* renamed from: a */
    private void m39237a() {
        this.f32723i = new ArrayList<>();
        PaySortBean paySortBean = new PaySortBean();
        paySortBean.setName(getString(C8607R.string.txt_new));
        paySortBean.setChecked(true);
        this.f32723i.add(paySortBean);
        PaySortBean paySortBean2 = new PaySortBean();
        paySortBean2.setName(getString(C8607R.string.txt_most));
        this.f32723i.add(paySortBean2);
        PaySortBean paySortBean3 = new PaySortBean();
        paySortBean3.setName(getString(C8607R.string.txt_classify_type_most_like));
        this.f32723i.add(paySortBean3);
    }

    /* renamed from: b */
    private void m39229b() {
        this.f32722h.setImageResource(C8607R.C8609drawable.icon_classify_up);
        final PopupWindow popupWindow = new PopupWindow(getActivity());
        popupWindow.setWidth(-1);
        popupWindow.setHeight(-2);
        View inflate = LayoutInflater.from(getActivity()).inflate(C8607R.C8611layout.pay_layout_tab_sort_popupwindow, (ViewGroup) null);
        popupWindow.setContentView(inflate);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(false);
        popupWindow.setFocusable(true);
        popupWindow.showAsDropDown(this.f32720f, 0, 20);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.ui.main.TabFragment.6
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                TabFragment.this.f32722h.setImageResource(C8607R.C8609drawable.icon_classify_down);
            }
        });
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C8607R.C8610id.rv_comment);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f32724j = new BaseQuickAdapter<PaySortBean, BaseViewHolder>(C8607R.C8611layout.pay_layout_tab_sort_popupwindow_item, this.f32723i) { // from class: com.one.cucumber.ui.main.TabFragment.7
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, PaySortBean paySortBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_name, paySortBean.getName());
                for (int i = 0; i < TabFragment.this.f32723i.size(); i++) {
                    baseViewHolder.setTextColor(C8607R.C8610id.tv_name, TabFragment.this.getResources().getColor(C8607R.color.dd_desc));
                    baseViewHolder.setVisible(C8607R.C8610id.iv_checked, false);
                }
                if (paySortBean.isChecked()) {
                    baseViewHolder.setTextColor(C8607R.C8610id.tv_name, TabFragment.this.getResources().getColor(C8607R.color.dd_title));
                    baseViewHolder.setVisible(C8607R.C8610id.iv_checked, true);
                }
            }
        };
        recyclerView.setAdapter(this.f32724j);
        this.f32724j.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.TabFragment.8
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                for (int i2 = 0; i2 < TabFragment.this.f32723i.size(); i2++) {
                    ((PaySortBean) TabFragment.this.f32723i.get(i2)).setChecked(false);
                }
                ((PaySortBean) TabFragment.this.f32723i.get(i)).setChecked(true);
                TabFragment.this.f32721g.setText(((PaySortBean) TabFragment.this.f32723i.get(i)).getName());
                if (i == 0) {
                    TabFragment.this.f32729o = 2;
                } else if (i == 1) {
                    TabFragment.this.f32729o = 1;
                } else if (i == 2) {
                    TabFragment.this.f32729o = 3;
                }
                TabFragment.this.f32725k.mo33349h();
                popupWindow.dismiss();
            }
        });
    }

    /* renamed from: a */
    public void m39235a(int i, int i2) {
        this.f32725k.mo33368b(true);
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29123S);
        int i3 = this.f32727m;
        if (i3 != -1) {
            cucumberParams.addParameter(NavActivity.f31012a, Integer.valueOf(i3));
        }
        cucumberParams.addParameter("filter", Integer.valueOf(this.f32729o));
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<MovBean>>() { // from class: com.one.cucumber.ui.main.TabFragment.9
        }.getType()));
    }

    /* renamed from: a */
    public void m39231a(ArrayList<MovBean> arrayList) {
        List<MovBean> list;
        if (arrayList == null || arrayList.size() == 0) {
            this.f32725k.mo33368b(false);
            if (this.f32733s == 1) {
                this.f32736v.showEmpty();
                return;
            }
            return;
        }
        this.f32736v.showLoadSuccess();
        CommonGridRecyclerViewFragment.AbstractC9129a aVar = new CommonGridRecyclerViewFragment.AbstractC9129a() { // from class: com.one.cucumber.ui.main.TabFragment.10
            @Override // com.one.cucumber.main.CommonGridRecyclerViewFragment.AbstractC9129a
            /* renamed from: a */
            public void mo36169a() {
            }

            @Override // com.one.cucumber.main.CommonGridRecyclerViewFragment.AbstractC9129a
            /* renamed from: b */
            public void mo36167b() {
            }

            @Override // com.one.cucumber.main.CommonGridRecyclerViewFragment.AbstractC9129a
            /* renamed from: a */
            public void mo36168a(MovBean movBean) {
                C8932e.m41311a("首页", C9025c.C9089w.C9098i.f30052a, C9025c.C9089w.C9098i.f30055d, TabFragment.this.f32728n, movBean.getId() + C10724x.m35987d(movBean.getMovName()));
            }
        };
        if (this.f32733s == 1) {
            this.f32726l.removeAllViews();
            if (arrayList.size() >= 3) {
                m39230a(arrayList.subList(0, 3));
                if (arrayList.size() >= 7) {
                    C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 0, 2, arrayList.subList(3, 7), false, false, false, aVar);
                    if (arrayList.size() >= 14) {
                        C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(7, 14), false, false, false, aVar);
                        if (arrayList.size() >= 19) {
                            C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(14, 19), false, false, false, aVar);
                            C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(19, arrayList.size()), false, false, false, aVar);
                            return;
                        }
                        C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(14, arrayList.size()), false, false, false, aVar);
                        return;
                    }
                    C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(7, arrayList.size()), false, false, false, aVar);
                    return;
                }
                C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 0, 2, arrayList.subList(3, arrayList.size()), false, false, false, aVar);
                return;
            }
            m39230a((List<MovBean>) arrayList);
            return;
        }
        int i = 12;
        int size = arrayList.size() / 12;
        if ((arrayList.size() & 12) != 0) {
            size++;
        }
        int i2 = size;
        int i3 = 0;
        while (i3 < i2) {
            if (i3 == i2 - 1) {
                list = arrayList.subList(i3 * 12, arrayList.size());
            } else {
                list = arrayList.subList(i3 * 12, (i3 + 1) * i);
            }
            List<MovBean> list2 = list;
            if (list2.size() >= 5) {
                i2 = i2;
                C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(0, 5), false, false, false, aVar);
                C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(5, list2.size()), false, false, false, aVar);
                i3++;
                i = 12;
            } else {
                C10706l.m36171a(this.mContext, getFragmentManager(), this.f32726l, C10621ae.m36669a(), -1, "", 2, 2, arrayList.subList(0, list2.size()), false, false, false, aVar);
                return;
            }
        }
    }

    /* renamed from: a */
    private void m39230a(List<MovBean> list) {
        this.f32735u = list;
        this.f32732r.setPages(list, new AbstractC17441a<C8779g>() { // from class: com.one.cucumber.ui.main.TabFragment.2
            /* renamed from: a */
            public C8779g createViewHolder() {
                return new C8779g();
            }
        });
        this.f32732r.m18283a();
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        if (this.f32733s == 1) {
            this.f32725k.mo33366c();
            this.f32725k.mo33368b(false);
        } else {
            this.f32725k.mo33363d();
        }
        if (this.f32726l.getChildCount() == 0) {
            this.f32736v.showEmpty();
        }
        return super.handleResponseError(message);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        int i = this.f32733s;
        if (i == 1) {
            this.f32725k.mo33366c();
        } else if (i == this.f32730p) {
            this.f32725k.mo33355f();
            this.f32725k.mo33328t(true);
        } else {
            this.f32725k.mo33328t(false);
            this.f32725k.mo33363d();
        }
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 1) {
            this.f32730p = baseModel.pageCount;
            m39231a((ArrayList) baseModel.obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m39227c() {
        this.f32725k.mo33368b(true);
        this.f32731q = 14;
        this.f32733s = 1;
        this.f32725k.mo33328t(false);
        m39235a(this.f32733s, this.f32731q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m39225d() {
        this.f32731q = 12;
        this.f32733s++;
        m39235a(this.f32733s, this.f32731q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m39227c();
    }
}
