package com.seven.movie.commonservice.player.bean;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.video.ipfs.IPFSManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0018J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0018H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00182\u0006\u0010\u0019\u001a\u00020\nH\u0002J\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/commonservice/player/bean/PlayerUserLine;", "", "()V", "itemId", "", "getItemId", "()I", "setItemId", "(I)V", "itemName", "", "getItemName", "()Ljava/lang/String;", "setItemName", "(Ljava/lang/String;)V", "itemSelect", "", "getItemSelect", "()Z", "setItemSelect", "(Z)V", "clean", "", "getUserLine", "", "videoUrl", "initUserLine", "selectUserLine", "userLineId", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class PlayerUserLine {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String PLAYER_USER_LINE = "player_user_line";
    public static final int USER_CDN = 4;
    public static final int USER_IPFS = 3;
    public static final int USER_NORMAL = 0;
    public static final int USER_SVIP = 2;
    public static final int USER_VIP = 1;
    private int itemId = -1;
    @NotNull
    private String itemName = "";
    private boolean itemSelect;

    public final int getItemId() {
        return this.itemId;
    }

    public final void setItemId(int i) {
        this.itemId = i;
    }

    @NotNull
    public final String getItemName() {
        return this.itemName;
    }

    public final void setItemName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemName = str;
    }

    public final boolean getItemSelect() {
        return this.itemSelect;
    }

    public final void setItemSelect(boolean z) {
        this.itemSelect = z;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m104d2 = {"Lcom/seven/movie/commonservice/player/bean/PlayerUserLine$Companion;", "", "()V", "PLAYER_USER_LINE", "", "USER_CDN", "", "USER_IPFS", "USER_NORMAL", "USER_SVIP", "USER_VIP", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final List<PlayerUserLine> initUserLine() {
        ArrayList arrayList = new ArrayList();
        IPFSManager instance = IPFSManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "IPFSManager.getInstance()");
        if (instance.isInit()) {
            PlayerUserLine playerUserLine = new PlayerUserLine();
            playerUserLine.itemId = 3;
            playerUserLine.itemName = "IPFS";
            playerUserLine.itemSelect = false;
            arrayList.add(playerUserLine);
        }
        PlayerUserLine playerUserLine2 = new PlayerUserLine();
        playerUserLine2.itemId = 4;
        playerUserLine2.itemName = "CDN";
        playerUserLine2.itemSelect = false;
        arrayList.add(playerUserLine2);
        return arrayList;
    }

    @NotNull
    public final List<PlayerUserLine> getUserLine() {
        List<PlayerUserLine> mutableList;
        String commonCache = SessionManager.getDefault().getCommonCache(PLAYER_USER_LINE);
        if (StringUtils.isEmpty(commonCache)) {
            List<PlayerUserLine> initUserLine = initUserLine();
            SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, GsonUtils.toJson(initUserLine));
            return initUserLine;
        }
        List userLines = (List) GsonUtils.fromJson(commonCache, new TypeToken<List<? extends PlayerUserLine>>() { // from class: com.seven.movie.commonservice.player.bean.PlayerUserLine$getUserLine$userLines$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(userLines, "userLines");
        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) userLines);
        return mutableList;
    }

    @NotNull
    public final List<PlayerUserLine> getUserLine(@NotNull String videoUrl) {
        List<PlayerUserLine> mutableList;
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        String commonCache = SessionManager.getDefault().getCommonCache(PLAYER_USER_LINE);
        if (StringUtils.isEmpty(commonCache)) {
            List<PlayerUserLine> initUserLine = initUserLine(videoUrl);
            SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, GsonUtils.toJson(initUserLine));
            return initUserLine;
        }
        List userLines = (List) GsonUtils.fromJson(commonCache, new TypeToken<List<? extends PlayerUserLine>>() { // from class: com.seven.movie.commonservice.player.bean.PlayerUserLine$getUserLine$userLines$2
        }.getType());
        Intrinsics.checkNotNullExpressionValue(userLines, "userLines");
        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) userLines);
        return mutableList;
    }

    private final List<PlayerUserLine> initUserLine(String str) {
        ArrayList arrayList = new ArrayList();
        PlayerUserLine playerUserLine = new PlayerUserLine();
        playerUserLine.itemId = 4;
        playerUserLine.itemName = "线路一";
        playerUserLine.itemSelect = true;
        arrayList.add(playerUserLine);
        if (IPFSManager.getInstance().hasIpfs(str)) {
            PlayerUserLine playerUserLine2 = new PlayerUserLine();
            playerUserLine2.itemId = 3;
            playerUserLine2.itemName = "线路二";
            playerUserLine2.itemSelect = false;
            arrayList.add(playerUserLine2);
        }
        return arrayList;
    }

    public final void selectUserLine(int i) {
        List<PlayerUserLine> userLine = getUserLine();
        for (PlayerUserLine playerUserLine : userLine) {
            playerUserLine.itemSelect = playerUserLine.itemId == i;
        }
        SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, GsonUtils.toJson(userLine));
    }

    public final void clean() {
        SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, "");
    }
}
