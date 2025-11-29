package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.mine.NoticeWebViewActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;

/* renamed from: com.limit.cache.ui.fragment.MessageFragment */
/* loaded from: classes.dex */
public class MessageFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    private View f23297f;

    /* renamed from: g */
    private NoticeAdapter f23298g;

    /* renamed from: h */
    private SmartRefreshLayout f23299h;

    /* renamed from: j */
    private LoadService f23301j;

    /* renamed from: i */
    private int f23300i = 1;

    /* renamed from: k */
    private final List<Notice> f23302k = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$a */
    /* loaded from: classes.dex */
    public class C5575a extends AbstractC5471c<ListEntity<Notice>> {
        C5575a(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            if (MessageFragment.this.f23298g.getData().isEmpty()) {
                MessageFragment.this.f23301j.showCallback(C5354b.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Notice> listEntity) {
            MessageFragment.this.f23301j.showSuccess();
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            if (MessageFragment.this.f23300i == 1) {
                MessageFragment.this.f23298g.setNewData(listEntity.getList());
            } else {
                MessageFragment.this.f23298g.addData((Collection) listEntity.getList());
            }
            if (MessageFragment.this.f23298g.getData().isEmpty() && listEntity.getList().isEmpty()) {
                MessageFragment.this.f23301j.showCallback(C5353a.class);
            }
            MessageFragment.this.m6832X();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        public void onComplete() {
            super.onComplete();
            MessageFragment.this.f23299h.m5115w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$b */
    /* loaded from: classes.dex */
    public class C5576b extends AbstractC5471c<HtmlEntiy> {
        C5576b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                MessageFragment messageFragment = MessageFragment.this;
                String string = messageFragment.getString(R.string.message_detial);
                NoticeWebViewActivity.m5735I0(messageFragment, string, htmlEntiy.getContent() + "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$c */
    /* loaded from: classes.dex */
    public class C5577c implements AbstractC6204h {
        C5577c() {
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            MessageFragment.this.f23300i = 1;
            MessageFragment.this.m6836T();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            MessageFragment.m6840P(MessageFragment.this);
            MessageFragment.this.m6836T();
        }
    }

    /* renamed from: P */
    static /* synthetic */ int m6840P(MessageFragment messageFragment) {
        int i = messageFragment.f23300i;
        messageFragment.f23300i = i + 1;
        return i;
    }

    /* renamed from: U */
    public static BaseFragment m6835U() {
        return new MessageFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void m6833W(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C5482i.m7101b().m7212A0(this.f23298g.getItem(i).getId() + "").m2454k(C1477v.m20620g(this)).mo2376d(new C5576b(getActivity(), true));
        this.f23298g.getItem(i).setIs_read(2);
        this.f23298g.notifyItemChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m6832X() {
        C7786c.m177c().m168l(new NoticeMsgUnReadNumberEvent(0));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        RecyclerView recyclerView = (RecyclerView) this.f23297f.findViewById(R.id.recyclerView);
        this.f23299h = (SmartRefreshLayout) this.f23297f.findViewById(R.id.refreshLayout);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f23298g = new NoticeAdapter(R.layout.item_user_notification_notice, this.f23302k);
        this.f23298g.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) recyclerView, false));
        recyclerView.setAdapter(this.f23298g);
        this.f23298g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.i
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MessageFragment.this.m6833W(baseQuickAdapter, view, i);
            }
        });
        this.f23299h.m5141J(false);
        this.f23299h.m5136O(new C5577c());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6836T();
    }

    /* renamed from: T */
    public void m6836T() {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7132r0(this.f23300i + "").m2454k(C1477v.m20620g(this)).mo2376d(new C5575a(getActivity(), false));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m6832X();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23297f = layoutInflater.inflate(R.layout.fragment_msg, viewGroup, false);
        LoadService register = LoadSir.getDefault().register(this.f23297f, this);
        this.f23301j = register;
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        this.f23300i = 1;
        m6836T();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo5551K();
    }
}
