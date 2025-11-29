package com.seven.movie.dialog.view;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.PaymentDialog;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.pay.bean.req.PayResultq;
import com.seven.movie.commonservice.pay.listener.PaymentListListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.bean.PaymentTypep.PayChannelsBean;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.R;
import com.seven.movie.dialog.mvp.adapter.PaymentAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\f\u0018\u00002\u00020\u0001B]\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0002\u0010\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0012J\b\u0010O\u001a\u00020\bH\u0014J0\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020\bH\u0002JD\u0010V\u001a\u00020Q2\b\u0010W\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010U\u001a\u00020\bH\u0002J-\u0010X\u001a\u0004\u0018\u00010\b2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010Z\u001a\u00020\r2\u0006\u0010[\u001a\u00020\\H\u0002¢\u0006\u0002\u0010]J%\u0010^\u001a\u0004\u0018\u00010\b2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010[\u001a\u00020\\H\u0002¢\u0006\u0002\u0010`J\u0016\u0010a\u001a\u00020Q2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bJ\b\u0010b\u001a\u00020QH\u0014J\b\u0010c\u001a\u00020QH\u0002J\b\u0010d\u001a\u00020QH\u0002J\b\u0010e\u001a\u00020TH\u0002J\b\u0010f\u001a\u00020TH\u0002J\b\u0010g\u001a\u00020QH\u0002R\u001a\u0010\u0010\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001b\u0010+\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"R\u001c\u00105\u001a\u0004\u0018\u000106X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010%\"\u0004\b<\u0010'R\u001c\u0010=\u001a\u0004\u0018\u00010>X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010C\u001a\u0004\u0018\u00010DX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001c\u0010I\u001a\u0004\u0018\u00010JX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006h"}, d2 = {"Lcom/seven/movie/dialog/view/PaymentView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "data", "", "Lcom/seven/movie/commonservice/pay/bean/rep/Payp;", "price", "", "payChannelsBeans", "Lcom/seven/movie/commonservice/user/bean/PaymentTypep$PayChannelsBean;", "id", "name", "", "payType", "cancelDepositOrderSeconds", "agentDelayTime", "(Landroid/content/Context;Ljava/util/List;ILjava/util/List;ILjava/lang/String;Ljava/lang/String;II)V", "(Landroid/content/Context;)V", "getAgentDelayTime", "()I", "setAgentDelayTime", "(I)V", "buyPrice", "getBuyPrice", "setBuyPrice", "getCancelDepositOrderSeconds", "setCancelDepositOrderSeconds", "countDownView", "Lcom/seven/movie/dialog/view/CountDownView;", "datas", "getDatas", "()Ljava/util/List;", "setDatas", "(Ljava/util/List;)V", "decryptCode", "getDecryptCode", "()Ljava/lang/String;", "setDecryptCode", "(Ljava/lang/String;)V", "goodId", "getGoodId", "setGoodId", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "getName", "setName", "getPayChannelsBeans", "setPayChannelsBeans", "payModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "setPayModelService", "(Lcom/seven/movie/commonservice/pay/service/PayModelService;)V", "getPayType", "setPayType", "paymentAdapter", "Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;", "getPaymentAdapter", "()Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;", "setPaymentAdapter", "(Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;)V", "paymentListener", "Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;", "getPaymentListener", "()Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;", "setPaymentListener", "(Lcom/seven/movie/commonservice/pay/listener/PaymentListListener;)V", "rv_list", "Landroidx/recyclerview/widget/RecyclerView;", "getRv_list", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv_list", "(Landroidx/recyclerview/widget/RecyclerView;)V", "getImplLayoutId", "getPayNoQuotaResultInfo", "", "paymenType", "isQuota", "", "position", "getPayResultInfo", "payp", "getQuotaMoney", "payChannels", "paymentType", "money", "", "(Ljava/util/List;Ljava/lang/String;D)Ljava/lang/Integer;", "getQuotaNewMoney", "moneys", "(Ljava/util/List;D)Ljava/lang/Integer;", "getVerificationPaymentInfo", "init", "initRecyclerView", "initShowUsdt", "isShowUsdtPayment", "isShowUsdtTips", "showCountDialog", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
    private List<? extends PayChannelsBean> payChannelsBeans;
    @Nullable
    private PayModelService payModelService;
    @Nullable
    private String payType;
    @Nullable
    private PaymentAdapter paymentAdapter;
    @Nullable
    private PaymentListListener paymentListener;
    @Nullable
    private RecyclerView rv_list;

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public PaymentView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.decryptCode = "";
        this.cancelDepositOrderSeconds = 3;
        this.mPopupWindowService$delegate = LazyKt.lazy(PaymentView$mPopupWindowService$2.INSTANCE);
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
    public final List<PayChannelsBean> getPayChannelsBeans() {
        return this.payChannelsBeans;
    }

    public final void setPayChannelsBeans(@Nullable List<? extends PayChannelsBean> list) {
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

    protected int getImplLayoutId() {
        return R.layout.m_payment_view;
    }

    public PaymentView(@NotNull Context context, @NotNull List<? extends Payp> list, int i, @Nullable List<? extends PayChannelsBean> list2, int i2, @NotNull String str, @NotNull String str2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "payType");
        this(context);
        this.datas = list;
        this.buyPrice = i;
        this.goodId = i2;
        this.name = str;
        this.payChannelsBeans = list2;
        this.payType = str2;
        this.cancelDepositOrderSeconds = i3;
        this.agentDelayTime = i4;
    }

    protected void init() {
        super.init();
        this.payModelService = (PayModelService) ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE);
        this.rv_list = (RecyclerView) findViewById(R.id.rv_list);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
        textView.setText("当前选择充值方式");
        initRecyclerView();
        initShowUsdt();
    }

    private final void initShowUsdt() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_usdt_tips);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_usdt_tips");
        textView.setVisibility(isShowUsdtTips() ? 0 : 8);
        ((TextView) _$_findCachedViewById(R.id.tv_usdt_tips)).setOnClickListener(PaymentView$initShowUsdt$1.INSTANCE);
    }

    private final void initRecyclerView() {
        this.paymentAdapter = new PaymentAdapter();
        LayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.rv_list;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.paymentAdapter);
        }
        BaseQuickAdapter baseQuickAdapter = this.paymentAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setNewData(this.datas);
        }
        baseQuickAdapter = this.paymentAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setOnItemClickListener(new PaymentView$initRecyclerView$1(this));
        }
    }

    private final void getPayResultInfo(Payp payp, int i, List<? extends PayChannelsBean> list, int i2, String str, int i3) {
        PaymentView paymentView = this;
        int i4 = i;
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        String decryptCode = NumberUtils.getDecryptCode(sessionUser != null ? sessionUser.getUserId() : 0);
        Intrinsics.checkNotNullExpressionValue(decryptCode, "NumberUtils.getDecryptCo…sessionUser?.userId ?: 0)");
        paymentView.decryptCode = decryptCode;
        if (payp != null) {
            CharSequence emptyString = StringUtils.emptyString(payp.getType());
            Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(payp.type)");
            if (StringsKt.contains$default(emptyString, "_", false, 2, null)) {
                List list2;
                if (list != null) {
                    list2 = list;
                } else {
                    list2 = new ArrayList();
                }
                String type = payp.getType();
                Intrinsics.checkNotNullExpressionValue(type, "payp.type");
                Integer quotaMoney = getQuotaMoney(list2, type, (double) i4);
                Intrinsics.checkNotNull(quotaMoney);
                int intValue = quotaMoney.intValue();
                int i5 = intValue - i4;
                if (i5 == 0) {
                    getPayNoQuotaResultInfo(payp.getTypeInt(), intValue, i2, true, i3);
                    return;
                }
                Dialog paymentDialog = new PaymentDialog(getContext());
                paymentDialog.show();
                if (payp.getTypeInt() == 4) {
                    Context context = getContext();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("此笔定额支付为");
                    stringBuilder.append(intValue);
                    stringBuilder.append("元，您的付款金额将全数转入您的钱包。");
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(context, stringBuilder.toString(), String.valueOf(intValue), R.color.text_red));
                    paymentDialog.showContent(false);
                } else {
                    paymentDialog.showContent(true);
                    Context context2 = getContext();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("此笔定额支付：");
                    stringBuilder2.append(intValue);
                    stringBuilder2.append("元");
                    paymentDialog.setSubTitle(TextStyleUtils.setVipStyleText(context2, stringBuilder2.toString(), String.valueOf(intValue), R.color.text_red));
                    Context context3 = getContext();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("您购买的");
                    stringBuilder3.append(str);
                    stringBuilder3.append("为");
                    stringBuilder3.append(i4);
                    stringBuilder3.append("元，充值到账后剩余");
                    stringBuilder3.append(i5);
                    stringBuilder3.append("元将转入您的钱包。");
                    String stringBuilder4 = stringBuilder3.toString();
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(String.valueOf(i));
                    stringBuilder3.append("");
                    paymentDialog.setContent(TextStyleUtils.setVipContentStyleText(context3, stringBuilder4, str, stringBuilder3.toString(), String.valueOf(i5), R.color.text_red));
                }
                paymentDialog.setOnRightLisentener(new PaymentView$getPayResultInfo$1(this, payp, intValue, i2, i3));
            }
        }
        Intrinsics.checkNotNull(payp);
        getPayNoQuotaResultInfo(payp.getTypeInt(), i, i2, false, i3);
    }

    private final void getPayNoQuotaResultInfo(int i, int i2, int i3, boolean z, int i4) {
        if (i == 1) {
            getVerificationPaymentInfo(i2, i3);
            return;
        }
        PayResultq payResultq = new PayResultq();
        if (i3 != 0) {
            payResultq.setGoodsId(i3);
            payResultq.setPayWay(i);
        }
        if (z || Intrinsics.areEqual(this.payType, "3") != 0) {
            payResultq.setFixedAmount(Integer.valueOf(i2 * 100));
        }
        showCountDialog();
        i3 = this.payModelService;
        if (i3 != 0) {
            i3.getOrderInfo(Transformer.getInstance().composeNoLoading(), new PaymentView$getPayNoQuotaResultInfo$1(this, i2, i, i4), payResultq);
        }
    }

    private final void showCountDialog() {
        getMPopupWindowService().countDownView(getContext(), this.cancelDepositOrderSeconds, new PaymentView$showCountDialog$1(this));
    }

    public final void getVerificationPaymentInfo(int i, int i2) {
        PayModelService payModelService = this.payModelService;
        if (payModelService != null) {
            payModelService.getPaymentTypes(Transformer.getInstance().composeNoLoading(), new PaymentView$getVerificationPaymentInfo$1(this, i, i2), this.payType);
        }
    }

    private final Integer getQuotaMoney(List<? extends PayChannelsBean> list, String str, double d) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i = 0;
        while (i < size) {
            CharSequence payType = ((PayChannelsBean) list.get(i)).getPayType();
            Intrinsics.checkNotNullExpressionValue(payType, "payChannels[i].payType");
            if (StringsKt.contains$default(str, payType, false, 2, null) && ((PayChannelsBean) list.get(i)).getPayFixedLimit() != null && ((PayChannelsBean) list.get(i)).getPayFixedLimit().size() > 0) {
                List payFixedLimit = ((PayChannelsBean) list.get(i)).getPayFixedLimit();
                Intrinsics.checkNotNullExpressionValue(payFixedLimit, "payChannels[i].payFixedLimit");
                Integer quotaNewMoney = getQuotaNewMoney(payFixedLimit, d);
                Intrinsics.checkNotNull(quotaNewMoney);
                int intValue = quotaNewMoney.intValue();
                if (intValue != -1) {
                    arrayList.add(Integer.valueOf(intValue));
                }
            }
            i++;
        }
        CollectionsKt.sort(arrayList);
        return arrayList.size() > null ? (Integer) arrayList.get(0) : Integer.valueOf(0);
    }

    private final Integer getQuotaNewMoney(List<Integer> list, double d) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            double intValue = (double) (((Number) list.get(i)).intValue() / 100);
            Double.isNaN(intValue);
            if (intValue - d >= ((double) 0)) {
                return Integer.valueOf(((Number) list.get(i)).intValue() / 100);
            }
        }
        return Integer.valueOf(-1);
    }

    private final boolean isShowUsdtPayment() {
        List list = this.datas;
        if (list == null) {
            list = new ArrayList();
        }
        if (r0.isEmpty()) {
            return false;
        }
        for (Payp payp : r0) {
            if (!payp.getType().equals("DCPAY")) {
                if (payp.getType().equals("DCPAY_D")) {
                }
            }
            return true;
        }
        return false;
    }

    private final boolean isShowUsdtTips() {
        return isShowUsdtPayment() && !TextUtils.isEmpty(SessionManager.getDefault().getCommonCache(ApiConstant.USDT_WITHDRAW_HELP));
    }
}
