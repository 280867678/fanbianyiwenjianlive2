package com.one.tomato.utils;

import android.content.Context;
import com.one.tomato.dialog.LoadingDialog;
import com.one.tomato.entity.GameBingBingToken;
import com.one.tomato.entity.GameDaShengH5;
import com.one.tomato.entity.GameDaShengWebapp;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.webapp.WebAppUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameUtils.kt */
public final class GameUtils {
    private static final String GAME_BINGBING_TOKEN = GAME_BINGBING_TOKEN;
    private static final String GAME_DASHENG_H5 = GAME_DASHENG_H5;
    private static final String GAME_DASHENG_WEBAPP = GAME_DASHENG_WEBAPP;
    public static final GameUtils INSTANCE = new GameUtils();
    private static Function1<? super SubGamesBean, Unit> clickWebAppListener;
    private static LoadingDialog loadingDialog;
    private static WebAppUtil webAppUtil;

    /* compiled from: GameUtils.kt */
    public interface RequestGameResponseListener {
        void requestFail();

        void requestGameBingBingToken(GameBingBingToken gameBingBingToken);

        void requestGameDaShengH5(GameDaShengH5 gameDaShengH5);

        void requestGameDaShengWebapp(GameDaShengWebapp gameDaShengWebapp);
    }

    private GameUtils() {
    }

    public final String getGAME_BINGBING_TOKEN() {
        return GAME_BINGBING_TOKEN;
    }

    public final String getGAME_DASHENG_H5() {
        return GAME_DASHENG_H5;
    }

    public final void saveGameBean(SubGamesBean subGamesBean) {
        Intrinsics.checkParameterIsNotNull(subGamesBean, "bean");
        ArrayList<SubGamesBean> gameBean = DBUtil.getGameBean();
        if (gameBean.size() > 0) {
            Iterator<SubGamesBean> it = gameBean.iterator();
            while (it.hasNext()) {
                SubGamesBean next = it.next();
                int gameId = subGamesBean.getGameId();
                Intrinsics.checkExpressionValueIsNotNull(next, "it");
                if (gameId == next.getGameId()) {
                    return;
                }
            }
        }
        subGamesBean.setMemberId(String.valueOf(DBUtil.getMemberId()));
        if (gameBean.size() >= 6) {
            gameBean.remove(5);
            gameBean.add(0, subGamesBean);
        } else if (gameBean.size() == 0) {
            gameBean.add(subGamesBean);
        } else {
            gameBean.add(0, subGamesBean);
        }
        DBUtil.saveGameBean(gameBean);
    }

    public final ArrayList<SubGamesBean> getGameBean() {
        ArrayList<SubGamesBean> gameBean = DBUtil.getGameBean();
        Intrinsics.checkExpressionValueIsNotNull(gameBean, "gameBean");
        return gameBean;
    }

    public final void deleteGameBean() {
        DBUtil.deleteGameBean();
    }

    public final void clickGame(Context context, SubGamesBean subGamesBean) {
        String str;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(subGamesBean, "gamesBean");
        String adType = subGamesBean.getAdType();
        if (adType != null) {
            int hashCode = adType.hashCode();
            if (hashCode != 50) {
                if (hashCode != 51) {
                    if (hashCode != 56) {
                        if (hashCode == 57 && adType.equals("9")) {
                            if (loadingDialog == null) {
                                loadingDialog = new LoadingDialog(context);
                            }
                            LoadingDialog loadingDialog2 = loadingDialog;
                            Boolean valueOf = loadingDialog2 != null ? Boolean.valueOf(loadingDialog2.isShowing()) : null;
                            if (valueOf != null) {
                                if (!valueOf.booleanValue()) {
                                    try {
                                        LoadingDialog loadingDialog3 = loadingDialog;
                                        if (loadingDialog3 != null) {
                                            loadingDialog3.show();
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("memberId", Integer.valueOf(DBUtil.getMemberId()));
                                linkedHashMap.put("adId", Integer.valueOf(subGamesBean.getGameId()));
                                linkedHashMap.put("gameBrandId", subGamesBean.getAdBrandId());
                                ApiImplService.Companion.getApiImplService().requestLiveGameBGLogin(linkedHashMap).compose(RxUtils.schedulersTransformer()).subscribe(new GameUtils$clickGame$2(context, subGamesBean));
                                return;
                            }
                            Intrinsics.throwNpe();
                            throw null;
                        }
                        return;
                    } else if (!adType.equals("8")) {
                        return;
                    }
                } else if (!adType.equals("3")) {
                    return;
                }
                if (loadingDialog == null) {
                    loadingDialog = new LoadingDialog(context);
                }
                LoadingDialog loadingDialog4 = loadingDialog;
                Boolean valueOf2 = loadingDialog4 != null ? Boolean.valueOf(loadingDialog4.isShowing()) : null;
                if (valueOf2 != null) {
                    if (!valueOf2.booleanValue()) {
                        try {
                            LoadingDialog loadingDialog5 = loadingDialog;
                            if (loadingDialog5 != null) {
                                loadingDialog5.show();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if ("1".equals(subGamesBean.getAdBrandId())) {
                        str = GAME_BINGBING_TOKEN;
                    } else {
                        str = GAME_DASHENG_WEBAPP;
                        if (Intrinsics.areEqual("8", subGamesBean.getAdType())) {
                            str = GAME_DASHENG_H5;
                        }
                    }
                    String adBrandId = subGamesBean.getAdBrandId();
                    Intrinsics.checkExpressionValueIsNotNull(adBrandId, "gamesBean.adBrandId");
                    String adGameId = subGamesBean.getAdGameId();
                    Intrinsics.checkExpressionValueIsNotNull(adGameId, "gamesBean.adGameId");
                    requestGameResponse(str, adBrandId, adGameId, subGamesBean.getAdType(), new GameUtils$clickGame$1(subGamesBean, context));
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            } else if (adType.equals("2")) {
                AppUtil.startActionView(subGamesBean.getOpenType(), subGamesBean.getAdLink(), context);
            }
        }
    }

    public final void requestGameResponse(String str, String str2, String str3, String str4, RequestGameResponseListener requestGameResponseListener) {
        Intrinsics.checkParameterIsNotNull(str, "type");
        Intrinsics.checkParameterIsNotNull(str2, "gameBrandId");
        Intrinsics.checkParameterIsNotNull(str3, "gameId");
        Intrinsics.checkParameterIsNotNull(requestGameResponseListener, "gameTokenListener");
        if (Intrinsics.areEqual(str, GAME_BINGBING_TOKEN)) {
            ApiImplService.Companion.getApiImplService().requestGameBingBingToken(str2).compose(RxUtils.schedulersTransformer()).subscribe(new GameUtils$requestGameResponse$1(requestGameResponseListener));
        } else if (Intrinsics.areEqual(str, GAME_DASHENG_WEBAPP)) {
            ApiImplService.Companion.getApiImplService().requestGameDaShengWebapp(DBUtil.getMemberId(), str3).compose(RxUtils.schedulersTransformer()).subscribe(new GameUtils$requestGameResponse$2(requestGameResponseListener));
        } else if (Intrinsics.areEqual(str, GAME_DASHENG_H5)) {
            ApiImplService.Companion.getApiImplService().requestGameDaShengH5(DBUtil.getMemberId(), str3, Intrinsics.areEqual("8", str4) ? 2 : 1).compose(RxUtils.schedulersTransformer()).subscribe(new GameUtils$requestGameResponse$3(requestGameResponseListener));
        }
    }
}
