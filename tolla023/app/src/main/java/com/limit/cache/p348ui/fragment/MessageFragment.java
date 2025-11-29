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
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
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
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.fragment.MessageFragment */
/* loaded from: classes.dex */
public class MessageFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    private View f23684f;

    /* renamed from: g */
    private NoticeAdapter f23685g;

    /* renamed from: h */
    private SmartRefreshLayout f23686h;

    /* renamed from: j */
    private LoadService f23688j;

    /* renamed from: i */
    private int f23687i = 1;

    /* renamed from: k */
    private final List<Notice> f23689k = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$a */
    /* loaded from: classes.dex */
    public class C5735a extends AbstractC5583c<ListEntity<Notice>> {
        C5735a(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            if (MessageFragment.this.f23685g.getData().isEmpty()) {
                MessageFragment.this.f23688j.showCallback(C5447b.class);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Notice> listEntity) {
            MessageFragment.this.f23688j.showSuccess();
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            if (MessageFragment.this.f23687i == 1) {
                MessageFragment.this.f23685g.setNewData(listEntity.getList());
            } else {
                MessageFragment.this.f23685g.addData((Collection) listEntity.getList());
            }
            if (MessageFragment.this.f23685g.getData().isEmpty() && listEntity.getList().isEmpty()) {
                MessageFragment.this.f23688j.showCallback(C5446a.class);
            }
            MessageFragment.this.m7438c0();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        public void onComplete() {
            super.onComplete();
            MessageFragment.this.f23686h.m5242w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$b */
    /* loaded from: classes.dex */
    public class C5736b extends AbstractC5583c<HtmlEntiy> {
        C5736b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                MessageFragment messageFragment = MessageFragment.this;
                String string = messageFragment.getString(R.string.message_detial);
                NoticeWebViewActivity.m6001S0(messageFragment, string, htmlEntiy.getContent() + "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.MessageFragment$c */
    /* loaded from: classes.dex */
    public class C5737c implements AbstractC6546h {
        C5737c() {
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            MessageFragment.m7446U(MessageFragment.this);
            MessageFragment.this.m7442Y();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            MessageFragment.this.f23687i = 1;
            MessageFragment.this.m7442Y();
        }
    }

    /* renamed from: U */
    static /* synthetic */ int m7446U(MessageFragment messageFragment) {
        int i = messageFragment.f23687i;
        messageFragment.f23687i = i + 1;
        return i;
    }

    /* renamed from: Z */
    public static BaseFragment m7441Z() {
        return new MessageFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public /* synthetic */ void m7439b0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C5594i.m7839b().m7931V0(this.f23685g.getItem(i).getId() + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5736b(getActivity(), true));
        this.f23685g.getItem(i).setIs_read(2);
        this.f23685g.notifyItemChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public void m7438c0() {
        C8162c.m177c().m168l(new NoticeMsgUnReadNumberEvent(0));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        RecyclerView recyclerView = (RecyclerView) this.f23684f.findViewById(R.id.recyclerView);
        this.f23686h = (SmartRefreshLayout) this.f23684f.findViewById(R.id.refreshLayout);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        NoticeAdapter noticeAdapter = new NoticeAdapter(R.layout.item_user_notification_notice, this.f23689k);
        this.f23685g = noticeAdapter;
        noticeAdapter.m8639d(1);
        this.f23685g.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) recyclerView, false));
        recyclerView.setAdapter(this.f23685g);
        this.f23685g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.n
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MessageFragment.this.m7439b0(baseQuickAdapter, view, i);
            }
        });
        this.f23686h.m5268J(false);
        this.f23686h.m5263O(new C5737c());
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7442Y();
    }

    /* renamed from: Y */
    public void m7442Y() {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7951L0(this.f23687i + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5735a(getActivity(), false));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m7438c0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23684f = layoutInflater.inflate(R.layout.fragment_msg, viewGroup, false);
        LoadService register = LoadSir.getDefault().register(this.f23684f, this);
        this.f23688j = register;
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        this.f23687i = 1;
        m7442Y();
    }

    @Override // com.basics.frame.base.LazyFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        mo5822O();
    }
}
