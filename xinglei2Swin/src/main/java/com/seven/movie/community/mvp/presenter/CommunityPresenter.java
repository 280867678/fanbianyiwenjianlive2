package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.community.mvp.contract.CommunityContract$Model;
import com.seven.movie.community.mvp.contract.CommunityContract$View;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0006\u0010\u0012\u001a\u00020\u000fJ\"\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u0019R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityContract$View;)V", "pages", "", "", "getPages", "()Ljava/util/List;", "getH5Url", "url", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "initQueryActivityArea", "onItemClickListener", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "position", "", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityPresenter extends HLWBasePresenter<CommunityContract$Model, CommunityContract$View> {
    public static final int ACTIVITY_TYPE_APP = 10;
    public static final int ACTIVITY_TYPE_BUY = 7;
    public static final int ACTIVITY_TYPE_GAME = 20;
    public static final int ACTIVITY_TYPE_IN = 2;
    public static final int ACTIVITY_TYPE_LITTLE = 5;
    public static final int ACTIVITY_TYPE_MODULE = 6;
    public static final int ACTIVITY_TYPE_MOVIE = 4;
    public static final int ACTIVITY_TYPE_OTHER = 3;
    public static final int ACTIVITY_TYPE_OUT = 1;
    public static final int ACTIVITY_TYPE_TAG = 21;
    public static final CommunityPresenter$Companion Companion = new CommunityPresenter$Companion(null);
    @NotNull
    private final List<String> pages = CollectionsKt.listOf(new String[]{"关注", "推荐", "最新", "观影", "求片"});

    @Inject
    public CommunityPresenter(@NotNull CommunityContract$Model communityContract$Model, @NotNull CommunityContract$View communityContract$View) {
        Intrinsics.checkNotNullParameter(communityContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityContract$View, "rootView");
        super(communityContract$Model, communityContract$View);
    }

    @NotNull
    public final List<String> getPages() {
        return this.pages;
    }

    protected void initParameter(@Nullable Bundle bundle) {
        initQueryActivityArea();
    }

    public final void initQueryActivityArea() {
        CommunityContract$Model communityContract$Model = (CommunityContract$Model) this.mModel;
        if (communityContract$Model != null) {
            Observable queryActivityArea = communityContract$Model.queryActivityArea();
            if (queryActivityArea != null) {
                queryActivityArea = queryActivityArea.compose(composeHasLoading(this.mRootView));
                if (queryActivityArea != null) {
                    queryActivityArea.subscribe(new CommunityPresenter$initQueryActivityArea$1(this));
                }
            }
        }
    }

    public final void onItemClickListener(@NotNull BaseQuickAdapter<CmtActivityArea, BaseViewHolder> baseQuickAdapter, int i) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "baseQuickAdapter");
        CmtActivityArea cmtActivityArea = (CmtActivityArea) baseQuickAdapter.getItem(i);
        if (cmtActivityArea != null) {
            EventBus.getDefault().post(cmtActivityArea.toPBootADs(), AD.CLICK_BOOT_ADS);
        }
    }

    private final String getH5Url(String str) {
        String emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(url)");
        String str2 = null;
        if (StringsKt.startsWith$default(emptyString, "http", false, 2, null)) {
            return str != null ? str : "";
        } else {
            ISessionBrand iSessionBrand = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
            SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
            if (sessionBrand != null) {
                str2 = sessionBrand.getH5DownUrl();
            }
            return Intrinsics.stringPlus(str2, str);
        }
    }
}
