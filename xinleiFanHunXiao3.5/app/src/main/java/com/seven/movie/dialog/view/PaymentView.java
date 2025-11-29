package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.utils.DelayDataHelper;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.PaymentDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.listener.PaymentListListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.C4417R;
import com.seven.movie.dialog.mvp.adapter.PaymentAdapter;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u00002\u00020\u0001B]\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0002\u0010\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\b\u0010T\u001a\u00020\bH\u0014J0\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\bH\u0002JD\u0010[\u001a\u00020V2\b\u0010\\\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010Z\u001a\u00020\bH\u0002J-\u0010]\u001a\u0004\u0018\u00010\b2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010_\u001a\u00020\r2\u0006\u0010`\u001a\u00020aH\u0002¢\u0006\u0002\u0010bJ%\u0010c\u001a\u0004\u0018\u00010\b2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010`\u001a\u00020aH\u0002¢\u0006\u0002\u0010eJ\u0016\u0010f\u001a\u00020V2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bJ\b\u0010g\u001a\u00020VH\u0014J\b\u0010h\u001a\u00020VH\u0002J\b\u0010i\u001a\u00020YH\u0002J\b\u0010j\u001a\u00020YH\u0002JD\u0010k\u001a\u00020V2\b\u0010\\\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010Z\u001a\u00020\bH\u0002J\b\u0010l\u001a\u00020VH\u0002R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001b\u0010;\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b=\u0010>R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010%\"\u0004\bA\u0010'R\u001c\u0010B\u001a\u0004\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010H\u001a\u0004\u0018\u00010IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006m"}, m104d2 = {"Lcom/seven/movie/dialog/view/PaymentView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "data", "", "Lcom/seven/movie/commonservice/pay/bean/rep/Payp;", ApiConstant.PRICE, "", "payChannelsBeans", "Lcom/seven/movie/commonservice/user/bean/PaymentTypep$PayChannelsBean;", "id", "name", "", "payType", "cancelDepositOrderSeconds", "agentDelayTime", "(Landroid/content/Context;Ljava/util/List;ILjava/util/List;ILjava/lang/String;Ljava/lang/String;II)V", "(Landroid/content/Context;)V", "getAgentDelayTime", "()I", "setAgentDelayTime", "(I)V", "buyPrice", "getBuyPrice", "setBuyPrice", "getCancelDepositOrderSeconds", "setCancelDepositOrderSeconds", "countDownView", "Lcom/seven/movie/dialog/view/CountDownView;", "datas", "getDatas", "()Ljava/util/List;", "setDatas", "(Ljava/util/List;)V", "decryptCode", "getDecryptCode", "()Ljava/lang/String;", "setDecryptCode", "(Ljava/lang/String;)V", "goodId", "getGoodId", "setGoodId", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "getName", "setName", "getPayChannelsBeans", "setPayChannelsBeans", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "setPayModelService", "(Lcom/seven/movie/commonservice/pay/service/PayModelService;)V", "payPwService", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "getPayPwService", "()Lcom/seven/movie/commonservice/pay/service/PayPwService;", "payPwService$delegate", "getPayType", "setPayType", "paymentAdapter", "Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;", "getPaymentAdapter", "()Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;", "setPaymentAdapter", "(Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;)V", "paymentListener", "Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;", "getPaymentListener", "()Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;", "setPaymentListener", "(Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;)V", "rv_list", "Landroidx/recyclerview/widget/RecyclerView;", "getRv_list", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv_list", "(Landroidx/recyclerview/widget/RecyclerView;)V", "getImplLayoutId", "getPayNoQuotaResultInfo", "", "paymenType", "isQuota", "", "position", "getPayResultInfo", "payp", "getQuotaMoney", "payChannels", "paymentType", "money", "", "(Ljava/util/List;Ljava/lang/String;D)Ljava/lang/Integer;", "getQuotaNewMoney", "moneys", "(Ljava/util/List;D)Ljava/lang/Integer;", "getVerificationPaymentInfo", "init", "initRecyclerView", "isShowUsdtPayment", "isShowUsdtTips", "pay", "showCountDialog", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class PaymentView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private int agentDelayTime;
    private int buyPrice;
    private int cancelDepositOrderSeconds;
    private CountDownView countDownView;
    @Nullable
    private List<? extends Payp> datas;
    @NotNull
    private String decryptCode;
    private int goodId;
    private final Lazy mPopupWindowService$delegate;
    @Nullable
    private String name;
    @Nullable
    private List<? extends PaymentTypep.PayChannelsBean> payChannelsBeans;
    @Nullable
    private PayModelService payModelService;
    private final Lazy payPwService$delegate;
    @Nullable
    private String payType;
    @Nullable
    private PaymentAdapter paymentAdapter;
    @Nullable
    private PaymentListListener paymentListener;
    @Nullable
    private RecyclerView rv_list;

    /* JADX INFO: Access modifiers changed from: private */
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    private final PayPwService getPayPwService() {
        return (PayPwService) this.payPwService$delegate.getValue();
    }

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
    public PaymentView(@NotNull Context context) {
        super(context);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.decryptCode = "";
        this.cancelDepositOrderSeconds = 3;
        lazy = LazyKt__LazyJVMKt.lazy(PaymentView$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(PaymentView$payPwService$2.INSTANCE);
        this.payPwService$delegate = lazy2;
    }

    @Nullable
    public final List<Payp> getDatas() {
        return this.datas;
    }

    public final void setDatas(@Nullable List<? extends Payp> list) {
        this.datas = list;
    }

    @Nullable
    public final RecyclerView getRv_list() {
        return this.rv_list;
    }

    public final void setRv_list(@Nullable RecyclerView recyclerView) {
        this.rv_list = recyclerView;
    }

    @Nullable
    public final PaymentAdapter getPaymentAdapter() {
        return this.paymentAdapter;
    }

    public final void setPaymentAdapter(@Nullable PaymentAdapter paymentAdapter) {
        this.paymentAdapter = paymentAdapter;
    }

    public final int getBuyPrice() {
        return this.buyPrice;
    }

    public final void setBuyPrice(int i) {
        this.buyPrice = i;
    }

    public final int getGoodId() {
        return this.goodId;
    }

    public final void setGoodId(int i) {
        this.goodId = i;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final List<PaymentTypep.PayChannelsBean> getPayChannelsBeans() {
        return this.payChannelsBeans;
    }

    public final void setPayChannelsBeans(@Nullable List<? extends PaymentTypep.PayChannelsBean> list) {
        this.payChannelsBeans = list;
    }

    @Nullable
    public final String getPayType() {
        return this.payType;
    }

    public final void setPayType(@Nullable String str) {
        this.payType = str;
    }

    @Nullable
    public final PayModelService getPayModelService() {
        return this.payModelService;
    }

    public final void setPayModelService(@Nullable PayModelService payModelService) {
        this.payModelService = payModelService;
    }

    @Nullable
    public final PaymentListListener getPaymentListener() {
        return this.paymentListener;
    }

    public final void setPaymentListener(@Nullable PaymentListListener paymentListListener) {
        this.paymentListener = paymentListListener;
    }

    @NotNull
    public final String getDecryptCode() {
        return this.decryptCode;
    }

    public final void setDecryptCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.decryptCode = str;
    }

    public final int getCancelDepositOrderSeconds() {
        return this.cancelDepositOrderSeconds;
    }

    public final void setCancelDepositOrderSeconds(int i) {
        this.cancelDepositOrderSeconds = i;
    }

    public final int getAgentDelayTime() {
        return this.agentDelayTime;
    }

    public final void setAgentDelayTime(int i) {
        this.agentDelayTime = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_payment_view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaymentView(@NotNull Context context, @NotNull List<? extends Payp> data, int i, @Nullable List<? extends PaymentTypep.PayChannelsBean> list, int i2, @NotNull String name, @NotNull String payType, int i3, int i4) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(payType, "payType");
        this.datas = data;
        this.buyPrice = i;
        this.goodId = i2;
        this.name = name;
        this.payChannelsBeans = list;
        this.payType = payType;
        this.cancelDepositOrderSeconds = i3;
        this.agentDelayTime = i4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.payModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        this.rv_list = (RecyclerView) findViewById(C4417R.C4422id.rv_list);
        TextView tv_title = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        tv_title.setText("当前选择充值方式");
        initRecyclerView();
    }

    private final void initRecyclerView() {
        this.paymentAdapter = new PaymentAdapter();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.rv_list;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.paymentAdapter);
        }
        PaymentAdapter paymentAdapter = this.paymentAdapter;
        if (paymentAdapter != null) {
            paymentAdapter.setNewData(this.datas);
        }
        PaymentAdapter paymentAdapter2 = this.paymentAdapter;
        if (paymentAdapter2 != null) {
            paymentAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.dialog.view.PaymentView$initRecyclerView$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    Payp payp;
                    List<Payp> data;
                    Payp payp2;
                    PaymentAdapter paymentAdapter3 = PaymentView.this.getPaymentAdapter();
                    if (paymentAdapter3 == null || (data = paymentAdapter3.getData()) == null || (payp2 = data.get(i)) == null || payp2.isEnable()) {
                        List<Payp> datas = PaymentView.this.getDatas();
                        if (datas == null || (payp = datas.get(i)) == null || !payp.isAgentPay() || DelayDataHelper.INSTANCE.isCanAgentPay(PaymentView.this.getAgentDelayTime())) {
                            List<Payp> datas2 = PaymentView.this.getDatas();
                            Payp payp3 = datas2 != null ? datas2.get(i) : null;
                            if (payp3 == null) {
                                return;
                            }
                            if (payp3.getTypeInt() == 4) {
                                PaymentView paymentView = PaymentView.this;
                                paymentView.pay(payp3, paymentView.getBuyPrice(), PaymentView.this.getPayChannelsBeans(), PaymentView.this.getGoodId(), PaymentView.this.getName(), i);
                                return;
                            }
                            PaymentView paymentView2 = PaymentView.this;
                            paymentView2.getPayResultInfo(payp3, paymentView2.getBuyPrice(), PaymentView.this.getPayChannelsBeans(), PaymentView.this.getGoodId(), PaymentView.this.getName(), i);
                            return;
                        }
                        ToastUtils.showShort("操作频繁，请稍后尝试");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pay(final Payp payp, final int i, final List<? extends PaymentTypep.PayChannelsBean> list, final int i2, final String str, final int i3) {
        getPayPwService().onPwOnClick(new PayPwListener() { // from class: com.seven.movie.dialog.view.PaymentView$pay$1
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                PaymentView.this.getPayResultInfo(payp, i, list, i2, str, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPayResultInfo(final Payp payp, int i, List<? extends PaymentTypep.PayChannelsBean> list, final int i2, String str, final int i3) {
        boolean contains$default;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        String decryptCode = NumberUtils.getDecryptCode(sessionUser != null ? sessionUser.getUserId() : 0);
        Intrinsics.checkNotNullExpressionValue(decryptCode, "NumberUtils.getDecryptCo…sessionUser?.userId ?: 0)");
        this.decryptCode = decryptCode;
        if (payp != null) {
            String emptyString = StringUtils.emptyString(payp.getType());
            Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(payp.type)");
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) emptyString, (CharSequence) "_", false, 2, (Object) null);
            if (contains$default) {
                List<? extends PaymentTypep.PayChannelsBean> arrayList = list != null ? list : new ArrayList<>();
                String type = payp.getType();
                Intrinsics.checkNotNullExpressionValue(type, "payp.type");
                Integer quotaMoney = getQuotaMoney(arrayList, type, i);
                Intrinsics.checkNotNull(quotaMoney);
                final int intValue = quotaMoney.intValue();
                int i4 = intValue - i;
                if (i4 == 0) {
                    getPayNoQuotaResultInfo(payp.getTypeInt(), intValue, i2, true, i3);
                    return;
                }
                PaymentDialog paymentDialog = new PaymentDialog(getContext());
                paymentDialog.show();
                if (payp.getTypeInt() == 4) {
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(getContext(), "此笔定额支付为" + intValue + "元，您的付款金额将全数转入您的钱包。", String.valueOf(intValue), C4417R.C4420color.text_red));
                    paymentDialog.showContent(false);
                } else {
                    paymentDialog.showContent(true);
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(getContext(), "此笔定额支付：" + intValue + "元", String.valueOf(intValue), C4417R.C4420color.text_red));
                    paymentDialog.setContent(TextStyleUtils.setVipContentStyleText(getContext(), "您购买的" + str + "为" + i + "元，充值到账后剩余" + i4 + "元将转入您的钱包。", str, String.valueOf(i) + "", String.valueOf(i4), C4417R.C4420color.text_red));
                }
                paymentDialog.setOnRightLisentener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentView$getPayResultInfo$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaymentView.this.getPayNoQuotaResultInfo(payp.getTypeInt(), intValue, i2, true, i3);
                    }
                });
                return;
            }
        }
        Intrinsics.checkNotNull(payp);
        getPayNoQuotaResultInfo(payp.getTypeInt(), i, i2, false, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPayNoQuotaResultInfo(final int i, final int i2, int i3, boolean z, final int i4) {
        if (i == 1) {
            getVerificationPaymentInfo(i2, i3);
            return;
        }
        PayResultq payResultq = new PayResultq();
        if (i3 != 0) {
            payResultq.setGoodsId(i3);
            payResultq.setPayWay(i);
        }
        if (z || Intrinsics.areEqual(this.payType, "3")) {
            payResultq.setFixedAmount(Integer.valueOf(i2 * 100));
        }
        showCountDialog();
        PayModelService payModelService = this.payModelService;
        if (payModelService != null) {
            payModelService.getOrderInfo(Transformer.getInstance().composeNoLoading(), new NetModelCallback<PayResultp>() { // from class: com.seven.movie.dialog.view.PaymentView$getPayNoQuotaResultInfo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable PayResultp payResultp) {
                    PopupWindowService mPopupWindowService;
                    mPopupWindowService = PaymentView.this.getMPopupWindowService();
                    mPopupWindowService.disimissCountDownView();
                    PaymentView.this.dismiss();
                    if (payResultp != null) {
                        payResultp.setPrice(i2);
                        payResultp.setType(i);
                        if (Intrinsics.areEqual(StringUtils.emptyString(payResultp.getSdkType()), "alipay")) {
                            PaymentListListener paymentListener = PaymentView.this.getPaymentListener();
                            if (paymentListener != null) {
                                String sdkOrderInfo = payResultp.getSdkOrderInfo();
                                Intrinsics.checkNotNullExpressionValue(sdkOrderInfo, "paymentTypep.sdkOrderInfo");
                                paymentListener.alipay(sdkOrderInfo);
                            }
                        } else if (4 == i) {
                            PaymentListListener paymentListener2 = PaymentView.this.getPaymentListener();
                            if (paymentListener2 != null) {
                                paymentListener2.balancePay(!TextUtils.isEmpty(payResultp.getBusinessOrderId()));
                            }
                        } else {
                            PaymentListListener paymentListener3 = PaymentView.this.getPaymentListener();
                            if (paymentListener3 != null) {
                                paymentListener3.otherPay(payResultp);
                            }
                        }
                    }
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    boolean contains$default;
                    PopupWindowService mPopupWindowService;
                    List<Payp> data;
                    Payp payp;
                    String emptyString = StringUtils.emptyString(str);
                    Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(code)");
                    contains$default = StringsKt__StringsKt.contains$default((CharSequence) emptyString, (CharSequence) ResultCode.VIP_CHANGE_PAYMENT, false, 2, (Object) null);
                    if (contains$default) {
                        PaymentAdapter paymentAdapter = PaymentView.this.getPaymentAdapter();
                        if (!(paymentAdapter == null || (data = paymentAdapter.getData()) == null || (payp = data.get(i4)) == null)) {
                            payp.setEnable(false);
                        }
                        PaymentAdapter paymentAdapter2 = PaymentView.this.getPaymentAdapter();
                        if (paymentAdapter2 != null) {
                            paymentAdapter2.notifyItemChanged(i4);
                        }
                        TextView tv_title = (TextView) PaymentView.this._$_findCachedViewById(C4417R.C4422id.tv_title);
                        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
                        tv_title.setText("当前选择充值方式无合适通道请更换充值方式");
                    }
                    mPopupWindowService = PaymentView.this.getMPopupWindowService();
                    mPopupWindowService.disimissCountDownView();
                }
            }, payResultq);
        }
    }

    private final void showCountDialog() {
        getMPopupWindowService().countDownView(getContext(), this.cancelDepositOrderSeconds, new View.OnClickListener() { // from class: com.seven.movie.dialog.view.PaymentView$showCountDialog$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Transformer.getInstance().unDispose();
                PayModelService payModelService = PaymentView.this.getPayModelService();
                if (payModelService != null) {
                    payModelService.cancelDepositOrder(Transformer.getInstance().composeNoLoading(), null, PaymentView.this.getDecryptCode());
                }
            }
        });
    }

    public final void getVerificationPaymentInfo(final int i, final int i2) {
        PayModelService payModelService = this.payModelService;
        if (payModelService != null) {
            payModelService.getPaymentTypes(Transformer.getInstance().composeNoLoading(), new NetModelCallback<PaymentTypep>() { // from class: com.seven.movie.dialog.view.PaymentView$getVerificationPaymentInfo$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable PaymentTypep paymentTypep) {
                    boolean z;
                    if (!(paymentTypep == null || paymentTypep.getPayTypes() == null || paymentTypep.getPayTypes().size() <= 0)) {
                        for (String str : paymentTypep.getPayTypes()) {
                            if (Intrinsics.areEqual(SelectPayAdapter.AGENT, str)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (z) {
                        PaymentListListener paymentListener = PaymentView.this.getPaymentListener();
                        if (paymentListener != null) {
                            paymentListener.jcPay(i, i2);
                        }
                        PaymentView.this.dismiss();
                        return;
                    }
                    ToastUtils.showShort("功能未开启,请稍后尝试");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String code) {
                    Intrinsics.checkNotNullParameter(code, "code");
                    ToastUtils.showShort("功能未开启,请稍后尝试");
                }
            }, this.payType);
        }
    }

    private final Integer getQuotaMoney(List<? extends PaymentTypep.PayChannelsBean> list, String str, double d) {
        boolean contains$default;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String payType = ((PaymentTypep.PayChannelsBean) list.get(i)).getPayType();
            Intrinsics.checkNotNullExpressionValue(payType, "payChannels[i].payType");
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) payType, false, 2, (Object) null);
            if (contains$default && ((PaymentTypep.PayChannelsBean) list.get(i)).getPayFixedLimit() != null && ((PaymentTypep.PayChannelsBean) list.get(i)).getPayFixedLimit().size() > 0) {
                List<Integer> payFixedLimit = ((PaymentTypep.PayChannelsBean) list.get(i)).getPayFixedLimit();
                Intrinsics.checkNotNullExpressionValue(payFixedLimit, "payChannels[i].payFixedLimit");
                Integer quotaNewMoney = getQuotaNewMoney(payFixedLimit, d);
                Intrinsics.checkNotNull(quotaNewMoney);
                int intValue = quotaNewMoney.intValue();
                if (intValue != -1) {
                    arrayList.add(Integer.valueOf(intValue));
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
        if (arrayList.size() > 0) {
            return (Integer) arrayList.get(0);
        }
        return 0;
    }

    private final Integer getQuotaNewMoney(List<Integer> list, double d) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            double intValue = list.get(i).intValue() / 100;
            Double.isNaN(intValue);
            if (intValue - d >= 0) {
                return Integer.valueOf(list.get(i).intValue() / 100);
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean isShowUsdtPayment() {
        List<Payp> list = this.datas;
        if (list == null) {
            list = new ArrayList();
        }
        if (list.isEmpty()) {
            return false;
        }
        for (Payp payp : list) {
            if (payp.getType().equals("DCPAY") || payp.getType().equals("DCPAY_D")) {
                return true;
            }
            while (r0.hasNext()) {
            }
        }
        return false;
    }

    private final boolean isShowUsdtTips() {
        return isShowUsdtPayment() && !TextUtils.isEmpty(SessionManager.getDefault().getCommonCache(ApiConstant.USDT_WITHDRAW_HELP));
    }
}
