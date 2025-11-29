package com.seven.movie.commonservice.user.service;

import com.seven.movie.commonservice.common.BizService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&JT\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u000bH&¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/commonservice/user/service/FeedBackServiceBizService;", "Lcom/seven/movie/commonservice/common/BizService;", "isShowFeedBackDialog", "", "isFirstIn", "showFeedBackDialog", "", "validateWorkOrder", "type", "", "title", "", "isOtherInto", "videoId", "filmName", "orderId", "rechargeId", "clientFailReason", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public interface FeedBackServiceBizService extends BizService {
    boolean isShowFeedBackDialog(boolean z);

    void showFeedBackDialog();

    void validateWorkOrder(int i, @NotNull String str, boolean z, int i2, @NotNull String str2, @NotNull String str3, int i3, @NotNull String str4);

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void validateWorkOrder$default(FeedBackServiceBizService feedBackServiceBizService, int i, String str, boolean z, int i2, String str2, String str3, int i3, String str4, int i4, Object obj) {
            if (obj == null) {
                feedBackServiceBizService.validateWorkOrder(i, str, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? "" : str3, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? "" : str4);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validateWorkOrder");
        }
    }
}
