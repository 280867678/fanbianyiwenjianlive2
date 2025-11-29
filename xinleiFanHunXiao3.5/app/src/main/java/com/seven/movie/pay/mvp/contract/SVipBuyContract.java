package com.seven.movie.pay.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.widget.C1065j;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/SVipBuyContract;", "", ExifInterface.TAG_MODEL, "View", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public interface SVipBuyContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\u0005H&J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J*\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u0007H&J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0007H&J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0003H&J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0012H&J\b\u0010\u001d\u001a\u00020\u0005H&J\u0012\u0010\u001e\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010 H&J\u0016\u0010!\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H&J\b\u0010%\u001a\u00020\u0005H&J \u0010&\u001a\u00020\u00052\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00120'j\b\u0012\u0004\u0012\u00020\u0012`(H&J\b\u0010)\u001a\u00020\u0005H&J\b\u0010*\u001a\u00020\u0005H&J\b\u0010+\u001a\u00020\u0005H&¨\u0006,"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/SVipBuyContract$View;", "Lcom/jess/arms/mvp/IView;", "getType", "", "hiddenVipMarquee", "", "isActivity", "", "otherPay", "paymentTypep", "Lcom/seven/movie/commonservice/pay/bean/rep/PayResultp;", "payFailure", "paySuccess", "refreshWalletBalance", "setDefualtInfo", ApiConstant.PRICE, "payId", "buyName", "", "setDefualtPrice", "firstCharge", "hasFirstPay", "isVipAndHalfYearSvip", "setEnableBtn", "enable", "setMiniMoney", "money", "setSVIPText", "text", C1065j.f695d, "setVipData", "vipListInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPListInfop;", "setWalletPayList", "walletPayList", "", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "showResultDialog", "showVipMarquee", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "showVipView", "showWalletMarquee", "showWalletView", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface View extends IView {
        int getType();

        void hiddenVipMarquee();

        void isActivity(boolean z);

        void otherPay(@NotNull PayResultp payResultp);

        void payFailure();

        void paySuccess();

        void refreshWalletBalance();

        void setDefualtInfo(int i, int i2, @NotNull String str);

        void setDefualtPrice(int i, int i2, boolean z, boolean z2);

        void setEnableBtn(boolean z);

        void setMiniMoney(int i);

        void setSVIPText(@NotNull String str);

        void setTitle();

        void setVipData(@Nullable VIPListInfop vIPListInfop);

        void setWalletPayList(@NotNull List<? extends WalletPayNewp> list);

        void showResultDialog();

        void showVipMarquee(@NotNull ArrayList<String> arrayList);

        void showVipView();

        void showWalletMarquee();

        void showWalletView();

        @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
        /* loaded from: classes2.dex */
        public static final class DefaultImpls {
            public static /* synthetic */ void setDefualtPrice$default(View view, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
                if (obj == null) {
                    if ((i3 & 8) != 0) {
                        z2 = false;
                    }
                    view.setDefualtPrice(i, i2, z, z2);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDefualtPrice");
            }
        }
    }
}
