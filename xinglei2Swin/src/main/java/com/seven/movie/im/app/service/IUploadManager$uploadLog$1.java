package com.seven.movie.im.app.service;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.PostContent;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/im/app/service/IUploadManager$uploadLog$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IUploadManager$uploadLog$1 implements NetModelCallback<String> {
    final /* synthetic */ ObjectRef $logPath;
    final /* synthetic */ String $workOrder;
    final /* synthetic */ IUploadManager this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    IUploadManager$uploadLog$1(IUploadManager iUploadManager, ObjectRef objectRef, String str) {
        this.this$0 = iUploadManager;
        this.$logPath = objectRef;
        this.$workOrder = str;
    }

    public void onSuccess(@Nullable String str) {
        ObjectRef objectRef = this.$logPath;
        if (str == null) {
            str = "";
        }
        objectRef.element = str;
        this.this$0.sendPost(new PostContent(), 106, this.$workOrder, (String) this.$logPath.element);
    }

    public void onFail(@Nullable String str) {
        if (VideoPathUtils.isLogExists() == null) {
            ToastUtils.showShort("无错误日志！");
        }
    }
}
