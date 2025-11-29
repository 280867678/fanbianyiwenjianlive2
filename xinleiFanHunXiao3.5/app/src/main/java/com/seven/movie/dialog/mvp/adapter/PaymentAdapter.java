package com.seven.movie.dialog.mvp.adapter;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundFrameLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.dialog.C4417R;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u001c\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/pay/bean/rep/Payp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "payp", "setSelectItem", "Companion", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class PaymentAdapter extends HLWBaseAdapter<Payp, HLWBaseViewHolder> {
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String AGENT = SelectPayAdapter.AGENT;
    @NotNull
    private static final String BALANCE = "WALLET";

    public PaymentAdapter() {
        super(C4417R.C4424layout.item_payment);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter$Companion;", "", "()V", SelectPayAdapter.AGENT, "", "getAGENT", "()Ljava/lang/String;", SelectPayAdapter.TYPE_BALANCE, "getBALANCE", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getAGENT() {
            return PaymentAdapter.AGENT;
        }

        @NotNull
        public final String getBALANCE() {
            return PaymentAdapter.BALANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable Payp payp) {
        String str;
        boolean equals$default;
        String str2 = null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4417R.C4422id.tv_name, payp != null ? payp.getName() : null);
        }
        if (payp != null) {
            str = payp.getType();
        } else {
            str = null;
        }
        equals$default = StringsKt__StringsJVMKt.equals$default(str, BALANCE, false, 2, null);
        if (equals$default && hLWBaseViewHolder != null) {
            int i = C4417R.C4422id.tv_name;
            if (payp != null) {
                str2 = payp.getName();
            }
            hLWBaseViewHolder.setText(i, Intrinsics.stringPlus(str2, "（余额：" + MoneyDataHelper.getTwoDecimalBalance() + "元）"));
        }
        setSelectItem(hLWBaseViewHolder, payp);
    }

    private final void setSelectItem(HLWBaseViewHolder hLWBaseViewHolder, final Payp payp) {
        RelativeLayout relativeLayout;
        RoundViewDelegate delegate;
        boolean isEnable = payp != null ? payp.isEnable() : false;
        RoundFrameLayout roundFrameLayout = hLWBaseViewHolder != null ? (RoundFrameLayout) hLWBaseViewHolder.getView(C4417R.C4422id.fl_layout) : null;
        if (!(roundFrameLayout == null || (delegate = roundFrameLayout.getDelegate()) == null)) {
            delegate.setBackgroundColor(ContextCompat.getColor(this.mContext, isEnable ? C4417R.C4420color.color_theme2 : C4417R.C4420color.color_ddd));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C4417R.C4422id.tv_name, ContextCompat.getColor(this.mContext, isEnable ? C4417R.C4420color.color_btn_text : C4417R.C4420color.white));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4417R.C4422id.tv_send_vip, payp != null ? payp.isShowWalletMoney() : false);
        }
        if (!(payp == null || !payp.isShowWalletMoney() || hLWBaseViewHolder == null)) {
            int i = C4417R.C4422id.tv_send_vip;
            hLWBaseViewHolder.setText(i, "赠送" + payp.getWalletFirstPercentage() + "%金额");
        }
        if (payp == null) {
            return;
        }
        if (payp.getDepositHelp() != null) {
            PaymentTypep.DepositHelp depositHelp = payp.getDepositHelp();
            Intrinsics.checkNotNullExpressionValue(depositHelp, "it.depositHelp");
            if (!TextUtils.isEmpty(depositHelp.getFileAddress())) {
                if (hLWBaseViewHolder != null) {
                    hLWBaseViewHolder.setGone(C4417R.C4422id.rl_helper, true);
                }
                if (hLWBaseViewHolder != null && (relativeLayout = (RelativeLayout) hLWBaseViewHolder.getView(C4417R.C4422id.rl_helper)) != null) {
                    relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.mvp.adapter.PaymentAdapter$setSelectItem$1$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Bundle bundle = new Bundle();
                            PaymentTypep.DepositHelp depositHelp2 = Payp.this.getDepositHelp();
                            Intrinsics.checkNotNullExpressionValue(depositHelp2, "it.depositHelp");
                            bundle.putString(ApiConstant.DATA, depositHelp2.getText());
                            String name = Payp.this.getName();
                            if (name == null) {
                                name = "";
                            }
                            bundle.putString("title", name);
                            PaymentTypep.DepositHelp depositHelp3 = Payp.this.getDepositHelp();
                            Intrinsics.checkNotNullExpressionValue(depositHelp3, "it.depositHelp");
                            String fileAddress = depositHelp3.getFileAddress();
                            if (fileAddress == null) {
                                fileAddress = "";
                            }
                            bundle.putString(ApiConstant.IAMGE_PATH, fileAddress);
                            PaymentTypep.DepositHelp depositHelp4 = Payp.this.getDepositHelp();
                            Intrinsics.checkNotNullExpressionValue(depositHelp4, "it.depositHelp");
                            String webAddress = depositHelp4.getWebAddress();
                            if (webAddress == null) {
                                webAddress = "";
                            }
                            bundle.putString(ApiConstant.WEB_URL, webAddress);
                            StartActivityUtils.startPayHelper(bundle);
                        }
                    });
                }
            } else if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setGone(C4417R.C4422id.rl_helper, false);
            }
        } else if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setGone(C4417R.C4422id.rl_helper, false);
        }
    }
}
