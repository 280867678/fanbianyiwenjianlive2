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

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0016\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0006\u0010\u001c\u001a\u00020\u0015J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0005J\u0012\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010&\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\b\u0010'\u001a\u00020\u000bH\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatOrderDB;", "", "()V", "chatKeySet", "", "", "getChatKeySet", "()Ljava/util/Set;", "setChatKeySet", "(Ljava/util/Set;)V", "maxMsgId", "", "getMaxMsgId", "()I", "setMaxMsgId", "(I)V", "minMsgId", "getMinMsgId", "setMinMsgId", "workCode", "addChat", "", "msgInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "msgInfoList", "", "checkChatKey", "keyPrefix", "clear", "deleteAllChat", "deleteChatList", "getAddChatKey", "getChatIndex", "hasLocalData", "", "initChat", "parseMinAndMaxMsgId", "imChatKey", "queryChat", "recordChatIndex", "Companion", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.db.ChatOrderDB */
/* loaded from: classes13.dex */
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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/db/ChatOrderDB$Companion;", "", "()V", "IM_CHAT_ORDER_KEY", "", "IM_CHAT_ORDER_KEY_INDEX", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.mvp.model.db.ChatOrderDB$Companion */
    /* loaded from: classes13.dex */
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MsgOrderInfo queryChat(@Nullable MsgOrderInfo msgOrderInfo) {
        boolean z;
        boolean isBlank;
        StringBuilder sb = new StringBuilder();
        sb.append(IM_CHAT_ORDER_KEY);
        sb.append(msgOrderInfo != null ? msgOrderInfo.getWorkCode() : null);
        sb.append('_');
        sb.append(msgOrderInfo != null ? Integer.valueOf(msgOrderInfo.getMsgId()) : null);
        String checkChatKey = checkChatKey(sb.toString());
        if (checkChatKey != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(checkChatKey);
            if (!isBlank) {
                z = false;
                if (!z) {
                    return null;
                }
                return (MsgOrderInfo) IMDB.INSTANCE.getCommonCache(checkChatKey, MsgOrderInfo.class, null);
            }
        }
        z = true;
        if (!z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void deleteChatList(@Nullable MsgOrderInfo msgOrderInfo) {
        boolean z;
        boolean isBlank;
        StringBuilder sb = new StringBuilder();
        sb.append(IM_CHAT_ORDER_KEY);
        Integer num = null;
        sb.append(msgOrderInfo != null ? msgOrderInfo.getWorkCode() : null);
        sb.append('_');
        if (msgOrderInfo != null) {
            num = Integer.valueOf(msgOrderInfo.getMsgId());
        }
        sb.append(num);
        String checkChatKey = checkChatKey(sb.toString());
        if (checkChatKey != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(checkChatKey);
            if (!isBlank) {
                z = false;
                if (z) {
                    IMDB.INSTANCE.clearCommonKey(checkChatKey);
                    this.chatKeySet.remove(checkChatKey);
                    return;
                }
                return;
            }
        }
        z = true;
        if (z) {
        }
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
