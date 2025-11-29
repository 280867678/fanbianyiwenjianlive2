package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$View;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J \u0010\u0004\u001a\u00020\u00032\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/seven/movie/lvideo/mvp/presenter/ReviewLVideoPresenter$reviewVideoDialog$2", "Lcom/seven/movie/commonservice/dialog/service/AuditListener;", "dismiss", "", "getAuditData", "types", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "isSelectData", "select", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ReviewLVideoPresenter$reviewVideoDialog$2 implements AuditListener {
    final /* synthetic */ ReviewLVideoPresenter this$0;

    public void isSelectData(boolean z) {
    }

    ReviewLVideoPresenter$reviewVideoDialog$2(ReviewLVideoPresenter reviewLVideoPresenter) {
        this.this$0 = reviewLVideoPresenter;
    }

    public void getAuditData(@NotNull ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "types");
        this.this$0.reviewVideo(false, arrayList);
    }

    public void dismiss() {
        ((ReviewLVideoContract$View) this.this$0.mRootView).showReviewBtn(true);
    }
}
