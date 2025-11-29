package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.home.mvp.contract.HomeContentContract;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import com.seven.movie.home.mvp.model.entity.rep.ModuleVod;
import com.seven.movie.home.mvp.model.entity.rep.PageItem;
import com.seven.movie.home.mvp.p080ui.adapter.content.HomeContentItemHelper;
import com.seven.movie.home.mvp.p080ui.fragment.HomeContentFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00014B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010&\u001a\u00020\u001dH\u0002J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\u0012\u0010+\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001aH\u0002J\"\u0010,\u001a\u00020\u001d2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.2\u0006\u00101\u001a\u00020$J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001fH\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00065"}, m104d2 = {"Lcom/seven/movie/home/mvp/presenter/HomeContentPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/HomeContentContract$Model;", "Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/HomeContentContract$Model;Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;)V", "dataHelper", "Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;", "getDataHelper", "()Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;", "setDataHelper", "(Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;)V", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getMWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "setMWalletModelService", "(Lcom/seven/movie/commonservice/wallet/service/WalletModelService;)V", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "setPopupWindowService", "(Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;)V", "getH5Url", "", "url", "gotoBigGamePage", "", "item", "Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "gotoChannel", "targetValue", "gotoGamePage", "pageType", "", "gotoModule", "gotoShortVideo", "gotoSmallGamePage", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loginGame", "onItemClick", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "position", "pageBootAdsClick", "pageItem", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@FragmentScope
/* loaded from: classes12.dex */
public final class HomeContentPresenter extends HLWBasePresenter<HomeContentContract.Model, HomeContentContract.View> {
    public static final int CLICK_TYPE_CHANNEL = 3;
    public static final int CLICK_TYPE_GAME = 7;
    public static final int CLICK_TYPE_GAME_PAGE_BIG = 5;
    public static final int CLICK_TYPE_GAME_PAGE_SMALL = 6;
    public static final int CLICK_TYPE_IN = 2;
    public static final int CLICK_TYPE_MODULE = 4;
    public static final int CLICK_TYPE_NONE = 0;
    public static final int CLICK_TYPE_OTHER = 9;
    public static final int CLICK_TYPE_OUT = 1;
    public static final int CLICK_TYPE_SHORT_VIDEO = 8;
    public static final Companion Companion = new Companion(null);
    public static final int MODULE_TYPE_ACTRESS = 2;
    public static final int MODULE_TYPE_FILM = 1;
    @NotNull
    public HomeContentItemHelper dataHelper;
    @NotNull
    public WalletModelService mWalletModelService;
    @NotNull
    public PopupWindowService popupWindowService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public HomeContentPresenter(@NotNull HomeContentContract.Model model, @NotNull HomeContentContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @NotNull
    public final HomeContentItemHelper getDataHelper() {
        HomeContentItemHelper homeContentItemHelper = this.dataHelper;
        if (homeContentItemHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataHelper");
        }
        return homeContentItemHelper;
    }

    public final void setDataHelper(@NotNull HomeContentItemHelper homeContentItemHelper) {
        Intrinsics.checkNotNullParameter(homeContentItemHelper, "<set-?>");
        this.dataHelper = homeContentItemHelper;
    }

    @NotNull
    public final WalletModelService getMWalletModelService() {
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
        }
        return walletModelService;
    }

    public final void setMWalletModelService(@NotNull WalletModelService walletModelService) {
        Intrinsics.checkNotNullParameter(walletModelService, "<set-?>");
        this.mWalletModelService = walletModelService;
    }

    @NotNull
    public final PopupWindowService getPopupWindowService() {
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupWindowService");
        }
        return popupWindowService;
    }

    public final void setPopupWindowService(@NotNull PopupWindowService popupWindowService) {
        Intrinsics.checkNotNullParameter(popupWindowService, "<set-?>");
        this.popupWindowService = popupWindowService;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/home/mvp/presenter/HomeContentPresenter$Companion;", "", "()V", "CLICK_TYPE_CHANNEL", "", "CLICK_TYPE_GAME", "CLICK_TYPE_GAME_PAGE_BIG", "CLICK_TYPE_GAME_PAGE_SMALL", "CLICK_TYPE_IN", "CLICK_TYPE_MODULE", "CLICK_TYPE_NONE", "CLICK_TYPE_OTHER", "CLICK_TYPE_OUT", "CLICK_TYPE_SHORT_VIDEO", "MODULE_TYPE_ACTRESS", "MODULE_TYPE_FILM", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes12.dex */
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
        HomePageTabRep homePageTabRep;
        List<PageItem> itemList;
        this.dataHelper = new HomeContentItemHelper();
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.mWalletModelService = (WalletModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.popupWindowService = (PopupWindowService) convertServiceForUri2;
        if (!(bundle == null || (homePageTabRep = (HomePageTabRep) bundle.getParcelable(HomeContentFragment.DATA_LIST)) == null || (itemList = homePageTabRep.getItemList()) == null)) {
            for (PageItem pageItem : itemList) {
                Integer type = pageItem.getType();
                boolean z = true;
                if (type != null && type.intValue() == 1) {
                    HomeContentItemHelper homeContentItemHelper = this.dataHelper;
                    if (homeContentItemHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dataHelper");
                    }
                    homeContentItemHelper.addItem(pageItem, pageItem.getImgSize());
                } else if (type != null && type.intValue() == 2) {
                    List<ModuleVod> moduleVods = pageItem.getModuleVods();
                    if (moduleVods != null && !moduleVods.isEmpty()) {
                        z = false;
                    }
                    if (!z) {
                        HomeContentItemHelper homeContentItemHelper2 = this.dataHelper;
                        if (homeContentItemHelper2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataHelper");
                        }
                        homeContentItemHelper2.addItem(pageItem, 7);
                        HomeContentItemHelper homeContentItemHelper3 = this.dataHelper;
                        if (homeContentItemHelper3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dataHelper");
                        }
                        List<ModuleVod> moduleVods2 = pageItem.getModuleVods();
                        Intrinsics.checkNotNull(moduleVods2);
                        homeContentItemHelper3.addList(moduleVods2, 6);
                    }
                }
            }
        }
        HomeContentContract.View view = (HomeContentContract.View) this.mRootView;
        HomeContentItemHelper homeContentItemHelper4 = this.dataHelper;
        if (homeContentItemHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataHelper");
        }
        view.setContentData(homeContentItemHelper4.getTypeItemLinkedList());
    }

    public final void onItemClick(@NotNull BaseQuickAdapter<MultiTypeItem, BaseViewHolder> baseQuickAdapter, int i) {
        PageItem pageItem;
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "baseQuickAdapter");
        MultiTypeItem item = baseQuickAdapter.getItem(i);
        if (item != null && (pageItem = (PageItem) item.getData()) != null) {
            Integer targetType = pageItem.getTargetType();
            if (targetType == null || targetType.intValue() != 0) {
                if ((targetType != null && targetType.intValue() == 1) || ((targetType != null && targetType.intValue() == 2) || (targetType != null && targetType.intValue() == 9))) {
                    pageBootAdsClick(pageItem);
                } else if (targetType != null && targetType.intValue() == 3) {
                    gotoChannel(pageItem.getTargetValue());
                } else if (targetType != null && targetType.intValue() == 4) {
                    gotoModule(pageItem.getTargetValue());
                } else if (targetType != null && targetType.intValue() == 5) {
                    gotoBigGamePage(pageItem);
                } else if (targetType != null && targetType.intValue() == 6) {
                    gotoSmallGamePage(pageItem);
                } else if (targetType != null && targetType.intValue() == 7) {
                    loginGame(pageItem.getTargetValue());
                } else if (targetType != null && targetType.intValue() == 8) {
                    gotoShortVideo();
                }
            }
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

    private final void pageBootAdsClick(PageItem pageItem) {
        PBootADs pBootADs = new PBootADs();
        Integer targetType = pageItem.getTargetType();
        if (targetType != null && targetType.intValue() == 1) {
            pBootADs.setTargetType(1);
            pBootADs.setAndroidUrl(getH5Url(pageItem.getTargetValue()));
        } else if (targetType != null && targetType.intValue() == 2) {
            pBootADs.setTargetType(2);
            pBootADs.setAndroidUrl(getH5Url(pageItem.getTargetValue()));
        } else if (targetType != null && targetType.intValue() == 9) {
            pBootADs.setTargetType(3);
            pBootADs.setTargetValue(pageItem.getTargetValue());
        }
        pBootADs.setNoRecord(true);
        pBootADs.setParamsSwitch(pageItem.getParamsSwitch());
        EventBus.getDefault().post(pBootADs, EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS);
    }

    private final void gotoChannel(String str) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(HomePresenter.ARGS_COLUMN_PLATE_ID, Integer.parseInt(str));
            EventBus.getDefault().post(new PagerData(RouterHub.HomeComponent.HOME_FRAGMENT, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
        }
    }

    private final void gotoModule(String str) {
        List split$default;
        List split$default2;
        if (str != null) {
            split$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&&"}, false, 0, 6, (Object) null);
            if (split$default.size() == 4) {
                split$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&&"}, false, 0, 6, (Object) null);
                Bundle bundle = new Bundle();
                bundle.putInt("args_plate_id", Integer.parseInt((String) split$default2.get(0)));
                bundle.putInt("args_module_id", Integer.parseInt((String) split$default2.get(1)));
                bundle.putInt(GroupMoreFlowPresenter.ARGS_MODULE_TYPE, Integer.parseInt((String) split$default2.get(3)));
                bundle.putString("args_module_title", (String) split$default2.get(2));
                if (bundle.getInt(GroupMoreFlowPresenter.ARGS_MODULE_TYPE) != 2) {
                    EventBus.getDefault().post(new PagerData(RouterHub.HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
                    return;
                }
                EventBus.getDefault().post(new PagerData(RouterHub.ACTRESS_CLASSIFY_NEW_FRAGMENT, null), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
            }
        }
    }

    private final void gotoBigGamePage(PageItem pageItem) {
        gotoGamePage(pageItem, 5);
    }

    private final void gotoSmallGamePage(PageItem pageItem) {
        gotoGamePage(pageItem, 6);
    }

    private final void loginGame(String str) {
        List split$default;
        List split$default2;
        if (str != null) {
            split$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"##"}, false, 0, 6, (Object) null);
            if (split$default.size() == 2) {
                split$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"##"}, false, 0, 6, (Object) null);
                int parseInt = Integer.parseInt((String) split$default2.get(0));
                final int parseInt2 = Integer.parseInt((String) split$default2.get(1));
                PopupWindowService popupWindowService = this.popupWindowService;
                if (popupWindowService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupWindowService");
                }
                if (popupWindowService != null) {
                    V mRootView = this.mRootView;
                    Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                    popupWindowService.showLoading(((HomeContentContract.View) mRootView).getHActivity());
                }
                WalletModelService walletModelService = this.mWalletModelService;
                if (walletModelService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
                }
                walletModelService.login(composeNoLoading(), new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.home.mvp.presenter.HomeContentPresenter$loginGame$$inlined$let$lambda$1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str2, String str3) {
                        NetModelCallback.CC.$default$onFail(this, str2, str3);
                    }

                    public void onSuccess(@Nullable GameLoginp gameLoginp) {
                        PopupWindowService popupWindowService2 = this.getPopupWindowService();
                        if (popupWindowService2 != null) {
                            popupWindowService2.hiddenLoading();
                        }
                        if (gameLoginp == null || gameLoginp.getOpenType() != 2) {
                            StringBuilder sb = new StringBuilder();
                            String str2 = null;
                            sb.append(gameLoginp != null ? gameLoginp.getAppId() : null);
                            sb.append("?");
                            if (gameLoginp != null) {
                                str2 = gameLoginp.getParams();
                            }
                            sb.append(str2);
                            String sb2 = sb.toString();
                            SessionManager.getDefault().putCommonCache(ApiConstant.GAME_PLATFORMID, parseInt2);
                            StartActivityUtils.gameApplets(sb2);
                            return;
                        }
                        StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(@Nullable String str2) {
                        PopupWindowService popupWindowService2 = this.getPopupWindowService();
                        if (popupWindowService2 != null) {
                            popupWindowService2.hiddenLoading();
                        }
                        if (str2 != null) {
                            ToastUtils.showShort(str2);
                        }
                    }
                }, parseInt, parseInt2);
            }
        }
    }

    private final void gotoShortVideo() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(RouterHub.LVideoComponent.ARG_L_VIDEO_HAS_BACK, true);
        Unit unit = Unit.INSTANCE;
        EventBus.getDefault().post(new PagerData("/little_video/LVideoFragment", bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    private final void gotoGamePage(PageItem pageItem, int i) {
        String targetValue = pageItem.getTargetValue();
        if (targetValue != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            bundle.putInt(ApiConstant.GAME_BOOK_MARK_ID, Integer.parseInt(targetValue));
            String name = pageItem.getName();
            if (name == null) {
                name = "";
            }
            bundle.putString(ApiConstant.GAME_TITLE, name);
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            Utils.navigation(((HomeContentContract.View) mRootView).getHActivity(), RouterHub.GameComponent.GAME_CENTER_HORIZONTAL, bundle);
        }
    }
}
