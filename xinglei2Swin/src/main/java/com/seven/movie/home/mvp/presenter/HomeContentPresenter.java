package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.GameComponent;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonsdk.core.RouterHub.LVideoComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.home.mvp.contract.HomeContentContract$Model;
import com.seven.movie.home.mvp.contract.HomeContentContract$View;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import com.seven.movie.home.mvp.model.entity.rep.PageItem;
import com.seven.movie.home.mvp.ui.adapter.content.HomeContentItemHelper;
import com.seven.movie.home.mvp.ui.fragment.HomeContentFragment;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 42\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00014B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0002J\u0012\u0010%\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010&\u001a\u00020\u001dH\u0002J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0012\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\u0012\u0010+\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001aH\u0002J\"\u0010,\u001a\u00020\u001d2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.2\u0006\u00101\u001a\u00020$J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001fH\u0002R\u001a\u0010\u0007\u001a\u00020\bX.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00065"}, d2 = {"Lcom/seven/movie/home/mvp/presenter/HomeContentPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/HomeContentContract$Model;", "Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/HomeContentContract$Model;Lcom/seven/movie/home/mvp/contract/HomeContentContract$View;)V", "dataHelper", "Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;", "getDataHelper", "()Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;", "setDataHelper", "(Lcom/seven/movie/home/mvp/ui/adapter/content/HomeContentItemHelper;)V", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getMWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "setMWalletModelService", "(Lcom/seven/movie/commonservice/wallet/service/WalletModelService;)V", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "setPopupWindowService", "(Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;)V", "getH5Url", "", "url", "gotoBigGamePage", "", "item", "Lcom/seven/movie/home/mvp/model/entity/rep/PageItem;", "gotoChannel", "targetValue", "gotoGamePage", "pageType", "", "gotoModule", "gotoShortVideo", "gotoSmallGamePage", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loginGame", "onItemClick", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/chad/library/adapter/base/BaseViewHolder;", "position", "pageBootAdsClick", "pageItem", "Companion", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class HomeContentPresenter extends HLWBasePresenter<HomeContentContract$Model, HomeContentContract$View> {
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
    public static final HomeContentPresenter$Companion Companion = new HomeContentPresenter$Companion(null);
    public static final int MODULE_TYPE_ACTRESS = 2;
    public static final int MODULE_TYPE_FILM = 1;
    @NotNull
    public HomeContentItemHelper dataHelper;
    @NotNull
    public WalletModelService mWalletModelService;
    @NotNull
    public PopupWindowService popupWindowService;

    @Inject
    public HomeContentPresenter(@NotNull HomeContentContract$Model homeContentContract$Model, @NotNull HomeContentContract$View homeContentContract$View) {
        Intrinsics.checkNotNullParameter(homeContentContract$Model, "model");
        Intrinsics.checkNotNullParameter(homeContentContract$View, "rootView");
        super(homeContentContract$Model, homeContentContract$View);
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

    protected void initParameter(@Nullable Bundle bundle) {
        this.dataHelper = new HomeContentItemHelper();
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.AGRENT_MODEL_SERVICE)");
        this.mWalletModelService = (WalletModelService) convertServiceForUri;
        convertServiceForUri = ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.popupWindowService = (PopupWindowService) convertServiceForUri;
        String str = "dataHelper";
        if (bundle != null) {
            HomePageTabRep homePageTabRep = (HomePageTabRep) bundle.getParcelable(HomeContentFragment.DATA_LIST);
            if (homePageTabRep != null) {
                Bundle<PageItem> itemList = homePageTabRep.getItemList();
                if (itemList != null) {
                    for (PageItem pageItem : itemList) {
                        BaseTypeItemHelper baseTypeItemHelper;
                        Integer type = pageItem.getType();
                        Object obj = 1;
                        if (type != null) {
                            if (type.intValue() == 1) {
                                baseTypeItemHelper = this.dataHelper;
                                if (baseTypeItemHelper == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException(str);
                                }
                                baseTypeItemHelper.addItem(pageItem, pageItem.getImgSize());
                            }
                        }
                        if (type != null) {
                            if (type.intValue() == 2) {
                                Collection moduleVods = pageItem.getModuleVods();
                                if (moduleVods != null) {
                                    if (!moduleVods.isEmpty()) {
                                        obj = null;
                                    }
                                }
                                if (obj == null) {
                                    baseTypeItemHelper = this.dataHelper;
                                    if (baseTypeItemHelper == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(str);
                                    }
                                    baseTypeItemHelper.addItem(pageItem, 7);
                                    baseTypeItemHelper = this.dataHelper;
                                    if (baseTypeItemHelper == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(str);
                                    }
                                    List moduleVods2 = pageItem.getModuleVods();
                                    Intrinsics.checkNotNull(moduleVods2);
                                    baseTypeItemHelper.addList(moduleVods2, 6);
                                }
                            }
                        }
                    }
                }
            }
        }
        HomeContentContract$View homeContentContract$View = (HomeContentContract$View) this.mRootView;
        BaseTypeItemHelper baseTypeItemHelper2 = this.dataHelper;
        if (baseTypeItemHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        homeContentContract$View.setContentData(baseTypeItemHelper2.getTypeItemLinkedList());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onItemClick(@org.jetbrains.annotations.NotNull com.chad.library.adapter.base.BaseQuickAdapter<com.seven.movie.commonres.adapter.multihelper.MultiTypeItem, com.chad.library.adapter.base.BaseViewHolder> r3, int r4) {
        /*
        r2 = this;
        r0 = "baseQuickAdapter";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0);
        r3 = r3.getItem(r4);
        r3 = (com.seven.movie.commonres.adapter.multihelper.MultiTypeItem) r3;
        if (r3 == 0) goto L_0x00aa;
    L_0x000d:
        r3 = r3.getData();
        r3 = (com.seven.movie.home.mvp.model.entity.rep.PageItem) r3;
        if (r3 == 0) goto L_0x00aa;
    L_0x0015:
        r4 = r3.getTargetType();
        if (r4 != 0) goto L_0x001c;
    L_0x001b:
        goto L_0x0024;
    L_0x001c:
        r0 = r4.intValue();
        if (r0 != 0) goto L_0x0024;
    L_0x0022:
        goto L_0x00aa;
    L_0x0024:
        r0 = 1;
        if (r4 != 0) goto L_0x0028;
    L_0x0027:
        goto L_0x002f;
    L_0x0028:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x002f;
    L_0x002e:
        goto L_0x0045;
    L_0x002f:
        r0 = 2;
        if (r4 != 0) goto L_0x0033;
    L_0x0032:
        goto L_0x003a;
    L_0x0033:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x003a;
    L_0x0039:
        goto L_0x0045;
    L_0x003a:
        r0 = 9;
        if (r4 != 0) goto L_0x003f;
    L_0x003e:
        goto L_0x004a;
    L_0x003f:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x004a;
    L_0x0045:
        r2.pageBootAdsClick(r3);
        goto L_0x00aa;
    L_0x004a:
        r0 = 3;
        if (r4 != 0) goto L_0x004e;
    L_0x004d:
        goto L_0x005c;
    L_0x004e:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x005c;
    L_0x0054:
        r3 = r3.getTargetValue();
        r2.gotoChannel(r3);
        goto L_0x00aa;
    L_0x005c:
        r0 = 4;
        if (r4 != 0) goto L_0x0060;
    L_0x005f:
        goto L_0x006e;
    L_0x0060:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x006e;
    L_0x0066:
        r3 = r3.getTargetValue();
        r2.gotoModule(r3);
        goto L_0x00aa;
    L_0x006e:
        r0 = 5;
        if (r4 != 0) goto L_0x0072;
    L_0x0071:
        goto L_0x007c;
    L_0x0072:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x007c;
    L_0x0078:
        r2.gotoBigGamePage(r3);
        goto L_0x00aa;
    L_0x007c:
        r0 = 6;
        if (r4 != 0) goto L_0x0080;
    L_0x007f:
        goto L_0x008a;
    L_0x0080:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x008a;
    L_0x0086:
        r2.gotoSmallGamePage(r3);
        goto L_0x00aa;
    L_0x008a:
        r0 = 7;
        if (r4 != 0) goto L_0x008e;
    L_0x008d:
        goto L_0x009c;
    L_0x008e:
        r1 = r4.intValue();
        if (r1 != r0) goto L_0x009c;
    L_0x0094:
        r3 = r3.getTargetValue();
        r2.loginGame(r3);
        goto L_0x00aa;
    L_0x009c:
        r3 = 8;
        if (r4 != 0) goto L_0x00a1;
    L_0x00a0:
        goto L_0x00aa;
    L_0x00a1:
        r4 = r4.intValue();
        if (r4 != r3) goto L_0x00aa;
    L_0x00a7:
        r2.gotoShortVideo();
    L_0x00aa:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.home.mvp.presenter.HomeContentPresenter.onItemClick(com.chad.library.adapter.base.BaseQuickAdapter, int):void");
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

    private final void pageBootAdsClick(PageItem pageItem) {
        PBootADs pBootADs = new PBootADs();
        Integer targetType = pageItem.getTargetType();
        if (targetType != null) {
            if (targetType.intValue() == 1) {
                pBootADs.setTargetType(1);
                pBootADs.setAndroidUrl(getH5Url(pageItem.getTargetValue()));
                pBootADs.setNoRecord(true);
                pBootADs.setParamsSwitch(pageItem.getParamsSwitch());
                EventBus.getDefault().post(pBootADs, AD.CLICK_BOOT_ADS);
            }
        }
        if (targetType != null) {
            if (targetType.intValue() == 2) {
                pBootADs.setTargetType(2);
                pBootADs.setAndroidUrl(getH5Url(pageItem.getTargetValue()));
                pBootADs.setNoRecord(true);
                pBootADs.setParamsSwitch(pageItem.getParamsSwitch());
                EventBus.getDefault().post(pBootADs, AD.CLICK_BOOT_ADS);
            }
        }
        if (targetType != null) {
            if (targetType.intValue() == 9) {
                pBootADs.setTargetType(3);
                pBootADs.setTargetValue(pageItem.getTargetValue());
            }
        }
        pBootADs.setNoRecord(true);
        pBootADs.setParamsSwitch(pageItem.getParamsSwitch());
        EventBus.getDefault().post(pBootADs, AD.CLICK_BOOT_ADS);
    }

    private final void gotoChannel(String str) {
        if (str != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(HomePresenter.ARGS_COLUMN_PLATE_ID, Integer.parseInt(str));
            EventBus.getDefault().post(new PagerData(HomeComponent.HOME_FRAGMENT, bundle), PLAYER_CONTAINER.INTO_ACTIVITY);
        }
    }

    private final void gotoModule(String str) {
        if (str != null) {
            String str2 = "&&";
            if (StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null).size() == 4) {
                str = StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null);
                Bundle bundle = new Bundle();
                bundle.putInt("args_plate_id", Integer.parseInt((String) str.get(0)));
                bundle.putInt("args_module_id", Integer.parseInt((String) str.get(1)));
                int parseInt = Integer.parseInt((String) str.get(3));
                String str3 = GroupMoreFlowPresenter.ARGS_MODULE_TYPE;
                bundle.putInt(str3, parseInt);
                bundle.putString("args_module_title", (String) str.get(2));
                str = bundle.getInt(str3);
                str3 = PLAYER_CONTAINER.INTO_ACTIVITY;
                if (str != 2) {
                    EventBus.getDefault().post(new PagerData(HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT, bundle), str3);
                    return;
                }
                EventBus.getDefault().post(new PagerData(RouterHub.ACTRESS_CLASSIFY_NEW_FRAGMENT, null), str3);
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
        if (str != null) {
            String str2 = "##";
            if (StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null).size() == 2) {
                str = StringsKt.split$default(str, new String[]{str2}, false, 0, 6, null);
                int parseInt = Integer.parseInt((String) str.get(0));
                str = Integer.parseInt((String) str.get(1));
                PopupWindowService popupWindowService = this.popupWindowService;
                if (popupWindowService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupWindowService");
                }
                if (popupWindowService != null) {
                    IView iView = this.mRootView;
                    Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
                    popupWindowService.showLoading(((HomeContentContract$View) iView).getHActivity());
                }
                WalletModelService walletModelService = this.mWalletModelService;
                if (walletModelService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWalletModelService");
                }
                walletModelService.login(composeNoLoading(), new HomeContentPresenter$loginGame$$inlined$let$lambda$1(str, this), parseInt, str);
            }
        }
    }

    private final void gotoShortVideo() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(LVideoComponent.ARG_L_VIDEO_HAS_BACK, true);
        Unit unit = Unit.INSTANCE;
        EventBus.getDefault().post(new PagerData("/little_video/LVideoFragment", bundle), PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    private final void gotoGamePage(PageItem pageItem, int i) {
        String targetValue = pageItem.getTargetValue();
        if (targetValue != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            bundle.putInt(ApiConstant.GAME_BOOK_MARK_ID, Integer.parseInt(targetValue));
            pageItem = pageItem.getName();
            if (pageItem == null) {
                pageItem = "";
            }
            bundle.putString(ApiConstant.GAME_TITLE, pageItem);
            pageItem = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(pageItem, "mRootView");
            Utils.navigation(((HomeContentContract$View) pageItem).getHActivity(), GameComponent.GAME_CENTER_HORIZONTAL, bundle);
        }
    }
}
