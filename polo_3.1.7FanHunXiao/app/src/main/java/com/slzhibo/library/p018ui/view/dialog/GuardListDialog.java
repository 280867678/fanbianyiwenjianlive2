package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.p018ui.adapter.AnchorGuardAdapter;
import com.slzhibo.library.p018ui.view.dialog.GuardListDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.emptyview.GuardListEmptyView;
import com.slzhibo.library.p018ui.view.headview.GuardListHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.Collection;
import java.util.List;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.GuardListDialog */
/* loaded from: classes2.dex */
public class GuardListDialog extends BaseDialogFragment {

    /* renamed from: b */
    public SmartRefreshLayout f6781b;

    /* renamed from: c */
    public RecyclerView f6782c;

    /* renamed from: d */
    public StateView f6783d;

    /* renamed from: e */
    public TextView f6784e;

    /* renamed from: f */
    public TextView f6785f;

    /* renamed from: g */
    public GuardListEmptyView f6786g;

    /* renamed from: h */
    public AnchorGuardAdapter f6787h;

    /* renamed from: i */
    public View.OnClickListener f6788i;

    /* renamed from: j */
    public GuardListHeadView f6789j;

    /* renamed from: k */
    public int f6790k = 1;

    /* renamed from: l */
    public GuardItemEntity f6791l;

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardListDialog$a */
    /* loaded from: classes2.dex */
    public class C2470a implements OnRefreshLoadMoreListener {
        public C2470a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            GuardListDialog.m15676a(GuardListDialog.this);
            GuardListDialog.this.m15671a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            GuardListDialog.this.f6790k = 1;
            GuardListDialog.this.m15671a(true, false);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardListDialog$b */
    /* loaded from: classes2.dex */
    public class C2471b implements ResultCallBack<HttpResultPageModel<AnchorEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f6793a;

        public C2471b(boolean z) {
            this.f6793a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                if (this.f6793a) {
                    GuardListDialog.this.f6789j.m14554a(httpResultPageModel.dataList);
                    if (httpResultPageModel.dataList.size() >= 1) {
                        if (NumberUtils.string2int(httpResultPageModel.dataList.get(0).contribution, 0) > 0) {
                            AnchorGuardAdapter anchorGuardAdapter = GuardListDialog.this.f6787h;
                            List<AnchorEntity> list = httpResultPageModel.dataList;
                            anchorGuardAdapter.setNewData(list.subList(1, list.size()));
                        } else {
                            GuardListDialog.this.f6787h.setNewData(httpResultPageModel.dataList);
                        }
                    }
                } else {
                    GuardListDialog.this.f6787h.addData((Collection) httpResultPageModel.dataList);
                }
                AppUtils.updateRefreshLayoutFinishStatus(GuardListDialog.this.f6781b, httpResultPageModel.isMorePage(), this.f6793a);
                GuardListDialog.this.m15667c(httpResultPageModel.isNoEmptyData());
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!this.f6793a) {
                GuardListDialog.this.f6781b.finishLoadMore();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.GuardListDialog$c */
    /* loaded from: classes2.dex */
    public class C2472c extends ServerResultFunction<HttpResultPageModel<AnchorEntity>> {
        public C2472c(GuardListDialog guardListDialog) {
        }
    }

    private void setOpenGuardListener(View.OnClickListener onClickListener) {
        this.f6788i = onClickListener;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 0.65d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_anchor_guard;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f6783d.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.f.b.j0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                GuardListDialog.this.m15663t();
            }
        });
        this.f6781b.setOnRefreshLoadMoreListener(new C2470a());
        this.f6784e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardListDialog.this.m15677a(view2);
            }
        });
        this.f6785f.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardListDialog.this.m15670b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        GuardItemEntity guardItemEntity;
        this.f6791l = (GuardItemEntity) getArguments().getParcelable("serItem");
        int argumentsInt = getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        this.f6781b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f6782c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f6784e = (TextView) view.findViewById(R$id.tv_open);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R$id.rl_continue_bg);
        TextView textView = (TextView) view.findViewById(R$id.tv_continue_tips);
        this.f6785f = (TextView) view.findViewById(R$id.tv_continue);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R$id.rl_open_bg);
        View findViewById = view.findViewById(R$id.v_divider);
        this.f6786g = (GuardListEmptyView) view.findViewById(R$id.empty_view);
        this.f6783d = StateView.m14295a((ViewGroup) ((FrameLayout) view.findViewById(R$id.fl_content_view)));
        ((TextView) view.findViewById(R$id.tv_guard_num)).setText(m15665q());
        m15664r();
        m15671a(true, true);
        findViewById.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? 0 : 4);
        relativeLayout2.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? 0 : 4);
        if (AppUtils.isAudienceLiveType(argumentsInt) && (guardItemEntity = this.f6791l) != null) {
            if (TextUtils.equals(guardItemEntity.userGuardType, "0")) {
                relativeLayout.setVisibility(4);
                this.f6784e.setVisibility(0);
                return;
            }
            relativeLayout.setVisibility(0);
            this.f6784e.setVisibility(4);
            textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_guard_open_maturity_date_tips, m15672a(this.f6791l.userGuardType), this.f6791l.userGuardExpireTime)));
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        setOpenGuardListener(null);
    }

    /* renamed from: q */
    public final String m15665q() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.mContext.getString(R$string.fq_guard_anchor));
        stringBuffer.append("(");
        stringBuffer.append(this.f6791l.anchorGuardCount);
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    /* renamed from: r */
    public final void m15664r() {
        this.f6789j = new GuardListHeadView(this.mContext);
        this.f6782c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f6787h = new AnchorGuardAdapter(R$layout.fq_item_list_anchor_guard);
        this.f6782c.setAdapter(this.f6787h);
        this.f6787h.bindToRecyclerView(this.f6782c);
        this.f6787h.addHeaderView(this.f6789j);
    }

    /* renamed from: t */
    public /* synthetic */ void m15663t() {
        this.f6790k = 1;
        m15671a(true, true);
    }

    /* renamed from: a */
    public static /* synthetic */ int m15676a(GuardListDialog guardListDialog) {
        int i = guardListDialog.f6790k;
        guardListDialog.f6790k = i + 1;
        return i;
    }

    /* renamed from: b */
    public /* synthetic */ void m15670b(View view) {
        if (this.f6788i != null) {
            dismiss();
            this.f6788i.onClick(view);
        }
    }

    /* renamed from: c */
    public final void m15667c(boolean z) {
        int i = 4;
        this.f6786g.setVisibility(z ? 4 : 0);
        RecyclerView recyclerView = this.f6782c;
        if (z) {
            i = 0;
        }
        recyclerView.setVisibility(i);
    }

    /* renamed from: a */
    public static GuardListDialog m15678a(int i, GuardItemEntity guardItemEntity, View.OnClickListener onClickListener) {
        GuardListDialog guardListDialog = new GuardListDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("serItem", guardItemEntity);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i);
        guardListDialog.setOpenGuardListener(onClickListener);
        guardListDialog.setArguments(bundle);
        return guardListDialog;
    }

    /* renamed from: a */
    public /* synthetic */ void m15677a(View view) {
        if (this.f6788i != null) {
            dismiss();
            this.f6788i.onClick(view);
        }
    }

    /* renamed from: a */
    public final void m15671a(boolean z, boolean z2) {
        if (this.f6791l != null) {
            ApiRetrofit.getInstance().getApiService().getAnchorGuardListService(new RequestParams().getAnchorGuardListParams(this.f6791l.anchorId, this.f6790k)).m484c(new C2472c(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new HttpRxObserver(this.mContext, new C2471b(z), this.f6783d, z2));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final String m15672a(String str) {
        char c;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return this.mContext.getString(R$string.fq_guard_week);
        }
        if (c != 1) {
            return c != 2 ? "" : this.mContext.getString(R$string.fq_guard_year);
        }
        return this.mContext.getString(R$string.fq_guard_month);
    }
}
