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
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!J\u0016\u0010\u001e\u001a\u00020\u001f2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010#J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0002J\u0006\u0010&\u001a\u00020\u001fJ\u0006\u0010'\u001a\u00020\u001fJ\u0010\u0010(\u001a\u00020\u001f2\b\u0010)\u001a\u0004\u0018\u00010\u0003J\u0010\u0010*\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!J\u0012\u0010+\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\b\u0010,\u001a\u00020\u0015H\u0002J\u0006\u0010-\u001a\u00020.J\u000e\u0010/\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u0015J\u0012\u00100\u001a\u00020\u001f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0012\u00101\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010!J\f\u00102\u001a\b\u0012\u0004\u0012\u00020!0#J\b\u00103\u001a\u00020\u0015H\u0002R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatDB;", "", "imChatKeyIndex", "", "imChatKey", "(Ljava/lang/String;Ljava/lang/String;)V", "IM_CHAT_KEY", "getIM_CHAT_KEY", "()Ljava/lang/String;", "setIM_CHAT_KEY", "(Ljava/lang/String;)V", "IM_CHAT_KEY_INDEX", "getIM_CHAT_KEY_INDEX", "setIM_CHAT_KEY_INDEX", "chatKeySet", "", "getChatKeySet", "()Ljava/util/Set;", "setChatKeySet", "(Ljava/util/Set;)V", "maxMsgId", "", "getMaxMsgId", "()I", "setMaxMsgId", "(I)V", "minMsgId", "getMinMsgId", "setMinMsgId", "uid", "addChat", "", "msgInfo", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "msgInfoList", "", "checkChatKey", "keyPrefix", "clear", "deleteAllChat", "deleteChat", "chatId", "deleteChatList", "getAddChatKey", "getChatIndex", "hasLocalData", "", "initChat", "parseMinAndMaxMsgId", "queryChat", "queryChatAll", "recordChatIndex", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public class ChatDB {
    @NotNull
    private String IM_CHAT_KEY;
    @NotNull
    private String IM_CHAT_KEY_INDEX;
    @NotNull
    private Set<String> chatKeySet = new LinkedHashSet();
    private int minMsgId = -1;
    private int maxMsgId = -1;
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

    public ChatDB(@NotNull String imChatKeyIndex, @NotNull String imChatKey) {
        Intrinsics.checkNotNullParameter(imChatKeyIndex, "imChatKeyIndex");
        Intrinsics.checkNotNullParameter(imChatKey, "imChatKey");
        this.IM_CHAT_KEY_INDEX = "";
        this.IM_CHAT_KEY = "";
        this.IM_CHAT_KEY_INDEX = imChatKeyIndex;
        this.IM_CHAT_KEY = imChatKey;
    }

    public final void initChat(int i) {
        boolean contains$default;
        clear();
        this.uid = i;
        Set<String> fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(this.IM_CHAT_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet<>();
        }
        for (String str : fetchCommonKey) {
            Log.i("IM", "imChatKey:" + str);
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) String.valueOf(i), false, 2, (Object) null);
            if (contains$default) {
                MsgInfo msgInfo = (MsgInfo) IMDB.INSTANCE.getCommonCache(str, MsgInfo.class, null);
                this.chatKeySet.add(str);
                if (msgInfo != null) {
                    parseMinAndMaxMsgId(str);
                }
            }
        }
    }

    private final void parseMinAndMaxMsgId(String str) {
        String str2;
        int i;
        List split$default = str != null ? StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null) : null;
        int size = (split$default != null ? split$default.size() : 2) - 2;
        if (split$default == null || (str2 = (String) split$default.get(size)) == null) {
            str2 = "0";
        }
        try {
            i = Integer.parseInt(str2);
        } catch (Exception e) {
            e.printStackTrace();
            i = -1;
        }
        if (i != -1) {
            if (this.minMsgId == -1 || this.maxMsgId == -1) {
                this.minMsgId = i;
                this.maxMsgId = i;
            }
            if (i < this.minMsgId) {
                this.minMsgId = i;
            }
            if (i > this.maxMsgId) {
                this.maxMsgId = i;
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
        StringBuilder sb = new StringBuilder();
        sb.append(this.IM_CHAT_KEY);
        Integer num = null;
        sb.append(msgInfo != null ? msgInfo.getChatId() : null);
        sb.append('_');
        if (msgInfo != null) {
            num = Integer.valueOf(msgInfo.getMsgId());
        }
        sb.append(num);
        sb.append('_');
        sb.append(recordChatIndex);
        return sb.toString();
    }

    private final String checkChatKey(String str) {
        boolean contains$default;
        for (String str2 : this.chatKeySet) {
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null);
            if (contains$default) {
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
        return this.chatKeySet.size() > 0;
    }

    public final void addChat(@Nullable MsgInfo msgInfo) {
        boolean isBlank;
        if (msgInfo != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(checkChatKey(this.IM_CHAT_KEY + msgInfo.getChatId() + '_' + msgInfo.getMsgId()));
            if (!(!isBlank)) {
                String addChatKey = getAddChatKey(msgInfo);
                if (IMDB.INSTANCE.putCommonCache(addChatKey, msgInfo)) {
                    this.chatKeySet.add(addChatKey);
                }
            }
        }
    }

    public final void addChat(@Nullable List<MsgInfo> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        for (MsgInfo msgInfo : list) {
            addChat(msgInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.seven.movie.im.mvp.model.entity.req.MsgInfo queryChat(@org.jetbrains.annotations.Nullable com.seven.movie.im.mvp.model.entity.req.MsgInfo r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.IM_CHAT_KEY
            r0.append(r1)
            r1 = 0
            if (r4 == 0) goto L_0x0012
            java.lang.String r2 = r4.getChatId()
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            r0.append(r2)
            r2 = 95
            r0.append(r2)
            if (r4 == 0) goto L_0x0026
            int r4 = r4.getMsgId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x0027
        L_0x0026:
            r4 = r1
        L_0x0027:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r3.checkChatKey(r4)
            if (r4 == 0) goto L_0x003d
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r0 = 0
            goto L_0x003e
        L_0x003d:
            r0 = 1
        L_0x003e:
            if (r0 == 0) goto L_0x0041
            return r1
        L_0x0041:
            com.seven.movie.im.mvp.model.db.IMDB r0 = com.seven.movie.im.mvp.model.db.IMDB.INSTANCE
            java.lang.Class<com.seven.movie.im.mvp.model.entity.req.MsgInfo> r2 = com.seven.movie.im.mvp.model.entity.req.MsgInfo.class
            android.os.Parcelable r4 = r0.getCommonCache(r4, r2, r1)
            com.seven.movie.im.mvp.model.entity.req.MsgInfo r4 = (com.seven.movie.im.mvp.model.entity.req.MsgInfo) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.model.db.ChatDB.queryChat(com.seven.movie.im.mvp.model.entity.req.MsgInfo):com.seven.movie.im.mvp.model.entity.req.MsgInfo");
    }

    @NotNull
    public final List<MsgInfo> queryChatAll() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.chatKeySet) {
            MsgInfo msgInfo = (MsgInfo) IMDB.INSTANCE.getCommonCache(str, MsgInfo.class, null);
            if (msgInfo != null) {
                arrayList.add(msgInfo);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void deleteChatList(@org.jetbrains.annotations.Nullable com.seven.movie.im.mvp.model.entity.req.MsgInfo r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.IM_CHAT_KEY
            r0.append(r1)
            r1 = 0
            if (r4 == 0) goto L_0x0012
            java.lang.String r2 = r4.getChatId()
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            r0.append(r2)
            r2 = 95
            r0.append(r2)
            if (r4 == 0) goto L_0x0025
            int r4 = r4.getMsgId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L_0x0025:
            r0.append(r1)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r3.checkChatKey(r4)
            if (r4 == 0) goto L_0x003b
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r0 = 0
            goto L_0x003c
        L_0x003b:
            r0 = 1
        L_0x003c:
            if (r0 == 0) goto L_0x003f
            return
        L_0x003f:
            com.seven.movie.im.mvp.model.db.IMDB r0 = com.seven.movie.im.mvp.model.db.IMDB.INSTANCE
            r0.clearCommonKey(r4)
            java.util.Set<java.lang.String> r0 = r3.chatKeySet
            r0.remove(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.model.db.ChatDB.deleteChatList(com.seven.movie.im.mvp.model.entity.req.MsgInfo):void");
    }

    public final void deleteChat(@Nullable String str) {
        boolean contains$default;
        String str2 = this.IM_CHAT_KEY + str;
        ArrayList<String> arrayList = new ArrayList();
        for (String str3 : this.chatKeySet) {
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) str2, false, 2, (Object) null);
            if (contains$default && !TextUtils.isEmpty(str3)) {
                arrayList.add(str3);
            }
        }
        for (String str4 : arrayList) {
            IMDB.INSTANCE.clearCommonKey(str4);
            this.chatKeySet.remove(str4);
        }
    }

    public final void deleteAllChat() {
        Set<String> fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(this.IM_CHAT_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet<>();
        }
        for (String str : fetchCommonKey) {
            IMDB.INSTANCE.clearCommonKey(str);
        }
        this.chatKeySet.clear();
    }

    public final void clear() {
        this.maxMsgId = -1;
        this.minMsgId = -1;
        this.chatKeySet.clear();
    }
}
