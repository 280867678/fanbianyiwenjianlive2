package com.seven.movie.dialog.mvp.adapter;

import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundFrameLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.dialog.R;
import com.seven.movie.pay.mvp.ui.adapter.SelectPayAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u001c\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002¨\u0006\u000b"}, d2 = {"Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/pay/bean/rep/Payp;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "payp", "setSelectItem", "Companion", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class PaymentAdapter extends HLWBaseAdapter<Payp, HLWBaseViewHolder> {
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String AGENT = SelectPayAdapter.AGENT;
    @NotNull
    private static final String BALANCE = SelectPayAdapter.TYPE_BALANCE;

    public PaymentAdapter() {
        super(R.layout.item_payment);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/seven/movie/dialog/mvp/adapter/PaymentAdapter$Companion;", "", "()V", SelectPayAdapter.AGENT, "", "getAGENT", "()Ljava/lang/String;", SelectPayAdapter.TYPE_BALANCE, "getBALANCE", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes10.dex */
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
            hLWBaseViewHolder.setText(R.id.tv_name, payp != null ? payp.getName() : null);
        }
        if (payp != null) {
            str = payp.getType();
        } else {
            str = null;
        }
        equals$default = StringsKt__StringsJVMKt.equals$default(str, BALANCE, false, 2, null);
        if (equals$default && hLWBaseViewHolder != null) {
            int i = R.id.tv_name;
            if (payp != null) {
                str2 = payp.getName();
            }
            hLWBaseViewHolder.setText(i, Intrinsics.stringPlus(str2, "（余额：" + MoneyDataHelper.getTwoDecimalBalance() + "元）"));
        }
        setSelectItem(hLWBaseViewHolder, payp);
    }

    private final void setSelectItem(HLWBaseViewHolder hLWBaseViewHolder, Payp payp) {
        RoundViewDelegate delegate;
        boolean z = false;
        boolean isEnable = payp != null ? payp.isEnable() : false;
        RoundFrameLayout roundFrameLayout = hLWBaseViewHolder != null ? (RoundFrameLayout) hLWBaseViewHolder.getView(R.id.fl_layout) : null;
        if (!(roundFrameLayout == null || (delegate = roundFrameLayout.getDelegate()) == null)) {
            delegate.setBackgroundColor(ContextCompat.getColor(this.mContext, isEnable ? R.color.color_theme2 : R.color.color_ddd));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(R.id.tv_name, ContextCompat.getColor(this.mContext, isEnable ? R.color.color_btn_text : R.color.white));
        }
        if (hLWBaseViewHolder != null) {
            int i = R.id.tv_send_vip;
            if (payp != null) {
                z = payp.isShowWalletMoney();
            }
            hLWBaseViewHolder.setGone(i, z);
        }
        if (payp != null && payp.isShowWalletMoney() && hLWBaseViewHolder != null) {
            int i2 = R.id.tv_send_vip;
            hLWBaseViewHolder.setText(i2, "赠送" + payp.getWalletFirstPercentage() + "%金额");
        }
    }
}
