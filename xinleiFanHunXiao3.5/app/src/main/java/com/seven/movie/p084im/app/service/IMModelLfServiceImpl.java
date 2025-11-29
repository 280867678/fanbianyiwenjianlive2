package com.seven.movie.p084im.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.facebook.common.util.UriUtil;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.p084im.mvp.model.api.Api;
import com.seven.movie.p084im.mvp.model.entity.EnterChatResult;
import com.seven.movie.p084im.mvp.model.entity.req.ChatReq;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.p084im.mvp.model.entity.req.MsgReadReq;
import com.seven.movie.p084im.mvp.model.entity.req.SendMsgReq;
import com.seven.movie.p084im.mvp.model.entity.req.UserReq;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.ChatComponent.CHAT_MODEL_LF_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J&\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0018\u00010\u000bH\u0016J$\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000bH\u0016J.\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0018\u00010\u000bH\u0016J.\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0018\u00010\u000bH\u0016J(\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u000bH\u0016J6\u0010\u001d\u001a\u00020\u00052\u001e\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0\u001f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0016J.\u0010!\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J&\u0010#\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00102\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J(\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u000f2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J.\u0010(\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00072\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0018\u00010\u000bH\u0016¨\u0006)"}, m104d2 = {"Lcom/seven/movie/im/app/service/IMModelLfServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/im/app/service/IMChatService;", "()V", "blockUser", "", "userId", "", "blackout", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "chatListById", "id", "", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "chatListByNoPoll", "pageIndex", "chatNewMsgPage", "chatId", "maxMsgId", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "chatOldMsgPage", "midMsgId", "enterChat", "otherUid", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "getUserLastMsgTime", "transformer", "Lio/reactivex/ObservableTransformer;", "Lcom/seven/movie/commonservice/api/BaseRep;", "msgRead", "msgIds", "removeChat", "chatIds", "sendMsg", "toUId", UriUtil.LOCAL_CONTENT_SCHEME, "watchChatMsg", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.IMModelLfServiceImpl */
/* loaded from: classes13.dex */
public final class IMModelLfServiceImpl extends HModelService implements IMChatService {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void chatListById(@NotNull String id, @Nullable final NetModelCallback<List<ChatInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(id, "id");
        BasePageReq<String> basePageReq = new BasePageReq<>();
        basePageReq.data = id;
        ((Api) getApi(Api.class)).chatListByIdlf(basePageReq).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<ChatInfo>>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$chatListById$1
            public void onSuccessHandler(@Nullable List<ChatInfo> list) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void chatListByNoPoll(int i, @NotNull final NetModelCallback<List<ChatInfo>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((Api) getApi(Api.class)).chatListByNoPolllf(convertBaseReq(Integer.valueOf(i))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<ChatInfo>>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$chatListByNoPoll$1
            public void onSuccessHandler(@Nullable List<ChatInfo> list) {
                NetModelCallback.this.onSuccess(list);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback.this.onFail(str);
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void getUserLastMsgTime(@NotNull ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> transformer, @NotNull final NetModelCallback<Integer> callback) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((Api) getApi(Api.class)).getUserLastMsgTimelf(convertReq()).compose(transformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$getUserLastMsgTime$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onSuccess(num);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback = NetModelCallback.this;
                if (netModelCallback != null) {
                    netModelCallback.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void chatNewMsgPage(@NotNull String chatId, int i, @Nullable final NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(chatId);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).chatNewMsgPagelf(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgInfo>>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$chatNewMsgPage$1
            public void onSuccessHandler(@Nullable List<MsgInfo> list) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void chatOldMsgPage(@NotNull String chatId, int i, @Nullable final NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(chatId);
        chatReq.setMinMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).chatOldMsgPagelf(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgInfo>>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$chatOldMsgPage$1
            public void onSuccessHandler(@Nullable List<MsgInfo> list) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void enterChat(int i, int i2, @Nullable final NetModelCallback<EnterChatResult> netModelCallback) {
        ChatReq chatReq = new ChatReq();
        chatReq.setMaxMsgId(0);
        chatReq.setOtherUid(Integer.valueOf(i));
        chatReq.setMaxMsgId(Integer.valueOf(i2));
        ((Api) getApi(Api.class)).enterChatlf(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<EnterChatResult>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$enterChat$1
            public void onSuccessHandler(@Nullable EnterChatResult enterChatResult) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(enterChatResult);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void sendMsg(int i, @NotNull String content, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(content, "content");
        SendMsgReq sendMsgReq = new SendMsgReq();
        sendMsgReq.setContent(content);
        sendMsgReq.setSeq(Long.valueOf(System.currentTimeMillis()));
        sendMsgReq.setToUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).sendMsglf(convertBaseReq(sendMsgReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$sendMsg$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(@Nullable Object obj) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void msgRead(@NotNull String chatId, @NotNull List<Integer> msgIds, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(msgIds, "msgIds");
        if (msgIds.isEmpty() && netModelCallback != null) {
            netModelCallback.onFail("100");
        }
        MsgReadReq msgReadReq = new MsgReadReq();
        msgReadReq.setChatId(chatId);
        msgReadReq.setIdList(msgIds);
        ((Api) getApi(Api.class)).msgReadlf(convertBaseReq(msgReadReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$msgRead$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(@Nullable Object obj) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void removeChat(@NotNull List<String> chatIds, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatIds, "chatIds");
        if (!chatIds.isEmpty()) {
            ((Api) getApi(Api.class)).removeChatlf(convertBaseReq(chatIds)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$removeChat$1
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onSuccessHandler(@Nullable Object obj) {
                    NetModelCallback netModelCallback2 = NetModelCallback.this;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onSuccess(obj);
                    }
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(@Nullable String str) {
                    super.onErrorHandlerCode(str);
                    NetModelCallback netModelCallback2 = NetModelCallback.this;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onFail(str);
                    }
                }
            });
        } else if (netModelCallback != null) {
            netModelCallback.onFail("100");
        }
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void watchChatMsg(@NotNull String chatId, int i, @Nullable final NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(chatId);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).watchChatMsg(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgInfo>>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$watchChatMsg$1
            public void onSuccessHandler(@Nullable List<MsgInfo> list) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void blockUser(int i, boolean z, @Nullable final NetModelCallback<Object> netModelCallback) {
        UserReq userReq = new UserReq();
        userReq.setBlock(Boolean.valueOf(z));
        userReq.setOtherUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).blockUser(convertBaseReq(userReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelLfServiceImpl$blockUser$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(@Nullable Object obj) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(obj);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(str);
                }
            }
        });
    }
}
