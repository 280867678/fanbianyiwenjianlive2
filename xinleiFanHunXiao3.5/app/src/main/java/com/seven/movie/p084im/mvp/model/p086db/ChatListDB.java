package com.seven.movie.p084im.mvp.model.p086db;

import android.util.Log;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001a\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001f\u001a\u00020\u00152\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u0015J\u0012\u0010'\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\b\u0010)\u001a\u00020#H\u0002R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006*"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatListDB;", "", "imChatListKeyIndex", "", "imChatListKey", "(Ljava/lang/String;Ljava/lang/String;)V", "IM_CHAT_LIST_KEY", "getIM_CHAT_LIST_KEY", "()Ljava/lang/String;", "setIM_CHAT_LIST_KEY", "(Ljava/lang/String;)V", "IM_CHAT_LIST_KEY_INDEX", "getIM_CHAT_LIST_KEY_INDEX", "setIM_CHAT_LIST_KEY_INDEX", "chatListKeySet", "", "getChatListKeySet", "()Ljava/util/Set;", "setChatListKeySet", "(Ljava/util/Set;)V", "addChatList", "", "chatInfo", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "chatInfoList", "", "addOrUpdateChatList", "checkChatListKey", "keyPrefix", "deleteAllChatList", "deleteChatList", "deleteChatListByChatId", "chatIds", "getAddChatListKey", "getChatListIndex", "", "hasLocalData", "", "initChatList", "queryChatList", "queryChatListAll", "recordChatListIndex", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.ChatListDB */
/* loaded from: classes13.dex */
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

    public ChatListDB(@NotNull String imChatListKeyIndex, @NotNull String imChatListKey) {
        Intrinsics.checkNotNullParameter(imChatListKeyIndex, "imChatListKeyIndex");
        Intrinsics.checkNotNullParameter(imChatListKey, "imChatListKey");
        this.IM_CHAT_LIST_KEY_INDEX = "";
        this.IM_CHAT_LIST_KEY = "";
        this.IM_CHAT_LIST_KEY_INDEX = imChatListKeyIndex;
        this.IM_CHAT_LIST_KEY = imChatListKey;
    }

    public final void initChatList() {
        this.chatListKeySet.clear();
        Set<String> fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(this.IM_CHAT_LIST_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet<>();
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
        StringBuilder sb = new StringBuilder();
        sb.append(this.IM_CHAT_LIST_KEY);
        sb.append(chatInfo != null ? chatInfo.getChatId() : null);
        sb.append('_');
        sb.append(recordChatListIndex);
        return sb.toString();
    }

    private final String checkChatListKey(String str) {
        boolean contains$default;
        for (String str2 : this.chatListKeySet) {
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null);
            if (contains$default) {
                return str2;
            }
        }
        return "";
    }

    public final boolean hasLocalData() {
        return this.chatListKeySet.size() > 0;
    }

    public final void addChatList(@Nullable ChatInfo chatInfo) {
        boolean isBlank;
        boolean isBlank2;
        if (chatInfo != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(checkChatListKey(this.IM_CHAT_LIST_KEY + chatInfo.getChatId()));
            boolean z = true;
            if (!(!isBlank)) {
                String addChatListKey = getAddChatListKey(chatInfo);
                String id = chatInfo.getId();
                if (id != null) {
                    isBlank2 = StringsKt__StringsJVMKt.isBlank(id);
                    if (!isBlank2) {
                        z = false;
                    }
                }
                if (z) {
                    chatInfo.setId("");
                }
                Log.i("IM", "add key:" + addChatListKey);
                IMDB.INSTANCE.putCommonCache(addChatListKey, chatInfo);
                this.chatListKeySet.add(addChatListKey);
            }
        }
    }

    public final void addChatList(@Nullable List<ChatInfo> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        for (ChatInfo chatInfo : list) {
            addChatList(chatInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void addOrUpdateChatList(@Nullable ChatInfo chatInfo) {
        boolean z;
        boolean isBlank;
        if (chatInfo != null) {
            String checkChatListKey = checkChatListKey(this.IM_CHAT_LIST_KEY + chatInfo.getChatId());
            String id = chatInfo.getId();
            boolean z2 = false;
            if (id != null) {
                isBlank = StringsKt__StringsJVMKt.isBlank(id);
                if (!isBlank) {
                    z = false;
                    if (z) {
                        chatInfo.setId("");
                    }
                    if (checkChatListKey.length() > 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        IMDB.INSTANCE.putCommonCache(checkChatListKey, chatInfo);
                        return;
                    }
                    String addChatListKey = getAddChatListKey(chatInfo);
                    IMDB.INSTANCE.putCommonCache(addChatListKey, chatInfo);
                    this.chatListKeySet.add(addChatListKey);
                    return;
                }
            }
            z = true;
            if (z) {
            }
            if (checkChatListKey.length() > 0) {
            }
            if (!z2) {
            }
        }
    }

    public final void addOrUpdateChatList(@Nullable List<ChatInfo> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        for (ChatInfo chatInfo : list) {
            addOrUpdateChatList(chatInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ChatInfo queryChatList(@Nullable ChatInfo chatInfo) {
        boolean z;
        boolean isBlank;
        StringBuilder sb = new StringBuilder();
        sb.append(this.IM_CHAT_LIST_KEY);
        sb.append(chatInfo != null ? chatInfo.getChatId() : null);
        String checkChatListKey = checkChatListKey(sb.toString());
        if (checkChatListKey != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(checkChatListKey);
            if (!isBlank) {
                z = false;
                if (!z) {
                    return null;
                }
                return (ChatInfo) IMDB.INSTANCE.getCommonCache(checkChatListKey, ChatInfo.class, null);
            }
        }
        z = true;
        if (!z) {
        }
    }

    @NotNull
    public final List<ChatInfo> queryChatListAll() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.chatListKeySet) {
            ChatInfo chatInfo = (ChatInfo) IMDB.INSTANCE.getCommonCache(str, ChatInfo.class, null);
            if (chatInfo != null) {
                arrayList.add(chatInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void deleteChatList(@Nullable ChatInfo chatInfo) {
        boolean z;
        boolean isBlank;
        StringBuilder sb = new StringBuilder();
        sb.append(this.IM_CHAT_LIST_KEY);
        sb.append(chatInfo != null ? chatInfo.getChatId() : null);
        String checkChatListKey = checkChatListKey(sb.toString());
        if (checkChatListKey != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(checkChatListKey);
            if (!isBlank) {
                z = false;
                if (z) {
                    IMDB.INSTANCE.clearCommonKey(checkChatListKey);
                    this.chatListKeySet.remove(checkChatListKey);
                    return;
                }
                return;
            }
        }
        z = true;
        if (z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[LOOP:0: B:5:0x000c->B:15:0x003c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void deleteChatListByChatId(@Nullable List<String> list) {
        boolean z;
        boolean isBlank;
        if (list == null) {
            list = new ArrayList<>();
        }
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String checkChatListKey = checkChatListKey(this.IM_CHAT_LIST_KEY + it2.next());
            if (checkChatListKey != null) {
                isBlank = StringsKt__StringsJVMKt.isBlank(checkChatListKey);
                if (!isBlank) {
                    z = false;
                    if (z) {
                        IMDB.INSTANCE.clearCommonKey(checkChatListKey);
                        this.chatListKeySet.remove(checkChatListKey);
                    } else {
                        return;
                    }
                }
            }
            z = true;
            if (z) {
            }
        }
    }

    public final void deleteAllChatList() {
        initChatList();
        for (String str : this.chatListKeySet) {
            IMDB.INSTANCE.clearCommonKey(str);
        }
        this.chatListKeySet.clear();
    }
}
