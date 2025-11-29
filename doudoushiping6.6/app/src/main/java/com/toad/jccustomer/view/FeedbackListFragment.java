package com.toad.jccustomer.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.support.p022v7.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.basic.recycler.AutoSwipeRefreshLayout;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.FeedbackListPresenterImpl$1;
import com.toad.jccustomer.view.FeedbackListAdapter;
import java.util.List;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p480b.C18829l;
import p477jc.customer.p481c.AbstractC18834e;
import p477jc.customer.p481c.C18835f;
import p477jc.customer.p482d.AbstractC18851i;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes5.dex */
public class FeedbackListFragment extends Fragment implements SwipeRefreshLayout.OnRefreshListener, RecyclerViewScrollListener.OnLoadListener, AbstractC18851i {

    /* renamed from: a */
    public AutoSwipeRefreshLayout f48790a;

    /* renamed from: b */
    public LoadRecyclerView f48791b;

    /* renamed from: c */
    public FeedbackListAdapter f48792c;

    /* renamed from: d */
    public FooterData f48793d;

    /* renamed from: e */
    public AbstractC18834e f48794e;

    /* renamed from: f */
    public LinearLayout f48795f;

    /* renamed from: g */
    public TextView f48796g;

    /* renamed from: h */
    public View f48797h;

    /* renamed from: i */
    public int f48798i = -1;

    /* renamed from: j */
    public int f48799j = 0;

    /* renamed from: k */
    public boolean f48800k = false;

    /* renamed from: l */
    public boolean f48801l = false;

    /* renamed from: m */
    public View f48802m;

    /* renamed from: n */
    public SkeletonScreen f48803n;

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: a */
    public void mo14664a() {
        FeedbackListAdapter feedbackListAdapter = this.f48792c;
        feedbackListAdapter.f48787b.clear();
        feedbackListAdapter.notifyDataSetChanged();
    }

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: a */
    public void mo14663a(final int i) {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FeedbackListFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    View view;
                    int i2 = i;
                    if (i2 == 0) {
                        SkeletonScreen skeletonScreen = FeedbackListFragment.this.f48803n;
                        if (skeletonScreen != null) {
                            skeletonScreen.hide();
                        }
                        LinearLayout linearLayout = FeedbackListFragment.this.f48795f;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        view = FeedbackListFragment.this.f48797h;
                        if (view == null) {
                            return;
                        }
                    } else if (i2 == 1) {
                        FeedbackListFragment feedbackListFragment = FeedbackListFragment.this;
                        SkeletonScreen skeletonScreen2 = feedbackListFragment.f48803n;
                        if (skeletonScreen2 == null) {
                            feedbackListFragment.f48803n = Skeleton.bind(feedbackListFragment.f48802m).load(C14030R.C14034layout.jccustomer_activity_view_skeleton_workorder).duration(1800).color(C14030R.color.jccore_shimmer_color).angle(0).show();
                        } else {
                            skeletonScreen2.show();
                        }
                        LinearLayout linearLayout2 = FeedbackListFragment.this.f48795f;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        view = FeedbackListFragment.this.f48797h;
                        if (view == null) {
                            return;
                        }
                    } else if (i2 == 2) {
                        LinearLayout linearLayout3 = FeedbackListFragment.this.f48795f;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(0);
                        }
                        SkeletonScreen skeletonScreen3 = FeedbackListFragment.this.f48803n;
                        if (skeletonScreen3 != null) {
                            skeletonScreen3.hide();
                        }
                        view = FeedbackListFragment.this.f48797h;
                        if (view == null) {
                            return;
                        }
                    } else if (i2 == 3) {
                        SkeletonScreen skeletonScreen4 = FeedbackListFragment.this.f48803n;
                        if (skeletonScreen4 != null) {
                            skeletonScreen4.hide();
                        }
                        LinearLayout linearLayout4 = FeedbackListFragment.this.f48795f;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(8);
                        }
                        FeedbackListFragment.this.f48797h.setVisibility(0);
                        return;
                    } else {
                        return;
                    }
                    view.setVisibility(8);
                }
            });
        }
    }

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: a */
    public void mo14662a(final int i, final OrderWorkBean orderWorkBean) {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FeedbackListFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    FeedbackListAdapter feedbackListAdapter = FeedbackListFragment.this.f48792c;
                    int i2 = i;
                    OrderWorkBean orderWorkBean2 = orderWorkBean;
                    List<Object> list = feedbackListAdapter.f48787b;
                    if (list != null && i2 >= 0 && i2 < list.size() && orderWorkBean2.getId().equals(((OrderWorkBean) feedbackListAdapter.f48787b.get(i2)).getId())) {
                        feedbackListAdapter.f48787b.set(i2, orderWorkBean2);
                        feedbackListAdapter.notifyItemChanged(i2);
                    }
                }
            });
        }
    }

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: a */
    public void mo14661a(final List<OrderWorkBean> list) {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FeedbackListFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    FeedbackListAdapter feedbackListAdapter = FeedbackListFragment.this.f48792c;
                    feedbackListAdapter.f48787b.addAll(list);
                    feedbackListAdapter.notifyDataSetChanged();
                    FeedbackListFragment.this.m25318b(-1);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25318b(int r4) {
        /*
            r3 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r4 == r0) goto L4d
            if (r4 == 0) goto L35
            if (r4 == r1) goto L1d
            r0 = 2
            if (r4 == r0) goto Ld
            goto L6b
        Ld:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48791b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowFooter(r1)
            goto L5c
        L1d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48791b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowProgressBar(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more
            goto L64
        L35:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48791b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_before
            goto L64
        L4d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48791b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            r4.setShowFooter(r2)
        L5c:
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48793d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_complete
        L64:
            java.lang.String r0 = r0.getString(r2)
            r4.setTitle(r0)
        L6b:
            com.toad.jccustomer.view.FeedbackListAdapter r4 = r3.f48792c
            if (r4 == 0) goto L7b
            co.tinode.tinodesdk.basic.recycler.FooterData r0 = r3.f48793d
            r4.f48789d = r0
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            r4.notifyItemChanged(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.FeedbackListFragment.m25318b(int):void");
    }

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: b */
    public void mo14660b(final List<OrderWorkBean> list) {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FeedbackListFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    FeedbackListAdapter feedbackListAdapter = FeedbackListFragment.this.f48792c;
                    List list2 = list;
                    feedbackListAdapter.f48787b.clear();
                    feedbackListAdapter.f48787b.addAll(list2);
                    feedbackListAdapter.notifyDataSetChanged();
                    FeedbackListFragment.this.m25318b(-1);
                }
            });
        }
    }

    /* renamed from: b */
    public boolean m25319b() {
        return this.f48800k && this.f48801l;
    }

    /* renamed from: c */
    public void m25317c(int i) {
        int i2 = 1;
        if (!m25319b()) {
            if (i > 1) {
                i2 = 2;
            }
            this.f48799j = i2;
            return;
        }
        if (i > 1) {
            onRefresh();
        } else {
            FeedbackListAdapter feedbackListAdapter = this.f48792c;
            if (feedbackListAdapter != null) {
                feedbackListAdapter.notifyDataSetChanged();
            }
        }
        this.f48799j = 0;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C14030R.C14034layout.jccustomer_fragment_advisory, viewGroup, false);
        this.f48793d = new FooterData(false, false, getResources().getString(C14030R.string.jccustomer_load_more_before));
        this.f48790a = (AutoSwipeRefreshLayout) inflate.findViewById(C14030R.C14033id.swipe_container);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) inflate.findViewById(C14030R.C14033id.recycler_view_list);
        this.f48791b = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        inflate.findViewById(C14030R.C14033id.jccore_layout_progressBar);
        this.f48797h = inflate.findViewById(C14030R.C14033id.jccore_layout_empty);
        this.f48802m = inflate.findViewById(C14030R.C14033id.rootView);
        FeedbackListAdapter feedbackListAdapter = new FeedbackListAdapter(getContext());
        this.f48792c = feedbackListAdapter;
        this.f48791b.setAdapter(feedbackListAdapter);
        this.f48791b.setOnLoadListener(this);
        this.f48790a.setOnRefreshListener(this);
        this.f48795f = (LinearLayout) inflate.findViewById(C14030R.C14033id.jccore_layout_error);
        TextView textView = (TextView) inflate.findViewById(C14030R.C14033id.tv_retry);
        this.f48796g = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackListFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((C18835f) FeedbackListFragment.this.f48794e).m14666a();
            }
        });
        this.f48792c.f48788c = new FeedbackListAdapter.OnWidgetsClickListener() { // from class: com.toad.jccustomer.view.FeedbackListFragment.2
            @Override // com.toad.jccustomer.view.FeedbackListAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                Object obj = FeedbackListFragment.this.f48792c.f48787b.get(i);
                if (obj != null && (obj instanceof OrderWorkBean)) {
                    FeedbackListFragment.this.f48798i = i;
                    JCCustomerInterface.getInstance().markMessageActivityOld();
                    AppManager.getInst().releaseAcitivitiesByClass(MessageActivity.class);
                    JCCustomerInterface.getInstance().startJCCustomerActivity(FeedbackListFragment.this.getActivity(), ((OrderWorkBean) obj).getId());
                }
            }

            @Override // com.toad.jccustomer.view.FeedbackListAdapter.OnWidgetsClickListener
            public void onWidgetsDetailClick(int i) {
                Object obj = FeedbackListFragment.this.f48792c.f48787b.get(i);
                if (obj != null && (obj instanceof OrderWorkBean)) {
                    FeedbackListFragment feedbackListFragment = FeedbackListFragment.this;
                    feedbackListFragment.f48798i = i;
                    Intent intent = new Intent(feedbackListFragment.getContext(), FeedbackDetailActivity.class);
                    intent.putExtra("id", ((OrderWorkBean) obj).getId());
                    FeedbackListFragment.this.startActivity(intent);
                }
            }
        };
        this.f48794e = new C18835f(this);
        this.f48800k = true;
        return inflate;
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        int i;
        if (((C18835f) this.f48794e).f59548f) {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.FeedbackListFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    C18835f fVar = (C18835f) FeedbackListFragment.this.f48794e;
                    int i2 = fVar.f59546d + 1;
                    fVar.f59546d = i2;
                    ((C18829l) fVar.f59544b).m14668a(i2, fVar.f59547e, 2, new FeedbackListPresenterImpl$1(fVar));
                }
            }, 600L);
            i = 1;
        } else {
            i = 2;
        }
        m25318b(i);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        ((C18835f) this.f48794e).m14666a();
        this.f48790a.setRefreshing(false);
        m25318b(0);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (m25319b()) {
            FeedbackListAdapter feedbackListAdapter = this.f48792c;
            int i = this.f48798i;
            List<Object> list = feedbackListAdapter.f48787b;
            Object obj = (list == null || i < 0 || i >= list.size()) ? null : feedbackListAdapter.f48787b.get(i);
            if (obj instanceof OrderWorkBean) {
                AbstractC18834e eVar = this.f48794e;
                final int i2 = this.f48798i;
                final C18835f fVar = (C18835f) eVar;
                ((C18819b) fVar.f59545c).m14677a(((OrderWorkBean) obj).getId(), new RequestCallback() { // from class: com.toad.jccustomer.presenter.FeedbackListPresenterImpl$2
                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onFailure(int i3, String str, ResponseBean responseBean) {
                    }

                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onSuccess(ResponseBean responseBean) {
                        C18835f.this.f59543a.mo14662a(i2, (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.presenter.FeedbackListPresenterImpl$2.1
                        }.getType()));
                    }
                });
            } else {
                ((C18835f) this.f48794e).m14666a();
            }
            this.f48798i = -1;
            this.f48799j = 0;
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        FeedbackListAdapter feedbackListAdapter;
        super.setUserVisibleHint(z);
        this.f48801l = z;
        if (m25319b() && (feedbackListAdapter = this.f48792c) != null) {
            if (feedbackListAdapter.getItemCount() < 1 || this.f48799j > 1) {
                ((C18835f) this.f48794e).m14666a();
            } else {
                this.f48792c.notifyDataSetChanged();
            }
            this.f48799j = 0;
        }
    }
}
