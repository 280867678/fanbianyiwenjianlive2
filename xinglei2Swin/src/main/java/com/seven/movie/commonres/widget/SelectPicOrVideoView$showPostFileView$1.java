package com.seven.movie.commonres.widget;

import com.alipay.sdk.util.l;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/commonres/widget/SelectPicOrVideoView$showPostFileView$1", "Lcom/seven/movie/commonservice/uploadfile/service/CallbackSelectMedia;", "selectMedia", "", "result", "", "Lcom/seven/movie/commonservice/uploadfile/bean/PhoneMedia;", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SelectPicOrVideoView$showPostFileView$1 implements CallbackSelectMedia {
    final /* synthetic */ ObjectRef $postFileUtil;
    final /* synthetic */ SelectPicOrVideoView this$0;

    SelectPicOrVideoView$showPostFileView$1(SelectPicOrVideoView selectPicOrVideoView, ObjectRef objectRef) {
        this.this$0 = selectPicOrVideoView;
        this.$postFileUtil = objectRef;
    }

    public void selectMedia(@NotNull List<PhoneMedia> list) {
        Intrinsics.checkNotNullParameter(list, l.c);
        this.this$0.addImgPostFile(((PostFile) this.$postFileUtil.element).toPostFiles(list));
    }
}
