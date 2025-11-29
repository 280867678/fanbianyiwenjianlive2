package com.seven.movie.pay.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.pay.bean.rep.AgentImagep;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract;", "", ExifInterface.TAG_MODEL, "View", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public interface PromotionMakeMoneyContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$Model;", "Lcom/jess/arms/mvp/IModel;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface Model extends IModel {
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$View;", "Lcom/jess/arms/mvp/IView;", "getAgentImage", "", "data", "Lcom/seven/movie/commonservice/pay/bean/rep/AgentImagep;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes2.dex */
    public interface View extends IView {
        void getAgentImage(@Nullable AgentImagep agentImagep);
    }
}
