package com.seven.movie.im.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.facebook.common.util.UriUtil;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.mvp.model.api.Api;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.model.entity.req.ChatReq;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.im.mvp.model.entity.req.MsgReadReq;
import com.seven.movie.im.mvp.model.entity.req.SendMsgReq;
import com.seven.movie.im.mvp.model.entity.req.UserReq;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J&\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000bH\u0016J$\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000bH\u0016J.\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0018\u00010\u000bH\u0016J.\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0018\u00010\u000bH\u0016J(\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000bH\u0016J6\u0010\u001d\u001a\u00020\u00052\u001e\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0\u001f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0016J.\u0010!\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J&\u0010#\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00102\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J(\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u000f2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J.\u0010(\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0018\u00010\u000bH\u0016¨\u0006)"}, d2 = {"Lcom/seven/movie/im/app/service/IMModelLfServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/im/app/service/IMChatService;", "()V", "blockUser", "", "userId", "", "blackout", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "chatListById", "id", "", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "chatListByNoPoll", "pageIndex", "chatNewMsgPage", "chatId", "maxMsgId", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "chatOldMsgPage", "midMsgId", "enterChat", "otherUid", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "getUserLastMsgTime", "transformer", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "msgRead", "msgIds", "removeChat", "chatIds", "sendMsg", "toUId", "content", "watchChatMsg", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/chat/service/IMModelLfServiceImpl")
public final class IMModelLfServiceImpl extends HModelService implements IMChatService {
    public void chatListById(@NotNull String str, @Nullable NetModelCallback<List<ChatInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "id");
        BaseReq basePageReq = new BasePageReq();
        basePageReq.data = str;
        ((Api) getApi(Api.class)).chatListByIdlf(basePageReq).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$chatListById$1(netModelCallback));
    }

    public void chatListByNoPoll(int i, @NotNull NetModelCallback<List<ChatInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(netModelCallback, "callback");
        ((Api) getApi(Api.class)).chatListByNoPolllf(convertBaseReq(Integer.valueOf(i))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$chatListByNoPoll$1(netModelCallback));
    }

    public void getUserLastMsgTime(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback) {
        Intrinsics.checkNotNullParameter(observableTransformer, "transformer");
        Intrinsics.checkNotNullParameter(netModelCallback, "callback");
        ((Api) getApi(Api.class)).getUserLastMsgTimelf(convertReq()).compose(observableTransformer).subscribe(new IMModelLfServiceImpl$getUserLastMsgTime$1(netModelCallback));
    }

    public void chatNewMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(str);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).chatNewMsgPagelf(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$chatNewMsgPage$1(netModelCallback));
    }

    public void chatOldMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(str);
        chatReq.setMinMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).chatOldMsgPagelf(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$chatOldMsgPage$1(netModelCallback));
    }

    public void enterChat(int i, int i2, @Nullable NetModelCallback<EnterChatResult> netModelCallback) {
        ChatReq chatReq = new ChatReq();
        chatReq.setMaxMsgId(Integer.valueOf(0));
        chatReq.setOtherUid(Integer.valueOf(i));
        chatReq.setMaxMsgId(Integer.valueOf(i2));
        ((Api) getApi(Api.class)).enterChatlf(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$enterChat$1(netModelCallback));
    }

    public void sendMsg(int i, @NotNull String str, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        SendMsgReq sendMsgReq = new SendMsgReq();
        sendMsgReq.setContent(str);
        sendMsgReq.setSeq(Long.valueOf(System.currentTimeMillis()));
        sendMsgReq.setToUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).sendMsglf(convertBaseReq(sendMsgReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$sendMsg$1(netModelCallback));
    }

    public void msgRead(@NotNull String str, @NotNull List<Integer> list, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        Intrinsics.checkNotNullParameter(list, "msgIds");
        if (list.isEmpty() && netModelCallback != null) {
            netModelCallback.onFail("100");
        }
        MsgReadReq msgReadReq = new MsgReadReq();
        msgReadReq.setChatId(str);
        msgReadReq.setIdList(list);
        ((Api) getApi(Api.class)).msgReadlf(convertBaseReq(msgReadReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$msgRead$1(netModelCallback));
    }

    public void removeChat(@NotNull List<String> list, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(list, "chatIds");
        if (list.isEmpty()) {
            if (netModelCallback != null) {
                netModelCallback.onFail("100");
            }
            return;
        }
        ((Api) getApi(Api.class)).removeChatlf(convertBaseReq(list)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$removeChat$1(netModelCallback));
    }

    public void watchChatMsg(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(str);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).watchChatMsg(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$watchChatMsg$1(netModelCallback));
    }

    public void blockUser(int i, boolean z, @Nullable NetModelCallback<Object> netModelCallback) {
        UserReq userReq = new UserReq();
        userReq.setBlock(Boolean.valueOf(z));
        userReq.setOtherUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).blockUser(convertBaseReq(userReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelLfServiceImpl$blockUser$1(netModelCallback));
    }
}
