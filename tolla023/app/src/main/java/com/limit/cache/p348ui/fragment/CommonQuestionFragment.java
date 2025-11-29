package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.adapter.QuestionAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.Question;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.WebViewHtmlDataActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.fragment.CommonQuestionFragment */
/* loaded from: classes.dex */
public class CommonQuestionFragment extends BaseFragment {

    /* renamed from: c */
    private View f23581c;

    /* renamed from: d */
    private RecyclerView f23582d;

    /* renamed from: e */
    private QuestionAdapter f23583e;

    /* renamed from: f */
    private SmartRefreshLayout f23584f;

    /* renamed from: g */
    private int f23585g = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.CommonQuestionFragment$a */
    /* loaded from: classes.dex */
    public class C5701a extends AbstractC5583c<ListEntity<Question>> {
        C5701a(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Question> listEntity) {
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            CommonQuestionFragment.this.m7566Z(listEntity.getList());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.CommonQuestionFragment$b */
    /* loaded from: classes.dex */
    public class C5702b extends AbstractC5583c<Question> {
        C5702b(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Question question) {
            if (question != null) {
                FragmentActivity activity = CommonQuestionFragment.this.getActivity();
                String string = CommonQuestionFragment.this.getString(R.string.common_question);
                WebViewHtmlDataActivity.m6186S0(activity, string, question.getContent() + "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.CommonQuestionFragment$c */
    /* loaded from: classes.dex */
    public class C5703c implements AbstractC6546h {
        C5703c() {
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            CommonQuestionFragment.this.m7568X();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            CommonQuestionFragment.this.m7567Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.CommonQuestionFragment$d */
    /* loaded from: classes.dex */
    public class C5704d extends AbstractC5583c<ListEntity<Question>> {
        C5704d(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Question> listEntity) {
            CommonQuestionFragment.this.f23584f.m5242w();
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            CommonQuestionFragment.this.m7566Z(listEntity.getList());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.CommonQuestionFragment$e */
    /* loaded from: classes.dex */
    public class C5705e extends AbstractC5583c<ListEntity<Question>> {
        C5705e(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Question> listEntity) {
            CommonQuestionFragment.this.f23584f.m5247r();
            if (listEntity == null || listEntity.getList() == null) {
                return;
            }
            CommonQuestionFragment.this.m7566Z(listEntity.getList());
        }
    }

    /* renamed from: T */
    private void m7572T() {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7879o0(this.f23585g + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5701a(getActivity(), false));
    }

    /* renamed from: U */
    private void m7571U() {
        this.f23582d = (RecyclerView) this.f23581c.findViewById(R.id.recyclerView);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.f23581c.findViewById(R.id.refreshLayout);
        this.f23584f = smartRefreshLayout;
        smartRefreshLayout.m5263O(new C5703c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void m7569W(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C5594i.m7839b().m7974A(this.f23583e.getItem(i).getId()).m2583k(C1493w.m21633g(this)).mo2505d(new C5702b(getActivity(), true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public void m7568X() {
        this.f23585g++;
        C5594i.m7839b().m7879o0(this.f23585g + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5705e(getActivity(), false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public void m7567Y() {
        this.f23585g = 1;
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7879o0(this.f23585g + "").m2583k(C1493w.m21633g(this)).mo2505d(new C5704d(getActivity(), false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void m7566Z(List<Question> list) {
        if (this.f23585g != 1) {
            this.f23583e.addData((Collection) list);
            return;
        }
        this.f23582d.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f23583e = new QuestionAdapter(R.layout.item_user_notification_notice, list);
        this.f23583e.setEmptyView(LayoutInflater.from(getActivity()).inflate(R.layout.empty_activity_two, (ViewGroup) this.f23582d, false));
        this.f23582d.setAdapter(this.f23583e);
        this.f23583e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.b
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CommonQuestionFragment.this.m7569W(baseQuickAdapter, view, i);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_feedback_qa, viewGroup, false);
        this.f23581c = inflate;
        return inflate;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m7571U();
        m7572T();
    }
}
