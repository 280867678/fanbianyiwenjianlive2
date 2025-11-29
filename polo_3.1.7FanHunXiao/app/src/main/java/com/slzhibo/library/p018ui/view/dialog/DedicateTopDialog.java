package com.slzhibo.library.p018ui.view.dialog;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.p018ui.view.dialog.DedicateTopDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnLivePusherInfoCallback;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.DedicateTopDialog */
/* loaded from: classes2.dex */
public class DedicateTopDialog extends BaseBottomDialogFragment {

    /* renamed from: f */
    public TextView f6666f;

    /* renamed from: g */
    public TextView f6667g;

    /* renamed from: h */
    public TextView f6668h;

    /* renamed from: i */
    public TextView f6669i;

    /* renamed from: j */
    public RecyclerView f6670j;

    /* renamed from: k */
    public ProgressBar f6671k;

    /* renamed from: l */
    public LinearLayout f6672l;

    /* renamed from: m */
    public DedicateTopAdapter f6673m;

    /* renamed from: p */
    public String f6676p;

    /* renamed from: q */
    public AnchorEntity f6677q;

    /* renamed from: s */
    public OnLivePusherInfoCallback f6679s;

    /* renamed from: n */
    public int f6674n = 1;

    /* renamed from: o */
    public SparseArray<List<AnchorEntity>> f6675o = new SparseArray<>();

    /* renamed from: r */
    public int f6678r = 2;

    /* renamed from: com.slzhibo.library.ui.view.dialog.DedicateTopDialog$a */
    /* loaded from: classes2.dex */
    public class C2442a implements Observer<List<AnchorEntity>> {

        /* renamed from: b */
        public final /* synthetic */ int f6680b;

        public C2442a(int i) {
            this.f6680b = i;
        }

        /* renamed from: a */
        public void onNext(List<AnchorEntity> list) {
            if (list != null) {
                DedicateTopDialog.this.m15823a(list, this.f6680b);
                DedicateTopDialog.this.f6673m.setNewData(list);
            }
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            DedicateTopDialog.this.m15815d(false);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            DedicateTopDialog.this.m15815d(false);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            DedicateTopDialog.this.m15815d(true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.DedicateTopDialog$b */
    /* loaded from: classes2.dex */
    public class C2443b extends ServerResultFunction<List<AnchorEntity>> {
        public C2443b(DedicateTopDialog dedicateTopDialog) {
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m15821b(View view) {
        m15822b(2);
    }

    /* renamed from: c */
    public /* synthetic */ void m15817c(View view) {
        m15822b(3);
    }

    /* renamed from: d */
    public /* synthetic */ void m15816d(View view) {
        dismiss();
        DedicateTopAllDialog.m15840a(this.f6678r, this.f6677q, this.f6679s).show(getFragmentManager());
    }

    /* renamed from: e */
    public /* synthetic */ void m15814e(View view) {
        OnLivePusherInfoCallback hVar;
        if (!AppUtils.isAnchorLiveType(this.f6678r) && (hVar = this.f6679s) != null) {
            hVar.mo4285a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (r7.equals(com.slzhibo.library.utils.ConstantUtils.TOP_DAY) != false) goto L_0x0045;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m15813f(java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L_0x004f
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L_0x000a
            goto L_0x004f
        L_0x000a:
            r1 = 0
            java.lang.Object r7 = r7.get(r1)
            java.lang.String r7 = (java.lang.String) r7
            r2 = -1
            int r3 = r7.hashCode()
            r4 = 99228(0x1839c, float:1.39048E-40)
            r5 = 2
            if (r3 == r4) goto L_0x003b
            r1 = 3645428(0x379ff4, float:5.108333E-39)
            if (r3 == r1) goto L_0x0031
            r1 = 104080000(0x6342280, float:3.3879584E-35)
            if (r3 == r1) goto L_0x0027
            goto L_0x0044
        L_0x0027:
            java.lang.String r1 = "month"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 2
            goto L_0x0045
        L_0x0031:
            java.lang.String r1 = "week"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L_0x0044
            r1 = 1
            goto L_0x0045
        L_0x003b:
            java.lang.String r3 = "day"
            boolean r7 = r7.equals(r3)
            if (r7 == 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r1 = -1
        L_0x0045:
            if (r1 == 0) goto L_0x004f
            if (r1 == r0) goto L_0x004d
            if (r1 == r5) goto L_0x004c
            return r0
        L_0x004c:
            return r5
        L_0x004d:
            r7 = 3
            return r7
        L_0x004f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.dialog.DedicateTopDialog.m15813f(java.util.List):int");
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f6678r = getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        this.f6677q = (AnchorEntity) bundle.getParcelable("anchorId_key");
        AnchorEntity anchorEntity = this.f6677q;
        this.f6676p = anchorEntity != null ? anchorEntity.userId : "";
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f7670e;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_dedicate_top;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6666f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.m15829a(view2);
            }
        });
        this.f6668h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.m15821b(view2);
            }
        });
        this.f6667g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.m15817c(view2);
            }
        });
        view.findViewById(R$id.tv_bottom_top).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DedicateTopDialog.this.m15816d(view2);
            }
        });
        this.f6673m.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.b.n
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                DedicateTopDialog.this.m15825a(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f6666f = (TextView) view.findViewById(R$id.tv_day_top);
        this.f6667g = (TextView) view.findViewById(R$id.tv_week_top);
        this.f6668h = (TextView) view.findViewById(R$id.tv_month_top);
        this.f6669i = (TextView) view.findViewById(R$id.tv_bottom_top);
        this.f6670j = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f6671k = (ProgressBar) view.findViewById(R$id.progress_wheel);
        this.f6672l = (LinearLayout) view.findViewById(R$id.ll_content_bg);
        this.f6670j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6673m = new DedicateTopAdapter(R$layout.fq_item_list_dedicate_top_live, true);
        this.f6670j.setAdapter(this.f6673m);
        this.f6673m.bindToRecyclerView(this.f6670j);
        this.f6673m.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 38));
        this.f6669i.getPaint().setFlags(8);
        this.f6669i.getPaint().setAntiAlias(true);
        m15811t();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SparseArray<List<AnchorEntity>> sparseArray = this.f6675o;
        if (sparseArray != null) {
            sparseArray.clear();
            this.f6675o = null;
        }
    }

    /* renamed from: r */
    public final String m15812r() {
        int i = this.f6674n;
        return i != 1 ? i != 2 ? i != 3 ? ConstantUtils.TOP_DAY : ConstantUtils.TOP_WEEK : "month" : ConstantUtils.TOP_DAY;
    }

    /* renamed from: t */
    public final void m15811t() {
        if (AppUtils.isAnchorLiveType(getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2))) {
            this.f6666f.setVisibility(0);
            this.f6667g.setVisibility(0);
            this.f6668h.setVisibility(0);
            this.f6669i.setVisibility(0);
            m15822b(1);
            return;
        }
        ArrayList<String> liveRankConfig = SysConfigInfoManager.getInstance().getLiveRankConfig();
        if (liveRankConfig == null || liveRankConfig.isEmpty()) {
            this.f6666f.setVisibility(0);
            this.f6667g.setVisibility(0);
            this.f6668h.setVisibility(0);
            m15822b(1);
            return;
        }
        Iterator<String> it = liveRankConfig.iterator();
        while (it.hasNext()) {
            String next = it.next();
            char c = 65535;
            switch (next.hashCode()) {
                case 96673:
                    if (next.equals("all")) {
                        c = 3;
                        break;
                    }
                    break;
                case 99228:
                    if (next.equals(ConstantUtils.TOP_DAY)) {
                        c = 0;
                        break;
                    }
                    break;
                case 3645428:
                    if (next.equals(ConstantUtils.TOP_WEEK)) {
                        c = 1;
                        break;
                    }
                    break;
                case 104080000:
                    if (next.equals("month")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                this.f6666f.setVisibility(0);
            } else if (c == 1) {
                this.f6667g.setVisibility(0);
            } else if (c == 2) {
                this.f6668h.setVisibility(0);
            } else if (c == 3) {
                this.f6669i.setVisibility(0);
            }
        }
        m15822b(m15813f(liveRankConfig));
    }

    /* renamed from: b */
    public final void m15822b(int i) {
        this.f6674n = i;
        boolean z = false;
        this.f6666f.setSelected(i == 1);
        this.f6668h.setSelected(i == 2);
        TextView textView = this.f6667g;
        if (i == 3) {
            z = true;
        }
        textView.setSelected(z);
        m15818c(i);
        m15820b(this.f6676p, i);
    }

    /* renamed from: c */
    public final void m15818c(int i) {
        Drawable drawable = getResources().getDrawable(R$drawable.fq_shape_top_tag_red_divider);
        this.f6666f.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 1 ? drawable : null);
        this.f6668h.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 2 ? drawable : null);
        TextView textView = this.f6667g;
        if (i != 3) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    /* renamed from: d */
    public final void m15815d(boolean z) {
        int i = 0;
        this.f6671k.setVisibility(z ? 0 : 4);
        LinearLayout linearLayout = this.f6672l;
        if (z) {
            i = 4;
        }
        linearLayout.setVisibility(i);
    }

    /* renamed from: a */
    public static DedicateTopDialog m15830a(int i, AnchorEntity anchorEntity, OnLivePusherInfoCallback hVar) {
        Bundle bundle = new Bundle();
        DedicateTopDialog dedicateTopDialog = new DedicateTopDialog();
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i);
        bundle.putParcelable("anchorId_key", anchorEntity);
        dedicateTopDialog.setArguments(bundle);
        dedicateTopDialog.m15824a(hVar);
        return dedicateTopDialog;
    }

    /* renamed from: b */
    public final void m15820b(String str, int i) {
        List<AnchorEntity> a = m15831a(i);
        if (a != null) {
            this.f6673m.setNewData(a);
        } else {
            ApiRetrofit.getInstance().getApiService().getDedicateTopListService(new RequestParams().getContributionListParams(m15812r(), str)).m484c(new C2443b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2442a(i));
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15829a(View view) {
        m15822b(1);
    }

    /* renamed from: a */
    public /* synthetic */ void m15825a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if (!anchorEntity.isRankHideBoolean() || TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                OnLivePusherInfoCallback hVar = this.f6679s;
                if (hVar != null) {
                    hVar.mo4282a(AppUtils.formatUserEntity(anchorEntity));
                    return;
                }
                return;
            }
            NobilityOpenTipsDialog.m15296a(13, new View.OnClickListener() { // from class: e.t.a.h.f.b.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DedicateTopDialog.this.m15814e(view2);
                }
            }).show(getChildFragmentManager());
        }
    }

    /* renamed from: a */
    public final void m15823a(List<AnchorEntity> list, int i) {
        if (this.f6675o == null) {
            this.f6675o = new SparseArray<>();
        }
        if (i == 1) {
            this.f6675o.put(11, m15819b(list));
        } else if (i == 2) {
            this.f6675o.put(13, m15819b(list));
        } else if (i == 3) {
            this.f6675o.put(12, m15819b(list));
        }
    }

    /* renamed from: b */
    public final List<AnchorEntity> m15819b(List<AnchorEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        return list.isEmpty() ? new ArrayList() : list;
    }

    /* renamed from: a */
    public final List<AnchorEntity> m15831a(int i) {
        SparseArray<List<AnchorEntity>> sparseArray = this.f6675o;
        if (sparseArray == null) {
            return null;
        }
        if (i == 1) {
            return sparseArray.get(11);
        }
        if (i == 2) {
            return sparseArray.get(13);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return sparseArray.get(12);
    }

    /* renamed from: a */
    public void m15824a(OnLivePusherInfoCallback hVar) {
        this.f6679s = hVar;
    }
}
