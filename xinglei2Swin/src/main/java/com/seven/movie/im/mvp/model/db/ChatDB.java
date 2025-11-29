package com.seven.movie.im.mvp.model.db;

import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!J\u0016\u0010\u001e\u001a\u00020\u001f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0002J\u0006\u0010&\u001a\u00020\u001fJ\u0006\u0010'\u001a\u00020\u001fJ\u0010\u0010(\u001a\u00020\u001f2\b\u0010)\u001a\u0004\u0018\u00010\u0003J\u0010\u0010*\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!J\u0012\u0010+\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\b\u0010,\u001a\u00020\u0015H\u0002J\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u0015J\u0012\u00100\u001a\u00020\u001f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0012\u00101\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010!J\f\u00102\u001a\b\u0012\u0004\u0012\u00020!0#J\b\u00103\u001a\u00020\u0015H\u0002R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u000e\u0010\u001d\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatDB;", "", "imChatKeyIndex", "", "imChatKey", "(Ljava/lang/String;Ljava/lang/String;)V", "IM_CHAT_KEY", "getIM_CHAT_KEY", "()Ljava/lang/String;", "setIM_CHAT_KEY", "(Ljava/lang/String;)V", "IM_CHAT_KEY_INDEX", "getIM_CHAT_KEY_INDEX", "setIM_CHAT_KEY_INDEX", "chatKeySet", "", "getChatKeySet", "()Ljava/util/Set;", "setChatKeySet", "(Ljava/util/Set;)V", "maxMsgId", "", "getMaxMsgId", "()I", "setMaxMsgId", "(I)V", "minMsgId", "getMinMsgId", "setMinMsgId", "uid", "addChat", "", "msgInfo", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "msgInfoList", "", "checkChatKey", "keyPrefix", "clear", "deleteAllChat", "deleteChat", "chatId", "deleteChatList", "getAddChatKey", "getChatIndex", "hasLocalData", "", "initChat", "parseMinAndMaxMsgId", "queryChat", "queryChatAll", "recordChatIndex", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public class ChatDB {
    @NotNull
    private String IM_CHAT_KEY;
    @NotNull
    private String IM_CHAT_KEY_INDEX;
    @NotNull
    private Set<String> chatKeySet = new LinkedHashSet();
    private int maxMsgId = -1;
    private int minMsgId = -1;
    private int uid = -1;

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

    @NotNull
    public final String getIM_CHAT_KEY_INDEX() {
        return this.IM_CHAT_KEY_INDEX;
    }

    public final void setIM_CHAT_KEY_INDEX(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.IM_CHAT_KEY_INDEX = str;
    }

    @NotNull
    public final String getIM_CHAT_KEY() {
        return this.IM_CHAT_KEY;
    }

    public final void setIM_CHAT_KEY(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.IM_CHAT_KEY = str;
    }

    public ChatDB(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "imChatKeyIndex");
        Intrinsics.checkNotNullParameter(str2, "imChatKey");
        String str3 = "";
        this.IM_CHAT_KEY_INDEX = str3;
        this.IM_CHAT_KEY = str3;
        this.IM_CHAT_KEY_INDEX = str;
        this.IM_CHAT_KEY = str2;
    }

    public final void initChat(int i) {
        clear();
        this.uid = i;
        Set fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(this.IM_CHAT_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet();
        }
        for (String str : r0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("imChatKey:");
            stringBuilder.append(str);
            Log.i("IM", stringBuilder.toString());
            if (StringsKt.contains$default(str, String.valueOf(i), false, 2, null)) {
                MsgInfo msgInfo = (MsgInfo) IMDB.INSTANCE.getCommonCache(str, MsgInfo.class, null);
                this.chatKeySet.add(str);
                if (msgInfo != null) {
                    parseMinAndMaxMsgId(str);
                }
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
        return IMDB.INSTANCE.getCommonIntegerCache(this.IM_CHAT_KEY_INDEX);
    }

    private final int recordChatIndex() {
        int chatIndex = getChatIndex() + 1;
        IMDB.INSTANCE.putCommonCache(this.IM_CHAT_KEY_INDEX, chatIndex);
        return chatIndex;
    }

    private final String getAddChatKey(MsgInfo msgInfo) {
        int recordChatIndex = recordChatIndex();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.IM_CHAT_KEY);
        Object obj = null;
        stringBuilder.append(msgInfo != null ? msgInfo.getChatId() : null);
        stringBuilder.append('_');
        if (msgInfo != null) {
            obj = Integer.valueOf(msgInfo.getMsgId());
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
        initChat(this.uid);
        if (this.chatKeySet.size() > 0) {
            return true;
        }
        return false;
    }

    public final void addChat(@Nullable MsgInfo msgInfo) {
        if (msgInfo != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.IM_CHAT_KEY);
            stringBuilder.append(msgInfo.getChatId());
            stringBuilder.append('_');
            stringBuilder.append(msgInfo.getMsgId());
            if ((StringsKt.isBlank(checkChatKey(stringBuilder.toString())) ^ 1) == 0) {
                String addChatKey = getAddChatKey(msgInfo);
                if (IMDB.INSTANCE.putCommonCache(addChatKey, msgInfo) != null) {
                    this.chatKeySet.add(addChatKey);
                }
            }
        }
    }

    public final void addChat(@Nullable List<MsgInfo> list) {
        if (list == null) {
            list = new ArrayList();
        }
        for (MsgInfo addChat : r2) {
            addChat(addChat);
        }
    }

    @Nullable
    public final MsgInfo queryChat(@Nullable MsgInfo msgInfo) {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.IM_CHAT_KEY);
        stringBuilder.append(msgInfo != null ? msgInfo.getChatId() : null);
        stringBuilder.append('_');
        stringBuilder.append(msgInfo != null ? Integer.valueOf(msgInfo.getMsgId()) : null);
        msgInfo = checkChatKey(stringBuilder.toString());
        if (msgInfo != null) {
            if (!StringsKt.isBlank(msgInfo)) {
                obj = null;
                if (obj == null) {
                    return null;
                }
                return (MsgInfo) IMDB.INSTANCE.getCommonCache(msgInfo, MsgInfo.class, null);
            }
        }
        obj = 1;
        if (obj == null) {
            return (MsgInfo) IMDB.INSTANCE.getCommonCache(msgInfo, MsgInfo.class, null);
        }
        return null;
    }

    @NotNull
    public final List<MsgInfo> queryChatAll() {
        List<MsgInfo> arrayList = new ArrayList();
        for (String commonCache : this.chatKeySet) {
            MsgInfo msgInfo = (MsgInfo) IMDB.INSTANCE.getCommonCache(commonCache, MsgInfo.class, null);
            if (msgInfo != null) {
                arrayList.add(msgInfo);
            }
        }
        return arrayList;
    }

    public final void deleteChatList(@Nullable MsgInfo msgInfo) {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.IM_CHAT_KEY);
        Object obj2 = null;
        stringBuilder.append(msgInfo != null ? msgInfo.getChatId() : null);
        stringBuilder.append('_');
        if (msgInfo != null) {
            obj2 = Integer.valueOf(msgInfo.getMsgId());
        }
        stringBuilder.append(obj2);
        msgInfo = checkChatKey(stringBuilder.toString());
        if (msgInfo != null) {
            if (!StringsKt.isBlank(msgInfo)) {
                obj = null;
                if (obj != null) {
                    IMDB.INSTANCE.clearCommonKey(msgInfo);
                    this.chatKeySet.remove(msgInfo);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            IMDB.INSTANCE.clearCommonKey(msgInfo);
            this.chatKeySet.remove(msgInfo);
        }
    }

    public final void deleteChat(@Nullable String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.IM_CHAT_KEY);
        stringBuilder.append(str);
        str = stringBuilder.toString();
        List<String> arrayList = new ArrayList();
        for (String str2 : this.chatKeySet) {
            if (StringsKt.contains$default(str2, str, false, 2, null) && !TextUtils.isEmpty(str2)) {
                arrayList.add(str2);
            }
        }
        for (String str3 : arrayList) {
            IMDB.INSTANCE.clearCommonKey(str3);
            this.chatKeySet.remove(str3);
        }
    }

    public final void deleteAllChat() {
        Set fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(this.IM_CHAT_KEY);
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
