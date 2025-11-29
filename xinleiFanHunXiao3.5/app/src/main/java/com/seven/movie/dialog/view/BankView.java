package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonservice.dialog.service.BankInfoListener;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006!"}, m104d2 = {"Lcom/seven/movie/dialog/view/BankView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "bankInfop", "", "Lcom/seven/movie/commonservice/pay/bean/BankInfop;", "(Landroid/content/Context;Ljava/util/List;)V", "bankName", "", "getBankName", "()Ljava/lang/String;", "setBankName", "(Ljava/lang/String;)V", "mBankInfoListener", "Lcom/seven/movie/commonservice/dialog/service/BankInfoListener;", "mBankInfop", "getMBankInfop", "()Ljava/util/List;", "setMBankInfop", "(Ljava/util/List;)V", "selectBankInfo", "getSelectBankInfo", "()Lcom/seven/movie/commonservice/pay/bean/BankInfop;", "setSelectBankInfo", "(Lcom/seven/movie/commonservice/pay/bean/BankInfop;)V", "getImplLayoutId", "", "init", "", "initBankInfoListener", "bankInfoListener", "initView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankView(@NotNull Context context, @NotNull List<? extends BankInfop> bankInfop) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankInfop, "bankInfop");
        this.mBankInfop = bankInfop;
    }

    public static final /* synthetic */ BankInfoListener access$getMBankInfoListener$p(BankView bankView) {
        BankInfoListener bankInfoListener = bankView.mBankInfoListener;
        if (bankInfoListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBankInfoListener");
        }
        return bankInfoListener;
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_bank;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        BankInfop bankInfop;
        BankInfop bankInfop2;
        TextView tvTitle = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        List<? extends BankInfop> list = this.mBankInfop;
        BankInfop bankInfop3 = null;
        tvTitle.setText((list == null || (bankInfop2 = (BankInfop) list.get(0)) == null) ? null : bankInfop2.getBankName());
        WheelView wvBank = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvBank);
        Intrinsics.checkNotNullExpressionValue(wvBank, "wvBank");
        wvBank.setOffset(2);
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.wvBank)).setWidth((int) DeviceUtils.getScreenWidth(getContext()));
        WheelView wvBank2 = (WheelView) _$_findCachedViewById(C4417R.C4422id.wvBank);
        Intrinsics.checkNotNullExpressionValue(wvBank2, "wvBank");
        wvBank2.setOnWheelViewListener(new WheelView.OnWheelViewListener<BankInfop>() { // from class: com.seven.movie.dialog.view.BankView$initView$1
            public void onSelected(int i, @Nullable BankInfop bankInfop4) {
                BankView.this.setBankName(bankInfop4 != null ? bankInfop4.getBankName() : null);
                TextView tvTitle2 = (TextView) BankView.this._$_findCachedViewById(C4417R.C4422id.tvTitle);
                Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
                tvTitle2.setText(BankView.this.getBankName());
                BankView.this.setSelectBankInfo(bankInfop4);
            }

            @NotNull
            public String setText(@Nullable BankInfop bankInfop4) {
                String bankName;
                return (bankInfop4 == null || (bankName = bankInfop4.getBankName()) == null) ? "" : bankName;
            }
        });
        ((WheelView) _$_findCachedViewById(C4417R.C4422id.wvBank)).setItems(this.mBankInfop);
        List<? extends BankInfop> list2 = this.mBankInfop;
        this.selectBankInfo = list2 != null ? (BankInfop) list2.get(0) : null;
        TextView tvTitle2 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
        List<? extends BankInfop> list3 = this.mBankInfop;
        tvTitle2.setText((list3 == null || (bankInfop = (BankInfop) list3.get(0)) == null) ? null : bankInfop.getBankName());
        List<? extends BankInfop> list4 = this.mBankInfop;
        if (list4 != null) {
            bankInfop3 = (BankInfop) list4.get(0);
        }
        this.bankName = bankInfop3.getBankName();
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvCancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.BankView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvOk)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.BankView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankInfoListener access$getMBankInfoListener$p = BankView.access$getMBankInfoListener$p(BankView.this);
                if (access$getMBankInfoListener$p != null) {
                    access$getMBankInfoListener$p.onSelect(BankView.this.getSelectBankInfo());
                }
                BankView.this.dismiss();
            }
        });
    }

    public final void initBankInfoListener(@NotNull BankInfoListener bankInfoListener) {
        Intrinsics.checkNotNullParameter(bankInfoListener, "bankInfoListener");
        this.mBankInfoListener = bankInfoListener;
    }
}
