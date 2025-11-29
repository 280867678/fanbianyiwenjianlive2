package com.seven.movie.pay.mvp.model.data;

import android.app.Activity;
import android.content.res.Resources;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.pay.bean.rep.SVipDesp;
import com.seven.movie.pay.C5080R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*J\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u0005R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\b¨\u0006."}, m104d2 = {"Lcom/seven/movie/pay/mvp/model/data/VipLabelDataHelper;", "", "()V", "isOpenSoon", "", "", "()Ljava/util/List;", "setOpenSoon", "(Ljava/util/List;)V", "isSSvip", "setSSvip", "isSSvipSSvip", "setSSvipSSvip", "isSvip", "setSvip", "isSvipSSvip", "setSvipSSvip", "isWalletOpenSoon", "setWalletOpenSoon", "isvip", "getIsvip", "setIsvip", "isvipSSvip", "getIsvipSSvip", "setIsvipSSvip", "ssvipIcons", "", "getSsvipIcons", "setSsvipIcons", "svipIcons", "getSvipIcons", "setSvipIcons", "vipIcons", "getVipIcons", "setVipIcons", "walletIcons", "getWalletIcons", "setWalletIcons", "getSSVipData", "Lcom/seven/movie/commonservice/pay/bean/rep/SVipDesp;", "isLouFeng", "rate", "", "getSvipData", "getVipData", "getWalletData", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class VipLabelDataHelper {
    public static final VipLabelDataHelper INSTANCE = new VipLabelDataHelper();
    @NotNull
    private static List<Boolean> isOpenSoon;
    @NotNull
    private static List<Boolean> isSSvip;
    @NotNull
    private static List<Boolean> isSSvipSSvip;
    @NotNull
    private static List<Boolean> isSvip;
    @NotNull
    private static List<Boolean> isSvipSSvip;
    @NotNull
    private static List<Boolean> isWalletOpenSoon;
    @NotNull
    private static List<Boolean> isvip;
    @NotNull
    private static List<Boolean> isvipSSvip;
    @NotNull
    private static List<Integer> ssvipIcons;
    @NotNull
    private static List<Integer> svipIcons;
    @NotNull
    private static List<Integer> vipIcons;
    @NotNull
    private static List<Integer> walletIcons;

    static {
        List<Integer> listOf;
        List<Integer> listOf2;
        List<Integer> listOf3;
        List<Boolean> listOf4;
        List<Boolean> listOf5;
        List<Boolean> listOf6;
        List<Boolean> listOf7;
        List<Boolean> listOf8;
        List<Boolean> listOf9;
        List<Boolean> listOf10;
        List<Boolean> listOf11;
        List<Integer> listOf12;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(C5080R.mipmap.rchg_vip_privil_lf_car), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_pay), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_sign_svip), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_activity), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_top), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_ticket), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_chat), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_profile), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_comment), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_viewing), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_downloda), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_lf_upload)});
        svipIcons = listOf;
        listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(C5080R.mipmap.rchg_vip_privil_lf_lock), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_pay), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_sign_vip), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_viewing), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_downloda), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_tv), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_lf_upload)});
        vipIcons = listOf2;
        listOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(C5080R.mipmap.rchg_vip_privil_lf_car), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_pay), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_sign_ssvip), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_activity), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_top), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_ticket), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_chat), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_profile), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_comment), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_viewing), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_downloda), Integer.valueOf(C5080R.mipmap.rchg_vip_privil_lf_upload)});
        ssvipIcons = listOf3;
        listOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, true, true, true, true, true, true, true, true, false, false, false});
        isSvip = listOf4;
        listOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, false, false, false, false, false, false, false, false, false, false, false});
        isOpenSoon = listOf5;
        listOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, false, false, false, false, false, false, false, false, false, false, false});
        isSvipSSvip = listOf6;
        listOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, false, false, false, false, false, false});
        isvip = listOf7;
        listOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, false, false, false, false, false, false});
        isWalletOpenSoon = listOf8;
        listOf9 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, false, false, false, false, false, false});
        isvipSSvip = listOf9;
        listOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, false, false, false, true, true, true, true, true, false, false, false});
        isSSvip = listOf10;
        listOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{false, true, true, true, false, false, false, false, false, false, false, false});
        isSSvipSSvip = listOf11;
        listOf12 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(C5080R.mipmap.rchg_wallet_use_live), Integer.valueOf(C5080R.mipmap.rchg_wallet_use_game), Integer.valueOf(C5080R.mipmap.rchg_wallet_use_commu), Integer.valueOf(C5080R.mipmap.rchg_wallet_use_buy), Integer.valueOf(C5080R.mipmap.rchg_wallet_use_lf)});
        walletIcons = listOf12;
    }

    private VipLabelDataHelper() {
    }

    @NotNull
    public final List<Integer> getSvipIcons() {
        return svipIcons;
    }

    public final void setSvipIcons(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        svipIcons = list;
    }

    @NotNull
    public final List<Integer> getVipIcons() {
        return vipIcons;
    }

    public final void setVipIcons(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        vipIcons = list;
    }

    @NotNull
    public final List<Integer> getSsvipIcons() {
        return ssvipIcons;
    }

    public final void setSsvipIcons(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        ssvipIcons = list;
    }

    @NotNull
    public final List<Boolean> isSvip() {
        return isSvip;
    }

    public final void setSvip(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isSvip = list;
    }

    @NotNull
    public final List<Boolean> isOpenSoon() {
        return isOpenSoon;
    }

    public final void setOpenSoon(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isOpenSoon = list;
    }

    @NotNull
    public final List<Boolean> isSvipSSvip() {
        return isSvipSSvip;
    }

    public final void setSvipSSvip(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isSvipSSvip = list;
    }

    @NotNull
    public final List<Boolean> getIsvip() {
        return isvip;
    }

    public final void setIsvip(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isvip = list;
    }

    @NotNull
    public final List<Boolean> isWalletOpenSoon() {
        return isWalletOpenSoon;
    }

    public final void setWalletOpenSoon(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isWalletOpenSoon = list;
    }

    @NotNull
    public final List<Boolean> getIsvipSSvip() {
        return isvipSSvip;
    }

    public final void setIsvipSSvip(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isvipSSvip = list;
    }

    @NotNull
    public final List<Boolean> isSSvip() {
        return isSSvip;
    }

    public final void setSSvip(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isSSvip = list;
    }

    @NotNull
    public final List<Boolean> isSSvipSSvip() {
        return isSSvipSSvip;
    }

    public final void setSSvipSSvip(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        isSSvipSSvip = list;
    }

    @NotNull
    public final List<Integer> getWalletIcons() {
        return walletIcons;
    }

    public final void setWalletIcons(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        walletIcons = list;
    }

    @NotNull
    public final List<SVipDesp> getSvipData(boolean z, @NotNull String rate) {
        String str;
        Resources resources;
        Intrinsics.checkNotNullParameter(rate, "rate");
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        String[] stringArray = (topActivity == null || (resources = topActivity.getResources()) == null) ? null : resources.getStringArray(C5080R.array.svip_des);
        ArrayList arrayList = new ArrayList();
        int size = svipIcons.size();
        for (int i = 0; i < size; i++) {
            if (z || i != 0) {
                SVipDesp sVipDesp = new SVipDesp();
                boolean z2 = true;
                if (i == 1) {
                    sVipDesp.setName(rate);
                } else {
                    if (stringArray == null || (str = stringArray[i]) == null) {
                        str = "";
                    }
                    sVipDesp.setName(str);
                }
                sVipDesp.setIconResId(svipIcons.get(i).intValue());
                sVipDesp.setSvip(isSvip.get(i).booleanValue());
                sVipDesp.setOpenSoon(isOpenSoon.get(i).booleanValue());
                if (!z || i != 0) {
                    z2 = false;
                }
                sVipDesp.setLouFeng(z2);
                arrayList.add(sVipDesp);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<SVipDesp> getVipData(boolean z, @NotNull String rate) {
        String str;
        Resources resources;
        Intrinsics.checkNotNullParameter(rate, "rate");
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        String[] stringArray = (topActivity == null || (resources = topActivity.getResources()) == null) ? null : resources.getStringArray(C5080R.array.vip_des);
        ArrayList arrayList = new ArrayList();
        int size = vipIcons.size();
        for (int i = 0; i < size; i++) {
            if (z || i != 0) {
                SVipDesp sVipDesp = new SVipDesp();
                boolean z2 = true;
                if (i == 1) {
                    sVipDesp.setName(rate);
                } else {
                    if (stringArray == null || (str = stringArray[i]) == null) {
                        str = "";
                    }
                    sVipDesp.setName(str);
                }
                sVipDesp.setIconResId(vipIcons.get(i).intValue());
                sVipDesp.setSvip(isvip.get(i).booleanValue());
                if (!z || i != 0) {
                    z2 = false;
                }
                sVipDesp.setLouFeng(z2);
                arrayList.add(sVipDesp);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<SVipDesp> getSSVipData(boolean z, @NotNull String rate) {
        String str;
        Resources resources;
        Intrinsics.checkNotNullParameter(rate, "rate");
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        String[] stringArray = (topActivity == null || (resources = topActivity.getResources()) == null) ? null : resources.getStringArray(C5080R.array.ssvip_des);
        ArrayList arrayList = new ArrayList();
        int size = ssvipIcons.size();
        for (int i = 0; i < size; i++) {
            if (z || i != 0) {
                SVipDesp sVipDesp = new SVipDesp();
                boolean z2 = true;
                if (i == 1) {
                    sVipDesp.setName(rate);
                } else {
                    if (stringArray == null || (str = stringArray[i]) == null) {
                        str = "";
                    }
                    sVipDesp.setName(str);
                }
                sVipDesp.setIconResId(ssvipIcons.get(i).intValue());
                sVipDesp.setSvip(isSSvip.get(i).booleanValue());
                sVipDesp.setSSvip(isSSvipSSvip.get(i).booleanValue());
                if (!z || i != 0) {
                    z2 = false;
                }
                sVipDesp.setLouFeng(z2);
                arrayList.add(sVipDesp);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<SVipDesp> getWalletData(boolean z) {
        String str;
        Resources resources;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        String[] stringArray = (topActivity == null || (resources = topActivity.getResources()) == null) ? null : resources.getStringArray(C5080R.array.wallet_des);
        ArrayList arrayList = new ArrayList();
        int size = walletIcons.size();
        for (int i = 0; i < size; i++) {
            if (z || i != vipIcons.size() - 1) {
                SVipDesp sVipDesp = new SVipDesp();
                if (stringArray == null || (str = stringArray[i]) == null) {
                    str = "";
                }
                sVipDesp.setName(str);
                sVipDesp.setIconResId(walletIcons.get(i).intValue());
                sVipDesp.setSvip(isWalletOpenSoon.get(i).booleanValue());
                sVipDesp.setOpenSoon(isWalletOpenSoon.get(i).booleanValue());
                arrayList.add(sVipDesp);
            }
        }
        return arrayList;
    }
}
