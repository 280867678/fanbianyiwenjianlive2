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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.NoticeAdapter;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Notice;
import com.limit.cache.bean.NoticeUnReadNumberEvent;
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
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1477v;

/* renamed from: com.limit.cache.ui.fragment.NoticeFragment */
/* loaded from: classes.dex */
public class NoticeFragment extends BaseFragment {

    /* renamed from: c */
    private View f23312c;

    /* renamed from: d */
    private RecyclerView f23313d;

    /* renamed from: e */
    private NoticeAdapter f23314e;

    /* renamed from: f */
    private SmartRefreshLayout f23315f;

    /* renamed from: g */
    private int f23316g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$a */
    /* loaded from: classes.dex */
    public class C5579a extends AbstractC5471c<ListEntity<Notice>> {
        C5579a(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Notice> listEntity) {
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            if (NoticeFragment.this.f23316g == 1) {
                NoticeFragment.this.f23315f.m5115w();
                NoticeFragment.this.f23314e.setNewData(listEntity.getList());
            } else {
                NoticeFragment.this.f23315f.m5120r();
                NoticeFragment.this.f23314e.addData((Collection) listEntity.getList());
            }
            NoticeFragment.this.m6781X();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$b */
    /* loaded from: classes.dex */
    public class C5580b extends AbstractC5471c<HtmlEntiy> {
        C5580b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(HtmlEntiy htmlEntiy) {
            if (htmlEntiy != null) {
                NoticeFragment noticeFragment = NoticeFragment.this;
                String string = noticeFragment.getString(R.string.notice_detial);
                NoticeWebViewActivity.m5735I0(noticeFragment, string, htmlEntiy.getContent() + "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.NoticeFragment$c */
    /* loaded from: classes.dex */
    public class C5581c implements AbstractC6204h {
        C5581c() {
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            NoticeFragment.this.f23316g = 1;
            NoticeFragment.this.m6787R();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            NoticeFragment.m6792M(NoticeFragment.this);
            NoticeFragment.this.m6787R();
        }
    }

    /* renamed from: M */
    static /* synthetic */ int m6792M(NoticeFragment noticeFragment) {
        int i = noticeFragment.f23316g;
        noticeFragment.f23316g = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void m6787R() {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7141n(this.f23316g + "").m2454k(C1477v.m20620g(this)).mo2376d(new C5579a(getActivity(), false));
    }

    /* renamed from: S */
    private void m6786S() {
        this.f23313d.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f23314e = new NoticeAdapter(R.layout.item_user_notification_notice, new ArrayList());
        this.f23314e.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) this.f23313d, false));
        this.f23313d.setAdapter(this.f23314e);
        this.f23314e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.u
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                NoticeFragment.this.m6782W(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: T */
    private void m6785T() {
        this.f23313d = (RecyclerView) this.f23312c.findViewById(R.id.recyclerView);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f23312c.findViewById(R.id.refreshLayout);
        this.f23315f = smartRefreshLayout;
        smartRefreshLayout.m5141J(false);
        this.f23315f.m5136O(new C5581c());
    }

    /* renamed from: U */
    public static BaseFragment m6784U() {
        return new NoticeFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void m6782W(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C5482i.m7101b().m7131s(this.f23314e.getItem(i).getId() + "").m2454k(C1477v.m20620g(this)).mo2376d(new C5580b(getActivity(), true));
        this.f23314e.getItem(i).setIs_read(2);
        this.f23314e.notifyItemChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m6781X() {
        C7786c.m177c().m168l(new NoticeUnReadNumberEvent(0));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            m6781X();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_notice, viewGroup, false);
        this.f23312c = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m6785T();
        m6786S();
        m6787R();
    }
}
