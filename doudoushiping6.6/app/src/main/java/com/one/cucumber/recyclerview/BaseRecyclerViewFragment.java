package com.one.cucumber.recyclerview;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.CommunityBean;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.p292ui.p293a.C9361a;
import com.one.cucumber.p292ui.p293a.C9362b;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class BaseRecyclerViewFragment extends BaseFragment implements Handler.Callback {
    private static final int MSG_WHAT_FEEDBACK = 101;
    protected ClassicsFooter footer;
    private C9362b mNetSpeedTimer;
    protected RecyclerView recyclerView;
    protected SmartRefreshLayout refreshLayout;
    private TextView textView;
    protected View view;
    protected int pageNo = 1;
    protected int pageSize = 10;
    private int mCurrentFirstCompletelyVisibleItemPosition = -1;
    private int mCurrentLastCompletelyVisibleItemPosition = -1;

    protected void init() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void loadMore() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void refresh() {
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.view = super.onCreateView(layoutInflater, viewGroup, bundle);
        initRefreshLayout();
        initRecyclerView();
        return this.view;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStart() {
        super.onStart();
        this.mNetSpeedTimer = new C9362b(this.mContext, new C9361a(), new Handler(this)).m40285a(1000L).m40283b(C6676a.f21793f);
        this.mNetSpeedTimer.m40287a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void parentInitSpeed(TextView textView) {
        this.textView = textView;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 101010) {
            return false;
        }
        String str = (String) message.obj;
        TextView textView = this.textView;
        if (textView == null) {
            return false;
        }
        textView.setText(str);
        return false;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onStop() {
        super.onStop();
        C9362b bVar = this.mNetSpeedTimer;
        if (bVar != null) {
            bVar.m40284b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initRefreshLayout() {
        this.refreshLayout = (SmartRefreshLayout) this.view.findViewById(C8607R.C8610id.refreshLayout);
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo33364c(true);
            this.refreshLayout.mo33368b(true);
            this.refreshLayout.mo33353f(true);
            this.refreshLayout.mo33330r(true);
            this.refreshLayout.mo33373a((AbstractC11542e) new C92721());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.recyclerview.BaseRecyclerViewFragment$1 */
    /* loaded from: classes4.dex */
    public class C92721 implements AbstractC11542e {
        C92721() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40590a() {
            BaseRecyclerViewFragment.this.loadMore();
        }

        @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
        public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
            jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.recyclerview.-$$Lambda$BaseRecyclerViewFragment$1$qEvnDwa6FW4pLq1CngJ0SLGvs3c
                @Override // java.lang.Runnable
                public final void run() {
                    BaseRecyclerViewFragment.C92721.this.m40590a();
                }
            }, 0L);
        }

        @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
        public void onRefresh(@AbstractC0208af final AbstractC11536j jVar) {
            jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.recyclerview.-$$Lambda$BaseRecyclerViewFragment$1$Y0XSsFEeIfQYkME7wqfytcro-iQ
                @Override // java.lang.Runnable
                public final void run() {
                    BaseRecyclerViewFragment.C92721.this.m40589a(jVar);
                }
            }, 0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m40589a(AbstractC11536j jVar) {
            jVar.mo33368b(true);
            BaseRecyclerViewFragment.this.refresh();
        }
    }

    protected void initRecyclerView() {
        this.recyclerView = (RecyclerView) this.view.findViewById(C8607R.C8610id.recyclerView);
        if (this.recyclerView != null) {
            this.footer = (ClassicsFooter) this.view.findViewById(C8607R.C8610id.footer);
            this.footer.m33230h(0);
            ClassicsFooter.f39536a = getString(C8607R.string.srl_footer_pulling);
            ClassicsFooter.f39537b = getString(C8607R.string.srl_footer_release);
            ClassicsFooter.f39538c = getString(C8607R.string.srl_footer_loading);
            ClassicsFooter.f39539d = getString(C8607R.string.srl_footer_refreshing);
            ClassicsFooter.f39540e = "";
            ClassicsFooter.f39541f = getString(C8607R.string.srl_footer_failed);
            ClassicsFooter.f39542g = getString(C8607R.string.srl_footer_nothing);
            this.recyclerView.setHasFixedSize(true);
            configLinearLayoutVerticalManager(this.recyclerView);
        }
        init();
    }

    protected final void configLinearLayoutVerticalManager(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
    }

    protected final void configLinearLayoutHorizontalManager(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 0, false));
    }

    protected final void configStaggerLayoutManager(RecyclerView recyclerView, int i) {
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(i, 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void configGridLayoutManager(RecyclerView recyclerView, int i) {
        recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, i));
    }

    @Override // com.one.cucumber.base.BaseFragment, com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        super.handleResponse(message);
        BaseModel baseModel = (BaseModel) message.obj;
        if (message.what == 101) {
            C10650ay.m36466a(baseModel.msg, 0);
        }
    }

    public void requestUserFeedBack(String str, String str2, int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29171an);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", C10680c.m36283k());
            jSONObject.put("net_info", C10680c.m36336a(this.mContext));
            jSONObject.put(C16398a.f51310e, str);
            jSONObject.put("equi_company", C10680c.m36285j());
            jSONObject.put("equi_model", C10680c.m36287i());
            jSONObject.put("browId", str2);
            jSONObject.put("movId", i + "");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 101));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setGifLogic(final int i, final ArrayList<CommunityBean> arrayList, final RecyclerView.Adapter adapter) {
        this.recyclerView.postDelayed(new Runnable() { // from class: com.one.cucumber.recyclerview.-$$Lambda$BaseRecyclerViewFragment$SNOSSG5zInoGa6_lBLCcJtE1Cus
            @Override // java.lang.Runnable
            public final void run() {
                BaseRecyclerViewFragment.this.lambda$setGifLogic$0$BaseRecyclerViewFragment(arrayList, i, adapter);
            }
        }, 500L);
    }

    public /* synthetic */ void lambda$setGifLogic$0$BaseRecyclerViewFragment(ArrayList arrayList, int i, RecyclerView.Adapter adapter) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.recyclerView.getLayoutManager();
        int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
        int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
        if (findFirstCompletelyVisibleItemPosition >= 0 && findLastCompletelyVisibleItemPosition <= arrayList.size()) {
            try {
                CommunityBean communityBean = (CommunityBean) ((CommunityBean) arrayList.get(findFirstCompletelyVisibleItemPosition)).getData();
                if (communityBean.getType() != 2) {
                    if (communityBean.getType() != 4) {
                        return;
                    }
                }
            } catch (Exception unused) {
            }
            if (i != 0) {
                return;
            }
            if (findFirstCompletelyVisibleItemPosition != this.mCurrentFirstCompletelyVisibleItemPosition || this.mCurrentLastCompletelyVisibleItemPosition != findLastCompletelyVisibleItemPosition) {
                this.mCurrentFirstCompletelyVisibleItemPosition = findFirstCompletelyVisibleItemPosition;
                this.mCurrentLastCompletelyVisibleItemPosition = findLastCompletelyVisibleItemPosition;
                int i2 = findFirstCompletelyVisibleItemPosition - 1;
                if (i2 >= 0 && arrayList.get(i2) != null && (((CommunityBean) arrayList.get(i2)).getType() == 2 || ((CommunityBean) arrayList.get(i2)).getType() == 4)) {
                    ((CommunityBean) arrayList.get(i2)).setShowGif(false);
                    adapter.notifyItemChanged(i2);
                }
                if (arrayList.size() >= 1 && arrayList.get(findFirstCompletelyVisibleItemPosition) != null && (((CommunityBean) arrayList.get(findFirstCompletelyVisibleItemPosition)).getType() == 2 || ((CommunityBean) arrayList.get(findFirstCompletelyVisibleItemPosition)).getType() == 4)) {
                    ((CommunityBean) arrayList.get(findFirstCompletelyVisibleItemPosition)).setShowGif(true);
                    adapter.notifyItemChanged(findFirstCompletelyVisibleItemPosition);
                }
                int i3 = findFirstCompletelyVisibleItemPosition + 1;
                if (i3 < arrayList.size() && arrayList.get(i3) != null) {
                    if (((CommunityBean) arrayList.get(i3)).getType() == 2 || ((CommunityBean) arrayList.get(i3)).getType() == 4) {
                        ((CommunityBean) arrayList.get(i3)).setShowGif(false);
                        adapter.notifyItemChanged(i3);
                    }
                }
            }
        }
    }
}
