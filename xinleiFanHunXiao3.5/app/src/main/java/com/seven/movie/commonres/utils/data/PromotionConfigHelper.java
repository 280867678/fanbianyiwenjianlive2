package com.seven.movie.commonres.utils.data;

import android.text.TextUtils;
import com.common.use.util.GsonUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.bean.rep.AgentConfigp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonres/utils/data/PromotionConfigHelper;", "", "()V", PromotionConfigHelper.promotionConfigp, "", "getPromotionConfig", "Lcom/seven/movie/commonservice/pay/bean/rep/AgentConfigp;", "savePromotionConfig", "", "agentConfigp", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PromotionConfigHelper {
    public static final PromotionConfigHelper INSTANCE = new PromotionConfigHelper();
    private static final String promotionConfigp = "promotionConfigp";

    private PromotionConfigHelper() {
    }

    public final void savePromotionConfig(@NotNull AgentConfigp agentConfigp) {
        Intrinsics.checkNotNullParameter(agentConfigp, "agentConfigp");
        SessionManager.getDefault().putCommonCache(promotionConfigp, GsonUtils.toJson(agentConfigp));
    }

    @NotNull
    public final AgentConfigp getPromotionConfig() {
        String commonCache = SessionManager.getDefault().getCommonCache(promotionConfigp);
        if (TextUtils.isEmpty(commonCache)) {
            return new AgentConfigp();
        }
        AgentConfigp agentConfigp = (AgentConfigp) GsonUtils.fromJson(commonCache, (Class<Object>) AgentConfigp.class);
        return agentConfigp != null ? agentConfigp : new AgentConfigp();
    }
}
