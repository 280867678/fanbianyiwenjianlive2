package com.seven.movie.search.mvp.presenter;

import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.inputmethod.InputMethodManager;
import com.alipay.sdk.widget.C1065j;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.service.FileCacheService;
import com.seven.movie.search.mvp.contract.ApplyMovieSearchContract;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 -2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0011H\u0007J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001d2\u0006\u0010\u001e\u001a\u00020\tJ\b\u0010\u001f\u001a\u00020\u0017H\u0002J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u000e\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020\u0017J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u001bH\u0007J\u000e\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u001bJ\u000e\u0010,\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\tR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006."}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/ApplyMovieSearchPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$Model;", "Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$View;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$Model;Lcom/seven/movie/search/mvp/contract/ApplyMovieSearchContract$View;)V", "arrayMap", "Landroid/util/ArrayMap;", "", "fileCacheService", "Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "getFileCacheService", "()Lcom/seven/movie/commonservice/lvideo/service/FileCacheService;", "fileCacheService$delegate", "Lkotlin/Lazy;", "objId", "", "getObjId", "()I", "setObjId", "(I)V", "clearSelectData", "", "position", "closeActivity", "close", "", "getData", "Ljava/util/ArrayList;", "data", "getSearchContent", "init", "dataIntent", "Landroid/content/Intent;", "isActionSearch", "actionId", "searchTextChange", "s", "setCancelOnClick", "setSelectNum", C1065j.f703l, "setSoftInput", "isFocusable", "showFragmentContent", "Companion", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@FragmentScope
/* loaded from: classes.dex */
public final class ApplyMovieSearchPresenter extends HLWBasePresenter<ApplyMovieSearchContract.Model, ApplyMovieSearchContract.View> {
    public static final Companion Companion = new Companion(null);
    public static final int STATUS_EMPTY = 1;
    public static final int STATUS_SEARCH_LIST = 2;
    public static final int STATUS_SEARCH_RESULT = 3;
    private ArrayMap<String, String> arrayMap = new ArrayMap<>();
    private final Lazy fileCacheService$delegate;
    private int objId;

    private final FileCacheService getFileCacheService() {
        return (FileCacheService) this.fileCacheService$delegate.getValue();
    }

    public static final /* synthetic */ ApplyMovieSearchContract.View access$getMRootView$p(ApplyMovieSearchPresenter applyMovieSearchPresenter) {
        return (ApplyMovieSearchContract.View) applyMovieSearchPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ApplyMovieSearchPresenter(@NotNull ApplyMovieSearchContract.Model model, @NotNull ApplyMovieSearchContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(ApplyMovieSearchPresenter$fileCacheService$2.INSTANCE);
        this.fileCacheService$delegate = lazy;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/ApplyMovieSearchPresenter$Companion;", "", "()V", "STATUS_EMPTY", "", "STATUS_SEARCH_LIST", "STATUS_SEARCH_RESULT", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        int i = 0;
        if (intent != null) {
            i = intent.getIntExtra(ApiConstant.OBJ_ID, 0);
        }
        this.objId = i;
        ApplyMovieCommitData.INSTANCE.clearAllData();
        ((ApplyMovieSearchContract.View) this.mRootView).showContentView(1);
        getSearchContent();
    }

    private final void getSearchContent() {
        String str;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand == null || (str = sessionBrand.getHotSearchKeyWordPath()) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            FileCacheService fileCacheService = getFileCacheService();
            ObservableTransformer composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
            fileCacheService.searchContent(str, composeNoLoading, new NetModelCallback<ArrayMap<String, String>>() { // from class: com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter$getSearchContent$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@NotNull String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str2, String str3) {
                    NetModelCallback.CC.$default$onFail(this, str2, str3);
                }

                public void onSuccess(@NotNull ArrayMap<String, String> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (ApplyMovieSearchPresenter.access$getMRootView$p(ApplyMovieSearchPresenter.this) != null) {
                        ApplyMovieSearchPresenter.this.arrayMap = data;
                    }
                }
            });
        }
    }

    public final boolean isActionSearch(int i) {
        if (i != 3) {
            return false;
        }
        String searchText = ((ApplyMovieSearchContract.View) this.mRootView).getSearchText();
        if (TextUtils.isEmpty(searchText)) {
            return true;
        }
        setSoftInput(false);
        searchTextChange(searchText != null ? searchText : "");
        ((ApplyMovieSearchContract.View) this.mRootView).replaceFragment(searchText);
        return true;
    }

    public final void searchTextChange(@NotNull String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.length() > 0) {
            ((ApplyMovieSearchContract.View) this.mRootView).showCancelText(true);
            showFragmentContent(s);
            return;
        }
        if (((ApplyMovieSearchContract.View) this.mRootView).getCurrentIndex() == 1) {
            ((ApplyMovieSearchContract.View) this.mRootView).showContentView(3);
        } else {
            ((ApplyMovieSearchContract.View) this.mRootView).showContentView(1);
        }
        ((ApplyMovieSearchContract.View) this.mRootView).showCancelText(false);
        setSoftInput(false);
    }

    public final void showFragmentContent(@NotNull String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (this.arrayMap.isEmpty()) {
            if (((ApplyMovieSearchContract.View) this.mRootView).isShowContentView()) {
                ((ApplyMovieSearchContract.View) this.mRootView).showContentView(1);
            }
            setSoftInput(false);
            return;
        }
        String str = this.arrayMap.get(s);
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str) && ((ApplyMovieSearchContract.View) this.mRootView).isShowContentView()) {
            ((ApplyMovieSearchContract.View) this.mRootView).setContentData(s);
            ((ApplyMovieSearchContract.View) this.mRootView).setDatas(getData(str));
        } else if (!TextUtils.isEmpty(str)) {
            ((ApplyMovieSearchContract.View) this.mRootView).setContentData(s);
            ((ApplyMovieSearchContract.View) this.mRootView).setDatas(getData(str));
            ((ApplyMovieSearchContract.View) this.mRootView).showContentView(2);
        } else if (((ApplyMovieSearchContract.View) this.mRootView).isShowContentView() && ((ApplyMovieSearchContract.View) this.mRootView).getCurrentIndex() == 0) {
            ((ApplyMovieSearchContract.View) this.mRootView).showContentView(1);
        } else if (((ApplyMovieSearchContract.View) this.mRootView).isShowContentView() && ((ApplyMovieSearchContract.View) this.mRootView).getCurrentIndex() == 1) {
            ((ApplyMovieSearchContract.View) this.mRootView).showContentView(3);
        }
    }

    public final void setCancelOnClick() {
        ((ApplyMovieSearchContract.View) this.mRootView).setSearchText("");
    }

    @NotNull
    public final ArrayList<String> getData(@NotNull String data) {
        List split$default;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList<String> arrayList = new ArrayList<>();
        split$default = StringsKt__StringsKt.split$default((CharSequence) data, new String[]{CommonUtils.COMMA_STR}, false, 0, 6, (Object) null);
        Object[] array = split$default.toArray(new String[0]);
        if (array != null) {
            for (String str : (String[]) array) {
                arrayList.add(str);
            }
            return arrayList;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Subscriber(tag = EventBusHub.SEARCH_APPLY_MOVIE_NUM)
    public final void setSelectNum(boolean z) {
        ((ApplyMovieSearchContract.View) this.mRootView).setSelectNum(ApplyMovieCommitData.INSTANCE.getTotalSize());
    }

    @Subscriber(tag = EventBusHub.SEARCH_APPLY_MOVIE_CLEAR)
    public final void clearSelectData(int i) {
        ((ApplyMovieSearchContract.View) this.mRootView).setSelectNum(0);
    }

    @Subscriber(tag = EventBusHub.REFRESH_APPLY_MOVIE_COMMENT_DATA)
    public final void closeActivity(boolean z) {
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter$closeActivity$1
            @Override // java.lang.Runnable
            public final void run() {
                ApplyMovieSearchPresenter.access$getMRootView$p(ApplyMovieSearchPresenter.this).killMyself();
            }
        }, 100L);
    }

    public final void setSoftInput(final boolean z) {
        new Timer().schedule(new TimerTask() { // from class: com.seven.movie.search.mvp.presenter.ApplyMovieSearchPresenter$setSoftInput$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                ApplyMovieSearchContract.View mRootView = ApplyMovieSearchPresenter.access$getMRootView$p(ApplyMovieSearchPresenter.this);
                Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                Object systemService = mRootView.getHActivity().getSystemService("input_method");
                if (systemService != null) {
                    InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                    if (z) {
                        inputMethodManager.showSoftInput(ApplyMovieSearchPresenter.access$getMRootView$p(ApplyMovieSearchPresenter.this).getEditText(), 2);
                    } else {
                        inputMethodManager.hideSoftInputFromWindow(ApplyMovieSearchPresenter.access$getMRootView$p(ApplyMovieSearchPresenter.this).getEditText().getWindowToken(), 0);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                }
            }
        }, 300L);
    }
}
