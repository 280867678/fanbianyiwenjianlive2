package com.one.cucumber.p292ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.danikula.videocache.p155g.C4450b;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.ShortVideoRecommendListAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.loading.LoadingStatusView;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.ui.main.ShortVideoMostPlayedFragment */
/* loaded from: classes4.dex */
public class ShortVideoMostPlayedFragment extends BaseRecyclerViewFragment {

    /* renamed from: a */
    private ShortVideoRecommendListAdapter f32687a;

    /* renamed from: b */
    private RecyclerView f32688b;

    /* renamed from: c */
    private SmartRefreshLayout f32689c;

    /* renamed from: d */
    private Gloading.Holder f32690d;

    /* renamed from: e */
    private int f32691e;

    /* renamed from: f */
    private ArrayList<ShortVideoBean> f32692f = new ArrayList<>();

    /* renamed from: g */
    private ClassicsFooter f32693g;

    /* renamed from: h */
    private boolean f32694h;

    /* renamed from: f */
    static /* synthetic */ int m39259f(ShortVideoMostPlayedFragment shortVideoMostPlayedFragment) {
        int i = shortVideoMostPlayedFragment.f32691e;
        shortVideoMostPlayedFragment.f32691e = i + 1;
        return i;
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        getArguments();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_short_video_latest;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32693g = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f32688b = (RecyclerView) findViewById(C8607R.C8610id.recycler_latest);
        this.f32689c = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f32689c.mo33330r(true);
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.base.AbstractC8854b
    public void initEvent() {
        super.initEvent();
        addClickListener(C8607R.C8610id.recycler_latest);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.view.View.OnClickListener, com.one.cucumber.base.AbstractC8854b
    public void onClick(View view) {
        super.onClick(view);
        view.getId();
        int i = C8607R.C8610id.recycler_latest;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C10680c.m36335a(getContext(), intent, i, i2);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f32690d = Gloading.getDefault().wrap(this.f32689c, LoadingStatusView.StyleMode.BLACK).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$ShortVideoMostPlayedFragment$dXnV8Vw2ywCUHkq3LAiL5iMY9Pc
            @Override // java.lang.Runnable
            public final void run() {
                ShortVideoMostPlayedFragment.this.m39264b();
            }
        });
        this.f32690d.showLoading();
        m39268a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39264b() {
        this.f32690d.showLoading();
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        this.refreshLayout.mo33349h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void loadMore() {
        super.loadMore();
        m39267a(this.f32691e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewFragment
    public void refresh() {
        super.refresh();
        this.f32692f.clear();
        this.f32691e = 1;
        this.f32694h = false;
        this.f32689c.mo33368b(true);
        m39267a(this.f32691e);
    }

    /* renamed from: a */
    private void m39268a() {
        this.f32688b.setLayoutManager(new GridLayoutManager(this.mContext, 2, 1, false));
        this.f32687a = new ShortVideoRecommendListAdapter(getActivity(), this.f32692f);
        this.f32688b.setAdapter(this.f32687a);
        this.f32687a.m41778a(new ShortVideoRecommendListAdapter.AbstractC8719b() { // from class: com.one.cucumber.ui.main.ShortVideoMostPlayedFragment.1
            @Override // com.one.cucumber.adapter.ShortVideoRecommendListAdapter.AbstractC8719b
            /* renamed from: a */
            public void mo39252a(ShortVideoBean shortVideoBean, int i) {
                ArrayList arrayList = new ArrayList();
                MyVideoBean myVideoBean = new MyVideoBean();
                myVideoBean.setUploadIcon(shortVideoBean.getIcon());
                myVideoBean.setUploadInviteCode("");
                myVideoBean.setUploadName(shortVideoBean.getUploaderName());
                myVideoBean.setState(0);
                AddressBean addressBean = new AddressBean();
                addressBean.set_$480P(shortVideoBean.getVideo());
                myVideoBean.setAddress(addressBean);
                myVideoBean.setMovName(shortVideoBean.getMovName());
                myVideoBean.setCover(shortVideoBean.getCover());
                myVideoBean.setFavorCnt(shortVideoBean.getFavorCnt());
                myVideoBean.setCommentCnt(shortVideoBean.getCommentCnt());
                myVideoBean.setHasFavor(false);
                myVideoBean.setMovDesc(shortVideoBean.getMovDesc());
                myVideoBean.setMovId(shortVideoBean.getId());
                for (int i2 = 0; i2 < ShortVideoMostPlayedFragment.this.f32692f.size(); i2++) {
                    MyVideoBean myVideoBean2 = new MyVideoBean();
                    AddressBean addressBean2 = new AddressBean();
                    addressBean2.set_$480P(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getVideo());
                    myVideoBean2.setAddress(addressBean2);
                    myVideoBean2.setCover(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getCover());
                    myVideoBean2.setMovDesc(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getMovDesc());
                    myVideoBean2.setMovName(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getMovName());
                    myVideoBean2.setMovId(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getId());
                    myVideoBean2.setFavorCnt(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getFavorCnt());
                    myVideoBean2.setCommentCnt(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getCommentCnt());
                    myVideoBean2.setTag(((ShortVideoBean) ShortVideoMostPlayedFragment.this.f32692f.get(i2)).getTag());
                    arrayList.add(myVideoBean2);
                }
                ShortVideoSecondLevelActivity.m37395a(ShortVideoMostPlayedFragment.this.getActivity(), "", arrayList, i, true, ShortVideoMostPlayedFragment.this.f32691e, myVideoBean, 1, ShortVideoMostPlayedFragment.this.f32694h);
            }
        });
    }

    /* renamed from: a */
    public void m39267a(int i) {
        C8940b.m41306a(C8915i.f29295dE, ShortVideoBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(i)).m41253a(new RequestCallback<ShortVideoBean>() { // from class: com.one.cucumber.ui.main.ShortVideoMostPlayedFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ShortVideoBean> baseModel2, boolean z) {
                if (ShortVideoMostPlayedFragment.this.f32691e != 1 || baseModel2.dataList.size() > 0) {
                    ShortVideoMostPlayedFragment.this.f32690d.showLoadSuccess();
                } else {
                    ShortVideoMostPlayedFragment.this.f32690d.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                }
                if (baseModel2.dataList.size() > 0) {
                    ShortVideoMostPlayedFragment.this.f32692f.addAll(baseModel2.dataList);
                    ShortVideoMostPlayedFragment.this.f32687a.notifyDataSetChanged();
                    ShortVideoMostPlayedFragment.m39259f(ShortVideoMostPlayedFragment.this);
                }
                if (baseModel2.dataList.size() < 10) {
                    ShortVideoMostPlayedFragment.this.f32694h = true;
                    ShortVideoMostPlayedFragment.this.f32693g.setVisibility(0);
                    ShortVideoMostPlayedFragment.this.refreshLayout.mo33334n(true);
                    ShortVideoMostPlayedFragment.this.refreshLayout.mo33358e(50.0f);
                    ShortVideoMostPlayedFragment.this.refreshLayout.mo33355f();
                    return;
                }
                ShortVideoMostPlayedFragment.this.f32694h = false;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(Throwable th) {
                super.onFail(th);
                if (ShortVideoMostPlayedFragment.this.f32691e != 1) {
                    return;
                }
                if (!C4450b.m55742c(ShortVideoMostPlayedFragment.this.mContext)) {
                    ShortVideoMostPlayedFragment.this.f32690d.showNetError();
                } else {
                    ShortVideoMostPlayedFragment.this.f32690d.showEmpty(C8607R.C8609drawable.no_get, C8607R.string.txt_empty_mov, C8607R.string.txt_restart_player);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                ShortVideoMostPlayedFragment.this.f32689c.mo33366c();
                ShortVideoMostPlayedFragment.this.f32689c.mo33363d();
            }
        });
    }
}
