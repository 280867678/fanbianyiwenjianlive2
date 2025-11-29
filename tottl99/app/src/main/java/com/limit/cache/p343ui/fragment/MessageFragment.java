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
import com.basics.frame.base.LazyFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.adapter.NoticeAdapter;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Notice;
import com.limit.cache.bean.NoticeMsgUnReadNumberEvent;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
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
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1459v;

/* renamed from: com.limit.cache.ui.fragment.MessageFragment */
/* loaded from: classes.dex */
public class MessageFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    private View f21145f;

    /* renamed from: g */
    private NoticeAdapter f21146g;

    /* renamed from: h */
    private SmartRefreshLayout f21147h;

    /* renamed from: j */
    private LoadService f21149j;

    /* renamed from: i */
    private int f21148i = 1;

    /* renamed from: k */
    private final List<Notice> f21150k = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$a */
    /* loaded from: classes.dex */
    public class C5549a extends AbstractC5445c<ListEntity<Notice>> {
        C5549a(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            if (MessageFragment.this.f21146g.getData().isEmpty()) {
                MessageFragment.this.f21149j.showCallback(C5329b.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Notice> listEntity) {
            MessageFragment.this.f21149j.showSuccess();
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            if (MessageFragment.this.f21148i == 1) {
                MessageFragment.this.f21146g.setNewData(listEntity.getList());
            } else {
                MessageFragment.this.f21146g.addData((Collection) listEntity.getList());
            }
            if (MessageFragment.this.f21146g.getData().isEmpty() && listEntity.getList().isEmpty()) {
                MessageFragment.this.f21149j.showCallback(C5328a.class);
            }
            MessageFragment.this.m24666X();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        public void onComplete() {
            super.onComplete();
            MessageFragment.this.f21147h.mo22393w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$b */
    /* loaded from: classes.dex */
    public class C5550b extends AbstractC5445c<HtmlEntiy> {
        C5550b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                MessageFragment messageFragment = MessageFragment.this;
                String string = messageFragment.getString(R.string.message_detial);
                NoticeWebViewActivity.m26075I0(messageFragment, string, htmlEntiy.getContent() + "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$c */
    /* loaded from: classes.dex */
    public class C5551c implements AbstractC6177h {
        C5551c() {
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            MessageFragment.this.f21148i = 1;
            MessageFragment.this.mo21226T();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            MessageFragment.m24660P(MessageFragment.this);
            MessageFragment.this.mo21226T();
        }
    }

    /* renamed from: P */
    static /* synthetic */ int m24660P(MessageFragment messageFragment) {
        int i = messageFragment.f21148i;
        messageFragment.f21148i = i + 1;
        return i;
    }

    /* renamed from: U */
    public static BaseFragment m24664U() {
        return new MessageFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void mo21227W(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C5456i.m24297b().mo20979A0(this.f21146g.getItem(i).getId() + "").mo24599k(C1459v.m7425g(this)).mo24598d(new C5550b(getActivity(), true));
        this.f21146g.getItem(i).setIs_read(2);
        this.f21146g.notifyItemChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m24666X() {
        C7759c.m32683c().mo26425l(new NoticeMsgUnReadNumberEvent(0));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        RecyclerView recyclerView = (RecyclerView) this.f21145f.findViewById(R.id.recyclerView);
        this.f21147h = (SmartRefreshLayout) this.f21145f.findViewById(R.id.refreshLayout);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f21146g = new NoticeAdapter(R.layout.item_user_notification_notice, this.f21150k);
        this.f21146g.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) recyclerView, false));
        recyclerView.setAdapter(this.f21146g);
        this.f21146g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.i
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MessageFragment.this.mo21227W(baseQuickAdapter, view, i);
            }
        });
        this.f21147h.mo22351J(false);
        this.f21147h.mo22356O(new C5551c());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        mo21226T();
    }

    /* renamed from: T */
    public void mo21226T() {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo21059r0(this.f21148i + "").mo24599k(C1459v.m7425g(this)).mo24598d(new C5549a(getActivity(), false));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m24666X();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21145f = layoutInflater.inflate(R.layout.fragment_msg, viewGroup, false);
        LoadService register = LoadSir.getDefault().register(this.f21145f, this);
        this.f21149j = register;
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        this.f21148i = 1;
        mo21226T();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo12193K();
    }
}
