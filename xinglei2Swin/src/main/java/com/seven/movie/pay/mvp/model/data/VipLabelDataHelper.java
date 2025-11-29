package com.seven.movie.pay.mvp.model.data;

import android.app.Activity;
import android.content.res.Resources;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.pay.bean.rep.SVipDesp;
import com.seven.movie.pay.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*J\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*J\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*J\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u00042\u0006\u0010(\u001a\u00020\u0005R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR \u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\b¨\u0006."}, d2 = {"Lcom/seven/movie/pay/mvp/model/data/VipLabelDataHelper;", "", "()V", "isOpenSoon", "", "", "()Ljava/util/List;", "setOpenSoon", "(Ljava/util/List;)V", "isSSvip", "setSSvip", "isSSvipSSvip", "setSSvipSSvip", "isSvip", "setSvip", "isSvipSSvip", "setSvipSSvip", "isWalletOpenSoon", "setWalletOpenSoon", "isvip", "getIsvip", "setIsvip", "isvipSSvip", "getIsvipSSvip", "setIsvipSSvip", "ssvipIcons", "", "getSsvipIcons", "setSsvipIcons", "svipIcons", "getSvipIcons", "setSvipIcons", "vipIcons", "getVipIcons", "setVipIcons", "walletIcons", "getWalletIcons", "setWalletIcons", "getSSVipData", "Lcom/seven/movie/commonservice/pay/bean/rep/SVipDesp;", "isLouFeng", "rate", "", "getSvipData", "getVipData", "getWalletData", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
    private static List<Integer> ssvipIcons = CollectionsKt__CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.mipmap.rchg_vip_privil_lf_car), Integer.valueOf(R.mipmap.rchg_vip_privil_pay), Integer.valueOf(R.mipmap.rchg_vip_privil_sign_ssvip), Integer.valueOf(R.mipmap.rchg_vip_privil_activity), Integer.valueOf(R.mipmap.rchg_vip_privil_top), Integer.valueOf(R.mipmap.rchg_vip_privil_ticket), Integer.valueOf(R.mipmap.rchg_vip_privil_chat), Integer.valueOf(R.mipmap.rchg_vip_privil_profile), Integer.valueOf(R.mipmap.rchg_vip_privil_comment), Integer.valueOf(R.mipmap.rchg_vip_privil_viewing), Integer.valueOf(R.mipmap.rchg_vip_privil_downloda), Integer.valueOf(R.mipmap.rchg_vip_privil_tv)});
    @NotNull
    private static List<Integer> svipIcons;
    @NotNull
    private static List<Integer> vipIcons = CollectionsKt__CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.mipmap.rchg_vip_privil_lf_lock), Integer.valueOf(R.mipmap.rchg_vip_privil_pay), Integer.valueOf(R.mipmap.rchg_vip_privil_sign_vip), Integer.valueOf(R.mipmap.rchg_vip_privil_viewing), Integer.valueOf(R.mipmap.rchg_vip_privil_downloda), Integer.valueOf(R.mipmap.rchg_vip_privil_tv)});
    @NotNull
    private static List<Integer> walletIcons = CollectionsKt__CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.mipmap.rchg_wallet_use_live), Integer.valueOf(R.mipmap.rchg_wallet_use_game), Integer.valueOf(R.mipmap.rchg_wallet_use_commu), Integer.valueOf(R.mipmap.rchg_wallet_use_buy), Integer.valueOf(R.mipmap.rchg_wallet_use_lf)});

    static {
        r1 = new Integer[12];
        Integer valueOf = Integer.valueOf(R.mipmap.rchg_vip_privil_lf_car);
        Boolean valueOf2 = Boolean.valueOf(false);
        r1[0] = valueOf;
        valueOf = Integer.valueOf(R.mipmap.rchg_vip_privil_pay);
        Boolean valueOf3 = Boolean.valueOf(true);
        r1[1] = valueOf;
        r1[2] = Integer.valueOf(R.mipmap.rchg_vip_privil_sign_svip);
        r1[3] = Integer.valueOf(R.mipmap.rchg_vip_privil_activity);
        r1[4] = Integer.valueOf(R.mipmap.rchg_vip_privil_top);
        r1[5] = Integer.valueOf(R.mipmap.rchg_vip_privil_ticket);
        r1[6] = Integer.valueOf(R.mipmap.rchg_vip_privil_chat);
        r1[7] = Integer.valueOf(R.mipmap.rchg_vip_privil_profile);
        r1[8] = Integer.valueOf(R.mipmap.rchg_vip_privil_comment);
        r1[9] = Integer.valueOf(R.mipmap.rchg_vip_privil_viewing);
        r1[10] = Integer.valueOf(R.mipmap.rchg_vip_privil_downloda);
        r1[11] = Integer.valueOf(R.mipmap.rchg_vip_privil_tv);
        svipIcons = CollectionsKt__CollectionsKt.listOf(r1);
        isSvip = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf3, valueOf3, valueOf3, valueOf3, valueOf3, valueOf3, valueOf3, valueOf3, valueOf2, valueOf2, valueOf2});
        isOpenSoon = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2});
        isSvipSSvip = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2});
        isvip = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2});
        isWalletOpenSoon = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2});
        isvipSSvip = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2});
        isSSvip = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf2, valueOf2, valueOf2, valueOf3, valueOf3, valueOf3, valueOf3, valueOf3, valueOf2, valueOf2, valueOf2});
        isSSvipSSvip = CollectionsKt__CollectionsKt.listOf(new Boolean[]{valueOf2, valueOf3, valueOf3, valueOf3, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2, valueOf2});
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
    public final List<SVipDesp> getSvipData(boolean z, @NotNull String str) {
        String[] stringArray;
        List arrayList;
        int size;
        int i;
        SVipDesp sVipDesp;
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(str, "rate");
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            Resources resources = topActivity.getResources();
            if (resources != null) {
                stringArray = resources.getStringArray(R.array.svip_des);
                arrayList = new ArrayList();
                size = svipIcons.size();
                i = 0;
                while (i < size) {
                    if (z || i != 0) {
                        sVipDesp = new SVipDesp();
                        z2 = true;
                        if (i != 1) {
                            sVipDesp.setName(str);
                        } else {
                            if (stringArray != null) {
                                str2 = stringArray[i];
                                if (str2 != null) {
                                    sVipDesp.setName(str2);
                                }
                            }
                            str2 = "";
                            sVipDesp.setName(str2);
                        }
                        sVipDesp.setIconResId(((Number) svipIcons.get(i)).intValue());
                        sVipDesp.setSvip(((Boolean) isSvip.get(i)).booleanValue());
                        sVipDesp.setOpenSoon(((Boolean) isOpenSoon.get(i)).booleanValue());
                        if (z || i != 0) {
                            z2 = false;
                        }
                        sVipDesp.setLouFeng(z2);
                        arrayList.add(sVipDesp);
                    }
                    i++;
                }
                return arrayList;
            }
        }
        stringArray = null;
        arrayList = new ArrayList();
        size = svipIcons.size();
        i = 0;
        while (i < size) {
            if (!z) {
            }
            sVipDesp = new SVipDesp();
            z2 = true;
            if (i != 1) {
                if (stringArray != null) {
                    str2 = stringArray[i];
                    if (str2 != null) {
                        sVipDesp.setName(str2);
                    }
                }
                str2 = "";
                sVipDesp.setName(str2);
            } else {
                sVipDesp.setName(str);
            }
            sVipDesp.setIconResId(((Number) svipIcons.get(i)).intValue());
            sVipDesp.setSvip(((Boolean) isSvip.get(i)).booleanValue());
            sVipDesp.setOpenSoon(((Boolean) isOpenSoon.get(i)).booleanValue());
            if (z) {
            }
            z2 = false;
            sVipDesp.setLouFeng(z2);
            arrayList.add(sVipDesp);
            i++;
        }
        return arrayList;
    }

    @NotNull
    public final List<SVipDesp> getVipData(boolean z, @NotNull String str) {
        String[] stringArray;
        List arrayList;
        int size;
        int i;
        SVipDesp sVipDesp;
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(str, "rate");
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            Resources resources = topActivity.getResources();
            if (resources != null) {
                stringArray = resources.getStringArray(R.array.vip_des);
                arrayList = new ArrayList();
                size = vipIcons.size();
                i = 0;
                while (i < size) {
                    if (z || i != 0) {
                        sVipDesp = new SVipDesp();
                        z2 = true;
                        if (i != 1) {
                            sVipDesp.setName(str);
                        } else {
                            if (stringArray != null) {
                                str2 = stringArray[i];
                                if (str2 != null) {
                                    sVipDesp.setName(str2);
                                }
                            }
                            str2 = "";
                            sVipDesp.setName(str2);
                        }
                        sVipDesp.setIconResId(((Number) vipIcons.get(i)).intValue());
                        sVipDesp.setSvip(((Boolean) isvip.get(i)).booleanValue());
                        if (z || i != 0) {
                            z2 = false;
                        }
                        sVipDesp.setLouFeng(z2);
                        arrayList.add(sVipDesp);
                    }
                    i++;
                }
                return arrayList;
            }
        }
        stringArray = null;
        arrayList = new ArrayList();
        size = vipIcons.size();
        i = 0;
        while (i < size) {
            if (!z) {
            }
            sVipDesp = new SVipDesp();
            z2 = true;
            if (i != 1) {
                if (stringArray != null) {
                    str2 = stringArray[i];
                    if (str2 != null) {
                        sVipDesp.setName(str2);
                    }
                }
                str2 = "";
                sVipDesp.setName(str2);
            } else {
                sVipDesp.setName(str);
            }
            sVipDesp.setIconResId(((Number) vipIcons.get(i)).intValue());
            sVipDesp.setSvip(((Boolean) isvip.get(i)).booleanValue());
            if (z) {
            }
            z2 = false;
            sVipDesp.setLouFeng(z2);
            arrayList.add(sVipDesp);
            i++;
        }
        return arrayList;
    }

    @NotNull
    public final List<SVipDesp> getSSVipData(boolean z, @NotNull String str) {
        String[] stringArray;
        List arrayList;
        int size;
        int i;
        SVipDesp sVipDesp;
        boolean z2;
        String str2;
        Intrinsics.checkNotNullParameter(str, "rate");
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            Resources resources = topActivity.getResources();
            if (resources != null) {
                stringArray = resources.getStringArray(R.array.ssvip_des);
                arrayList = new ArrayList();
                size = ssvipIcons.size();
                i = 0;
                while (i < size) {
                    if (z || i != 0) {
                        sVipDesp = new SVipDesp();
                        z2 = true;
                        if (i != 1) {
                            sVipDesp.setName(str);
                        } else {
                            if (stringArray != null) {
                                str2 = stringArray[i];
                                if (str2 != null) {
                                    sVipDesp.setName(str2);
                                }
                            }
                            str2 = "";
                            sVipDesp.setName(str2);
                        }
                        sVipDesp.setIconResId(((Number) ssvipIcons.get(i)).intValue());
                        sVipDesp.setSvip(((Boolean) isSSvip.get(i)).booleanValue());
                        sVipDesp.setSSvip(((Boolean) isSSvipSSvip.get(i)).booleanValue());
                        if (z || i != 0) {
                            z2 = false;
                        }
                        sVipDesp.setLouFeng(z2);
                        arrayList.add(sVipDesp);
                    }
                    i++;
                }
                return arrayList;
            }
        }
        stringArray = null;
        arrayList = new ArrayList();
        size = ssvipIcons.size();
        i = 0;
        while (i < size) {
            if (!z) {
            }
            sVipDesp = new SVipDesp();
            z2 = true;
            if (i != 1) {
                if (stringArray != null) {
                    str2 = stringArray[i];
                    if (str2 != null) {
                        sVipDesp.setName(str2);
                    }
                }
                str2 = "";
                sVipDesp.setName(str2);
            } else {
                sVipDesp.setName(str);
            }
            sVipDesp.setIconResId(((Number) ssvipIcons.get(i)).intValue());
            sVipDesp.setSvip(((Boolean) isSSvip.get(i)).booleanValue());
            sVipDesp.setSSvip(((Boolean) isSSvipSSvip.get(i)).booleanValue());
            if (z) {
            }
            z2 = false;
            sVipDesp.setLouFeng(z2);
            arrayList.add(sVipDesp);
            i++;
        }
        return arrayList;
    }

    @NotNull
    public final List<SVipDesp> getWalletData(boolean z) {
        String[] stringArray;
        List arrayList;
        int i;
        int size;
        SVipDesp sVipDesp;
        String str;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        if (topActivity != null) {
            Resources resources = topActivity.getResources();
            if (resources != null) {
                stringArray = resources.getStringArray(R.array.wallet_des);
                arrayList = new ArrayList();
                i = 0;
                size = walletIcons.size();
                while (i < size) {
                    if (z || i != vipIcons.size() - 1) {
                        sVipDesp = new SVipDesp();
                        if (stringArray != null) {
                            str = stringArray[i];
                            if (str != null) {
                                sVipDesp.setName(str);
                                sVipDesp.setIconResId(((Number) walletIcons.get(i)).intValue());
                                sVipDesp.setSvip(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
                                sVipDesp.setOpenSoon(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
                                arrayList.add(sVipDesp);
                            }
                        }
                        str = "";
                        sVipDesp.setName(str);
                        sVipDesp.setIconResId(((Number) walletIcons.get(i)).intValue());
                        sVipDesp.setSvip(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
                        sVipDesp.setOpenSoon(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
                        arrayList.add(sVipDesp);
                    }
                    i++;
                }
                return arrayList;
            }
        }
        stringArray = null;
        arrayList = new ArrayList();
        i = 0;
        size = walletIcons.size();
        while (i < size) {
            if (!z) {
            }
            sVipDesp = new SVipDesp();
            if (stringArray != null) {
                str = stringArray[i];
                if (str != null) {
                    sVipDesp.setName(str);
                    sVipDesp.setIconResId(((Number) walletIcons.get(i)).intValue());
                    sVipDesp.setSvip(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
                    sVipDesp.setOpenSoon(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
                    arrayList.add(sVipDesp);
                    i++;
                }
            }
            str = "";
            sVipDesp.setName(str);
            sVipDesp.setIconResId(((Number) walletIcons.get(i)).intValue());
            sVipDesp.setSvip(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
            sVipDesp.setOpenSoon(((Boolean) isWalletOpenSoon.get(i)).booleanValue());
            arrayList.add(sVipDesp);
            i++;
        }
        return arrayList;
    }
}
