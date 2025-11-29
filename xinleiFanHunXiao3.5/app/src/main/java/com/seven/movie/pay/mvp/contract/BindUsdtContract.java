package com.seven.movie.pay.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.slzhibo.library.analytics.AopConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/BindUsdtContract;", "", ExifInterface.TAG_MODEL, "View", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public interface BindUsdtContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\fH&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;", "Lcom/jess/arms/mvp/IView;", "initWalletTips", "", "setBindPayFree", "text", "", "setCaseInSuccess", "setLiveConfig", "mUsdtConfigp", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "setPayFree", "", "setUnBindTips", AopConstants.TIME_KEY, "", "showBindErc", "erc20Text", "showUnBindErc", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface View extends IView {
        void initWalletTips();

        void setBindPayFree(int i);

        void setCaseInSuccess();

        void setLiveConfig(@Nullable LiveConfigIncomep liveConfigIncomep);

        void setPayFree(@NotNull String str);

        void setUnBindTips(long j);

        void showBindErc(@Nullable String str);

        void showUnBindErc();
    }
}
