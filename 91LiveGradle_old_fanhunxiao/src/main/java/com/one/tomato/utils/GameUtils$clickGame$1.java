package com.one.tomato.utils;

import android.content.Context;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.dialog.LoadingDialog;
import com.one.tomato.entity.GameBingBingToken;
import com.one.tomato.entity.GameDaShengH5;
import com.one.tomato.entity.GameDaShengWebapp;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.thirdpart.webapp.WebAppUtil;
import com.one.tomato.utils.GameUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.totfq.liverr.R;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections._Collections;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: GameUtils.kt */
public final class GameUtils$clickGame$1 implements GameUtils.RequestGameResponseListener {
    final /* synthetic */ Context $context;
    final /* synthetic */ SubGamesBean $gamesBean;

    GameUtils$clickGame$1(SubGamesBean subGamesBean, Context context) {
        this.$gamesBean = subGamesBean;
        this.$context = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01da  */
    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestGameBingBingToken(GameBingBingToken gameBingBingToken) {
        List list;
        Object[] array;
        boolean z;
        Intrinsics.checkParameterIsNotNull(gameBingBingToken, "gameBingBingToken");
        GameUtils gameUtils = GameUtils.INSTANCE;
        LoadingDialog loadingDialog = GameUtils.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        String adLink = this.$gamesBean.getAdLink();
        Intrinsics.checkExpressionValueIsNotNull(adLink, "gamesBean.adLink");
        boolean z2 = false;
        List<String> split = new Regex(";").split(adLink, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (listIterator.previous().length() == 0) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (!z) {
                    list = _Collections.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
            array = list.toArray(new String[0]);
            if (array == null) {
                String[] strArr = (String[]) array;
                if (strArr.length >= 4) {
                    GameUtils gameUtils2 = GameUtils.INSTANCE;
                    Function1 function1 = GameUtils.clickWebAppListener;
                    if (function1 != null) {
                        Unit unit = (Unit) function1.invoke(this.$gamesBean);
                    }
                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("alias", strArr[0]);
                    hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, strArr[1]);
                    hashMap.put("host", strArr[2]);
                    hashMap.put("key", strArr[3]);
                    HashMap<String, String> hashMap2 = new HashMap<>();
                    String adGameId = this.$gamesBean.getAdGameId();
                    Intrinsics.checkExpressionValueIsNotNull(adGameId, "gamesBean.adGameId");
                    hashMap2.put("game_id", adGameId);
                    String adGameFlag = this.$gamesBean.getAdGameFlag();
                    if (adGameFlag == null) {
                        adGameFlag = "";
                    }
                    hashMap2.put("game_path", adGameFlag);
                    String str = gameBingBingToken.gameChannel;
                    Intrinsics.checkExpressionValueIsNotNull(str, "gameBingBingToken.gameChannel");
                    hashMap2.put("appid", str);
                    String str2 = gameBingBingToken.platformId;
                    Intrinsics.checkExpressionValueIsNotNull(str2, "gameBingBingToken.platformId");
                    hashMap2.put("platform", str2);
                    String str3 = gameBingBingToken.token;
                    Intrinsics.checkExpressionValueIsNotNull(str3, "gameBingBingToken.token");
                    hashMap2.put("token", str3);
                    hashMap2.put("account", String.valueOf(DBUtil.getMemberId()));
                    hashMap2.put("tourist", "0");
                    GameUtils gameUtils3 = GameUtils.INSTANCE;
                    if (GameUtils.webAppUtil == null) {
                        GameUtils gameUtils4 = GameUtils.INSTANCE;
                        GameUtils.webAppUtil = new WebAppUtil();
                    }
                    if (Intrinsics.areEqual(this.$gamesBean.getAdType(), "3")) {
                        GameUtils gameUtils5 = GameUtils.INSTANCE;
                        WebAppUtil webAppUtil = GameUtils.webAppUtil;
                        if (webAppUtil != null) {
                            webAppUtil.startWebAppActivity(this.$context, hashMap, hashMap2);
                        }
                    } else if (Intrinsics.areEqual(this.$gamesBean.getAdType(), "8")) {
                        String str4 = this.$gamesBean.getAdGameLink() + "/?" + "game_id=" + this.$gamesBean.getAdGameId() + "&appid=" + gameBingBingToken.gameChannel + "&platform=" + gameBingBingToken.platformId + "&account=" + String.valueOf(DBUtil.getMemberId()) + "&token=" + URLEncoder.encode(gameBingBingToken.token, EncryptUtil.CHARSET) + "&tourist=0";
                        GameUtils gameUtils6 = GameUtils.INSTANCE;
                        WebAppUtil webAppUtil2 = GameUtils.webAppUtil;
                        if (webAppUtil2 != null) {
                            Context context = this.$context;
                            if (this.$gamesBean.getAdGameDirection() == 1) {
                                z2 = true;
                            }
                            webAppUtil2.startWebGameActivity(context, hashMap, z2, str4);
                        }
                    }
                    String adGameId2 = this.$gamesBean.getAdGameId();
                    Intrinsics.checkExpressionValueIsNotNull(adGameId2, "gamesBean.adGameId");
                    DataUploadUtil.uploadAD(Integer.parseInt(adGameId2), 2);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        list = CollectionsKt__CollectionsKt.emptyList();
        array = list.toArray(new String[0]);
        if (array == null) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e9  */
    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestGameDaShengWebapp(GameDaShengWebapp gameDaShengWebapp) {
        List list;
        Object[] array;
        boolean z;
        Intrinsics.checkParameterIsNotNull(gameDaShengWebapp, "gameDaShengWebapp");
        GameUtils gameUtils = GameUtils.INSTANCE;
        LoadingDialog loadingDialog = GameUtils.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        String adLink = this.$gamesBean.getAdLink();
        Intrinsics.checkExpressionValueIsNotNull(adLink, "gamesBean.adLink");
        List<String> split = new Regex(";").split(adLink, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (listIterator.previous().length() == 0) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (!z) {
                    list = _Collections.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
            array = list.toArray(new String[0]);
            if (array == null) {
                String[] strArr = (String[]) array;
                if (strArr.length >= 4) {
                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("alias", strArr[0]);
                    hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, strArr[1]);
                    hashMap.put("host", strArr[2]);
                    hashMap.put("key", strArr[3]);
                    HashMap<String, String> hashMap2 = new HashMap<>();
                    String str = gameDaShengWebapp.params;
                    Intrinsics.checkExpressionValueIsNotNull(str, "gameDaShengWebapp.params");
                    hashMap2.put("params", str);
                    GameUtils gameUtils2 = GameUtils.INSTANCE;
                    if (GameUtils.webAppUtil == null) {
                        GameUtils gameUtils3 = GameUtils.INSTANCE;
                        GameUtils.webAppUtil = new WebAppUtil();
                    }
                    if (Intrinsics.areEqual(this.$gamesBean.getAdType(), "3")) {
                        GameUtils gameUtils4 = GameUtils.INSTANCE;
                        WebAppUtil webAppUtil = GameUtils.webAppUtil;
                        if (webAppUtil != null) {
                            webAppUtil.startWebAppActivity(this.$context, hashMap, hashMap2);
                        }
                    }
                    String adGameId = this.$gamesBean.getAdGameId();
                    Intrinsics.checkExpressionValueIsNotNull(adGameId, "gamesBean.adGameId");
                    DataUploadUtil.uploadAD(Integer.parseInt(adGameId), 2);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        list = CollectionsKt__CollectionsKt.emptyList();
        array = list.toArray(new String[0]);
        if (array == null) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e1  */
    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestGameDaShengH5(GameDaShengH5 gameDaShengH5) {
        List list;
        Object[] array;
        boolean z;
        Intrinsics.checkParameterIsNotNull(gameDaShengH5, "gameDaShengH5");
        GameUtils gameUtils = GameUtils.INSTANCE;
        LoadingDialog loadingDialog = GameUtils.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        String adLink = this.$gamesBean.getAdLink();
        Intrinsics.checkExpressionValueIsNotNull(adLink, "gamesBean.adLink");
        boolean z2 = false;
        List<String> split = new Regex(";").split(adLink, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                if (listIterator.previous().length() == 0) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (!z) {
                    list = _Collections.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
            array = list.toArray(new String[0]);
            if (array == null) {
                String[] strArr = (String[]) array;
                if (strArr.length >= 4) {
                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("alias", strArr[0]);
                    hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, strArr[1]);
                    hashMap.put("host", strArr[2]);
                    hashMap.put("key", strArr[3]);
                    GameUtils gameUtils2 = GameUtils.INSTANCE;
                    if (GameUtils.webAppUtil == null) {
                        GameUtils gameUtils3 = GameUtils.INSTANCE;
                        GameUtils.webAppUtil = new WebAppUtil();
                    }
                    if (Intrinsics.areEqual(this.$gamesBean.getAdType(), "8")) {
                        GameUtils gameUtils4 = GameUtils.INSTANCE;
                        WebAppUtil webAppUtil = GameUtils.webAppUtil;
                        if (webAppUtil != null) {
                            Context context = this.$context;
                            if (this.$gamesBean.getAdGameDirection() == 1) {
                                z2 = true;
                            }
                            webAppUtil.startWebGameActivity(context, hashMap, z2, gameDaShengH5.url);
                        }
                    }
                    String adGameId = this.$gamesBean.getAdGameId();
                    Intrinsics.checkExpressionValueIsNotNull(adGameId, "gamesBean.adGameId");
                    DataUploadUtil.uploadAD(Integer.parseInt(adGameId), 2);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        list = CollectionsKt__CollectionsKt.emptyList();
        array = list.toArray(new String[0]);
        if (array == null) {
        }
    }

    @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
    public void requestFail() {
        GameUtils gameUtils = GameUtils.INSTANCE;
        LoadingDialog loadingDialog = GameUtils.loadingDialog;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        ToastUtil.showCenterToast((int) R.string.post_comment_load_fail);
    }
}
