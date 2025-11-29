package com.seven.movie.user.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.model.entity.data.QATypeHelper;
import com.seven.movie.user.mvp.model.listener.CheckListener;
import com.seven.movie.user.mvp.model.listener.RefreshSubmitListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0006\u00101\u001a\u00020\u0007J\u0010\u00102\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u000103H\u0002J\b\u00104\u001a\u000205H\u0002J\u0006\u00106\u001a\u000205J\u0006\u00107\u001a\u00020\rJ\u000e\u00108\u001a\u0002052\u0006\u0010$\u001a\u00020%J\u0018\u00109\u001a\u0002052\b\u0010:\u001a\u0004\u0018\u00010\u00182\u0006\u0010;\u001a\u00020\u0005J\u000e\u0010<\u001a\u0002052\u0006\u0010=\u001a\u00020\u0005J\u000e\u0010>\u001a\u0002052\u0006\u0010!\u001a\u00020\u0007R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006?"}, m104d2 = {"Lcom/seven/movie/user/widget/FeedBackRechargeView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "mOrderId", "", "mRechargeId", "", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Ljava/lang/String;ILandroid/util/AttributeSet;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isOrderInfo", "", "()Z", "setOrderInfo", "(Z)V", "isSelectBtn", "setSelectBtn", "getMOrderId", "()Ljava/lang/String;", "setMOrderId", "(Ljava/lang/String;)V", "mQaCfTypeList", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "getMQaCfTypeList", "()Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "setMQaCfTypeList", "(Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;)V", "getMRechargeId", "()I", "setMRechargeId", "(I)V", "status", "getStatus", "setStatus", "submitListener", "Lcom/seven/movie/user/mvp/model/listener/RefreshSubmitListener;", "getSubmitListener", "()Lcom/seven/movie/user/mvp/model/listener/RefreshSubmitListener;", "setSubmitListener", "(Lcom/seven/movie/user/mvp/model/listener/RefreshSubmitListener;)V", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "getOrderId", "getQaCfId", "getQaCfTypeList", "", "initListener", "", "initView", "isSubmit", "refreshSubmit", "setCheckData", "qaCfTypeList", "orderId", "setOrderId", "id", "setmStatus", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackRechargeView extends LinearLayout {
    private HashMap _$_findViewCache;
    private boolean isOrderInfo;
    private boolean isSelectBtn;
    @NotNull
    private String mOrderId;
    @Nullable
    private QaCfTypeList mQaCfTypeList;
    private int mRechargeId;
    private int status;
    @Nullable
    private RefreshSubmitListener submitListener;
    @NotNull
    public View view;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBackRechargeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mOrderId = "";
        initView();
    }

    public /* synthetic */ FeedBackRechargeView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @NotNull
    public final View getView() {
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        return view;
    }

    public final void setView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final boolean isOrderInfo() {
        return this.isOrderInfo;
    }

    public final void setOrderInfo(boolean z) {
        this.isOrderInfo = z;
    }

    @Nullable
    public final QaCfTypeList getMQaCfTypeList() {
        return this.mQaCfTypeList;
    }

    public final void setMQaCfTypeList(@Nullable QaCfTypeList qaCfTypeList) {
        this.mQaCfTypeList = qaCfTypeList;
    }

    public final boolean isSelectBtn() {
        return this.isSelectBtn;
    }

    public final void setSelectBtn(boolean z) {
        this.isSelectBtn = z;
    }

    @Nullable
    public final RefreshSubmitListener getSubmitListener() {
        return this.submitListener;
    }

    public final void setSubmitListener(@Nullable RefreshSubmitListener refreshSubmitListener) {
        this.submitListener = refreshSubmitListener;
    }

    @NotNull
    public final String getMOrderId() {
        return this.mOrderId;
    }

    public final void setMOrderId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mOrderId = str;
    }

    public final int getMRechargeId() {
        return this.mRechargeId;
    }

    public final void setMRechargeId(int i) {
        this.mRechargeId = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedBackRechargeView(@NotNull Context context, @NotNull String mOrderId, int i, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mOrderId, "mOrderId");
        this.mOrderId = mOrderId;
        this.mRechargeId = i;
    }

    public /* synthetic */ FeedBackRechargeView(Context context, String str, int i, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : attributeSet);
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5753R.C5760layout.widget_feed_back_recharge_view, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "LayoutInflater.from(cont…recharge_view,null,false)");
        this.view = inflate;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        View view = this.view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        view.setLayoutParams(layoutParams);
        View view2 = this.view;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        }
        addView(view2);
        initListener();
    }

    private final void initListener() {
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setCheckListener(new CheckListener() { // from class: com.seven.movie.user.widget.FeedBackRechargeView$initListener$1
            @Override // com.seven.movie.user.mvp.model.listener.CheckListener
            public void checkData(int i, @NotNull QaCfTypeList qaCfTypeList) {
                Intrinsics.checkNotNullParameter(qaCfTypeList, "qaCfTypeList");
                FeedBackRechargeView.this.setCheckData(qaCfTypeList, "");
            }

            @Override // com.seven.movie.user.mvp.model.listener.CheckListener
            public void orderInfo() {
                int status = FeedBackRechargeView.this.getStatus();
                if (status == 4) {
                    QaCfTypeList mQaCfTypeList = FeedBackRechargeView.this.getMQaCfTypeList();
                    if (mQaCfTypeList == null || mQaCfTypeList.getId() != 40002) {
                        QaCfTypeList mQaCfTypeList2 = FeedBackRechargeView.this.getMQaCfTypeList();
                        StartActivityUtils.startFeedBackOrder2(mQaCfTypeList2 != null ? mQaCfTypeList2.getId() : 40001);
                        return;
                    }
                    StartActivityUtils.startFeedBackOrder();
                } else if (status == 9) {
                    QaCfTypeList mQaCfTypeList3 = FeedBackRechargeView.this.getMQaCfTypeList();
                    StartActivityUtils.startFeedBackOrder2(mQaCfTypeList3 != null ? mQaCfTypeList3.getId() : 90001);
                }
            }
        });
    }

    public final void setCheckData(@Nullable QaCfTypeList qaCfTypeList, @NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        this.mQaCfTypeList = qaCfTypeList;
        boolean z = true;
        this.isSelectBtn = true;
        int i = this.status;
        if (i == 4) {
            if ((qaCfTypeList == null || qaCfTypeList.getId() != 40001) && ((qaCfTypeList == null || qaCfTypeList.getId() != 40002) && (qaCfTypeList == null || qaCfTypeList.getId() != 40003))) {
                z = false;
            }
            this.isOrderInfo = z;
        } else if (i == 9) {
            if ((qaCfTypeList == null || qaCfTypeList.getId() != 90001) && (qaCfTypeList == null || qaCfTypeList.getId() != 90002)) {
                z = false;
            }
            this.isOrderInfo = z;
        }
        setOrderId(orderId);
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).showQuestionTypeOrder(this.isOrderInfo);
        RefreshSubmitListener refreshSubmitListener = this.submitListener;
        if (refreshSubmitListener != null) {
            refreshSubmitListener.refreshSubmit();
        }
    }

    public final void setmStatus(int i) {
        this.status = i;
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).showQuestion(false);
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).showQuestionTypeOrder(false);
        QaCfTypeList qaCfTypeList = null;
        if (i == 4) {
            ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setTitle("反馈充值方式：");
            if (TextUtils.isEmpty(this.mOrderId)) {
                List<QaCfTypeList> qaCfTypeList2 = QATypeHelper.INSTANCE.getQaCfTypeList(4);
                if (qaCfTypeList2 != null) {
                    qaCfTypeList = qaCfTypeList2.get(0);
                }
                this.mQaCfTypeList = qaCfTypeList;
                ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setData(QATypeHelper.INSTANCE.getQaCfTypeList(4));
                return;
            }
            ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setData(getQaCfTypeList());
        } else if (i == 9) {
            ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setTitle("请选择问题分类：");
            List<QaCfTypeList> qaCfTypeList3 = QATypeHelper.INSTANCE.getQaCfTypeList(9);
            if (qaCfTypeList3 != null) {
                qaCfTypeList = qaCfTypeList3.get(0);
            }
            this.mQaCfTypeList = qaCfTypeList;
            ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setData(QATypeHelper.INSTANCE.getQaCfTypeList(9));
        }
    }

    private final List<QaCfTypeList> getQaCfTypeList() {
        List<QaCfTypeList> qaCfTypeList = QATypeHelper.INSTANCE.getQaCfTypeList(4);
        this.mQaCfTypeList = qaCfTypeList != null ? qaCfTypeList.get(0) : null;
        if (qaCfTypeList != null) {
            for (QaCfTypeList qaCfTypeList2 : qaCfTypeList) {
                if (this.mRechargeId == 1 && qaCfTypeList2.getId() == 40002) {
                    this.mQaCfTypeList = qaCfTypeList2;
                    qaCfTypeList2.setSelect(true);
                } else if (this.mRechargeId == 2 && qaCfTypeList2.getId() == 40001) {
                    this.mQaCfTypeList = qaCfTypeList2;
                    qaCfTypeList2.setSelect(true);
                } else if (this.mRechargeId == 3 && qaCfTypeList2.getId() == 40003) {
                    this.mQaCfTypeList = qaCfTypeList2;
                    qaCfTypeList2.setSelect(true);
                }
            }
        }
        setCheckData(this.mQaCfTypeList, this.mOrderId);
        return qaCfTypeList;
    }

    public final void setOrderId(@NotNull String id) {
        List split$default;
        QaCfTypeList qaCfTypeList;
        Intrinsics.checkNotNullParameter(id, "id");
        this.mOrderId = id;
        QaCfTypeList qaCfTypeList2 = this.mQaCfTypeList;
        if ((qaCfTypeList2 == null || qaCfTypeList2.getId() != 90001) && ((qaCfTypeList = this.mQaCfTypeList) == null || qaCfTypeList.getId() != 90002)) {
            ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setOrderId(id);
            return;
        }
        split$default = StringsKt__StringsKt.split$default((CharSequence) id, new String[]{":"}, false, 0, 6, (Object) null);
        ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).setOrderId((String) split$default.get(0));
    }

    @Nullable
    public final String getOrderId() {
        List split$default;
        QaCfTypeList qaCfTypeList;
        QaCfTypeList qaCfTypeList2 = this.mQaCfTypeList;
        if ((qaCfTypeList2 == null || qaCfTypeList2.getId() != 90001) && ((qaCfTypeList = this.mQaCfTypeList) == null || qaCfTypeList.getId() != 90002)) {
            return ((QuestionTypeView) _$_findCachedViewById(C5753R.C5758id.qtv_view)).getOrderId();
        }
        split$default = StringsKt__StringsKt.split$default((CharSequence) this.mOrderId, new String[]{":"}, false, 0, 6, (Object) null);
        return (!(split$default.isEmpty() ^ true) || split$default.size() <= 1) ? "" : (String) split$default.get(1);
    }

    public final int getQaCfId() {
        QaCfTypeList qaCfTypeList = this.mQaCfTypeList;
        if (qaCfTypeList != null) {
            return qaCfTypeList.getId();
        }
        return 0;
    }

    public final boolean isSubmit() {
        if (this.isOrderInfo || !this.isSelectBtn) {
            return this.isSelectBtn && !TextUtils.isEmpty(getOrderId());
        }
        return true;
    }

    public final void refreshSubmit(@NotNull RefreshSubmitListener submitListener) {
        Intrinsics.checkNotNullParameter(submitListener, "submitListener");
        this.submitListener = submitListener;
    }
}
