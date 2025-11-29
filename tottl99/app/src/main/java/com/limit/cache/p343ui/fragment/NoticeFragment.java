package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.mine.NoticeWebViewActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import java.util.ArrayList;
import java.util.Collection;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;

/* renamed from: com.limit.cache.ui.fragment.NoticeFragment */
/* loaded from: classes.dex */
public class NoticeFragment extends BaseFragment {

    /* renamed from: c */
    private View f21160c;

    /* renamed from: d */
    private RecyclerView f21161d;

    /* renamed from: e */
    private NoticeAdapter f21162e;

    /* renamed from: f */
    private SmartRefreshLayout f21163f;

    /* renamed from: g */
    private int f21164g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$a */
    /* loaded from: classes.dex */
    public class C5553a extends AbstractC5445c<ListEntity<Notice>> {
        C5553a(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Notice> listEntity) {
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            if (NoticeFragment.this.f21164g == 1) {
                NoticeFragment.this.f21163f.mo22393w();
                NoticeFragment.this.f21162e.setNewData(listEntity.getList());
            } else {
                NoticeFragment.this.f21163f.mo22382r();
                NoticeFragment.this.f21162e.addData((Collection) listEntity.getList());
            }
            NoticeFragment.this.m24727X();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$b */
    /* loaded from: classes.dex */
    public class C5554b extends AbstractC5445c<HtmlEntiy> {
        C5554b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                NoticeFragment noticeFragment = NoticeFragment.this;
                String string = noticeFragment.getString(R.string.notice_detial);
                NoticeWebViewActivity.m26075I0(noticeFragment, string, htmlEntiy.getContent() + "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$c */
    /* loaded from: classes.dex */
    public class C5555c implements AbstractC6177h {
        C5555c() {
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            NoticeFragment.this.f21164g = 1;
            NoticeFragment.this.m24722R();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            NoticeFragment.m24717M(NoticeFragment.this);
            NoticeFragment.this.m24722R();
        }
    }

    /* renamed from: M */
    static /* synthetic */ int m24717M(NoticeFragment noticeFragment) {
        int i = noticeFragment.f21164g;
        noticeFragment.f21164g = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m24722R() {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo21050n(this.f21164g + "").mo24599k(C1459v.m7425g(this)).mo24598d(new C5553a(getActivity(), false));
    }

    /* renamed from: S */
    private void m24723S() {
        this.f21161d.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f21162e = new NoticeAdapter(R.layout.item_user_notification_notice, new ArrayList());
        this.f21162e.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) this.f21161d, false));
        this.f21161d.setAdapter(this.f21162e);
        this.f21162e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.u
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                NoticeFragment.this.mo21239W(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: T */
    private void m24724T() {
        this.f21161d = (RecyclerView) this.f21160c.findViewById(R.id.recyclerView);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f21160c.findViewById(R.id.refreshLayout);
        this.f21163f = smartRefreshLayout;
        smartRefreshLayout.mo22351J(false);
        this.f21163f.mo22356O(new C5555c());
    }

    /* renamed from: U */
    public static BaseFragment m24725U() {
        return new NoticeFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void mo21239W(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C5456i.m24297b().mo21060s(this.f21162e.getItem(i).getId() + "").mo24599k(C1459v.m7425g(this)).mo24598d(new C5554b(getActivity(), true));
        this.f21162e.getItem(i).setIs_read(2);
        this.f21162e.notifyItemChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m24727X() {
        C7759c.m32683c().mo26425l(new NoticeUnReadNumberEvent(0));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m24727X();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_notice, viewGroup, false);
        this.f21160c = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m24724T();
        m24723S();
        m24722R();
    }
}
