package com.one.tomato.mvp.p080ui.feedback.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.Gson;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.FeedbackOrderCheck;
import com.one.tomato.entity.JCOrderRecord;
import com.one.tomato.entity.JCParameter;
import com.one.tomato.entity.RechargeOnlineUnCallback;
import com.one.tomato.entity.RechargeProblemOrder;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity;
import com.one.tomato.mvp.p080ui.feedback.adapter.FeedbackOrderAdapter;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView;
import com.one.tomato.mvp.p080ui.feedback.presenter.FeedbackOrderPresenter;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackOrderActivity */
/* compiled from: FeedbackOrderActivity.kt */
public final class FeedbackOrderActivity extends MvpBaseRecyclerViewActivity<IFeedbackOrderContact$IFeedbackOrderView, FeedbackOrderPresenter, FeedbackOrderAdapter, RechargeProblemOrder> implements IFeedbackOrderContact$IFeedbackOrderView {
    public static final Companion Companion = new Companion(null);
    private String intent_type;
    private JCParameter jcParameter;
    private SystemParam systemParam;

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_recharge_problem;
    }

    public static final /* synthetic */ FeedbackOrderAdapter access$getAdapter$p(FeedbackOrderActivity feedbackOrderActivity) {
        return (FeedbackOrderAdapter) feedbackOrderActivity.getAdapter();
    }

    public static final /* synthetic */ FeedbackOrderPresenter access$getMPresenter$p(FeedbackOrderActivity feedbackOrderActivity) {
        return (FeedbackOrderPresenter) feedbackOrderActivity.getMPresenter();
    }

    /* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackOrderActivity$Companion */
    /* compiled from: FeedbackOrderActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, String str) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(str, "type");
            Intent intent = new Intent();
            intent.setClass(context, FeedbackOrderActivity.class);
            intent.putExtra("intent_type", str);
            ((Activity) context).startActivityForResult(intent, 1);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public FeedbackOrderPresenter createPresenter() {
        return new FeedbackOrderPresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        TextView titleTV;
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        String string = intent.getExtras().getString("intent_type");
        Intrinsics.checkExpressionValueIsNotNull(string, "intent.extras.getString(INTENT_TYPE)");
        this.intent_type = string;
        initTitleBar();
        this.systemParam = DBUtil.getSystemParam();
        String str = this.intent_type;
        String str2 = null;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1302586317) {
                if (hashCode == -1156401075 && str.equals("feedback_online") && (titleTV = getTitleTV()) != null) {
                    titleTV.setText(R.string.problem_online_order_title);
                }
            } else if (str.equals("feedback_jc")) {
                TextView titleTV2 = getTitleTV();
                if (titleTV2 != null) {
                    titleTV2.setText(R.string.problem_agent_order_title);
                }
                Gson gson = BaseApplication.getGson();
                SystemParam systemParam2 = this.systemParam;
                if (systemParam2 != null) {
                    str2 = systemParam2.JCParameter;
                }
                this.jcParameter = (JCParameter) gson.fromJson(str2, JCParameter.class);
            }
            SmartRefreshLayout refreshLayout = getRefreshLayout();
            if (refreshLayout != null) {
                refreshLayout.autoRefresh();
            }
            FeedbackOrderAdapter feedbackOrderAdapter = (FeedbackOrderAdapter) getAdapter();
            if (feedbackOrderAdapter != null) {
                feedbackOrderAdapter.setFeedbackOrderAdapterListener(new FeedbackOrderActivity$initData$1(this));
                return;
            }
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("intent_type");
        throw null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public FeedbackOrderAdapter createAdapter() {
        return new FeedbackOrderAdapter(this, getRecyclerView());
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void refresh() {
        setState(getGET_LIST_REFRESH());
        setPageNo(1);
        requestList();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void loadMore() {
        setState(getGET_LIST_LOAD());
        requestList();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseRecyclerViewActivity
    public void onEmptyRefresh(View view, int i) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        refresh();
    }

    private final void requestList() {
        FeedbackOrderPresenter feedbackOrderPresenter;
        FeedbackOrderPresenter feedbackOrderPresenter2;
        String str = this.intent_type;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1302586317) {
                if (hashCode == -1156401075 && str.equals("feedback_online") && (feedbackOrderPresenter2 = (FeedbackOrderPresenter) getMPresenter()) != null) {
                    feedbackOrderPresenter2.requestOnline(DBUtil.getMemberId());
                }
            } else if (str.equals("feedback_jc") && (feedbackOrderPresenter = (FeedbackOrderPresenter) getMPresenter()) != null) {
                feedbackOrderPresenter.requestJC(this.jcParameter, getPageNo(), getPageSize());
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("intent_type");
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.base.view.IBaseView
    public void onError(String str) {
        updateDataFail();
    }

    @Override // com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView
    public void handleOnline(ArrayList<RechargeOnlineUnCallback> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && (!arrayList.isEmpty())) {
            Iterator<RechargeOnlineUnCallback> it = arrayList.iterator();
            while (it.hasNext()) {
                RechargeOnlineUnCallback next = it.next();
                RechargeProblemOrder rechargeProblemOrder = new RechargeProblemOrder();
                Intrinsics.checkExpressionValueIsNotNull(next, "bean");
                rechargeProblemOrder.setId(next.getOrderId());
                rechargeProblemOrder.setMoney(FormatUtil.formatTwo(String.valueOf(next.getRmbAmount())));
                rechargeProblemOrder.setDate(next.getCreateDate());
                rechargeProblemOrder.setIsJinYu(next.getIsJinYu());
                arrayList2.add(rechargeProblemOrder);
            }
        }
        updateData(getState(), arrayList2);
    }

    @Override // com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView
    public void handleJC(JCOrderRecord jCOrderRecord) {
        Intrinsics.checkParameterIsNotNull(jCOrderRecord, "jcOrderRecord");
        ArrayList<JCOrderRecord.ListBean> arrayList = jCOrderRecord.data;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && (!arrayList.isEmpty())) {
            Iterator<JCOrderRecord.ListBean> it = arrayList.iterator();
            while (it.hasNext()) {
                JCOrderRecord.ListBean next = it.next();
                RechargeProblemOrder rechargeProblemOrder = new RechargeProblemOrder();
                rechargeProblemOrder.setId(next.f1749id);
                rechargeProblemOrder.setMoney(FormatUtil.formatTwo(String.valueOf(next.amount / ((long) 100))));
                rechargeProblemOrder.setDate(next.createTime);
                arrayList2.add(rechargeProblemOrder);
            }
        }
        updateData(getState(), arrayList2);
    }

    @Override // com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView
    public void handleCheckOrder(FeedbackOrderCheck feedbackOrderCheck, RechargeProblemOrder rechargeProblemOrder) {
        Intrinsics.checkParameterIsNotNull(rechargeProblemOrder, "rechargeProblemOrder");
        String str = feedbackOrderCheck != null ? feedbackOrderCheck.fbYn : null;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 3521) {
                if (hashCode == 119527 && str.equals("yes")) {
                    showCheckedDialog();
                }
            } else if (str.equals("no")) {
                Intent intent = new Intent();
                intent.putExtra("orderBean", rechargeProblemOrder);
                setResult(-1, intent);
                finish();
            }
        }
    }

    private final void showCheckedDialog() {
        CustomAlertDialog customAlertDialog = new CustomAlertDialog(this);
        customAlertDialog.bottomLayoutGone();
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_order_feedback_check, (ViewGroup) null);
        customAlertDialog.setContentView(inflate);
        ((ImageView) inflate.findViewById(R.id.iv_cancel)).setOnClickListener(new FeedbackOrderActivity$showCheckedDialog$1(customAlertDialog));
        ((TextView) inflate.findViewById(R.id.tv_enter)).setOnClickListener(new FeedbackOrderActivity$showCheckedDialog$2(this, customAlertDialog));
    }
}
