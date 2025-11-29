package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00052\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rJ\u0016\u0010\u0011\u001a\u00020\u00122\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rR\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/commonres/utils/SetCaheDataManager;", "", "()V", "qualityDatas", "", "", "getQualityDatas", "()[Ljava/lang/String;", "setQualityDatas", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "getLineDatas", "datas", "", "Lcom/seven/movie/commonservice/player/bean/PlayerUserLine;", "(Ljava/util/List;)[Ljava/lang/String;", "getLineSelectData", "getLineSelectPosition", "", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SetCaheDataManager {
    public static final SetCaheDataManager INSTANCE = new SetCaheDataManager();
    @NotNull
    private static String[] qualityDatas = new String[]{VideoType.TAG_V360P, VideoType.TAG_V480P, VideoType.TAG_V720P, VideoType.TAG_V1080P, "取消"};

    private SetCaheDataManager() {
    }

    @NotNull
    public final String[] getQualityDatas() {
        return qualityDatas;
    }

    public final void setQualityDatas(@NotNull String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        qualityDatas = strArr;
    }

    public final int getLineSelectPosition(@Nullable List<PlayerUserLine> list) {
        Object obj;
        int size;
        int i;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                if (obj != null) {
                    return 0;
                }
                size = list.size();
                for (i = 0; i < size; i++) {
                    if (((PlayerUserLine) list.get(i)).getItemSelect()) {
                        return i;
                    }
                }
                return 0;
            }
        }
        obj = 1;
        if (obj != null) {
            return 0;
        }
        size = list.size();
        for (i = 0; i < size; i++) {
            if (((PlayerUserLine) list.get(i)).getItemSelect()) {
                return i;
            }
        }
        return 0;
    }

    @NotNull
    public final String[] getLineDatas(@NotNull List<PlayerUserLine> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        Collection arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object itemName;
            PlayerUserLine playerUserLine = (PlayerUserLine) list.get(i);
            if (playerUserLine != null) {
                itemName = playerUserLine.getItemName();
                if (itemName != null) {
                    arrayList.add(itemName);
                }
            }
            itemName = "";
            arrayList.add(itemName);
        }
        arrayList.add("取消");
        list = arrayList.toArray(new String[0]);
        if (list != null) {
            return (String[]) list;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @NotNull
    public final String getLineSelectData(@NotNull List<PlayerUserLine> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        String str = "普通";
        if (list.isEmpty()) {
            return str;
        }
        int i = 0;
        int size = list.size();
        while (i < size) {
            PlayerUserLine playerUserLine = (PlayerUserLine) list.get(i);
            if (playerUserLine == null || !playerUserLine.getItemSelect()) {
                i++;
            } else {
                PlayerUserLine playerUserLine2 = (PlayerUserLine) list.get(i);
                if (playerUserLine2 != null) {
                    list = playerUserLine2.getItemName();
                    if (list != null) {
                        return list;
                    }
                }
                list = str;
                return list;
            }
        }
        return str;
    }
}
