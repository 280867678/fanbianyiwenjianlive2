package com.seven.movie.imgsearch.mvp.presenter;

import android.util.Log;
import com.seven.movie.imgsearch.mvp.contract.ImgSearchResultContract$View;
import com.seven.movie.imgsearch.mvp.model.entity.Actors;
import com.seven.movie.imgsearch.mvp.model.entity.RepData;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/seven/movie/imgsearch/mvp/presenter/ImgSearchResultPresenter$loadData$1", "Lio/reactivex/Observer;", "", "onComplete", "", "onError", "e", "", "onNext", "t", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "module_img_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ImgSearchResultPresenter$loadData$1 implements Observer<Object> {
    final /* synthetic */ int $requestDataType;
    final /* synthetic */ ImgSearchResultPresenter this$0;

    public void onSubscribe(@NotNull Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "d");
    }

    ImgSearchResultPresenter$loadData$1(ImgSearchResultPresenter imgSearchResultPresenter, int i) {
        this.this$0 = imgSearchResultPresenter;
        this.$requestDataType = i;
    }

    public void onNext(@NotNull Object obj) {
        String official_url;
        Intrinsics.checkNotNullParameter(obj, "t");
        RepData repData = (RepData) obj;
        ImgSearchResultPresenter imgSearchResultPresenter = this.this$0;
        Actors data = repData.getData();
        if (data != null) {
            official_url = data.getOfficial_url();
            if (official_url != null) {
                imgSearchResultPresenter.officialUrl = official_url;
                if (repData.isSuccess()) {
                    ((ImgSearchResultContract$View) this.this$0.mRootView).showEmptyView();
                }
                this.this$0.handlerResponse(this.$requestDataType, repData.getData());
                this.this$0.showDelayEnd();
                return;
            }
        }
        official_url = "";
        imgSearchResultPresenter.officialUrl = official_url;
        if (repData.isSuccess()) {
            this.this$0.handlerResponse(this.$requestDataType, repData.getData());
            this.this$0.showDelayEnd();
            return;
        }
        ((ImgSearchResultContract$View) this.this$0.mRootView).showEmptyView();
    }

    public void onError(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "e");
        Log.i("III", "onError");
        th.printStackTrace();
        this.this$0.showErrorView(this.$requestDataType);
    }

    public void onComplete() {
        Log.i("III", "onComplete");
    }
}
