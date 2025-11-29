package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.limit.cache.adapter.FeedBackAdapter;
import com.limit.cache.bean.FeedBack;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p341d.C5494r;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.fragment.MyFeedBackFragment */
/* loaded from: classes.dex */
public class MyFeedBackFragment extends BaseFragment {

    /* renamed from: c */
    private View f23698c;

    /* renamed from: d */
    private RecyclerView f23699d;

    /* renamed from: e */
    private FeedBackAdapter f23700e;

    /* renamed from: f */
    private SmartRefreshLayout f23701f;

    /* renamed from: g */
    private int f23702g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MyFeedBackFragment$a */
    /* loaded from: classes.dex */
    public class C5739a implements AbstractC6546h {
        C5739a() {
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            MyFeedBackFragment.m7401O(MyFeedBackFragment.this);
            MyFeedBackFragment.this.m7396U();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            MyFeedBackFragment.this.m7396U();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MyFeedBackFragment$b */
    /* loaded from: classes.dex */
    public class C5740b extends AbstractC5583c<ListEntity<FeedBack>> {
        C5740b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<FeedBack> listEntity) {
            MyFeedBackFragment.this.f23701f.m5242w();
            MyFeedBackFragment.this.f23701f.m5247r();
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            MyFeedBackFragment.this.m7394W(listEntity.getList());
        }
    }

    /* renamed from: O */
    static /* synthetic */ int m7401O(MyFeedBackFragment myFeedBackFragment) {
        int i = myFeedBackFragment.f23702g;
        myFeedBackFragment.f23702g = i + 1;
        return i;
    }

    /* renamed from: T */
    private void m7397T() {
        this.f23699d = (RecyclerView) this.f23698c.findViewById(R.id.recyclerView);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f23698c.findViewById(R.id.refreshLayout);
        this.f23701f = smartRefreshLayout;
        smartRefreshLayout.m5263O(new C5739a());
        this.f23699d.setLayoutManager(new LinearLayoutManager(getActivity()));
        if (this.f23700e == null) {
            this.f23700e = new FeedBackAdapter(R.layout.item_my_feedback);
        }
        this.f23699d.setAdapter(this.f23700e);
        m7395V();
        C8162c.m177c().m164p(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public void m7396U() {
        m7395V();
    }

    /* renamed from: V */
    private void m7395V() {
        C5594i.m7839b().m7888l0(String.valueOf(this.f23702g)).m2583k(C1493w.m21633g(this)).mo2505d(new C5740b(getActivity(), false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void m7394W(List<FeedBack> list) {
        if (list.size() == 0) {
            this.f23700e.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) this.f23699d, false));
        } else if (this.f23702g == 1) {
            this.f23700e.setNewData(list);
        } else {
            this.f23700e.addData((Collection) list);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_feedback_qa, viewGroup, false);
        this.f23698c = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public void onFeedBackEvent(C5494r c5494r) {
        m7396U();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m7397T();
    }
}
