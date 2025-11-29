package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonservice.dialog.service.BankInfoListener;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX.¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/seven/movie/dialog/view/BankView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "bankInfop", "", "Lcom/seven/movie/commonservice/pay/bean/BankInfop;", "(Landroid/content/Context;Ljava/util/List;)V", "bankName", "", "getBankName", "()Ljava/lang/String;", "setBankName", "(Ljava/lang/String;)V", "mBankInfoListener", "Lcom/seven/movie/commonservice/dialog/service/BankInfoListener;", "mBankInfop", "getMBankInfop", "()Ljava/util/List;", "setMBankInfop", "(Ljava/util/List;)V", "selectBankInfo", "getSelectBankInfo", "()Lcom/seven/movie/commonservice/pay/bean/BankInfop;", "setSelectBankInfo", "(Lcom/seven/movie/commonservice/pay/bean/BankInfop;)V", "getImplLayoutId", "", "init", "", "initBankInfoListener", "bankInfoListener", "initView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class BankView extends BottomPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private String bankName;
    private BankInfoListener mBankInfoListener;
    @NotNull
    private List<? extends BankInfop> mBankInfop;
    @Nullable
    private BankInfop selectBankInfo;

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

    public BankView(@NotNull Context context, @NotNull List<? extends BankInfop> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "bankInfop");
        super(context);
        this.mBankInfop = list;
    }

    public static final /* synthetic */ BankInfoListener access$getMBankInfoListener$p(BankView bankView) {
        bankView = bankView.mBankInfoListener;
        if (bankView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBankInfoListener");
        }
        return bankView;
    }

    @Nullable
    public final String getBankName() {
        return this.bankName;
    }

    public final void setBankName(@Nullable String str) {
        this.bankName = str;
    }

    @NotNull
    public final List<BankInfop> getMBankInfop() {
        return this.mBankInfop;
    }

    public final void setMBankInfop(@NotNull List<? extends BankInfop> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mBankInfop = list;
    }

    @Nullable
    public final BankInfop getSelectBankInfo() {
        return this.selectBankInfo;
    }

    public final void setSelectBankInfo(@Nullable BankInfop bankInfop) {
        this.selectBankInfo = bankInfop;
    }

    protected int getImplLayoutId() {
        return R.layout.m_bank;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        CharSequence bankName;
        WheelView wheelView;
        String str;
        List list;
        List list2;
        BankInfop bankInfop;
        CharSequence bankName2;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvTitle);
        String str2 = "tvTitle";
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        List list3 = this.mBankInfop;
        BankInfop bankInfop2 = null;
        if (list3 != null) {
            BankInfop bankInfop3 = (BankInfop) list3.get(0);
            if (bankInfop3 != null) {
                bankName = bankInfop3.getBankName();
                textView.setText(bankName);
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvBank);
                str = "wvBank";
                Intrinsics.checkNotNullExpressionValue(wheelView, str);
                wheelView.setOffset(2);
                ((WheelView) _$_findCachedViewById(R.id.wvBank)).setWidth((int) DeviceUtils.getScreenWidth(getContext()));
                wheelView = (WheelView) _$_findCachedViewById(R.id.wvBank);
                Intrinsics.checkNotNullExpressionValue(wheelView, str);
                wheelView.setOnWheelViewListener(new BankView$initView$1(this));
                ((WheelView) _$_findCachedViewById(R.id.wvBank)).setItems(this.mBankInfop);
                list = this.mBankInfop;
                this.selectBankInfo = list == null ? (BankInfop) list.get(0) : null;
                textView = (TextView) _$_findCachedViewById(R.id.tvTitle);
                Intrinsics.checkNotNullExpressionValue(textView, str2);
                list2 = this.mBankInfop;
                if (list2 != null) {
                    bankInfop = (BankInfop) list2.get(0);
                    if (bankInfop != null) {
                        bankName2 = bankInfop.getBankName();
                        textView.setText(bankName2);
                        list = this.mBankInfop;
                        if (list != null) {
                            bankInfop2 = (BankInfop) list.get(0);
                        }
                        this.bankName = bankInfop2.getBankName();
                        ((TextView) _$_findCachedViewById(R.id.tvCancel)).setOnClickListener(new BankView$initView$2(this));
                        ((TextView) _$_findCachedViewById(R.id.tvOk)).setOnClickListener(new BankView$initView$3(this));
                    }
                }
                bankName2 = null;
                textView.setText(bankName2);
                list = this.mBankInfop;
                if (list != null) {
                    bankInfop2 = (BankInfop) list.get(0);
                }
                this.bankName = bankInfop2.getBankName();
                ((TextView) _$_findCachedViewById(R.id.tvCancel)).setOnClickListener(new BankView$initView$2(this));
                ((TextView) _$_findCachedViewById(R.id.tvOk)).setOnClickListener(new BankView$initView$3(this));
            }
        }
        bankName = null;
        textView.setText(bankName);
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvBank);
        str = "wvBank";
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOffset(2);
        ((WheelView) _$_findCachedViewById(R.id.wvBank)).setWidth((int) DeviceUtils.getScreenWidth(getContext()));
        wheelView = (WheelView) _$_findCachedViewById(R.id.wvBank);
        Intrinsics.checkNotNullExpressionValue(wheelView, str);
        wheelView.setOnWheelViewListener(new BankView$initView$1(this));
        ((WheelView) _$_findCachedViewById(R.id.wvBank)).setItems(this.mBankInfop);
        list = this.mBankInfop;
        if (list == null) {
        }
        this.selectBankInfo = list == null ? (BankInfop) list.get(0) : null;
        textView = (TextView) _$_findCachedViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        list2 = this.mBankInfop;
        if (list2 != null) {
            bankInfop = (BankInfop) list2.get(0);
            if (bankInfop != null) {
                bankName2 = bankInfop.getBankName();
                textView.setText(bankName2);
                list = this.mBankInfop;
                if (list != null) {
                    bankInfop2 = (BankInfop) list.get(0);
                }
                this.bankName = bankInfop2.getBankName();
                ((TextView) _$_findCachedViewById(R.id.tvCancel)).setOnClickListener(new BankView$initView$2(this));
                ((TextView) _$_findCachedViewById(R.id.tvOk)).setOnClickListener(new BankView$initView$3(this));
            }
        }
        bankName2 = null;
        textView.setText(bankName2);
        list = this.mBankInfop;
        if (list != null) {
            bankInfop2 = (BankInfop) list.get(0);
        }
        this.bankName = bankInfop2.getBankName();
        ((TextView) _$_findCachedViewById(R.id.tvCancel)).setOnClickListener(new BankView$initView$2(this));
        ((TextView) _$_findCachedViewById(R.id.tvOk)).setOnClickListener(new BankView$initView$3(this));
    }

    public final void initBankInfoListener(@NotNull BankInfoListener bankInfoListener) {
        Intrinsics.checkNotNullParameter(bankInfoListener, "bankInfoListener");
        this.mBankInfoListener = bankInfoListener;
    }
}
