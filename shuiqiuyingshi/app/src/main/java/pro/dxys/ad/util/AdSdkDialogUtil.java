package pro.dxys.ad.util;

import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.kuaishou.weapon.p0.C0171;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import pro.dxys.ad.AdSdk;
import pro.dxys.ad.bean.AdSdkConfigBean;
import pro.dxys.ad.util.AdSdkLogger;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002@ABG\u0012\u0006\u00107\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\u0006\u0010,\u001a\u00020\u0002\u0012\u0006\u00105\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b>\u0010?J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u000e\u0010\u0012J%\u0010\u0016\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u001dJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0019\u0010(\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010,\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u0019\u0010/\u001a\u00020.8\u0006@\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R\u0019\u00105\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b6\u0010+R\u0019\u00107\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\b8\u0010+R&\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u000b09j\b\u0012\u0004\u0012\u00020\u000b`:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010;R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b<\u0010%\"\u0004\b=\u0010'¨\u0006B"}, d2 = {"Lpro/dxys/ad/util/AdSdkDialogUtil;", "", "", "platform", "", "countGdt", "countCsj", "countKs", "", "addPlatforms", "(Ljava/lang/String;III)V", "Lpro/dxys/ad/util/AdSdkDialogUtil$PlatformBean;", "platformBean", "", "getPlatformShowCycleCount", "(Lpro/dxys/ad/util/AdSdkDialogUtil$PlatformBean;)D", "", "isAddOne", "(Lpro/dxys/ad/util/AdSdkDialogUtil$PlatformBean;Z)D", "", "list_pb", "position", "checkAddLaterIsValid", "(Ljava/util/List;I)Z", "checkShowWhichPlatform", "(Ljava/util/List;)Ljava/lang/String;", "checkShowCount", "(Ljava/lang/String;III)I", "result", "(Ljava/lang/String;)V", TtmlNode.START, "()V", "showWhichPlatform", "success", "failedPlatform", "I", "getCountKs", "()I", "setCountKs", "(I)V", "platform1", "Ljava/lang/String;", "getPlatform1", "()Ljava/lang/String;", "platform2", "getPlatform2", "Lpro/dxys/ad/util/AdSdkDialogUtil$OnShowWhichPlatformLis;", "onLis", "Lpro/dxys/ad/util/AdSdkDialogUtil$OnShowWhichPlatformLis;", "getOnLis", "()Lpro/dxys/ad/util/AdSdkDialogUtil$OnShowWhichPlatformLis;", "getCountGdt", "setCountGdt", "platform3", "getPlatform3", "adType", "getAdType", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getCountCsj", "setCountCsj", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILpro/dxys/ad/util/AdSdkDialogUtil$OnShowWhichPlatformLis;)V", "OnShowWhichPlatformLis", "PlatformBean", "adsdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class AdSdkDialogUtil {
    private final String adType;
    private int countCsj;
    private int countGdt;
    private int countKs;
    private ArrayList<PlatformBean> list_pb = new ArrayList<>();
    private final OnShowWhichPlatformLis onLis;
    private final String platform1;
    private final String platform2;
    private final String platform3;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lpro/dxys/ad/util/AdSdkDialogUtil$OnShowWhichPlatformLis;", "", "", "onGdt", "()V", "onCsj", "onKs", "", "s", "onFailed", "(Ljava/lang/String;)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public interface OnShowWhichPlatformLis {
        void onCsj();

        void onFailed(String str);

        void onGdt();

        void onKs();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0003\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\u0004J\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004\"\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lpro/dxys/ad/util/AdSdkDialogUtil$PlatformBean;", "", "", "component1", "()Ljava/lang/String;", "", "component2", "()I", "platform", "count", "copy", "(Ljava/lang/String;I)Lpro/dxys/ad/util/AdSdkDialogUtil$PlatformBean;", "toString", TTDownloadField.TT_HASHCODE, "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPlatform", "setPlatform", "(Ljava/lang/String;)V", "I", "getCount", "setCount", "(I)V", "<init>", "(Ljava/lang/String;I)V", "adsdk_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public static final class PlatformBean {
        private int count;
        private String platform;

        public PlatformBean(String platform, int i) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.platform = platform;
            this.count = i;
        }

        public static /* synthetic */ PlatformBean copy$default(PlatformBean platformBean, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = platformBean.platform;
            }
            if ((i2 & 2) != 0) {
                i = platformBean.count;
            }
            return platformBean.copy(str, i);
        }

        public final String component1() {
            return this.platform;
        }

        public final int component2() {
            return this.count;
        }

        public final PlatformBean copy(String platform, int i) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            return new PlatformBean(platform, i);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (!(obj instanceof PlatformBean)) {
                    return false;
                }
                PlatformBean platformBean = (PlatformBean) obj;
                return Intrinsics.areEqual(this.platform, platformBean.platform) && this.count == platformBean.count;
            }
            return true;
        }

        public final int getCount() {
            return this.count;
        }

        public final String getPlatform() {
            return this.platform;
        }

        public int hashCode() {
            String str = this.platform;
            return ((str != null ? str.hashCode() : 0) * 31) + this.count;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setPlatform(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.platform = str;
        }

        public String toString() {
            return "PlatformBean(platform=" + this.platform + ", count=" + this.count + ")";
        }
    }

    public AdSdkDialogUtil(String adType, String platform1, String platform2, String platform3, int i, int i2, int i3, OnShowWhichPlatformLis onLis) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(platform1, "platform1");
        Intrinsics.checkNotNullParameter(platform2, "platform2");
        Intrinsics.checkNotNullParameter(platform3, "platform3");
        Intrinsics.checkNotNullParameter(onLis, "onLis");
        this.adType = adType;
        this.platform1 = platform1;
        this.platform2 = platform2;
        this.platform3 = platform3;
        this.countGdt = i;
        this.countCsj = i2;
        this.countKs = i3;
        this.onLis = onLis;
    }

    private final void addPlatforms(String str, int i, int i2, int i3) {
        int hashCode = str.hashCode();
        if (hashCode == 99) {
            if (!str.equals("c") || i2 < 0) {
                return;
            }
            this.list_pb.add(new PlatformBean(str, i2));
        } else if (hashCode == 103) {
            if (!str.equals("g") || i < 0) {
                return;
            }
            this.list_pb.add(new PlatformBean(str, i));
        } else if (hashCode != 107 || !str.equals(C0171.f403) || i3 < 0) {
        } else {
            this.list_pb.add(new PlatformBean(str, i3));
        }
    }

    private final boolean checkAddLaterIsValid(List<PlatformBean> list, int i) {
        double d;
        double d2;
        double d3 = 999999.0d;
        if (list.size() > 0) {
            d = getPlatformShowCycleCount(list.get(0), i == 0);
        } else {
            d = 999999.0d;
        }
        if (list.size() > 1) {
            d2 = getPlatformShowCycleCount(list.get(1), i == 1);
        } else {
            d2 = 999999.0d;
        }
        if (list.size() > 2) {
            d3 = getPlatformShowCycleCount(list.get(2), i == 2);
        }
        if (i == 1) {
            return d2 <= d;
        } else if (i != 2) {
            return true;
        } else {
            return d3 <= d && d3 <= d2;
        }
    }

    private final int checkShowCount(String str, int i, int i2, int i3) {
        int hashCode = str.hashCode();
        if (hashCode != 99) {
            if (hashCode != 103) {
                if (hashCode == 107 && str.equals(C0171.f403)) {
                    return i3;
                }
            } else if (str.equals("g")) {
                return i;
            }
        } else if (str.equals("c")) {
            return i2;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String checkShowWhichPlatform(List<PlatformBean> list) {
        double d;
        double d2;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
        companion.e(this.adType);
        double d3 = 999999.0d;
        int i = 0;
        if (list.size() > 0) {
            d = getPlatformShowCycleCount(list.get(0));
            companion.e("showPlatform:" + list.get(0).getPlatform() + "  " + d);
        } else {
            d = 999999.0d;
        }
        int i2 = 1;
        if (list.size() > 1) {
            d2 = getPlatformShowCycleCount(list.get(1));
            companion.e("showPlatform:" + list.get(1).getPlatform() + "  " + d2);
        } else {
            d2 = 999999.0d;
        }
        if (list.size() > 2) {
            d3 = getPlatformShowCycleCount(list.get(2));
            companion.e("showPlatform:" + list.get(2).getPlatform() + "  " + d3);
        }
        if (d > d2 || d > d3) {
            if (d2 >= d || d2 > d3) {
                if (d3 < d && d3 < d2) {
                    i2 = 2;
                }
            }
            if (!checkAddLaterIsValid(arrayList, i2)) {
                return ((PlatformBean) arrayList.get(i2)).getPlatform();
            }
            ListIterator listIterator = arrayList.listIterator();
            Intrinsics.checkNotNullExpressionValue(listIterator, "list.listIterator()");
            while (listIterator.hasNext()) {
                Object next = listIterator.next();
                Intrinsics.checkNotNullExpressionValue(next, "listIterator.next()");
                PlatformBean platformBean = (PlatformBean) next;
                if (i == i2) {
                    listIterator.remove();
                }
                i++;
            }
            return checkShowWhichPlatform(arrayList);
        }
        i2 = 0;
        if (!checkAddLaterIsValid(arrayList, i2)) {
        }
    }

    private final double getPlatformShowCycleCount(PlatformBean platformBean) {
        return getPlatformShowCycleCount(platformBean, false);
    }

    private final double getPlatformShowCycleCount(PlatformBean platformBean, boolean z) {
        int showCount = AdSdkSPUtil.INSTANCE.getShowCount(this.adType, platformBean.getPlatform());
        if (z) {
            showCount++;
        }
        if (platformBean.getCount() == 0) {
            return 999999.0d;
        }
        return AdSdkBigDecimalUtil.INSTANCE.div(showCount, platformBean.getCount(), 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0020, code lost:
        if (r3.equals("g") != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0029, code lost:
        if (r3.equals("c") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r3.equals(com.kuaishou.weapon.p0.C0171.f403) == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void result(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 99) {
            if (hashCode != 103) {
                if (hashCode == 107) {
                }
            }
        }
        AdSdkConfigBean.Data sConfig = AdSdk.Companion.getSConfig();
        if (sConfig == null) {
            this.onLis.onFailed(AdSdkLogger.Companion.e("pro.dxys.ad.util.ADSdkPlatformUtil.result:广告类型判断错误，请联系对接人员"));
            return;
        }
        if (!(!Intrinsics.areEqual(sConfig.getGdtAppid(), ""))) {
            if (!(!Intrinsics.areEqual(sConfig.getCsjAppid(), ""))) {
                if (!(!Intrinsics.areEqual(sConfig.getKsAppid(), ""))) {
                    return;
                }
                this.onLis.onKs();
                return;
            }
            this.onLis.onCsj();
            return;
        }
        this.onLis.onGdt();
    }

    public final void failedPlatform(String platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        ListIterator<PlatformBean> listIterator = this.list_pb.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "list_pb.listIterator()");
        while (listIterator.hasNext()) {
            PlatformBean next = listIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "listIterator.next()");
            if (Intrinsics.areEqual(next.getPlatform(), platform)) {
                listIterator.remove();
            }
        }
        if (this.list_pb.size() == 0) {
            this.onLis.onFailed(AdSdkLogger.Companion.e("pro.dxys.ad.util.AdSdkPlatformUtil.failedPlatform:广告失败，详情日志过滤adsdk"));
        } else {
            showWhichPlatform();
        }
    }

    public final String getAdType() {
        return this.adType;
    }

    public final int getCountCsj() {
        return this.countCsj;
    }

    public final int getCountGdt() {
        return this.countGdt;
    }

    public final int getCountKs() {
        return this.countKs;
    }

    public final OnShowWhichPlatformLis getOnLis() {
        return this.onLis;
    }

    public final String getPlatform1() {
        return this.platform1;
    }

    public final String getPlatform2() {
        return this.platform2;
    }

    public final String getPlatform3() {
        return this.platform3;
    }

    public final void setCountCsj(int i) {
        this.countCsj = i;
    }

    public final void setCountGdt(int i) {
        this.countGdt = i;
    }

    public final void setCountKs(int i) {
        this.countKs = i;
    }

    public final void showWhichPlatform() {
        Iterator<PlatformBean> it = this.list_pb.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().getCount();
        }
        if (i == 0) {
            Iterator<PlatformBean> it2 = this.list_pb.iterator();
            while (it2.hasNext()) {
                it2.next().setCount(1);
            }
        }
        String checkShowWhichPlatform = checkShowWhichPlatform(this.list_pb);
        AdSdkLogger.Companion companion = AdSdkLogger.Companion;
        companion.e("showPlatform:" + checkShowWhichPlatform);
        result(checkShowWhichPlatform);
    }

    public final void start() {
        if (AdSdk.Companion.getSConfig() == null) {
            this.onLis.onFailed(AdSdkLogger.Companion.e("pro.dxys.ad.util.ADSdkPlatformUtil.start:初始化还未成功"));
            return;
        }
        addPlatforms(this.platform1, this.countGdt, this.countCsj, this.countKs);
        addPlatforms(this.platform2, this.countGdt, this.countCsj, this.countKs);
        showWhichPlatform();
    }

    public final void success(String platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        AdSdkSPUtil.INSTANCE.addShowCount(this.adType, platform);
    }
}
