package com.one.cucumber.p292ui.video;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.Toolbar;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.SmallVideoAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.Type;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.event.RefreshVideoList;
import com.one.cucumber.entity.main.ClassifyBean;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.LocalBean;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.entity.main.WrapClassifyBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.widget.C10987aa;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.shuyu.gsyvideoplayer.C11665e;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.DbManager;

/* renamed from: com.one.cucumber.ui.video.SmallVideoFragment */
/* loaded from: classes4.dex */
public class SmallVideoFragment extends BaseRecyclerViewFragment {

    /* renamed from: m */
    private static final int f35236m = 1;

    /* renamed from: n */
    private static final int f35237n = 2;

    /* renamed from: x */
    private static final String f35238x = "moduleId";

    /* renamed from: y */
    private static final String f35239y = "classifyId";

    /* renamed from: z */
    private static final String f35240z = "title";

    /* renamed from: C */
    private String f35243C;

    /* renamed from: D */
    private List<WrapClassifyBean> f35244D;

    /* renamed from: E */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f35245E;

    /* renamed from: F */
    private List<WrapClassifyBean> f35246F;

    /* renamed from: G */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f35247G;

    /* renamed from: H */
    private List<WrapClassifyBean> f35248H;

    /* renamed from: I */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f35249I;

    /* renamed from: J */
    private List<WrapClassifyBean> f35250J;

    /* renamed from: K */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f35251K;

    /* renamed from: L */
    private List<WrapClassifyBean> f35252L;

    /* renamed from: M */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> f35253M;

    /* renamed from: N */
    private WrapClassifyBean f35254N;

    /* renamed from: O */
    private WrapClassifyBean f35255O;

    /* renamed from: P */
    private WrapClassifyBean f35256P;

    /* renamed from: Q */
    private WrapClassifyBean f35257Q;

    /* renamed from: R */
    private WrapClassifyBean f35258R;

    /* renamed from: S */
    private Gloading.Holder f35259S;

    /* renamed from: T */
    private Gloading.Holder f35260T;

    /* renamed from: U */
    private DbManager f35261U;

    /* renamed from: a */
    SmallVideoAdapter f35264a;

    /* renamed from: b */
    ArrayList f35265b;

    /* renamed from: c */
    AppBarLayout f35266c;

    /* renamed from: d */
    TextView f35267d;

    /* renamed from: e */
    Toolbar f35268e;

    /* renamed from: f */
    CollapsingToolbarLayout f35269f;

    /* renamed from: g */
    RelativeLayout f35270g;

    /* renamed from: h */
    TextView f35271h;

    /* renamed from: i */
    RelativeLayout f35272i;

    /* renamed from: j */
    AppBarLayout f35273j;

    /* renamed from: k */
    private View f35274k;

    /* renamed from: l */
    private AbstractC11536j f35275l;

    /* renamed from: s */
    private RecyclerView f35280s;

    /* renamed from: t */
    private RecyclerView f35281t;

    /* renamed from: u */
    private RecyclerView f35282u;

    /* renamed from: v */
    private RecyclerView f35283v;

    /* renamed from: w */
    private RecyclerView f35284w;

    /* renamed from: o */
    private int f35276o = 1;

    /* renamed from: p */
    private int f35277p = 10;

    /* renamed from: q */
    private int f35278q = 0;

    /* renamed from: r */
    private boolean f35279r = false;

    /* renamed from: A */
    private int f35241A = -1;

    /* renamed from: B */
    private int f35242B = -1;

    /* renamed from: V */
    private int f35262V = 0;

    /* renamed from: W */
    private int f35263W = 2;

    /* renamed from: a */
    public static SmallVideoFragment m37302a(int i, int i2, String str) {
        SmallVideoFragment smallVideoFragment = new SmallVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f35238x, i);
        bundle.putInt(f35239y, i2);
        bundle.putString("title", str);
        smallVideoFragment.setArguments(bundle);
        return smallVideoFragment;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        m37279d();
        if (getArguments() != null) {
            this.f35241A = getArguments().getInt(f35238x, -1);
            this.f35242B = getArguments().getInt(f35239y, -1);
            this.f35243C = getArguments().getString("title", "");
        }
        this.f35265b = new ArrayList();
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f35274k = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f35264a = new SmallVideoAdapter(this.mContext);
        this.f35264a.m41761a(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.1
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
                if (obj != null) {
                    SmallVideoFragment.this.parentInitSpeed((TextView) obj);
                }
            }
        }, new AbstractC10557i() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.9
            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35460a(Object obj) {
            }

            @Override // com.one.cucumber.p292ui.video.AbstractC10557i
            /* renamed from: a */
            public void mo35459a(Object obj, Object obj2) {
                if (obj != null && obj2 != null) {
                    final int intValue = ((Integer) obj).intValue();
                    final String str = (String) obj2;
                    C10987aa.m35112a((Activity) SmallVideoFragment.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.9.1
                        @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                        public void refreshAction(Object obj3) {
                            if (obj3 != null) {
                                SmallVideoFragment smallVideoFragment = SmallVideoFragment.this;
                                String string = SmallVideoFragment.this.getString(C8607R.string.unable_to_player);
                                smallVideoFragment.requestUserFeedBack(string, str + "", intValue);
                            }
                        }
                    });
                }
            }
        }, new AbstractC10556h() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.10
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public void refreshAction(Object obj) {
            }
        }, false);
        this.recyclerView.setAdapter(this.f35264a);
        this.f35260T = Gloading.getDefault().wrap(this.f35272i).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.11
            @Override // java.lang.Runnable
            public void run() {
                SmallVideoFragment.this.f35276o = 1;
                SmallVideoFragment.this.f35279r = false;
                SmallVideoFragment.this.m37283c();
            }
        });
        this.f35259S = Gloading.getDefault().wrap(this.f35274k).withRetry(new Runnable() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.12
            @Override // java.lang.Runnable
            public void run() {
                SmallVideoFragment.this.m37305a();
                SmallVideoFragment.this.m37291b();
            }
        });
        this.f35259S.showLoading();
        m37283c();
        return this.f35259S.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37283c() {
        m37276e();
        m37273f();
        m37305a();
        m37291b();
    }

    /* renamed from: d */
    private void m37279d() {
        this.f35244D = new ArrayList();
        this.f35246F = new ArrayList();
        this.f35248H = new ArrayList();
        this.f35250J = new ArrayList();
        this.f35252L = new ArrayList();
        WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
        wrapClassifyBean.setName(getString(C8607R.string.txt_classify_type_most_new));
        wrapClassifyBean.setLocalId(2);
        wrapClassifyBean.setSelected(true);
        this.f35254N = wrapClassifyBean;
        this.f35244D.add(wrapClassifyBean);
        WrapClassifyBean wrapClassifyBean2 = new WrapClassifyBean();
        wrapClassifyBean2.setName(getString(C8607R.string.txt_classify_type_most_watch));
        wrapClassifyBean2.setLocalId(1);
        this.f35244D.add(wrapClassifyBean2);
        WrapClassifyBean wrapClassifyBean3 = new WrapClassifyBean();
        wrapClassifyBean3.setName(getString(C8607R.string.txt_classify_type_most_like));
        wrapClassifyBean3.setLocalId(3);
        this.f35244D.add(wrapClassifyBean3);
        WrapClassifyBean wrapClassifyBean4 = new WrapClassifyBean();
        wrapClassifyBean4.setName(getString(C8607R.string.txt_classify_time_all));
        wrapClassifyBean4.setLocalId(-1);
        wrapClassifyBean4.setSelected(true);
        this.f35257Q = wrapClassifyBean4;
        this.f35250J.add(wrapClassifyBean4);
        WrapClassifyBean wrapClassifyBean5 = new WrapClassifyBean();
        wrapClassifyBean5.setName(getString(C8607R.string.txt_classify_time_0_5));
        wrapClassifyBean5.setStartMin(0);
        wrapClassifyBean5.setEndMin(5);
        this.f35250J.add(wrapClassifyBean5);
        WrapClassifyBean wrapClassifyBean6 = new WrapClassifyBean();
        wrapClassifyBean6.setName(getString(C8607R.string.txt_classify_time_5_10));
        wrapClassifyBean6.setStartMin(5);
        wrapClassifyBean6.setEndMin(10);
        this.f35250J.add(wrapClassifyBean6);
        WrapClassifyBean wrapClassifyBean7 = new WrapClassifyBean();
        wrapClassifyBean7.setName(getString(C8607R.string.txt_classify_time_10_20));
        wrapClassifyBean7.setStartMin(10);
        wrapClassifyBean7.setEndMin(20);
        this.f35250J.add(wrapClassifyBean7);
        WrapClassifyBean wrapClassifyBean8 = new WrapClassifyBean();
        wrapClassifyBean8.setName(getString(C8607R.string.txt_classify_time_20_30));
        wrapClassifyBean8.setStartMin(20);
        wrapClassifyBean8.setEndMin(30);
        this.f35250J.add(wrapClassifyBean8);
        WrapClassifyBean wrapClassifyBean9 = new WrapClassifyBean();
        wrapClassifyBean9.setName(getString(C8607R.string.txt_classify_time_30));
        wrapClassifyBean9.setStartMin(30);
        this.f35250J.add(wrapClassifyBean9);
        WrapClassifyBean wrapClassifyBean10 = new WrapClassifyBean();
        wrapClassifyBean10.setName(getString(C8607R.string.txt_classify_date_all));
        wrapClassifyBean10.setLocalId(-1);
        wrapClassifyBean10.setSelected(true);
        this.f35258R = wrapClassifyBean10;
        this.f35252L.add(wrapClassifyBean10);
        WrapClassifyBean wrapClassifyBean11 = new WrapClassifyBean();
        wrapClassifyBean11.setName(getString(C8607R.string.txt_classify_date_one_day));
        wrapClassifyBean11.setDayFrom(1);
        this.f35252L.add(wrapClassifyBean11);
        WrapClassifyBean wrapClassifyBean12 = new WrapClassifyBean();
        wrapClassifyBean12.setName(getString(C8607R.string.txt_classify_date_one_week));
        wrapClassifyBean12.setDayFrom(7);
        this.f35252L.add(wrapClassifyBean12);
        WrapClassifyBean wrapClassifyBean13 = new WrapClassifyBean();
        wrapClassifyBean13.setName(getString(C8607R.string.txt_classify_date_two_week));
        wrapClassifyBean13.setDayFrom(14);
        this.f35252L.add(wrapClassifyBean13);
        WrapClassifyBean wrapClassifyBean14 = new WrapClassifyBean();
        wrapClassifyBean14.setName(getString(C8607R.string.txt_classify_date_one_month));
        wrapClassifyBean14.setDayFrom(30);
        this.f35252L.add(wrapClassifyBean14);
        WrapClassifyBean wrapClassifyBean15 = new WrapClassifyBean();
        wrapClassifyBean15.setName(getString(C8607R.string.txt_classify_date_one_year));
        wrapClassifyBean15.setDayFrom(365);
        this.f35252L.add(wrapClassifyBean15);
        WrapClassifyBean wrapClassifyBean16 = new WrapClassifyBean();
        wrapClassifyBean16.setName(getString(C8607R.string.txt_classify_all_classify));
        wrapClassifyBean16.setLocalId(-1);
        wrapClassifyBean16.setSelected(true);
        this.f35255O = wrapClassifyBean16;
        this.f35246F.add(wrapClassifyBean16);
        WrapClassifyBean wrapClassifyBean17 = new WrapClassifyBean();
        wrapClassifyBean17.setName(getString(C8607R.string.txt_classify_all_locate));
        wrapClassifyBean17.setLocalId(-1);
        wrapClassifyBean17.setSelected(true);
        this.f35256P = wrapClassifyBean17;
        this.f35248H.add(wrapClassifyBean17);
    }

    /* renamed from: e */
    private void m37276e() {
        this.f35271h.setText(this.f35243C);
        this.f35266c.addOnOffsetChangedListener(new AppBarLayout.AbstractC0347a() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.13
            @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
            public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                int i2 = -i;
                double d = i2;
                Double.isNaN(d);
                float f = (float) (d / 330.0d);
                if (f <= 0.0f) {
                    f = 0.0f;
                }
                if (i2 <= 200) {
                    SmallVideoFragment.this.f35267d.setAlpha(0.0f);
                    SmallVideoFragment.this.f35267d.setVisibility(8);
                    SmallVideoFragment.this.f35270g.setVisibility(8);
                } else if (i2 >= 300) {
                    SmallVideoFragment.this.f35267d.setAlpha(f);
                    SmallVideoFragment.this.f35267d.setVisibility(0);
                    SmallVideoFragment.this.f35270g.setVisibility(0);
                } else {
                    SmallVideoFragment.this.f35267d.setAlpha(f);
                    SmallVideoFragment.this.f35267d.setVisibility(0);
                    SmallVideoFragment.this.f35270g.setVisibility(0);
                }
            }
        });
        this.f35267d.setVisibility(0);
        this.f35269f.setExpandedTitleColor(getResources().getColor(C8607R.color.transparent));
        this.f35269f.setCollapsedTitleTextColor(getResources().getColor(C8607R.color.transparent));
    }

    /* renamed from: f */
    private void m37273f() {
        this.f35245E = m37293a(this.f35244D);
        this.f35247G = m37293a(this.f35246F);
        this.f35249I = m37293a(this.f35248H);
        this.f35251K = m37293a(this.f35250J);
        this.f35253M = m37293a(this.f35252L);
        m37301a(this.f35245E, this.f35244D);
        m37301a(this.f35247G, this.f35246F);
        m37301a(this.f35249I, this.f35248H);
        m37301a(this.f35251K, this.f35250J);
        m37301a(this.f35253M, this.f35252L);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        this.f35280s.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getActivity());
        linearLayoutManager2.setOrientation(0);
        this.f35281t.setLayoutManager(linearLayoutManager2);
        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(getActivity());
        linearLayoutManager3.setOrientation(0);
        this.f35282u.setLayoutManager(linearLayoutManager3);
        LinearLayoutManager linearLayoutManager4 = new LinearLayoutManager(getActivity());
        linearLayoutManager4.setOrientation(0);
        this.f35283v.setLayoutManager(linearLayoutManager4);
        LinearLayoutManager linearLayoutManager5 = new LinearLayoutManager(getActivity());
        linearLayoutManager5.setOrientation(0);
        this.f35284w.setLayoutManager(linearLayoutManager5);
        this.f35280s.setAdapter(this.f35245E);
        this.f35281t.setAdapter(this.f35247G);
        this.f35282u.setAdapter(this.f35249I);
        this.f35283v.setAdapter(this.f35251K);
        this.f35284w.setAdapter(this.f35253M);
    }

    /* renamed from: a */
    private BaseQuickAdapter<WrapClassifyBean, BaseViewHolder> m37293a(List<WrapClassifyBean> list) {
        return new BaseQuickAdapter<WrapClassifyBean, BaseViewHolder>(C8607R.C8611layout.item_video_search_tag_layout, list) { // from class: com.one.cucumber.ui.video.SmallVideoFragment.14
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, WrapClassifyBean wrapClassifyBean) {
                baseViewHolder.setText(C8607R.C8610id.tv_tag, wrapClassifyBean.getName());
                if (wrapClassifyBean.isSelected()) {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_tag, C8607R.C8609drawable.shape_30_left10_theme);
                } else {
                    baseViewHolder.setBackgroundRes(C8607R.C8610id.tv_tag, C8607R.C8609drawable.shape_cornor6_color_transparent);
                }
            }
        };
    }

    /* renamed from: a */
    private void m37301a(BaseQuickAdapter baseQuickAdapter, final List<WrapClassifyBean> list) {
        baseQuickAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.15
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter2, View view, int i) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    ((WrapClassifyBean) list.get(i2)).setSelected(false);
                }
                WrapClassifyBean wrapClassifyBean = (WrapClassifyBean) list.get(i);
                wrapClassifyBean.setSelected(true);
                if (baseQuickAdapter2 == SmallVideoFragment.this.f35245E) {
                    SmallVideoFragment.this.f35254N = wrapClassifyBean;
                } else if (baseQuickAdapter2 == SmallVideoFragment.this.f35247G) {
                    SmallVideoFragment.this.f35255O = wrapClassifyBean;
                } else if (baseQuickAdapter2 == SmallVideoFragment.this.f35249I) {
                    SmallVideoFragment.this.f35256P = wrapClassifyBean;
                } else if (baseQuickAdapter2 == SmallVideoFragment.this.f35251K) {
                    SmallVideoFragment.this.f35257Q = wrapClassifyBean;
                } else if (baseQuickAdapter2 == SmallVideoFragment.this.f35253M) {
                    SmallVideoFragment.this.f35258R = wrapClassifyBean;
                }
                SmallVideoFragment.this.f35276o = 1;
                SmallVideoFragment.this.f35279r = false;
                SmallVideoFragment.this.f35264a.m41760a((ArrayList<MovBean>) null);
                SmallVideoFragment.this.f35265b.clear();
                SmallVideoFragment.this.f35264a.notifyDataSetChanged();
                SmallVideoFragment smallVideoFragment = SmallVideoFragment.this;
                smallVideoFragment.m37304a(smallVideoFragment.f35276o);
                baseQuickAdapter2.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        int i = this.f35276o;
        if (i < this.f35278q) {
            this.f35276o = i + 1;
            this.f35279r = true;
            m37304a(this.f35276o);
            return;
        }
        this.f35275l.mo33328t(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f35276o = 1;
        this.f35279r = false;
        m37304a(this.f35276o);
    }

    /* renamed from: a */
    public void m37303a(int i, int i2) {
        m37290b(i, i2);
    }

    /* renamed from: b */
    public void m37290b(int i, int i2) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29116L);
        cucumberParams.addParameter(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i));
        cucumberParams.addParameter(RequestParams.PAGE_SIZE, Integer.valueOf(i2));
        cucumberParams.setAsJsonContent(true);
        cucumberParams.get(new CucumberCallback(this, 1, new TypeToken<ArrayList<MovBean>>() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.16
        }.getType()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m37294a(ArrayList<MovBean> arrayList) {
        ADBean a;
        if (this.f35276o == this.f35278q) {
            this.f35275l.mo33355f();
            this.f35275l.mo33328t(true);
        } else {
            this.f35275l.mo33363d();
            this.f35275l.mo33328t(false);
        }
        if (arrayList != null && arrayList.size() != 0) {
            m37267i();
            new ArrayList();
            if (this.f35279r) {
                ArrayList<MovBean> a2 = this.f35264a.m41766a();
                if (a2 != null) {
                    a2.addAll(arrayList);
                }
                this.f35279r = false;
                arrayList = a2;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    MovBean movBean = arrayList.get(i);
                    if (movBean.getType() == 0) {
                        movBean.setType(1);
                    }
                }
                this.f35265b = arrayList;
                if (C10606a.m36724b(3) != null) {
                    for (int i2 = 0; i2 < this.f35265b.size(); i2++) {
                        if (!(!(i2 == 4 || (i2 - 4) % 10 == 0) || ((Type) this.f35265b.get(i2)).getType() == 2 || (a = C10606a.m36737a(3)) == null)) {
                            a.setType(2);
                            this.f35265b.add(i2, a);
                        }
                    }
                }
                this.f35264a.m41760a(this.f35265b);
                this.f35264a.notifyDataSetChanged();
            }
        } else if (this.f35276o == 1) {
            m37269h();
            this.f35260T.showEmpty();
        }
    }

    /* renamed from: com.one.cucumber.ui.video.SmallVideoFragment$b */
    /* loaded from: classes4.dex */
    public class DialogInterface$OnClickListenerC10405b implements DialogInterface.OnClickListener {
        public DialogInterface$OnClickListenerC10405b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            PromoteActivity.m38495a(SmallVideoFragment.this.mContext);
        }
    }

    /* renamed from: com.one.cucumber.ui.video.SmallVideoFragment$a */
    /* loaded from: classes4.dex */
    public class C10404a {
        public C10404a() {
        }

        /* renamed from: a */
        public void m37256a(TextView textView) {
            SmallVideoFragment.this.parentInitSpeed(textView);
        }
    }

    /* renamed from: a */
    public void m37304a(int i) {
        if (i == 1) {
            this.f35260T.showLoading();
        }
        TextView textView = this.f35267d;
        textView.setText(this.f35254N.getName() + " · " + this.f35255O.getName() + " · " + this.f35256P.getName() + " · " + this.f35257Q.getName() + " · " + this.f35258R.getName());
        this.f35275l.mo33368b(true);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ShortVideoSecondLevelActivity.f35061e, i);
            jSONObject.put(RequestParams.PAGE_SIZE, 10);
            jSONObject.put("selectionType", 1);
            jSONObject.put(f35238x, this.f35241A);
            if (this.f35254N.getLocalId() != -1) {
                jSONObject.put("filter", this.f35254N.getLocalId());
            }
            if (this.f35257Q.getLocalId() != -1) {
                jSONObject.put("startMin", this.f35257Q.getStartMin());
                if (this.f35257Q.getEndMin() > 0) {
                    jSONObject.put("endMin", this.f35257Q.getEndMin());
                }
            }
            if (this.f35258R.getLocalId() != -1) {
                jSONObject.put("dayFrom", this.f35258R.getDayFrom());
            }
            if (this.f35256P.getLocalId() != -1) {
                jSONObject.put("localId", this.f35256P.getLocalId());
            }
            if (this.f35255O.getLocalId() != -1) {
                jSONObject.put(NavActivity.f31012a, this.f35255O.getLocalId());
            }
            if (this.f35255O.getLocalId() != -1) {
                jSONObject.put(NavActivity.f31012a, this.f35255O.getLocalId());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        m37292a(jSONObject);
    }

    /* renamed from: a */
    private void m37292a(JSONObject jSONObject) {
        C9314l.m40420a(this.mContext, C8915i.f29226bp, new TypeToken<HttpResult<ArrayList<MovBean>>>() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.3
        }.getType(), true, jSONObject, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<MovBean>>() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<MovBean>> httpResult) {
                m37259c(httpResult);
            }

            /* renamed from: c */
            private void m37259c(HttpResult<ArrayList<MovBean>> httpResult) {
                SmallVideoFragment.this.f35278q = httpResult.pageCount;
                SmallVideoFragment.this.f35275l.mo33363d();
                SmallVideoFragment.this.f35275l.mo33366c();
                if (SmallVideoFragment.this.f35276o == SmallVideoFragment.this.f35278q) {
                    SmallVideoFragment.this.f35275l.mo33355f();
                    SmallVideoFragment.this.f35275l.mo33328t(true);
                }
                SmallVideoFragment.this.f35259S.showLoadSuccess();
                SmallVideoFragment.this.m37294a(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                SmallVideoFragment.this.f35259S.showLoadFailed();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<MovBean>> httpResult) {
                m37259c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                SmallVideoFragment.this.f35259S.showNetError();
            }
        });
    }

    /* renamed from: a */
    public void m37305a() {
        HashMap hashMap = new HashMap();
        hashMap.put(f35238x, Integer.valueOf(this.f35241A));
        C9314l.m40427a(this.mContext, C8915i.f29229bs, new TypeToken<HttpResult<ArrayList<ClassifyBean>>>() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.5
        }.getType(), hashMap, new C9314l.AbstractC9318a<ArrayList<ClassifyBean>>() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.4
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m37258c(httpResult);
            }

            /* renamed from: c */
            private void m37258c(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                ArrayList<ClassifyBean> arrayList = httpResult.data;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ClassifyBean classifyBean = arrayList.get(i);
                    if (classifyBean != null) {
                        WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
                        wrapClassifyBean.setName(classifyBean.getClsName());
                        wrapClassifyBean.setLocalId(classifyBean.getId());
                        arrayList2.add(wrapClassifyBean);
                    }
                }
                SmallVideoFragment.this.m37284b(arrayList2);
                SmallVideoFragment.this.f35259S.showLoadSuccess();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ClassifyBean>> httpResult) {
                m37258c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                SmallVideoFragment.this.f35259S.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m37284b(ArrayList<WrapClassifyBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f35246F.addAll(arrayList);
            m37271g();
            this.f35247G.setNewData(this.f35246F);
            m37304a(1);
        }
    }

    /* renamed from: g */
    private void m37271g() {
        if (this.f35242B != -1) {
            for (int i = 0; i < this.f35246F.size(); i++) {
                WrapClassifyBean wrapClassifyBean = this.f35246F.get(i);
                if (wrapClassifyBean.getLocalId() == this.f35242B) {
                    wrapClassifyBean.setSelected(true);
                    this.f35255O = wrapClassifyBean;
                } else {
                    wrapClassifyBean.setSelected(false);
                }
            }
        }
    }

    /* renamed from: b */
    public void m37291b() {
        C9314l.m40428a(this.mContext, C8915i.f29232bv, new TypeToken<HttpResult<ArrayList<LocalBean>>>() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.7
        }.getType(), new C9314l.AbstractC9318a<ArrayList<LocalBean>>() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.6
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<LocalBean>> httpResult) {
                m37257c(httpResult);
            }

            /* renamed from: c */
            private void m37257c(HttpResult<ArrayList<LocalBean>> httpResult) {
                ArrayList<LocalBean> arrayList = httpResult.data;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    LocalBean localBean = arrayList.get(i);
                    WrapClassifyBean wrapClassifyBean = new WrapClassifyBean();
                    wrapClassifyBean.setName(localBean.getLocalName());
                    wrapClassifyBean.setLocalId(localBean.getId());
                    arrayList2.add(wrapClassifyBean);
                }
                SmallVideoFragment.this.m37280c(arrayList2);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<LocalBean>> httpResult) {
                m37257c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                SmallVideoFragment.this.f35259S.showNetError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m37280c(ArrayList<WrapClassifyBean> arrayList) {
        if (arrayList != null && arrayList.size() != 0) {
            this.f35248H.addAll(arrayList);
            this.f35249I.setNewData(this.f35248H);
        }
    }

    /* renamed from: h */
    private void m37269h() {
        ((AppBarLayout.LayoutParams) this.f35273j.getChildAt(0).getLayoutParams()).m71591a(0);
        this.f35273j.setExpanded(true);
    }

    /* renamed from: i */
    private void m37267i() {
        View childAt = this.f35273j.getChildAt(0);
        AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) childAt.getLayoutParams();
        layoutParams.m71591a(5);
        childAt.setLayoutParams(layoutParams);
        this.f35260T.showLoadSuccess();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_small_video;
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.img_back, C8607R.C8610id.rl_blur);
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35275l = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f35280s = (RecyclerView) findViewById(C8607R.C8610id.rv_type);
        this.f35281t = (RecyclerView) findViewById(C8607R.C8610id.rv_channel);
        this.f35282u = (RecyclerView) findViewById(C8607R.C8610id.rv_local);
        this.f35283v = (RecyclerView) findViewById(C8607R.C8610id.rv_duration);
        this.f35284w = (RecyclerView) findViewById(C8607R.C8610id.rv_date);
        this.f35266c = (AppBarLayout) findViewById(C8607R.C8610id.app_bar_layout);
        this.f35267d = (TextView) findViewById(C8607R.C8610id.tv_show_result_name);
        this.f35268e = (Toolbar) findViewById(C8607R.C8610id.toolbar);
        this.f35269f = (CollapsingToolbarLayout) findViewById(C8607R.C8610id.collapsing_toolbar_layout);
        this.f35270g = (RelativeLayout) findViewById(C8607R.C8610id.rl_blur);
        this.f35271h = (TextView) findViewById(C8607R.C8610id.tv_title);
        this.f35272i = (RelativeLayout) findViewById(C8607R.C8610id.rl_empty);
        this.f35273j = (AppBarLayout) findViewById(C8607R.C8610id.app_bar_layout);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        int id = view.getId();
        if (id == C8607R.C8610id.img_back) {
            getActivity().finish();
        } else if (id == C8607R.C8610id.rl_blur) {
            m37265j();
        }
    }

    /* renamed from: j */
    private void m37265j() {
        if (this.recyclerView != null) {
            this.recyclerView.scrollToPosition(0);
        }
        CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) this.f35266c.getLayoutParams()).m71427b();
        if (b instanceof AppBarLayout.Behavior) {
            AppBarLayout.Behavior behavior = (AppBarLayout.Behavior) b;
            if (behavior.mo71281d() != 0) {
                behavior.mo71284b(0);
                this.f35266c.setExpanded(true, true);
            }
        }
    }

    public void onEventMainThread(RefreshUploadVideosEvent refreshUploadVideosEvent) {
        int i;
        if (refreshUploadVideosEvent != null && (i = refreshUploadVideosEvent.position) != -1) {
            C10624ag.m36660a("TCT", "刷新位置,position=" + i);
            this.f35265b.remove(i);
            this.f35264a.notifyItemRemoved(i);
            this.f35264a.notifyDataSetChanged();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        if (C11665e.m33031a().getPlayPosition() >= 0 && this.f35264a != null) {
            SmallVideoAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (SmallVideoAdapter.RecyclerItemViewHolder) this.f35264a.f28300f.get(Integer.valueOf(C11665e.m33031a().getPlayPosition()));
            if (recyclerItemViewHolder != null && recyclerItemViewHolder.f28340B != null) {
                recyclerItemViewHolder.f28340B.m35496a();
                recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
            }
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        SmallVideoAdapter smallVideoAdapter = this.f35264a;
        if (smallVideoAdapter != null) {
            smallVideoAdapter.notifyDataSetChanged();
        }
        m37263k();
    }

    /* renamed from: k */
    private void m37263k() {
        getView().setFocusableInTouchMode(true);
        getView().requestFocus();
        getView().setOnKeyListener(new View.OnKeyListener() { // from class: com.one.cucumber.ui.video.SmallVideoFragment.8
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 0 && i == 4 && C11665e.m33031a().getPlayPosition() >= 0) {
                    SmallVideoAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (SmallVideoAdapter.RecyclerItemViewHolder) SmallVideoFragment.this.f35264a.f28300f.get(Integer.valueOf(C11665e.m33031a().getPlayPosition()));
                    C10624ag.m36660a("ZZZQQQQ", "getOnBackListener1");
                    if (!(recyclerItemViewHolder == null || recyclerItemViewHolder.f28340B == null || recyclerItemViewHolder.f28340B.getVideoPlayer() == null || recyclerItemViewHolder.f28340B.getVideoPlayer().getORientationUtils() == null || recyclerItemViewHolder.f28340B.getVideoPlayer().getORientationUtils().getIsLand() != 1)) {
                        C10624ag.m36660a("ZZZQQQQ", "getOnBackListener2");
                        recyclerItemViewHolder.f28340B.m35473b();
                        return true;
                    }
                }
                return false;
            }
        });
    }

    public void onEventMainThread(RefreshVideoList refreshVideoList) {
        SmallVideoAdapter smallVideoAdapter;
        if (refreshVideoList != null && (smallVideoAdapter = this.f35264a) != null) {
            smallVideoAdapter.notifyDataSetChanged();
        }
    }
}
