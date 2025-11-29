package com.seven.movie.im.mvp.model.db;

import android.util.Log;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001a\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001f\u001a\u00020\u00152\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u0015J\u0012\u0010'\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\b\u0010)\u001a\u00020#H\u0002R\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006*"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatListDB;", "", "imChatListKeyIndex", "", "imChatListKey", "(Ljava/lang/String;Ljava/lang/String;)V", "IM_CHAT_LIST_KEY", "getIM_CHAT_LIST_KEY", "()Ljava/lang/String;", "setIM_CHAT_LIST_KEY", "(Ljava/lang/String;)V", "IM_CHAT_LIST_KEY_INDEX", "getIM_CHAT_LIST_KEY_INDEX", "setIM_CHAT_LIST_KEY_INDEX", "chatListKeySet", "", "getChatListKeySet", "()Ljava/util/Set;", "setChatListKeySet", "(Ljava/util/Set;)V", "addChatList", "", "chatInfo", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "chatInfoList", "", "addOrUpdateChatList", "checkChatListKey", "keyPrefix", "deleteAllChatList", "deleteChatList", "deleteChatListByChatId", "chatIds", "getAddChatListKey", "getChatListIndex", "", "hasLocalData", "", "initChatList", "queryChatList", "queryChatListAll", "recordChatListIndex", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public class ChatListDB {
    @NotNull
    private String IM_CHAT_LIST_KEY;
    @NotNull
    private String IM_CHAT_LIST_KEY_INDEX;
    @NotNull
    private Set<String> chatListKeySet = new LinkedHashSet();

    @NotNull
    public final Set<String> getChatListKeySet() {
        return this.chatListKeySet;
    }

    public final void setChatListKeySet(@NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.chatListKeySet = set;
    }

    @NotNull
    public final String getIM_CHAT_LIST_KEY_INDEX() {
        return this.IM_CHAT_LIST_KEY_INDEX;
    }

    public final void setIM_CHAT_LIST_KEY_INDEX(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.IM_CHAT_LIST_KEY_INDEX = str;
    }

    @NotNull
    public final String getIM_CHAT_LIST_KEY() {
        return this.IM_CHAT_LIST_KEY;
    }

    public final void setIM_CHAT_LIST_KEY(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.IM_CHAT_LIST_KEY = str;
    }

    public ChatListDB(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "imChatListKeyIndex");
        Intrinsics.checkNotNullParameter(str2, "imChatListKey");
        String str3 = "";
        this.IM_CHAT_LIST_KEY_INDEX = str3;
        this.IM_CHAT_LIST_KEY = str3;
        this.IM_CHAT_LIST_KEY_INDEX = str;
        this.IM_CHAT_LIST_KEY = str2;
    }

    public final void initChatList() {
        this.chatListKeySet.clear();
        Collection fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(this.IM_CHAT_LIST_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet();
        }
        this.chatListKeySet.addAll(fetchCommonKey);
    }

    private final int getChatListIndex() {
        return IMDB.INSTANCE.getCommonIntegerCache(this.IM_CHAT_LIST_KEY_INDEX);
    }

    private final int recordChatListIndex() {
        int chatListIndex = getChatListIndex() + 1;
        IMDB.INSTANCE.putCommonCache(this.IM_CHAT_LIST_KEY_INDEX, chatListIndex);
        return chatListIndex;
    }

    private final String getAddChatListKey(ChatInfo chatInfo) {
        int recordChatListIndex = recordChatListIndex();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.IM_CHAT_LIST_KEY);
        stringBuilder.append(chatInfo != null ? chatInfo.getChatId() : null);
        stringBuilder.append('_');
        stringBuilder.append(recordChatListIndex);
        return stringBuilder.toString();
    }

    private final String checkChatListKey(String str) {
        for (String str2 : this.chatListKeySet) {
            if (StringsKt.contains$default(str2, str, false, 2, null)) {
                return str2;
            }
        }
        return "";
    }

    public final boolean hasLocalData() {
        return this.chatListKeySet.size() > 0;
    }

    public final void addChatList(@Nullable ChatInfo chatInfo) {
        if (chatInfo != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.IM_CHAT_LIST_KEY);
            stringBuilder.append(chatInfo.getChatId());
            int i = 1;
            if ((StringsKt.isBlank(checkChatListKey(stringBuilder.toString())) ^ 1) == 0) {
                String addChatListKey = getAddChatListKey(chatInfo);
                CharSequence id = chatInfo.getId();
                if (id != null) {
                    if (!StringsKt.isBlank(id)) {
                        i = 0;
                    }
                }
                if (i != 0) {
                    chatInfo.setId("");
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("add key:");
                stringBuilder2.append(addChatListKey);
                Log.i("IM", stringBuilder2.toString());
                IMDB.INSTANCE.putCommonCache(addChatListKey, chatInfo);
                this.chatListKeySet.add(addChatListKey);
            }
        }
    }

    public final void addChatList(@Nullable List<ChatInfo> list) {
        if (list == null) {
            list = new ArrayList();
        }
        for (ChatInfo addChatList : r2) {
            addChatList(addChatList);
        }
    }

    public final void addOrUpdateChatList(@Nullable ChatInfo chatInfo) {
        if (chatInfo != null) {
            Object obj;
            String addChatListKey;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.IM_CHAT_LIST_KEY);
            stringBuilder.append(chatInfo.getChatId());
            Object checkChatListKey = checkChatListKey(stringBuilder.toString());
            CharSequence id = chatInfo.getId();
            Object obj2 = null;
            if (id != null) {
                if (!StringsKt.isBlank(id)) {
                    obj = null;
                    if (obj != null) {
                        chatInfo.setId("");
                    }
                    if (checkChatListKey.length() > 0) {
                        obj2 = 1;
                    }
                    if (obj2 == null) {
                        IMDB.INSTANCE.putCommonCache(checkChatListKey, chatInfo);
                    } else {
                        addChatListKey = getAddChatListKey(chatInfo);
                        IMDB.INSTANCE.putCommonCache(addChatListKey, chatInfo);
                        this.chatListKeySet.add(addChatListKey);
                    }
                }
            }
            obj = 1;
            if (obj != null) {
                chatInfo.setId("");
            }
            if (checkChatListKey.length() > 0) {
                obj2 = 1;
            }
            if (obj2 == null) {
                addChatListKey = getAddChatListKey(chatInfo);
                IMDB.INSTANCE.putCommonCache(addChatListKey, chatInfo);
                this.chatListKeySet.add(addChatListKey);
            } else {
                IMDB.INSTANCE.putCommonCache(checkChatListKey, chatInfo);
            }
        }
    }

    public final void addOrUpdateChatList(@Nullable List<ChatInfo> list) {
        if (list == null) {
            list = new ArrayList();
        }
        for (ChatInfo addOrUpdateChatList : r2) {
            addOrUpdateChatList(addOrUpdateChatList);
        }
    }

    @Nullable
    public final ChatInfo queryChatList(@Nullable ChatInfo chatInfo) {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.IM_CHAT_LIST_KEY);
        stringBuilder.append(chatInfo != null ? chatInfo.getChatId() : null);
        chatInfo = checkChatListKey(stringBuilder.toString());
        if (chatInfo != null) {
            if (!StringsKt.isBlank(chatInfo)) {
                obj = null;
                if (obj == null) {
                    return null;
                }
                return (ChatInfo) IMDB.INSTANCE.getCommonCache(chatInfo, ChatInfo.class, null);
            }
        }
        obj = 1;
        if (obj == null) {
            return (ChatInfo) IMDB.INSTANCE.getCommonCache(chatInfo, ChatInfo.class, null);
        }
        return null;
    }

    @NotNull
    public final List<ChatInfo> queryChatListAll() {
        List<ChatInfo> arrayList = new ArrayList();
        for (String commonCache : this.chatListKeySet) {
            ChatInfo chatInfo = (ChatInfo) IMDB.INSTANCE.getCommonCache(commonCache, ChatInfo.class, null);
            if (chatInfo != null) {
                arrayList.add(chatInfo);
            }
        }
        return arrayList;
    }

    public final void deleteChatList(@Nullable ChatInfo chatInfo) {
        Object obj;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.IM_CHAT_LIST_KEY);
        stringBuilder.append(chatInfo != null ? chatInfo.getChatId() : null);
        chatInfo = checkChatListKey(stringBuilder.toString());
        if (chatInfo != null) {
            if (!StringsKt.isBlank(chatInfo)) {
                obj = null;
                if (obj != null) {
                    IMDB.INSTANCE.clearCommonKey(chatInfo);
                    this.chatListKeySet.remove(chatInfo);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            IMDB.INSTANCE.clearCommonKey(chatInfo);
            this.chatListKeySet.remove(chatInfo);
        }
    }

    public final void deleteChatListByChatId(@Nullable List<String> list) {
        if (list == null) {
            list = new ArrayList();
        }
        for (String str : r4) {
            Object obj;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.IM_CHAT_LIST_KEY);
            stringBuilder.append(str);
            Object checkChatListKey = checkChatListKey(stringBuilder.toString());
            if (checkChatListKey != null) {
                if (!StringsKt.isBlank(checkChatListKey)) {
                    obj = null;
                    if (obj != null) {
                        IMDB.INSTANCE.clearCommonKey(checkChatListKey);
                        this.chatListKeySet.remove(checkChatListKey);
                    } else {
                        return;
                    }
                }
            }
            obj = 1;
            if (obj != null) {
                IMDB.INSTANCE.clearCommonKey(checkChatListKey);
                this.chatListKeySet.remove(checkChatListKey);
            } else {
                return;
            }
        }
    }

    public final void deleteAllChatList() {
        initChatList();
        for (String clearCommonKey : this.chatListKeySet) {
            IMDB.INSTANCE.clearCommonKey(clearCommonKey);
        }
        this.chatListKeySet.clear();
    }
}
