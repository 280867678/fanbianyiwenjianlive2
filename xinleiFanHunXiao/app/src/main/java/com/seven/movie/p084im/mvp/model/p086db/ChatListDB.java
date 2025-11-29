package com.seven.movie.p084im.mvp.model.p086db;

import android.util.Log;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001a\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u001f\u001a\u00020\u00152\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019J\u0012\u0010!\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u0015J\u0012\u0010'\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019J\b\u0010)\u001a\u00020#H\u0002R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006*"}, m231d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatListDB;", "", "imChatListKeyIndex", "", "imChatListKey", "(Ljava/lang/String;Ljava/lang/String;)V", "IM_CHAT_LIST_KEY", "getIM_CHAT_LIST_KEY", "()Ljava/lang/String;", "setIM_CHAT_LIST_KEY", "(Ljava/lang/String;)V", "IM_CHAT_LIST_KEY_INDEX", "getIM_CHAT_LIST_KEY_INDEX", "setIM_CHAT_LIST_KEY_INDEX", "chatListKeySet", "", "getChatListKeySet", "()Ljava/util/Set;", "setChatListKeySet", "(Ljava/util/Set;)V", "addChatList", "", "chatInfo", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "chatInfoList", "", "addOrUpdateChatList", "checkChatListKey", "keyPrefix", "deleteAllChatList", "deleteChatList", "deleteChatListByChatId", "chatIds", "getAddChatListKey", "getChatListIndex", "", "hasLocalData", "", "initChatList", "queryChatList", "queryChatListAll", "recordChatListIndex", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.ChatListDB */
/* loaded from: classes12.dex */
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addOrUpdateChatList(@org.jetbrains.annotations.Nullable com.seven.movie.commonservice.p071im.bean.ChatInfo r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.IM_CHAT_LIST_KEY
            r0.append(r1)
            java.lang.String r1 = r5.getChatId()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r4.checkChatListKey(r0)
            java.lang.String r1 = r5.getId()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2d
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 == 0) goto L2b
            goto L2d
        L2b:
            r1 = 0
            goto L2e
        L2d:
            r1 = 1
        L2e:
            if (r1 == 0) goto L35
            java.lang.String r1 = ""
            r5.setId(r1)
        L35:
            int r1 = r0.length()
            if (r1 <= 0) goto L3c
            r2 = 1
        L3c:
            if (r2 == 0) goto L44
            com.seven.movie.im.mvp.model.db.IMDB r1 = com.seven.movie.p084im.mvp.model.p086db.IMDB.INSTANCE
            r1.putCommonCache(r0, r5)
            goto L52
        L44:
            java.lang.String r0 = r4.getAddChatListKey(r5)
            com.seven.movie.im.mvp.model.db.IMDB r1 = com.seven.movie.p084im.mvp.model.p086db.IMDB.INSTANCE
            r1.putCommonCache(r0, r5)
            java.util.Set<java.lang.String> r5 = r4.chatListKeySet
            r5.add(r0)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.p086db.ChatListDB.addOrUpdateChatList(com.seven.movie.commonservice.im.bean.ChatInfo):void");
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
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.seven.movie.commonservice.p071im.bean.ChatInfo queryChatList(@org.jetbrains.annotations.Nullable com.seven.movie.commonservice.p071im.bean.ChatInfo r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.IM_CHAT_LIST_KEY
            r0.append(r1)
            r1 = 0
            if (r4 == 0) goto L12
            java.lang.String r4 = r4.getChatId()
            goto L13
        L12:
            r4 = r1
        L13:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r3.checkChatListKey(r4)
            if (r4 == 0) goto L29
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L27
            goto L29
        L27:
            r0 = 0
            goto L2a
        L29:
            r0 = 1
        L2a:
            if (r0 == 0) goto L2d
            return r1
        L2d:
            com.seven.movie.im.mvp.model.db.IMDB r0 = com.seven.movie.p084im.mvp.model.p086db.IMDB.INSTANCE
            java.lang.Class<com.seven.movie.commonservice.im.bean.ChatInfo> r2 = com.seven.movie.commonservice.p071im.bean.ChatInfo.class
            android.os.Parcelable r4 = r0.getCommonCache(r4, r2, r1)
            com.seven.movie.commonservice.im.bean.ChatInfo r4 = (com.seven.movie.commonservice.p071im.bean.ChatInfo) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.p086db.ChatListDB.queryChatList(com.seven.movie.commonservice.im.bean.ChatInfo):com.seven.movie.commonservice.im.bean.ChatInfo");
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void deleteChatList(@org.jetbrains.annotations.Nullable com.seven.movie.commonservice.p071im.bean.ChatInfo r3) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.IM_CHAT_LIST_KEY
            r0.append(r1)
            if (r3 == 0) goto L11
            java.lang.String r3 = r3.getChatId()
            goto L12
        L11:
            r3 = 0
        L12:
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r3 = r2.checkChatListKey(r3)
            if (r3 == 0) goto L28
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 == 0) goto L26
            goto L28
        L26:
            r0 = 0
            goto L29
        L28:
            r0 = 1
        L29:
            if (r0 == 0) goto L2c
            return
        L2c:
            com.seven.movie.im.mvp.model.db.IMDB r0 = com.seven.movie.p084im.mvp.model.p086db.IMDB.INSTANCE
            r0.clearCommonKey(r3)
            java.util.Set<java.lang.String> r0 = r2.chatListKeySet
            r0.remove(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.p086db.ChatListDB.deleteChatList(com.seven.movie.commonservice.im.bean.ChatInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c A[LOOP:0: B:5:0x000c->B:15:0x003c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void deleteChatListByChatId(@org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L3
            goto L8
        L3:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L8:
            java.util.Iterator r4 = r4.iterator()
        Lc:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.IM_CHAT_LIST_KEY
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = r3.checkChatListKey(r0)
            if (r0 == 0) goto L38
            boolean r1 = kotlin.text.StringsKt.isBlank(r0)
            if (r1 == 0) goto L36
            goto L38
        L36:
            r1 = 0
            goto L39
        L38:
            r1 = 1
        L39:
            if (r1 == 0) goto L3c
            return
        L3c:
            com.seven.movie.im.mvp.model.db.IMDB r1 = com.seven.movie.p084im.mvp.model.p086db.IMDB.INSTANCE
            r1.clearCommonKey(r0)
            java.util.Set<java.lang.String> r1 = r3.chatListKeySet
            r1.remove(r0)
            goto Lc
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.p086db.ChatListDB.deleteChatListByChatId(java.util.List):void");
    }

    public final void deleteAllChatList() {
        initChatList();
        for (String str : this.chatListKeySet) {
            IMDB.INSTANCE.clearCommonKey(str);
        }
        this.chatListKeySet.clear();
    }
}
