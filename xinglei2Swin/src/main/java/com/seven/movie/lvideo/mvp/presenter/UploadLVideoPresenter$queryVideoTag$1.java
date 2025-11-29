package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.lvideo.mvp.contract.UploadLVideoContract$View;
import com.seven.movie.lvideo.mvp.model.data.TagDataManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/lvideo/mvp/presenter/UploadLVideoPresenter$queryVideoTag$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/commonservice/lvideo/bean/SearchTypep;", "onFail", "", "code", "", "onSuccess", "data", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadLVideoPresenter$queryVideoTag$1 implements NetModelCallback<List<? extends SearchTypep>> {
    final /* synthetic */ UploadLVideoPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(@Nullable String str) {
    }

    UploadLVideoPresenter$queryVideoTag$1(UploadLVideoPresenter uploadLVideoPresenter) {
        this.this$0 = uploadLVideoPresenter;
    }

    public void onSuccess(@Nullable List<? extends SearchTypep> list) {
        UploadLVideoContract$View access$getMRootView$p = UploadLVideoPresenter.access$getMRootView$p(this.this$0);
        list = TagDataManager.getTagData(list);
        Intrinsics.checkNotNullExpressionValue(list, "TagDataManager.getTagData(data)");
        access$getMRootView$p.setHotLabel(list, UploadLVideoPresenter.access$getType$p(this.this$0));
    }
}
