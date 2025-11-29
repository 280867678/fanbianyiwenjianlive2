package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.NoticeAdapter;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Notice;
import com.limit.cache.bean.NoticeUnReadNumberEvent;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.mine.NoticeWebViewActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.ArrayList;
import java.util.Collection;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.fragment.NoticeFragment */
/* loaded from: classes.dex */
public class NoticeFragment extends BaseFragment {

    /* renamed from: c */
    private View f23705c;

    /* renamed from: d */
    private RecyclerView f23706d;

    /* renamed from: e */
    private NoticeAdapter f23707e;

    /* renamed from: f */
    private SmartRefreshLayout f23708f;

    /* renamed from: g */
    private int f23709g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$a */
    /* loaded from: classes.dex */
    public class C5741a extends AbstractC5583c<ListEntity<Notice>> {
        C5741a(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Notice> listEntity) {
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            if (NoticeFragment.this.f23709g == 1) {
                NoticeFragment.this.f23708f.m5242w();
                NoticeFragment.this.f23707e.setNewData(listEntity.getList());
            } else {
                NoticeFragment.this.f23708f.m5247r();
                NoticeFragment.this.f23707e.addData((Collection) listEntity.getList());
            }
            NoticeFragment.this.m7379c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$b */
    /* loaded from: classes.dex */
    public class C5742b extends AbstractC5583c<HtmlEntiy> {
        C5742b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                NoticeFragment noticeFragment = NoticeFragment.this;
                String string = noticeFragment.getString(R.string.notice_detial);
                NoticeWebViewActivity.m6001S0(noticeFragment, string, htmlEntiy.getContent() + "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$c */
    /* loaded from: classes.dex */
    public class C5743c implements AbstractC6546h {
        C5743c() {
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            NoticeFragment.m7390Q(NoticeFragment.this);
            NoticeFragment.this.m7385W();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            NoticeFragment.this.f23709g = 1;
            NoticeFragment.this.m7385W();
        }
    }

    /* renamed from: Q */
    static /* synthetic */ int m7390Q(NoticeFragment noticeFragment) {
        int i = noticeFragment.f23709g;
        noticeFragment.f23709g = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public void m7385W() {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7883n(this.f23709g + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5741a(getActivity(), false));
    }

    /* renamed from: X */
    private void m7384X() {
        this.f23706d.setLayoutManager(new LinearLayoutManager(getActivity()));
        NoticeAdapter noticeAdapter = new NoticeAdapter(R.layout.item_user_notification_notice, new ArrayList());
        this.f23707e = noticeAdapter;
        noticeAdapter.m8639d(0);
        this.f23707e.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) this.f23706d, false));
        this.f23706d.setAdapter(this.f23707e);
        this.f23707e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.z
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                NoticeFragment.this.m7380b0(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Y */
    private void m7383Y() {
        this.f23706d = (RecyclerView) this.f23705c.findViewById(R.id.recyclerView);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f23705c.findViewById(R.id.refreshLayout);
        this.f23708f = smartRefreshLayout;
        smartRefreshLayout.m5268J(false);
        this.f23708f.m5263O(new C5743c());
    }

    /* renamed from: Z */
    public static BaseFragment m7382Z() {
        return new NoticeFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public /* synthetic */ void m7380b0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C5594i.m7839b().m7863v(this.f23707e.getItem(i).getId() + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5742b(getActivity(), true));
        this.f23707e.getItem(i).setIs_read(2);
        this.f23707e.notifyItemChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public void m7379c0() {
        C8162c.m177c().m168l(new NoticeUnReadNumberEvent(0));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m7379c0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_notice, viewGroup, false);
        this.f23705c = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m7383Y();
        m7384X();
        m7385W();
    }
}
