package com.seven.movie.p084im.mvp.model.p086db;

import android.util.Log;
import com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0006\u0010\u001c\u001a\u00020\u0015J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0005J\u0012\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010&\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\b\u0010'\u001a\u00020\u000bH\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m231d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatOrderDB;", "", "()V", "chatKeySet", "", "", "getChatKeySet", "()Ljava/util/Set;", "setChatKeySet", "(Ljava/util/Set;)V", "maxMsgId", "", "getMaxMsgId", "()I", "setMaxMsgId", "(I)V", "minMsgId", "getMinMsgId", "setMinMsgId", "workCode", "addChat", "", "msgInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "msgInfoList", "", "checkChatKey", "keyPrefix", "clear", "deleteAllChat", "deleteChatList", "getAddChatKey", "getChatIndex", "hasLocalData", "", "initChat", "parseMinAndMaxMsgId", "imChatKey", "queryChat", "recordChatIndex", "Companion", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.ChatOrderDB */
/* loaded from: classes12.dex */
public final class ChatOrderDB {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String IM_CHAT_ORDER_KEY = "icok_";
    @NotNull
    public static final String IM_CHAT_ORDER_KEY_INDEX = "c_o_k_index";
    @NotNull
    private Set<String> chatKeySet = new LinkedHashSet();
    private int minMsgId = -1;
    private int maxMsgId = -1;
    private String workCode = "";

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

    @Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m231d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatOrderDB$Companion;", "", "()V", "IM_CHAT_ORDER_KEY", "", "IM_CHAT_ORDER_KEY_INDEX", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.db.ChatOrderDB$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void initChat(@NotNull String workCode) {
        boolean contains$default;
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        clear();
        this.workCode = workCode;
        Set<String> fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(IM_CHAT_ORDER_KEY);
        if (fetchCommonKey == null) {
            fetchCommonKey = new LinkedHashSet<>();
        }
        for (String str : fetchCommonKey) {
            Log.i("IM", "imChatOrderKey:" + str);
            contains$default = StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) workCode, false, 2, (Object) null);
            if (contains$default) {
                this.chatKeySet.add(str);
                parseMinAndMaxMsgId(str);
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
        return IMDB.INSTANCE.getCommonIntegerCache(IM_CHAT_ORDER_KEY_INDEX);
    }

    private final int recordChatIndex() {
        int chatIndex = getChatIndex() + 1;
        IMDB.INSTANCE.putCommonCache(IM_CHAT_ORDER_KEY_INDEX, chatIndex);
        return chatIndex;
    }

    private final String getAddChatKey(MsgOrderInfo msgOrderInfo) {
        int recordChatIndex = recordChatIndex();
        StringBuilder sb = new StringBuilder();
        sb.append(IM_CHAT_ORDER_KEY);
        Integer num = null;
        sb.append(msgOrderInfo != null ? msgOrderInfo.getWorkCode() : null);
        sb.append('_');
        if (msgOrderInfo != null) {
            num = Integer.valueOf(msgOrderInfo.getMsgId());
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
        initChat(this.workCode);
        return this.chatKeySet.size() > 0;
    }

    public final void addChat(@Nullable MsgOrderInfo msgOrderInfo) {
        boolean isBlank;
        if (msgOrderInfo != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(checkChatKey(IM_CHAT_ORDER_KEY + msgOrderInfo.getWorkCode() + '_' + msgOrderInfo.getMsgId()));
            if (!(!isBlank)) {
                String addChatKey = getAddChatKey(msgOrderInfo);
                if (IMDB.INSTANCE.putCommonCache(addChatKey, msgOrderInfo)) {
                    this.chatKeySet.add(addChatKey);
                }
            }
        }
    }

    public final void addChat(@Nullable List<MsgOrderInfo> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        for (MsgOrderInfo msgOrderInfo : list) {
            addChat(msgOrderInfo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo queryChat(@org.jetbrains.annotations.Nullable com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "icok_"
            r0.append(r1)
            r1 = 0
            if (r4 == 0) goto L12
            java.lang.String r2 = r4.getWorkCode()
            goto L13
        L12:
            r2 = r1
        L13:
            r0.append(r2)
            r2 = 95
            r0.append(r2)
            if (r4 == 0) goto L26
            int r4 = r4.getMsgId()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L27
        L26:
            r4 = r1
        L27:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r3.checkChatKey(r4)
            if (r4 == 0) goto L3d
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L3b
            goto L3d
        L3b:
            r0 = 0
            goto L3e
        L3d:
            r0 = 1
        L3e:
            if (r0 == 0) goto L41
            return r1
        L41:
            com.seven.movie.im.mvp.model.db.IMDB r0 = com.seven.movie.p084im.mvp.model.p086db.IMDB.INSTANCE
            java.lang.Class<com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo> r2 = com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo.class
            android.os.Parcelable r4 = r0.getCommonCache(r4, r2, r1)
            com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo r4 = (com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.p086db.ChatOrderDB.queryChat(com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo):com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void deleteChatList(@org.jetbrains.annotations.Nullable com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "icok_"
            r0.append(r1)
            r1 = 0
            if (r4 == 0) goto L12
            java.lang.String r2 = r4.getWorkCode()
            goto L13
        L12:
            r2 = r1
        L13:
            r0.append(r2)
            r2 = 95
            r0.append(r2)
            if (r4 == 0) goto L25
            int r4 = r4.getMsgId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L25:
            r0.append(r1)
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r3.checkChatKey(r4)
            if (r4 == 0) goto L3b
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L39
            goto L3b
        L39:
            r0 = 0
            goto L3c
        L3b:
            r0 = 1
        L3c:
            if (r0 == 0) goto L3f
            return
        L3f:
            com.seven.movie.im.mvp.model.db.IMDB r0 = com.seven.movie.p084im.mvp.model.p086db.IMDB.INSTANCE
            r0.clearCommonKey(r4)
            java.util.Set<java.lang.String> r0 = r3.chatKeySet
            r0.remove(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.p084im.mvp.model.p086db.ChatOrderDB.deleteChatList(com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo):void");
    }

    public final void deleteAllChat() {
        Set<String> fetchCommonKey = IMDB.INSTANCE.fetchCommonKey(IM_CHAT_ORDER_KEY);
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
