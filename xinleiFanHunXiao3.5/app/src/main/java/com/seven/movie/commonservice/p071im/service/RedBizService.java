package com.seven.movie.commonservice.p071im.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/commonservice/im/service/RedBizService;", "Lcom/seven/movie/commonservice/common/BizService;", "refreshChatRedPoint", "", "refreshFeedbackRedPoint", "refreshMessageRedPoint", "refreshMoney", "netModelCallback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/wallet/bean/FindMyWalletp;", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.im.service.RedBizService */
/* loaded from: classes10.dex */
public interface RedBizService extends BizService {
    void refreshChatRedPoint();

    void refreshFeedbackRedPoint();

    void refreshMessageRedPoint();

    void refreshMoney(@Nullable NetModelCallback<FindMyWalletp> netModelCallback);
}
