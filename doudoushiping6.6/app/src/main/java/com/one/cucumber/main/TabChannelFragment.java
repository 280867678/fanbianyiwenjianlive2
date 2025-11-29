package com.one.cucumber.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.SmallVideoAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.Type;
import com.one.cucumber.entity.event.CloseSmallVideoPlayingEvent;
import com.one.cucumber.entity.event.GameMoneyDialogDismissEvent;
import com.one.cucumber.entity.event.RefreshVideoList;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.entity.main.MovBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.main.TabChannelFragment;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p276a.AbstractC8623b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C10987aa;
import com.one.cucumber.widget.C11030d;
import com.one.cucumber.widget.CommonRvUtils;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.shuyu.gsyvideoplayer.C11665e;
import com.tomatolive.library.http.RequestParams;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class TabChannelFragment extends BaseRecyclerViewFragment implements AbstractC8623b {

    /* renamed from: b */
    private static final String f30516b = "title";

    /* renamed from: c */
    private static final String f30517c = "id";

    /* renamed from: d */
    private static final String f30518d = "lazy";

    /* renamed from: e */
    private static final String f30519e = "type";

    /* renamed from: u */
    private static final int f30520u = 4;

    /* renamed from: a */
    SmallVideoAdapter f30521a;

    /* renamed from: f */
    private AbstractC11536j f30522f;

    /* renamed from: g */
    private int f30523g;

    /* renamed from: i */
    private int f30525i;

    /* renamed from: j */
    private int f30526j;

    /* renamed from: k */
    private int f30527k;

    /* renamed from: l */
    private String f30528l;

    /* renamed from: m */
    private List<ADBean> f30529m;

    /* renamed from: n */
    private boolean f30530n;

    /* renamed from: o */
    private Gloading.Holder f30531o;

    /* renamed from: p */
    private ArrayList f30532p;

    /* renamed from: r */
    private RecyclerView f30534r;

    /* renamed from: s */
    private CommonRvUtils.MultipleItemQuickAdapter f30535s;

    /* renamed from: t */
    private boolean f30536t;

    /* renamed from: h */
    private boolean f30524h = true;

    /* renamed from: q */
    private boolean f30533q = false;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_tab;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30522f = (AbstractC11536j) findViewById(C8607R.C8610id.refreshLayout);
        this.f30534r = (RecyclerView) findViewById(C8607R.C8610id.rv_set);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (getArguments() != null) {
            this.f30526j = getArguments().getInt("id");
            this.f30524h = getArguments().getBoolean(f30518d, true);
            this.f30527k = getArguments().getInt("type");
            this.f30528l = getArguments().getString("title");
        }
    }

    /* renamed from: a */
    public static TabChannelFragment m40880a(int i, String str) {
        TabChannelFragment tabChannelFragment = new TabChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        bundle.putString("title", str);
        tabChannelFragment.setArguments(bundle);
        return tabChannelFragment;
    }

    /* renamed from: a */
    public static TabChannelFragment m40879a(int i, String str, int i2) {
        TabChannelFragment tabChannelFragment = new TabChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        bundle.putString("title", str);
        bundle.putInt("type", i2);
        tabChannelFragment.setArguments(bundle);
        return tabChannelFragment;
    }

    /* renamed from: a */
    public static TabChannelFragment m40878a(int i, String str, boolean z) {
        TabChannelFragment tabChannelFragment = new TabChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("id", i);
        bundle.putString("title", str);
        bundle.putBoolean(f30518d, z);
        tabChannelFragment.setArguments(bundle);
        return tabChannelFragment;
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        C10624ag.m36656c("onCreateView2");
        setTopFocus(onCreateView);
        final ArrayList arrayList = new ArrayList();
        this.f30532p = new ArrayList();
        this.f30535s = CommonRvUtils.m35565a(this.mContext, this.f30534r, arrayList, new CommonRvUtils.AbstractC10883b() { // from class: com.one.cucumber.main.TabChannelFragment.1
            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35512a(int i) {
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: b */
            public void mo35508b(int i, int i2) {
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: b */
            public void mo35507b(ADBean aDBean) {
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35511a(int i, int i2) {
                C11030d dVar = (C11030d) arrayList.get(i);
                int h = dVar.m34931h();
                if (h == 1) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("moduleId", TabChannelFragment.this.f30526j);
                    bundle2.putString("title", dVar.m34925m());
                    bundle2.putInt("classifyId", dVar.m34933g());
                    Intent intent = new Intent(TabChannelFragment.this.mContext, TabClassifyActivity.class);
                    intent.putExtras(bundle2);
                    TabChannelFragment.this.mContext.startActivity(intent);
                } else if (h == 2 || h == 3) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("moduleId", TabChannelFragment.this.f30526j);
                    bundle3.putString("title", dVar.m34925m());
                    bundle3.putInt("classifyId", dVar.m34933g());
                    bundle3.putBoolean("isClassify", false);
                    Intent intent2 = new Intent(TabChannelFragment.this.mContext, TabClassifyActivity.class);
                    intent2.putExtras(bundle3);
                    TabChannelFragment.this.mContext.startActivity(intent2);
                }
                C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30030d, dVar.m34938e());
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35509a(MovBean movBean, int i) {
                C8932e.m41311a("首页", C9025c.C9089w.C9095f.f30027a, C9025c.C9089w.C9095f.f30029c, ((C11030d) arrayList.get(i)).m34925m(), movBean.getId() + C10724x.m35987d(movBean.getMovName()));
            }

            @Override // com.one.cucumber.widget.CommonRvUtils.AbstractC10883b
            /* renamed from: a */
            public void mo35510a(ADBean aDBean) {
                TabChannelFragment.this.touchAd(aDBean);
            }
        });
        this.f30531o = Gloading.getDefault().wrap(onCreateView).withRetry(new Runnable() { // from class: com.one.cucumber.main.-$$Lambda$TabChannelFragment$TBqDFVFcCqahGArI3lwZBsqPNzA
            @Override // java.lang.Runnable
            public final void run() {
                TabChannelFragment.this.m40857h();
            }
        });
        this.f30531o.showLoading();
        if (this.f30527k == 2) {
            m40865d();
        }
        if (!this.f30524h) {
            m40857h();
        }
        return this.f30531o.getWrapper();
    }

    /* renamed from: d */
    private void m40865d() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        this.f30534r.setLayoutManager(linearLayoutManager);
        this.f30521a = new SmallVideoAdapter(this.mContext);
        this.f30521a.m41761a(null, new C91952(), new AbstractC10556h() { // from class: com.one.cucumber.main.-$$Lambda$TabChannelFragment$KCFa8lq61spOrJBTZ4ZJA7v0QY8
            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
            public final void refreshAction(Object obj) {
                TabChannelFragment.this.m40873a(obj);
            }
        }, false);
        this.f30534r.setAdapter(this.f30521a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.main.TabChannelFragment$2 */
    /* loaded from: classes4.dex */
    public class C91952 implements AbstractC10557i {
        @Override // com.one.cucumber.p292ui.video.AbstractC10557i
        /* renamed from: a */
        public void mo35460a(Object obj) {
        }

        C91952() {
        }

        @Override // com.one.cucumber.p292ui.video.AbstractC10557i
        /* renamed from: a */
        public void mo35459a(Object obj, Object obj2) {
            if (obj != null && obj2 != null) {
                final int intValue = ((Integer) obj).intValue();
                final String str = (String) obj2;
                C10987aa.m35112a((Activity) TabChannelFragment.this.mContext, new AbstractC10556h() { // from class: com.one.cucumber.main.-$$Lambda$TabChannelFragment$2$aKDwmSMsfYqAJxtgSK1sm3kVCOA
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public final void refreshAction(Object obj3) {
                        TabChannelFragment.C91952.this.m40853a(str, intValue, obj3);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40853a(String str, int i, Object obj) {
            if (obj != null) {
                TabChannelFragment tabChannelFragment = TabChannelFragment.this;
                String string = tabChannelFragment.getString(C8607R.string.unable_to_player);
                tabChannelFragment.requestUserFeedBack(string, str + "", i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m40873a(Object obj) {
        m40868c();
    }

    /* renamed from: a */
    public void m40881a(final int i) {
        C8940b.m41306a(C8915i.f29226bp, MovBean.class).m41248b().m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a("selectionType", (Object) 1).m41250a("moduleId", Integer.valueOf(this.f30526j)).m41253a(new RequestCallback<MovBean>() { // from class: com.one.cucumber.main.TabChannelFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<MovBean> baseModel2, boolean z) {
                TabChannelFragment.this.f30525i = baseModel2.pageCount;
                TabChannelFragment.this.f30522f.mo33363d();
                TabChannelFragment.this.f30522f.mo33366c();
                if (i == TabChannelFragment.this.f30525i) {
                    TabChannelFragment.this.f30522f.mo33355f();
                }
                TabChannelFragment.this.m40869b(baseModel2.dataList);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                TabChannelFragment.this.f30531o.showNetError();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m40869b(ArrayList<MovBean> arrayList) {
        if (this.f30527k == 2) {
            m40866c(arrayList);
            return;
        }
        C11030d dVar = new C11030d();
        dVar.m34932g(4);
        dVar.m34930h(2);
        dVar.m34937e(2);
        dVar.m34952a(arrayList);
        dVar.m34947b(false);
        dVar.m34951a(false);
        dVar.m34943c(false);
        this.f30535s.addData((CommonRvUtils.MultipleItemQuickAdapter) dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    private void m40866c(ArrayList<MovBean> arrayList) {
        ADBean a;
        if (arrayList == null || arrayList.size() == 0) {
            int i = this.f30523g;
            return;
        }
        this.f30522f.mo33366c();
        new ArrayList();
        if (this.f30533q) {
            ArrayList<MovBean> a2 = this.f30521a.m41766a();
            if (a2 != null) {
                a2.addAll(arrayList);
            }
            this.f30533q = false;
            arrayList = a2;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            MovBean movBean = arrayList.get(i2);
            if (movBean.getType() == 0) {
                movBean.setType(1);
            }
        }
        this.f30532p.addAll(arrayList);
        this.f30532p.size();
        if (C10606a.m36724b(3) != null) {
            for (int i3 = 0; i3 < this.f30532p.size(); i3++) {
                if (!(!(i3 == 4 || (i3 - 4) % 10 == 0) || ((Type) this.f30532p.get(i3)).getType() == 2 || (a = C10606a.m36737a(3)) == null)) {
                    a.setType(2);
                    this.f30532p.add(i3, a);
                }
            }
        }
        this.f30521a.m41760a(this.f30532p);
        this.f30521a.notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m40871b() {
        HashMap hashMap = new HashMap();
        hashMap.put("moduleId", Integer.valueOf(this.f30526j));
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f30523g));
        int i = this.f30523g;
        hashMap.put(RequestParams.PAGE_SIZE, 4);
        C9314l.m40425a(this.mContext, C8915i.f29228br, new TypeToken<HttpResult<ArrayList<MovBean>>>() { // from class: com.one.cucumber.main.TabChannelFragment.5
        }.getType(), (Map<String, Object>) hashMap, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<MovBean>>() { // from class: com.one.cucumber.main.TabChannelFragment.4
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<MovBean>> httpResult) {
                m40852c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                TabChannelFragment.this.f30531o.showLoadFailed();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<MovBean>> httpResult) {
                m40852c(httpResult);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                TabChannelFragment.this.f30531o.showNetError();
            }

            /* renamed from: c */
            private void m40852c(HttpResult<ArrayList<MovBean>> httpResult) {
                TabChannelFragment.this.f30530n = httpResult.msg.equals("true");
                TabChannelFragment.this.f30525i = httpResult.pageCount;
                TabChannelFragment.this.f30522f.mo33363d();
                TabChannelFragment.this.f30522f.mo33366c();
                if (TabChannelFragment.this.f30525i <= TabChannelFragment.this.f30523g) {
                    TabChannelFragment.this.f30522f.mo33355f();
                }
                TabChannelFragment.this.m40872a(httpResult.data);
            }
        });
    }

    /* renamed from: a */
    public void m40872a(ArrayList<MovBean> arrayList) {
        this.f30522f.mo33366c();
        this.f30522f.mo33363d();
        if (arrayList == null || arrayList.size() == 0) {
            this.f30522f.mo33368b(false);
            this.f30531o.showEmpty();
            return;
        }
        this.f30531o.showLoadSuccess();
        if (this.f30530n) {
            if (this.f30527k == 2 && this.f30523g == 1) {
                this.f30534r.setAdapter(this.f30535s);
            }
            if (!(arrayList == null || arrayList.size() == 0)) {
                ArrayList arrayList2 = new ArrayList();
                if (this.f30523g == 1 && arrayList.get(0).getSelectionType() == 3) {
                    this.f30536t = true;
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    MovBean movBean = arrayList.get(i);
                    C11030d dVar = new C11030d();
                    if (movBean.getMovList() != null) {
                        int itemCount = this.f30535s.getItemCount();
                        if (itemCount > 0 && ((C11030d) this.f30535s.getItem(0)).getItemType() == 7) {
                            itemCount--;
                        }
                        int i2 = itemCount + (this.f30536t ? -1 : 0) + i;
                        if (i2 < 0) {
                            i2 = 0;
                        }
                        int i3 = i2 % 3;
                        String str = "";
                        if (i3 == 0 || i3 == 3) {
                            int[] iArr = {movBean.getClsId(), movBean.getNavId(), movBean.getNavId()};
                            dVar.m34932g(4);
                            dVar.m34941d(iArr[movBean.getSelectionType() - 1]);
                            dVar.m34945c(movBean.getClsId());
                            dVar.m34930h(2);
                            dVar.m34937e(movBean.getSelectionType());
                            dVar.m34936e(movBean.getName());
                            dVar.m34952a(movBean.getMovList());
                            dVar.m34947b(false);
                            dVar.m34951a(true);
                            dVar.m34943c(true);
                            if (movBean.getSelectionType() == 3) {
                                if (movBean.getMovCount() > 0) {
                                    str = getResources().getString(C8607R.string.txt_more_new, Integer.valueOf(movBean.getMovCount()));
                                }
                                dVar.m34953a(str);
                            } else {
                                if (movBean.getMovCount() > 0) {
                                    str = getResources().getString(C8607R.string.txt_more_count, Integer.valueOf(movBean.getMovCount()));
                                }
                                dVar.m34953a(str);
                            }
                        } else if (i3 == 1) {
                            dVar.m34941d(new int[]{movBean.getClsId(), movBean.getNavId(), movBean.getNavId()}[movBean.getSelectionType() - 1]);
                            dVar.m34932g(80);
                            dVar.m34936e(movBean.getName());
                            dVar.m34937e(movBean.getSelectionType());
                            dVar.m34952a(movBean.getMovList());
                            dVar.m34947b(false);
                            dVar.m34951a(true);
                            dVar.m34943c(true);
                            if (movBean.getMovCount() > 0) {
                                str = getResources().getString(C8607R.string.txt_more_count, Integer.valueOf(movBean.getMovCount()));
                            }
                            dVar.m34953a(str);
                        } else if (i3 == 2) {
                            dVar.m34932g(5);
                            dVar.m34936e(movBean.getName());
                            dVar.m34937e(movBean.getSelectionType());
                            dVar.m34952a(movBean.getMovList());
                            dVar.m34930h(-1);
                            dVar.m34947b(false);
                            dVar.m34951a(true);
                            dVar.m34943c(true);
                            dVar.m34941d(new int[]{movBean.getClsId(), movBean.getNavId(), movBean.getNavId()}[movBean.getSelectionType() - 1]);
                            if (movBean.getMovCount() > 0) {
                                str = getResources().getString(C8607R.string.txt_more_count, Integer.valueOf(movBean.getMovCount()));
                            }
                            dVar.m34953a(str);
                        }
                        arrayList2.add(dVar);
                    }
                }
                this.f30535s.addData((Collection) arrayList2);
                return;
            }
            return;
        }
        m40869b(arrayList);
    }

    /* renamed from: e */
    private void m40863e() {
        this.f30529m = C10606a.m36738a().m36719c(this.f30526j);
        if (this.f30529m.size() != 0) {
            m40861f();
        }
    }

    /* renamed from: f */
    private void m40861f() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f30529m.size(); i++) {
            ADBean aDBean = this.f30529m.get(i);
            if (aDBean.getModuleId() == this.f30526j) {
                arrayList.add(aDBean);
            }
        }
        C11030d dVar = new C11030d();
        dVar.m34952a(arrayList);
        dVar.m34932g(7);
        dVar.m34930h(0);
        this.f30535s.addData(0, (int) dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    /* renamed from: refresh */
    public void m40857h() {
        this.f30523g = 1;
        this.f30522f.mo33368b(true);
        this.f30535s.getData().clear();
        if (this.f30527k == 2) {
            this.f30532p.clear();
            this.f30521a.m41757b(this.f30532p);
        }
        m40863e();
        m40871b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        this.f30523g++;
        if (this.f30530n) {
            m40871b();
        } else {
            m40881a(this.f30523g);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m40857h();
    }

    /* renamed from: c */
    public void m40868c() {
        onInvisibleLoad();
    }

    public void onEventMainThread(CloseSmallVideoPlayingEvent closeSmallVideoPlayingEvent) {
        if (closeSmallVideoPlayingEvent.mIsClose) {
            m40868c();
        }
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment, android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        try {
            if (C11665e.m33031a().getPlayPosition() >= 0 && this.f30521a != null) {
                SmallVideoAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (SmallVideoAdapter.RecyclerItemViewHolder) this.f30521a.f28300f.get(Integer.valueOf(C11665e.m33031a().getPlayPosition()));
                if (recyclerItemViewHolder != null && recyclerItemViewHolder.f28340B != null) {
                    recyclerItemViewHolder.f28340B.m35496a();
                    recyclerItemViewHolder.itemView.findViewById(C8607R.C8610id.img_item_start).setVisibility(0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        SmallVideoAdapter smallVideoAdapter = this.f30521a;
        if (smallVideoAdapter != null) {
            smallVideoAdapter.notifyDataSetChanged();
        }
        m40859g();
    }

    /* renamed from: g */
    private void m40859g() {
        getView().setFocusableInTouchMode(true);
        getView().requestFocus();
        getView().setOnKeyListener(new View.OnKeyListener() { // from class: com.one.cucumber.main.TabChannelFragment.6
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == 0 && i == 4 && C11665e.m33031a().getPlayPosition() >= 0 && TabChannelFragment.this.f30521a != null) {
                    SmallVideoAdapter.RecyclerItemViewHolder recyclerItemViewHolder = (SmallVideoAdapter.RecyclerItemViewHolder) TabChannelFragment.this.f30521a.f28300f.get(Integer.valueOf(C11665e.m33031a().getPlayPosition()));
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
        if (refreshVideoList != null && (smallVideoAdapter = this.f30521a) != null) {
            smallVideoAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.one.cucumber.p276a.AbstractC8623b
    /* renamed from: a */
    public void mo37239a() {
        RecyclerView recyclerView = this.f30534r;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }

    public void onEventMainThread(GameMoneyDialogDismissEvent gameMoneyDialogDismissEvent) {
        try {
            if (this.f30521a != null) {
                this.f30521a.m41751f();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onVisibleLoad() {
        CommonRvUtils.MultipleItemQuickAdapter multipleItemQuickAdapter = this.f30535s;
        if (multipleItemQuickAdapter != null) {
            multipleItemQuickAdapter.m35552a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onInvisibleLoad() {
        CommonRvUtils.MultipleItemQuickAdapter multipleItemQuickAdapter = this.f30535s;
        if (multipleItemQuickAdapter != null) {
            multipleItemQuickAdapter.m35535b();
        }
    }
}
