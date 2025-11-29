package com.seven.movie.im.mvp.model.db;

import android.util.Log;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0006\u0010\u001c\u001a\u00020\u0015J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0005J\u0012\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010&\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\b\u0010'\u001a\u00020\u000bH\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatOrderDB;", "", "()V", "chatKeySet", "", "", "getChatKeySet", "()Ljava/util/Set;", "setChatKeySet", "(Ljava/util/Set;)V", "maxMsgId", "", "getMaxMsgId", "()I", "setMaxMsgId", "(I)V", "minMsgId", "getMinMsgId", "setMinMsgId", "workCode", "addChat", "", "msgInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "msgInfoList", "", "checkChatKey", "keyPrefix", "clear", "deleteAllChat", "deleteChatList", "getAddChatKey", "getChatIndex", "hasLocalData", "", "initChat", "parseMinAndMaxMsgId", "imChatKey", "queryChat", "recordChatIndex", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderDB {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String IM_CHAT_ORDER_KEY = "icok_";
    @NotNull
    public static final String IM_CHAT_ORDER_KEY_INDEX = "c_o_k_index";
    @NotNull
    private Set<String> chatKeySet = new LinkedHashSet();
    private int maxMsgId = -1;
    private int minMsgId = -1;
    private String workCode = "";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatOrderDB$Companion;", "", "()V", "IM_CHAT_ORDER_KEY", "", "IM_CHAT_ORDER_KEY_INDEX", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @NotNull
    public final Set<String> getChatKeySet() {
        return this.chatKeySet;
    }

    public final void setChatKeySet(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.chatKeySet = set;
    }

    public final int getMinMsgId() {
        return this.minMsgId;
    }

    public final void setMinMsgId(int i) {
        this.minMsgId = i;
    }

    public final int getMaxMsgId() {
        return this.maxMsgId;
    }

    public final void setMaxMsgId(int i) {
        this.maxMsgId = i;
    }

    public final void initChat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        clear();
        this.workCode = str;
        Set fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(IM_CHAT_ORDER_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet();
        }
        for (String str2 : r0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("imChatOrderKey:");
            stringBuilder.append(str2);
            Log.i("IM", stringBuilder.toString());
            if (StringsKt.contains$default(str2, str, false, 2, null)) {
                this.chatKeySet.add(str2);
                parseMinAndMaxMsgId(str2);
            }
        }
    }

    private final void parseMinAndMaxMsgId(String str) {
        str = str != null ? StringsKt.split$default(str, new String[]{"_"}, false, 0, 6, null) : null;
        int size = (str != null ? str.size() : 2) - 2;
        if (str != null) {
            str = (String) str.get(size);
            if (str != null) {
                str = Integer.parseInt(str);
                if (str == -1) {
                    if (this.minMsgId == -1 || this.maxMsgId == -1) {
                        this.minMsgId = str;
                        this.maxMsgId = str;
                    }
                    if (str < this.minMsgId) {
                        this.minMsgId = str;
                    }
                    if (str > this.maxMsgId) {
                        this.maxMsgId = str;
                    }
                }
            }
        }
        str = "0";
        try {
            str = Integer.parseInt(str);
        } catch (String str2) {
            str2.printStackTrace();
            str2 = -1;
        }
        if (str2 == -1) {
            this.minMsgId = str2;
            this.maxMsgId = str2;
            if (str2 < this.minMsgId) {
                this.minMsgId = str2;
            }
            if (str2 > this.maxMsgId) {
                this.maxMsgId = str2;
            }
        }
    }

    private final int getChatIndex() {
        return IMDB.INSTANCE.getCommonIntegerCache(IM_CHAT_ORDER_KEY_INDEX);
    }

    private final int recordChatIndex() {
        int chatIndex = getChatIndex() + 1;
        IMDB.INSTANCE.putCommonCache(IM_CHAT_ORDER_KEY_INDEX, chatIndex);
        return chatIndex;
    }

    private final String getAddChatKey(MsgOrderInfo msgOrderInfo) {
        int recordChatIndex = recordChatIndex();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(IM_CHAT_ORDER_KEY);
        Object obj = null;
        stringBuilder.append(msgOrderInfo != null ? msgOrderInfo.getWorkCode() : null);
        stringBuilder.append('_');
        if (msgOrderInfo != null) {
            obj = Integer.valueOf(msgOrderInfo.getMsgId());
        }
        stringBuilder.append(obj);
        stringBuilder.append('_');
        stringBuilder.append(recordChatIndex);
        return stringBuilder.toString();
    }

    private final String checkChatKey(String str) {
        for (String str2 : this.chatKeySet) {
            if (StringsKt.contains$default(str2, str, false, 2, null)) {
                return str2;
            }
        }
        return "";
    }

    public final boolean hasLocalData() {
        if (this.chatKeySet.size() > 0) {
            return true;
        }
        initChat(this.workCode);
        if (this.chatKeySet.size() > 0) {
            return true;
        }
        return false;
    }

    public final void addChat(@Nullable MsgOrderInfo msgOrderInfo) {
        if (msgOrderInfo != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(IM_CHAT_ORDER_KEY);
            stringBuilder.append(msgOrderInfo.getWorkCode());
            stringBuilder.append('_');
            stringBuilder.append(msgOrderInfo.getMsgId());
            if ((StringsKt.isBlank(checkChatKey(stringBuilder.toString())) ^ 1) == 0) {
                String addChatKey = getAddChatKey(msgOrderInfo);
                if (IMDB.INSTANCE.putCommonCache(addChatKey, msgOrderInfo) != null) {
                    this.chatKeySet.add(addChatKey);
                }
            }
        }
    }

    public final void addChat(@Nullable List<MsgOrderInfo> list) {
        if (list == null) {
            list = new ArrayList();
        }
        for (MsgOrderInfo addChat : r2) {
            addChat(addChat);
        }
    }

    @Nullable
    public final MsgOrderInfo queryChat(@Nullable MsgOrderInfo msgOrderInfo) {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(IM_CHAT_ORDER_KEY);
        stringBuilder.append(msgOrderInfo != null ? msgOrderInfo.getWorkCode() : null);
        stringBuilder.append('_');
        stringBuilder.append(msgOrderInfo != null ? Integer.valueOf(msgOrderInfo.getMsgId()) : null);
        msgOrderInfo = checkChatKey(stringBuilder.toString());
        if (msgOrderInfo != null) {
            if (!StringsKt.isBlank(msgOrderInfo)) {
                obj = null;
                if (obj == null) {
                    return null;
                }
                return (MsgOrderInfo) IMDB.INSTANCE.getCommonCache(msgOrderInfo, MsgOrderInfo.class, null);
            }
        }
        obj = 1;
        if (obj == null) {
            return (MsgOrderInfo) IMDB.INSTANCE.getCommonCache(msgOrderInfo, MsgOrderInfo.class, null);
        }
        return null;
    }

    public final void deleteChatList(@Nullable MsgOrderInfo msgOrderInfo) {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(IM_CHAT_ORDER_KEY);
        Object obj2 = null;
        stringBuilder.append(msgOrderInfo != null ? msgOrderInfo.getWorkCode() : null);
        stringBuilder.append('_');
        if (msgOrderInfo != null) {
            obj2 = Integer.valueOf(msgOrderInfo.getMsgId());
        }
        stringBuilder.append(obj2);
        msgOrderInfo = checkChatKey(stringBuilder.toString());
        if (msgOrderInfo != null) {
            if (!StringsKt.isBlank(msgOrderInfo)) {
                obj = null;
                if (obj != null) {
                    IMDB.INSTANCE.clearCommonKey(msgOrderInfo);
                    this.chatKeySet.remove(msgOrderInfo);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            IMDB.INSTANCE.clearCommonKey(msgOrderInfo);
            this.chatKeySet.remove(msgOrderInfo);
        }
    }

    public final void deleteAllChat() {
        Set fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(IM_CHAT_ORDER_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet();
        }
        for (String clearCommonKey : r0) {
            IMDB.INSTANCE.clearCommonKey(clearCommonKey);
        }
        this.chatKeySet.clear();
    }

    public final void clear() {
        this.maxMsgId = -1;
        this.minMsgId = -1;
        this.chatKeySet.clear();
    }
}
