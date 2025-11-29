package com.seven.movie.search.mvp.presenter;

import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.Model;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract.View;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.Timer;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 -2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0011H\u0007J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001d2\u0006\u0010\u001e\u001a\u00020\tJ\b\u0010\u001f\u001a\u00020\u0017H\u0002J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u000e\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020\u0017J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u001bH\u0007J\u000e\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u001bJ\u000e\u0010,\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\tR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006."}, d2 = {"Lcom/seven/movie/search/mvp/presenter/ApplyMovieSearchPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$Model;", "Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$View;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$Model;Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$View;)V", "arrayMap", "Landroid/util/ArrayMap;", "", "fileCacheService", "Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "getFileCacheService", "()Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "fileCacheService$delegate", "Lkotlin/Lazy;", "objId", "", "getObjId", "()I", "setObjId", "(I)V", "clearSelectData", "", "position", "closeActivity", "close", "", "getData", "Ljava/util/ArrayList;", "data", "getSearchContent", "init", "dataIntent", "Landroid/content/Intent;", "isActionSearch", "actionId", "searchTextChange", "s", "setCancelOnClick", "setSelectNum", "refresh", "setSoftInput", "isFocusable", "showFragmentContent", "Companion", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class ApplyMovieSearchPresenter extends HLWBasePresenter<Model, View> {
    public static final ApplyMovieSearchPresenter$Companion Companion = new ApplyMovieSearchPresenter$Companion(null);
    public static final int STATUS_EMPTY = 1;
    public static final int STATUS_SEARCH_LIST = 2;
    public static final int STATUS_SEARCH_RESULT = 3;
    private ArrayMap<String, String> arrayMap = new ArrayMap();
    private final Lazy fileCacheService$delegate = LazyKt.lazy(ApplyMovieSearchPresenter$fileCacheService$2.INSTANCE);
    private int objId;

    private final FileCacheService getFileCacheService() {
        return (FileCacheService) this.fileCacheService$delegate.getValue();
    }

    @Inject
    public ApplyMovieSearchPresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.OBJ_ID, 0);
        }
        this.objId = i;
        ApplyMovieCommitData.INSTANCE.clearAllData();
        ((View) this.mRootView).showContentView(1);
        getSearchContent();
    }

    private final void getSearchContent() {
        Object hotSearchKeyWordUrl;
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        if (sessionBrand != null) {
            hotSearchKeyWordUrl = sessionBrand.getHotSearchKeyWordUrl();
            if (hotSearchKeyWordUrl != null) {
                if (TextUtils.isEmpty(hotSearchKeyWordUrl)) {
                    FileCacheService fileCacheService = getFileCacheService();
                    ObservableTransformer composeNoLoading = composeNoLoading();
                    Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
                    fileCacheService.searchContent(hotSearchKeyWordUrl, composeNoLoading, new ApplyMovieSearchPresenter$getSearchContent$1(this));
                }
            }
        }
        hotSearchKeyWordUrl = "";
        if (TextUtils.isEmpty(hotSearchKeyWordUrl)) {
            FileCacheService fileCacheService2 = getFileCacheService();
            ObservableTransformer composeNoLoading2 = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading2, "composeNoLoading()");
            fileCacheService2.searchContent(hotSearchKeyWordUrl, composeNoLoading2, new ApplyMovieSearchPresenter$getSearchContent$1(this));
        }
    }

    public final boolean isActionSearch(int i) {
        if (i != 3) {
            return false;
        }
        i = ((View) this.mRootView).getSearchText();
        if (!TextUtils.isEmpty(i)) {
            setSoftInput(false);
            searchTextChange(i != 0 ? i : "");
            ((View) this.mRootView).replaceFragment(i);
        }
        return true;
    }

    public final void searchTextChange(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "s");
        if ((str.length() > 0 ? 1 : null) != null) {
            ((View) this.mRootView).showCancelText(true);
            showFragmentContent(str);
            return;
        }
        if (((View) this.mRootView).getCurrentIndex() == 1) {
            ((View) this.mRootView).showContentView(3);
        } else {
            ((View) this.mRootView).showContentView(1);
        }
        ((View) this.mRootView).showCancelText(false);
        setSoftInput(false);
    }

    public final void showFragmentContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "s");
        if (this.arrayMap.isEmpty()) {
            if (((View) this.mRootView).isShowContentView() != null) {
                ((View) this.mRootView).showContentView(1);
            }
            setSoftInput(null);
            return;
        }
        Object obj = (String) this.arrayMap.get(str);
        if (obj == null) {
            obj = "";
        }
        if (!TextUtils.isEmpty(obj) && ((View) this.mRootView).isShowContentView()) {
            ((View) this.mRootView).setContentData(str);
            ((View) this.mRootView).setDatas(getData(obj));
        } else if (!TextUtils.isEmpty(obj)) {
            ((View) this.mRootView).setContentData(str);
            ((View) this.mRootView).setDatas(getData(obj));
            ((View) this.mRootView).showContentView(2);
        } else if (((View) this.mRootView).isShowContentView() != null && ((View) this.mRootView).getCurrentIndex() == null) {
            ((View) this.mRootView).showContentView(1);
        } else if (((View) this.mRootView).isShowContentView() != null && ((View) this.mRootView).getCurrentIndex() == 1) {
            ((View) this.mRootView).showContentView(3);
        }
    }

    public final void setCancelOnClick() {
        ((View) this.mRootView).setSearchText("");
    }

    @NotNull
    public final ArrayList<String> getData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "data");
        ArrayList<String> arrayList = new ArrayList();
        int i = 0;
        str = StringsKt.split$default(str, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
        if (str != null) {
            String[] strArr = (String[]) str;
            int length = strArr.length;
            while (i < length) {
                arrayList.add(strArr[i]);
                i++;
            }
            return arrayList;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Subscriber(tag = "search_apply_movie_num")
    public final void setSelectNum(boolean z) {
        ((View) this.mRootView).setSelectNum(ApplyMovieCommitData.INSTANCE.getTotalSize());
    }

    @Subscriber(tag = "search_apply_movie_clear")
    public final void clearSelectData(int i) {
        ((View) this.mRootView).setSelectNum(0);
    }

    @Subscriber(tag = "refresh_apply_movie_comment_data")
    public final void closeActivity(boolean z) {
        new Handler().postDelayed(new ApplyMovieSearchPresenter$closeActivity$1(this), 100);
    }

    public final void setSoftInput(boolean z) {
        new Timer().schedule(new ApplyMovieSearchPresenter$setSoftInput$1(this, z), 300);
    }
}
