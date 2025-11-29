package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.community.mvp.contract.CommunityContract;
import com.seven.movie.community.mvp.model.entity.rep.CmtActivityArea;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0006\u0010\u0012\u001a\u00020\u000fJ\"\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u0018\u001a\u00020\u0019R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityContract$View;)V", "pages", "", "", "getPages", "()Ljava/util/List;", "getH5Url", "url", "initParameter", "", "dataBundle", "Landroid/os/Bundle;", "initQueryActivityArea", "onItemClickListener", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/community/mvp/model/entity/rep/CmtActivityArea;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "position", "", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityPresenter extends HLWBasePresenter<CommunityContract.Model, CommunityContract.View> {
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
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final List<String> pages;

    public static final /* synthetic */ CommunityContract.View access$getMRootView$p(CommunityPresenter communityPresenter) {
        return (CommunityContract.View) communityPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityPresenter(@NotNull CommunityContract.Model model, @NotNull CommunityContract.View rootView) {
        super(model, rootView);
        List<String> listOf;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"关注", "推荐", "最新", "观影", "求片"});
        this.pages = listOf;
    }

    @NotNull
    public final List<String> getPages() {
        return this.pages;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPresenter$Companion;", "", "()V", "ACTIVITY_TYPE_APP", "", "ACTIVITY_TYPE_BUY", "ACTIVITY_TYPE_GAME", "ACTIVITY_TYPE_IN", "ACTIVITY_TYPE_LITTLE", "ACTIVITY_TYPE_MODULE", "ACTIVITY_TYPE_MOVIE", "ACTIVITY_TYPE_OTHER", "ACTIVITY_TYPE_OUT", "ACTIVITY_TYPE_TAG", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Bundle bundle) {
        initQueryActivityArea();
    }

    public final void initQueryActivityArea() {
        Observable<BaseRep<List<CmtActivityArea>>> queryActivityArea;
        ObservableSource compose;
        CommunityContract.Model model = (CommunityContract.Model) this.mModel;
        if (model != null && (queryActivityArea = model.queryActivityArea()) != null && (compose = queryActivityArea.compose(composeHasLoading(this.mRootView))) != null) {
            compose.subscribe(new ResultHandleSubscriber<List<? extends CmtActivityArea>>() { // from class: com.seven.movie.community.mvp.presenter.CommunityPresenter$initQueryActivityArea$1
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends CmtActivityArea> list) {
                    onSuccessHandler2((List<CmtActivityArea>) list);
                }

                /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
                public void onSuccessHandler2(@Nullable List<CmtActivityArea> list) {
                    CommunityContract.View access$getMRootView$p = CommunityPresenter.access$getMRootView$p(CommunityPresenter.this);
                    if (access$getMRootView$p != null) {
                        access$getMRootView$p.setActivityAreaData(list, CommunityPresenter.this.getPages());
                    }
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(@Nullable String str) {
                    super.onErrorHandlerCode(str);
                    CommunityContract.View access$getMRootView$p = CommunityPresenter.access$getMRootView$p(CommunityPresenter.this);
                    if (access$getMRootView$p != null) {
                        access$getMRootView$p.showErrorView();
                    }
                }
            });
        }
    }

    public final void onItemClickListener(@NotNull BaseQuickAdapter<CmtActivityArea, BaseViewHolder> baseQuickAdapter, int i) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "baseQuickAdapter");
        CmtActivityArea item = baseQuickAdapter.getItem(i);
        if (item != null) {
            EventBus.getDefault().post(item.toPBootADs(), EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
        }
    }

    private final String getH5Url(String str) {
        boolean startsWith$default;
        String emptyString = StringUtils.emptyString(str);
        Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(url)");
        String str2 = null;
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(emptyString, "http", false, 2, null);
        if (startsWith$default) {
            return str != null ? str : "";
        }
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand != null) {
            str2 = sessionBrand.getH5DownUrl();
        }
        return Intrinsics.stringPlus(str2, str);
    }
}
