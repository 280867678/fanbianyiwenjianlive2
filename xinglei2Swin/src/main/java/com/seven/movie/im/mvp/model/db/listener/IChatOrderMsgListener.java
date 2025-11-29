package com.seven.movie.im.mvp.model.db.listener;

import com.seven.movie.im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\u0018\u0010\u000e\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bH&J\u001a\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\fH&¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/im/mvp/model/db/listener/IChatOrderMsgListener;", "", "enterChat", "", "requestStatus", "", "enterChatOrder", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "finishOrderChat", "newMsgChat", "msgInfos", "", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "oldMsgChat", "removeMsgChat", "msgId", "sendMsgChat", "msgInfo", "Companion", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public interface IChatOrderMsgListener {
    public static final IChatOrderMsgListener$Companion Companion = IChatOrderMsgListener$Companion.$$INSTANCE;
    public static final int MAX_SIZE_MSG_ENTER = 20;
    public static final int MAX_SIZE_MSG_NEW_OLD = 30;
    public static final int REQUEST_STATUS_ERROR = 2;
    public static final int REQUEST_STATUS_LOADING = 1;
    public static final int REQUEST_STATUS_NO_DATA = 4;
    public static final int REQUEST_STATUS_SUCCESS = 3;
    public static final int REQUEST_TYPE_MSG_ENTER = 1;
    public static final int REQUEST_TYPE_MSG_NEW = 2;
    public static final int REQUEST_TYPE_MSG_NONE = 0;
    public static final int REQUEST_TYPE_MSG_OLD = 3;

    void enterChat(int i, @Nullable EnterChatOrder enterChatOrder);

    void finishOrderChat();

    void newMsgChat(int i, @Nullable List<MsgOrderInfo> list);

    void oldMsgChat(int i, @Nullable List<MsgOrderInfo> list);

    void removeMsgChat(int i);

    void removeMsgChat(@Nullable List<Integer> list);

    void sendMsgChat(int i, @Nullable MsgOrderInfo msgOrderInfo);
}
