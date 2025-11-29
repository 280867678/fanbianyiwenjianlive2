package com.toad.jccustomer.view;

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
import com.toad.jccustomer.presenter.RecordListPresenterImpl$1;
import com.toad.jccustomer.view.RecordAdapter;
import java.util.List;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p480b.C18829l;
import p477jc.customer.p481c.AbstractC18841l;
import p477jc.customer.p481c.C18842m;
import p477jc.customer.p482d.AbstractC18851i;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes5.dex */
public class AdvisoryFragment extends Fragment implements SwipeRefreshLayout.OnRefreshListener, RecyclerViewScrollListener.OnLoadListener, AbstractC18851i {

    /* renamed from: a */
    public AutoSwipeRefreshLayout f48695a;

    /* renamed from: b */
    public LoadRecyclerView f48696b;

    /* renamed from: c */
    public RecordAdapter f48697c;

    /* renamed from: d */
    public FooterData f48698d;

    /* renamed from: e */
    public AbstractC18841l f48699e;

    /* renamed from: f */
    public LinearLayout f48700f;

    /* renamed from: g */
    public TextView f48701g;

    /* renamed from: h */
    public View f48702h;

    /* renamed from: i */
    public View f48703i;

    /* renamed from: j */
    public int f48704j = -1;

    /* renamed from: k */
    public int f48705k = 0;

    /* renamed from: l */
    public boolean f48706l = false;

    /* renamed from: m */
    public boolean f48707m = false;

    /* renamed from: n */
    public SkeletonScreen f48708n;

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: a */
    public void mo14664a() {
        RecordAdapter recordAdapter = this.f48697c;
        recordAdapter.f48881c.clear();
        recordAdapter.notifyDataSetChanged();
    }

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: a */
    public void mo14663a(final int i) {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.AdvisoryFragment.6
                @Override // java.lang.Runnable
                public void run() {
                    View view;
                    int i2 = i;
                    if (i2 == 0) {
                        SkeletonScreen skeletonScreen = AdvisoryFragment.this.f48708n;
                        if (skeletonScreen != null) {
                            skeletonScreen.hide();
                        }
                        LinearLayout linearLayout = AdvisoryFragment.this.f48700f;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                        view = AdvisoryFragment.this.f48702h;
                        if (view == null) {
                            return;
                        }
                    } else if (i2 == 1) {
                        AdvisoryFragment advisoryFragment = AdvisoryFragment.this;
                        SkeletonScreen skeletonScreen2 = advisoryFragment.f48708n;
                        if (skeletonScreen2 == null) {
                            advisoryFragment.f48708n = Skeleton.bind(advisoryFragment.f48703i).load(C14030R.C14034layout.jccustomer_activity_view_skeleton_workorder).duration(1800).color(C14030R.color.jccore_shimmer_color).angle(0).show();
                        } else {
                            skeletonScreen2.show();
                        }
                        LinearLayout linearLayout2 = AdvisoryFragment.this.f48700f;
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                        view = AdvisoryFragment.this.f48702h;
                        if (view == null) {
                            return;
                        }
                    } else if (i2 == 2) {
                        LinearLayout linearLayout3 = AdvisoryFragment.this.f48700f;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(0);
                        }
                        SkeletonScreen skeletonScreen3 = AdvisoryFragment.this.f48708n;
                        if (skeletonScreen3 != null) {
                            skeletonScreen3.hide();
                        }
                        view = AdvisoryFragment.this.f48702h;
                        if (view == null) {
                            return;
                        }
                    } else if (i2 == 3) {
                        SkeletonScreen skeletonScreen4 = AdvisoryFragment.this.f48708n;
                        if (skeletonScreen4 != null) {
                            skeletonScreen4.hide();
                        }
                        LinearLayout linearLayout4 = AdvisoryFragment.this.f48700f;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(8);
                        }
                        AdvisoryFragment.this.f48702h.setVisibility(0);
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
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.AdvisoryFragment.7
                @Override // java.lang.Runnable
                public void run() {
                    RecordAdapter recordAdapter = AdvisoryFragment.this.f48697c;
                    int i2 = i;
                    OrderWorkBean orderWorkBean2 = orderWorkBean;
                    List<Object> list = recordAdapter.f48881c;
                    if (list != null && i2 >= 0 && i2 < list.size() && orderWorkBean2.getId().equals(((OrderWorkBean) recordAdapter.f48881c.get(i2)).getId())) {
                        recordAdapter.f48881c.set(i2, orderWorkBean2);
                        recordAdapter.notifyItemChanged(i2);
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
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.AdvisoryFragment.5
                @Override // java.lang.Runnable
                public void run() {
                    RecordAdapter recordAdapter = AdvisoryFragment.this.f48697c;
                    recordAdapter.f48881c.addAll(list);
                    recordAdapter.notifyDataSetChanged();
                    AdvisoryFragment.this.m25336b(-1);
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
    public final void m25336b(int r4) {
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
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48696b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowFooter(r1)
            goto L5c
        L1d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48696b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowProgressBar(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more
            goto L64
        L35:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48696b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_before
            goto L64
        L4d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48696b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            r4.setShowFooter(r2)
        L5c:
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48698d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_complete
        L64:
            java.lang.String r0 = r0.getString(r2)
            r4.setTitle(r0)
        L6b:
            com.toad.jccustomer.view.RecordAdapter r4 = r3.f48697c
            if (r4 == 0) goto L7b
            co.tinode.tinodesdk.basic.recycler.FooterData r0 = r3.f48698d
            r4.f48883e = r0
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            r4.notifyItemChanged(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.AdvisoryFragment.m25336b(int):void");
    }

    @Override // p477jc.customer.p482d.AbstractC18851i
    /* renamed from: b */
    public void mo14660b(final List<OrderWorkBean> list) {
        final FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            activity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.AdvisoryFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    RecordAdapter recordAdapter = AdvisoryFragment.this.f48697c;
                    List list2 = list;
                    recordAdapter.f48881c.clear();
                    recordAdapter.f48881c.addAll(list2);
                    recordAdapter.notifyDataSetChanged();
                    AdvisoryFragment.this.m25336b(-1);
                    ((WorkOrderActivity) activity).m25287a();
                }
            });
        }
    }

    /* renamed from: b */
    public boolean m25337b() {
        return this.f48706l && this.f48707m;
    }

    /* renamed from: c */
    public void m25335c(int i) {
        int i2 = 1;
        if (!m25337b()) {
            if (i > 1) {
                i2 = 2;
            }
            this.f48705k = i2;
            return;
        }
        if (i > 1) {
            onRefresh();
        } else {
            RecordAdapter recordAdapter = this.f48697c;
            if (recordAdapter != null) {
                recordAdapter.notifyDataSetChanged();
            }
        }
        this.f48705k = 0;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C14030R.C14034layout.jccustomer_fragment_advisory, viewGroup, false);
        this.f48698d = new FooterData(false, false, getResources().getString(C14030R.string.jccustomer_load_more_before));
        this.f48695a = (AutoSwipeRefreshLayout) inflate.findViewById(C14030R.C14033id.swipe_container);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) inflate.findViewById(C14030R.C14033id.recycler_view_list);
        this.f48696b = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        inflate.findViewById(C14030R.C14033id.jccore_layout_progressBar);
        this.f48702h = inflate.findViewById(C14030R.C14033id.jccore_layout_empty);
        this.f48703i = inflate.findViewById(C14030R.C14033id.rootView);
        RecordAdapter recordAdapter = new RecordAdapter(getContext());
        this.f48697c = recordAdapter;
        this.f48696b.setAdapter(recordAdapter);
        this.f48696b.setOnLoadListener(this);
        this.f48695a.setOnRefreshListener(this);
        this.f48700f = (LinearLayout) inflate.findViewById(C14030R.C14033id.jccore_layout_error);
        TextView textView = (TextView) inflate.findViewById(C14030R.C14033id.tv_retry);
        this.f48701g = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.AdvisoryFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((C18842m) AdvisoryFragment.this.f48699e).m14665a();
            }
        });
        this.f48697c.f48882d = new RecordAdapter.OnWidgetsClickListener() { // from class: com.toad.jccustomer.view.AdvisoryFragment.2
            @Override // com.toad.jccustomer.view.RecordAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                Object obj = AdvisoryFragment.this.f48697c.f48881c.get(i);
                if (obj instanceof OrderWorkBean) {
                    AdvisoryFragment.this.f48704j = i;
                    JCCustomerInterface.getInstance().markMessageActivityOld();
                    AppManager.getInst().releaseAcitivitiesByClass(MessageActivity.class);
                    JCCustomerInterface.getInstance().startJCCustomerActivity(AdvisoryFragment.this.getActivity(), ((OrderWorkBean) obj).getId());
                }
            }
        };
        this.f48699e = new C18842m(this);
        this.f48706l = true;
        return inflate;
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        int i;
        if (((C18842m) this.f48699e).f59554f) {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.AdvisoryFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    C18842m mVar = (C18842m) AdvisoryFragment.this.f48699e;
                    int i2 = mVar.f59552d + 1;
                    mVar.f59552d = i2;
                    ((C18829l) mVar.f59550b).m14668a(i2, mVar.f59553e, 1, new RecordListPresenterImpl$1(mVar));
                }
            }, 600L);
            i = 1;
        } else {
            i = 2;
        }
        m25336b(i);
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        ((C18842m) this.f48699e).m14665a();
        this.f48695a.setRefreshing(false);
        m25336b(0);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (m25337b()) {
            RecordAdapter recordAdapter = this.f48697c;
            int i = this.f48704j;
            List<Object> list = recordAdapter.f48881c;
            Object obj = (list == null || i < 0 || i >= list.size()) ? null : recordAdapter.f48881c.get(i);
            if (obj instanceof OrderWorkBean) {
                AbstractC18841l lVar = this.f48699e;
                final int i2 = this.f48704j;
                final C18842m mVar = (C18842m) lVar;
                ((C18819b) mVar.f59551c).m14677a(((OrderWorkBean) obj).getId(), new RequestCallback() { // from class: com.toad.jccustomer.presenter.RecordListPresenterImpl$2
                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onFailure(int i3, String str, ResponseBean responseBean) {
                    }

                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onSuccess(ResponseBean responseBean) {
                        C18842m.this.f59549a.mo14662a(i2, (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.presenter.RecordListPresenterImpl$2.1
                        }.getType()));
                    }
                });
            } else {
                ((C18842m) this.f48699e).m14665a();
            }
            this.f48704j = -1;
            this.f48705k = 0;
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        RecordAdapter recordAdapter;
        super.setUserVisibleHint(z);
        this.f48707m = z;
        if (m25337b() && (recordAdapter = this.f48697c) != null && recordAdapter.getItemCount() < 1) {
            if (this.f48697c.getItemCount() < 1 || this.f48705k > 1) {
                ((C18842m) this.f48699e).m14665a();
            } else {
                this.f48697c.notifyDataSetChanged();
            }
            this.f48705k = 0;
        }
    }
}
