package com.seven.movie.p084im.app.service;

import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.p084im.mvp.model.entity.EnterChatResult;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH&J&\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0014\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\tH&J$\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\tH&J.\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00052\u0014\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r\u0018\u00010\tH&J.\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00052\u0014\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r\u0018\u00010\tH&J(\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\tH&J6\u0010\u001a\u001a\u00020\u00032\u001e\u0010\u001b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001d0\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH&J.\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH&J&\u0010 \u001a\u00020\u00032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\r2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH&J(\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\f2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH&J.\u0010%\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00052\u0014\u0010\b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r\u0018\u00010\tH&¨\u0006&"}, m104d2 = {"Lcom/seven/movie/im/app/service/IMChatService;", "", "blockUser", "", "userId", "", "blackout", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "chatListById", "id", "", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "chatListByNoPoll", "pageIndex", "chatNewMsgPage", "chatId", "maxMsgId", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "chatOldMsgPage", "midMsgId", "enterChat", "otherUid", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "getUserLastMsgTime", "transformer", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "msgRead", "msgIds", "removeChat", "chatIds", "sendMsg", "toUId", UriUtil.LOCAL_CONTENT_SCHEME, "watchChatMsg", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.IMChatService */
/* loaded from: classes13.dex */
public interface IMChatService {
    void blockUser(int i, boolean z, @Nullable NetModelCallback<Object> netModelCallback);

    void chatListById(@NotNull String str, @Nullable NetModelCallback<List<ChatInfo>> netModelCallback);

    void chatListByNoPoll(int i, @NotNull NetModelCallback<List<ChatInfo>> netModelCallback);

    void chatNewMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback);

    void chatOldMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback);

    void enterChat(int i, int i2, @Nullable NetModelCallback<EnterChatResult> netModelCallback);

    void getUserLastMsgTime(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback);

    void msgRead(@NotNull String str, @NotNull List<Integer> list, @Nullable NetModelCallback<Object> netModelCallback);

    void removeChat(@NotNull List<String> list, @Nullable NetModelCallback<Object> netModelCallback);

    void sendMsg(int i, @NotNull String str, @Nullable NetModelCallback<Object> netModelCallback);

    void watchChatMsg(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback);
}
