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
import com.seven.movie.commonservice.im.bean.ImTokenInfo;
import com.seven.movie.commonservice.im.bean.LogInfo;
import com.seven.movie.commonservice.im.bean.SendOrderMsgReq;
import com.seven.movie.commonservice.im.service.IMModelService;
import com.seven.movie.im.mvp.model.api.Api;
import com.seven.movie.im.mvp.model.db.service.IMService;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import com.seven.movie.im.mvp.model.entity.req.ChatOrderReq;
import com.seven.movie.im.mvp.model.entity.req.ChatReq;
import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.im.mvp.model.entity.req.MsgReadReq;
import com.seven.movie.im.mvp.model.entity.req.SendMsgReq;
import com.seven.movie.im.mvp.model.entity.req.UserReq;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J&\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00100\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014J$\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\fJ&\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\fH\u0016J$\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00160\fH\u0016J.\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\fH\u0016J.\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\fH\u0016J,\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0016\u0018\u00010\fJ,\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0016\u0018\u00010\fJ(\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\fH\u0016J\u001e\u0010)\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\fJ\u0018\u0010+\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\fH\u0016J6\u0010-\u001a\u00020\u00062\u001e\u0010.\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100/2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016J \u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\fH\u0016J.\u00102\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\f\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\u001e\u00104\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\fH\u0016J&\u00105\u001a\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J0\u00107\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\u0016\u00108\u001a\u0012\u0012\u0004\u0012\u00020:09j\b\u0012\u0004\u0012\u00020:`;H\u0016J&\u0010<\u001a\u00020\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J(\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\u001e\u0010A\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020B2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fJ.\u0010C\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\fH\u0016J\u001e\u0010D\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¨\u0006E"}, d2 = {"Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "Lcom/seven/movie/im/app/service/IMChatService;", "()V", "blockUser", "", "userId", "", "blackout", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "chatList", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "pageIndex", "", "chatListById", "id", "", "chatListByNoPoll", "chatNewMsgPage", "chatId", "maxMsgId", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "chatOldMsgPage", "midMsgId", "chatOrderNewMsgPage", "workCode", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "chatOrderOldMsgPage", "minMsgId", "enterChat", "otherUid", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "enterWorkOrderChat", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "getImToken", "Lcom/seven/movie/commonservice/im/bean/ImTokenInfo;", "getUserLastMsgTime", "transformer", "Lio/reactivex/ObservableTransformer;", "hasNoReadMsg", "isLf", "msgRead", "msgIds", "recommendChatInfoList", "removeChat", "chatIds", "saveUserLog", "logInfo", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/im/bean/LogInfo;", "Lkotlin/collections/ArrayList;", "sayHello", "uIds", "sendMsg", "toUId", "content", "sendOrderMsg", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "watchChatMsg", "workOrderMsgRead", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/chat/service/IMModelServiceImpl")
public final class IMModelServiceImpl extends HModelService implements IMModelService, IMChatService {
    public void blockUser(int i, boolean z, @Nullable NetModelCallback<Object> netModelCallback) {
        UserReq userReq = new UserReq();
        userReq.setBlock(Boolean.valueOf(z));
        userReq.setOtherUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).blockUser(convertBaseReq(userReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$blockUser$1(netModelCallback));
    }

    public void chatListById(@NotNull String str, @Nullable NetModelCallback<List<ChatInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "id");
        BaseReq basePageReq = new BasePageReq();
        basePageReq.data = str;
        ((Api) getApi(Api.class)).chatListById(basePageReq).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$chatListById$1(netModelCallback));
    }

    public final void chatList(int i, @Nullable NetModelCallback<List<ChatInfo>> netModelCallback) {
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setPageSize(20);
        basePageReq.setCurrentPage(i);
        ((Api) getApi(Api.class)).chatList(basePageReq).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$chatList$1(netModelCallback));
    }

    @NotNull
    public final Observable<BaseRep<List<ChatInfo>>> chatList(@NotNull BasePageReq<Object> basePageReq) {
        Intrinsics.checkNotNullParameter(basePageReq, "request");
        basePageReq = ((Api) getApi(Api.class)).chatList(basePageReq);
        Intrinsics.checkNotNullExpressionValue(basePageReq, "getApi(Api::class.java).chatList(request)");
        return basePageReq;
    }

    public void chatListByNoPoll(int i, @NotNull NetModelCallback<List<ChatInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(netModelCallback, "callback");
        ((Api) getApi(Api.class)).chatListByNoPoll(convertBaseReq(Integer.valueOf(i))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$chatListByNoPoll$1(netModelCallback));
    }

    public void getUserLastMsgTime(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> observableTransformer, @NotNull NetModelCallback<Integer> netModelCallback) {
        Intrinsics.checkNotNullParameter(observableTransformer, "transformer");
        Intrinsics.checkNotNullParameter(netModelCallback, "callback");
        ((Api) getApi(Api.class)).getUserLastMsgTime(convertReq()).compose(observableTransformer).subscribe(new IMModelServiceImpl$getUserLastMsgTime$1(netModelCallback));
    }

    public void chatNewMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(str);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).chatNewMsgPage(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$chatNewMsgPage$1(netModelCallback));
    }

    public void chatOldMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(str);
        chatReq.setMinMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).chatOldMsgPage(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$chatOldMsgPage$1(netModelCallback));
    }

    public void enterChat(int i, int i2, @Nullable NetModelCallback<EnterChatResult> netModelCallback) {
        ChatReq chatReq = new ChatReq();
        chatReq.setMaxMsgId(Integer.valueOf(0));
        chatReq.setOtherUid(Integer.valueOf(i));
        chatReq.setMaxMsgId(Integer.valueOf(i2));
        ((Api) getApi(Api.class)).enterChat(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$enterChat$1(netModelCallback));
    }

    public void hasNoReadMsg(boolean z, @Nullable NetModelCallback<Integer> netModelCallback) {
        Class cls = Api.class;
        if (z) {
            z = ((Api) getApi(cls)).hasNoReadMsglf(convertReq());
        } else {
            z = ((Api) getApi(cls)).hasNoReadMsg(convertReq());
        }
        z.compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$hasNoReadMsg$1(netModelCallback));
    }

    public void getImToken(@Nullable NetModelCallback<ImTokenInfo> netModelCallback) {
        ((Api) getApi(Api.class)).getImToken(convertBaseReq("")).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$getImToken$1(netModelCallback));
    }

    public void saveUserLog(@Nullable NetModelCallback<Boolean> netModelCallback, @NotNull ArrayList<LogInfo> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "logInfo");
        ((Api) getApi(Api.class)).saveUserLog(convertBaseReq(arrayList)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$saveUserLog$1(netModelCallback));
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
        ((Api) getApi(Api.class)).msgRead(convertBaseReq(msgReadReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$msgRead$1(netModelCallback));
    }

    public void recommendChatInfoList(@Nullable NetModelCallback<List<ChatInfo>> netModelCallback) {
        if (IMService.INSTANCE.isRecommendChat()) {
            if (netModelCallback != null) {
                netModelCallback.onFail("100");
            }
            return;
        }
        ((Api) getApi(Api.class)).recommendChatInfoList(convertReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$recommendChatInfoList$1(netModelCallback));
    }

    public void removeChat(@NotNull List<String> list, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(list, "chatIds");
        if (list.isEmpty()) {
            if (netModelCallback != null) {
                netModelCallback.onFail("100");
            }
            return;
        }
        ((Api) getApi(Api.class)).removeChat(convertBaseReq(list)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$removeChat$1(netModelCallback));
    }

    public void sayHello(@NotNull List<Integer> list, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(list, "uIds");
        if (list.isEmpty()) {
            if (netModelCallback != null) {
                netModelCallback.onFail("100");
            }
            return;
        }
        ((Api) getApi(Api.class)).sayHello(convertBaseReq(list)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$sayHello$1(netModelCallback));
    }

    public void sendMsg(int i, @NotNull String str, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        SendMsgReq sendMsgReq = new SendMsgReq();
        sendMsgReq.setContent(str);
        sendMsgReq.setSeq(Long.valueOf(System.currentTimeMillis()));
        sendMsgReq.setToUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).sendMsg(convertBaseReq(sendMsgReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$sendMsg$1(netModelCallback));
    }

    public void watchChatMsg(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(str);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).watchChatMsg(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$watchChatMsg$1(netModelCallback));
    }

    public final void enterWorkOrderChat(@NotNull String str, @Nullable NetModelCallback<EnterChatOrder> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        ((Api) getApi(Api.class)).enterWorkOrderChat(convertBaseReq(str)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$enterWorkOrderChat$1(netModelCallback));
    }

    public final void chatOrderNewMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgOrderInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        ChatOrderReq chatOrderReq = new ChatOrderReq();
        chatOrderReq.setMaxMsgId(Integer.valueOf(i));
        chatOrderReq.setWorkCode(str);
        ((Api) getApi(Api.class)).chatOrderNewMsgPage(convertBaseReq(chatOrderReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$chatOrderNewMsgPage$1(netModelCallback));
    }

    public final void chatOrderOldMsgPage(@NotNull String str, int i, @Nullable NetModelCallback<List<MsgOrderInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        ChatOrderReq chatOrderReq = new ChatOrderReq();
        chatOrderReq.setMinMsgId(Integer.valueOf(i));
        chatOrderReq.setWorkCode(str);
        ((Api) getApi(Api.class)).chatOrderOldMsgPage(convertBaseReq(chatOrderReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$chatOrderOldMsgPage$1(netModelCallback));
    }

    public final void workOrderMsgRead(@NotNull String str, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(str, "workCode");
        ((Api) getApi(Api.class)).workOrderMsgRead(convertBaseReq(str)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$workOrderMsgRead$1(netModelCallback));
    }

    public final void sendOrderMsg(@NotNull SendOrderMsgReq sendOrderMsgReq, @Nullable NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(sendOrderMsgReq, "request");
        ((Api) getApi(Api.class)).sendOrderMsg(convertBaseReq(sendOrderMsgReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new IMModelServiceImpl$sendOrderMsg$1(netModelCallback));
    }
}
