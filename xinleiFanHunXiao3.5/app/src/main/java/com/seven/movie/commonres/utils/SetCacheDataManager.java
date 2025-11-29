package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013J\u0016\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013J\u000e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/commonres/utils/SetCacheDataManager;", "", "()V", "PAY_PASSWORD_SET", "", "PAY_PASSWORD_SET_TIME", "qualityDatas", "", "getQualityDatas", "()[Ljava/lang/String;", "setQualityDatas", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "clearSetPassword", "", "getIsSetPassword", "", "getLineDatas", "datas", "", "Lcom/seven/movie/commonservice/player/bean/PlayerUserLine;", "(Ljava/util/List;)[Ljava/lang/String;", "getLineSelectData", "getLineSelectPosition", "", "saveSetPassword", "isSet", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SetCacheDataManager {
    @NotNull
    public static final String PAY_PASSWORD_SET = "pay_password_set";
    @NotNull
    public static final String PAY_PASSWORD_SET_TIME = "pay_password_set_time";
    public static final SetCacheDataManager INSTANCE = new SetCacheDataManager();
    @NotNull
    private static String[] qualityDatas = {VideoType.TAG_V360P, VideoType.TAG_V480P, VideoType.TAG_V720P, VideoType.TAG_V1080P, "取消"};

    private SetCacheDataManager() {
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
        if (list == null || list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).getItemSelect()) {
                return i;
            }
        }
        return 0;
    }

    @NotNull
    public final String[] getLineDatas(@NotNull List<PlayerUserLine> datas) {
        String str;
        Intrinsics.checkNotNullParameter(datas, "datas");
        ArrayList arrayList = new ArrayList();
        int size = datas.size();
        for (int i = 0; i < size; i++) {
            PlayerUserLine playerUserLine = datas.get(i);
            if (playerUserLine == null || (str = playerUserLine.getItemName()) == null) {
                str = "";
            }
            arrayList.add(str);
        }
        arrayList.add("取消");
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @NotNull
    public final String getLineSelectData(@NotNull List<PlayerUserLine> datas) {
        String itemName;
        Intrinsics.checkNotNullParameter(datas, "datas");
        if (datas.isEmpty()) {
            return "普通";
        }
        int size = datas.size();
        for (int i = 0; i < size; i++) {
            PlayerUserLine playerUserLine = datas.get(i);
            if (playerUserLine != null && playerUserLine.getItemSelect()) {
                PlayerUserLine playerUserLine2 = datas.get(i);
                return (playerUserLine2 == null || (itemName = playerUserLine2.getItemName()) == null) ? "普通" : itemName;
            }
        }
        return "普通";
    }

    public final void saveSetPassword(boolean z) {
        SessionManager.getDefault().putCommonCache(PAY_PASSWORD_SET_TIME, System.currentTimeMillis());
        SessionManager.getDefault().putCommonCache(PAY_PASSWORD_SET, z);
    }

    public final boolean getIsSetPassword() {
        return SessionManager.getDefault().getCommonBoolCache(PAY_PASSWORD_SET, false) && System.currentTimeMillis() - SessionManager.getDefault().getCommonLongCache(PAY_PASSWORD_SET_TIME) < ((long) 43200000);
    }

    public final void clearSetPassword() {
        SessionManager.getDefault().clearCommonKey(PAY_PASSWORD_SET);
        SessionManager.getDefault().clearCommonKey(PAY_PASSWORD_SET_TIME);
    }
}
