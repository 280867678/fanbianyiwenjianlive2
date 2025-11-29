package com.seven.movie.im.app.service;

import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.community.bean.PostContent;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0016J$\u0010\b\u001a\u00020\u00062\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/im/app/service/IUploadManager$addImgPostFile$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "onFail", "", "code", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IUploadManager$addImgPostFile$1 implements NetModelCallback<ArrayList<String>> {
    final /* synthetic */ ObjectRef $postContent;
    final /* synthetic */ IUploadManager this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    IUploadManager$addImgPostFile$1(IUploadManager iUploadManager, ObjectRef objectRef) {
        this.this$0 = iUploadManager;
        this.$postContent = objectRef;
    }

    public void onSuccess(@Nullable ArrayList<String> arrayList) {
        ((PostContent) this.$postContent.element).setImgs(arrayList);
        IUploadManager.sendPost$default(this.this$0, (PostContent) this.$postContent.element, 105, null, null, 12, null);
    }

    public void onFail(@Nullable String str) {
        ToastUtils.showShort(str);
    }
}
