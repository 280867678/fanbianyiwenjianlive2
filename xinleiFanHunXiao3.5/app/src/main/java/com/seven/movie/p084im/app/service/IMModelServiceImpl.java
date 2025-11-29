package com.seven.movie.p084im.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.facebook.common.util.UriUtil;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.redpoint.Badge;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.commonservice.p071im.bean.ImTokenInfo;
import com.seven.movie.commonservice.p071im.bean.LogInfo;
import com.seven.movie.commonservice.p071im.bean.SendOrderMsgReq;
import com.seven.movie.commonservice.p071im.service.IMModelService;
import com.seven.movie.p084im.mvp.model.api.Api;
import com.seven.movie.p084im.mvp.model.entity.EnterChatResult;
import com.seven.movie.p084im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo;
import com.seven.movie.p084im.mvp.model.entity.req.ChatOrderReq;
import com.seven.movie.p084im.mvp.model.entity.req.ChatReq;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.p084im.mvp.model.entity.req.MsgReadReq;
import com.seven.movie.p084im.mvp.model.entity.req.SendMsgReq;
import com.seven.movie.p084im.mvp.model.entity.req.UserReq;
import com.seven.movie.p084im.mvp.model.p086db.service.IMService;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.ChatComponent.CHAT_MODEL_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J&\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00100\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014J$\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\fJ&\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\fH\u0016J$\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00160\fH\u0016J.\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\fH\u0016J.\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\fH\u0016J,\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0016\u0018\u00010\fJ,\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u0016\u0018\u00010\fJ(\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\fH\u0016J\u001e\u0010)\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\fJ\u0018\u0010+\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010\fH\u0016J6\u0010-\u001a\u00020\u00062\u001e\u0010.\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100/2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016J \u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\fH\u0016J.\u00102\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\f\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\u001e\u00104\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0016\u0018\u00010\fH\u0016J&\u00105\u001a\u00020\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J0\u00107\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f2\u0016\u00108\u001a\u0012\u0012\u0004\u0012\u00020:09j\b\u0012\u0004\u0012\u00020:`;H\u0016J&\u0010<\u001a\u00020\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J(\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0016J\u001e\u0010A\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020B2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fJ.\u0010C\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\b2\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0016\u0018\u00010\fH\u0016J\u001e\u0010D\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00192\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¨\u0006E"}, m104d2 = {"Lcom/seven/movie/im/app/service/IMModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "Lcom/seven/movie/im/app/service/IMChatService;", "()V", "blockUser", "", "userId", "", "blackout", "", "callback", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "chatList", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "pageIndex", "", "chatListById", "id", "", "chatListByNoPoll", "chatNewMsgPage", "chatId", "maxMsgId", "Lcom/seven/movie/im/mvp/model/entity/req/MsgInfo;", "chatOldMsgPage", "midMsgId", "chatOrderNewMsgPage", "workCode", "Lcom/seven/movie/im/mvp/model/entity/rep/MsgOrderInfo;", "chatOrderOldMsgPage", "minMsgId", "enterChat", "otherUid", "Lcom/seven/movie/im/mvp/model/entity/EnterChatResult;", "enterWorkOrderChat", "Lcom/seven/movie/im/mvp/model/entity/rep/EnterChatOrder;", "getImToken", "Lcom/seven/movie/commonservice/im/bean/ImTokenInfo;", "getUserLastMsgTime", "transformer", "Lio/reactivex/ObservableTransformer;", "hasNoReadMsg", "isLf", "msgRead", "msgIds", "recommendChatInfoList", "removeChat", "chatIds", "saveUserLog", "logInfo", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/im/bean/LogInfo;", "Lkotlin/collections/ArrayList;", "sayHello", "uIds", "sendMsg", "toUId", UriUtil.LOCAL_CONTENT_SCHEME, "sendOrderMsg", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "watchChatMsg", "workOrderMsgRead", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.IMModelServiceImpl */
/* loaded from: classes13.dex */
public final class IMModelServiceImpl extends HModelService implements IMModelService, IMChatService {
    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void blockUser(int i, boolean z, @Nullable final NetModelCallback<Object> netModelCallback) {
        UserReq userReq = new UserReq();
        userReq.setBlock(Boolean.valueOf(z));
        userReq.setOtherUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).blockUser(convertBaseReq(userReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$blockUser$1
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void chatListById(@NotNull String id, @Nullable final NetModelCallback<List<ChatInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(id, "id");
        BasePageReq<String> basePageReq = new BasePageReq<>();
        basePageReq.data = id;
        ((Api) getApi(Api.class)).chatListById(basePageReq).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<ChatInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$chatListById$1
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

    public final void chatList(int i, @Nullable final NetModelCallback<List<ChatInfo>> netModelCallback) {
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setPageSize(20);
        basePageReq.setCurrentPage(i);
        ((Api) getApi(Api.class)).chatList(basePageReq).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<ChatInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$chatList$1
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

    @NotNull
    public final Observable<BaseRep<List<ChatInfo>>> chatList(@NotNull BasePageReq<Object> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable<BaseRep<List<ChatInfo>>> chatList = ((Api) getApi(Api.class)).chatList(request);
        Intrinsics.checkNotNullExpressionValue(chatList, "getApi(Api::class.java).chatList(request)");
        return chatList;
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void chatListByNoPoll(int i, @NotNull final NetModelCallback<List<ChatInfo>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((Api) getApi(Api.class)).chatListByNoPoll(convertBaseReq(Integer.valueOf(i))).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<ChatInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$chatListByNoPoll$1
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
        ((Api) getApi(Api.class)).getUserLastMsgTime(convertReq()).compose(transformer).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$getUserLastMsgTime$1
            public void onSuccessHandler(@Nullable Integer num) {
                NetModelCallback.this.onSuccess(num);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
                super.onErrorHandlerCode(str);
                NetModelCallback.this.onFail(str);
            }
        });
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void chatNewMsgPage(@NotNull String chatId, int i, @Nullable final NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(chatId);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).chatNewMsgPage(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$chatNewMsgPage$1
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
        ((Api) getApi(Api.class)).chatOldMsgPage(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$chatOldMsgPage$1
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
        ((Api) getApi(Api.class)).enterChat(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<EnterChatResult>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$enterChat$1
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

    @Override // com.seven.movie.commonservice.p071im.service.IMModelService
    public void hasNoReadMsg(boolean z, @Nullable final NetModelCallback<Integer> netModelCallback) {
        Observable<BaseRep<Integer>> observable;
        if (z) {
            observable = ((Api) getApi(Api.class)).hasNoReadMsglf(convertReq());
        } else {
            observable = ((Api) getApi(Api.class)).hasNoReadMsg(convertReq());
        }
        observable.compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Integer>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$hasNoReadMsg$1
            public void onSuccessHandler(@Nullable Integer num) {
                Badge countByGroup = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(7);
                Intrinsics.checkNotNullExpressionValue(countByGroup, "Singleton.getSingleton(B…p(ApiBadge.GROUP_ID_CHAT)");
                int count = countByGroup.getCount();
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(7);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategoryByCount(7, count + (num != null ? num.intValue() : 0));
                EventBus.getDefault().post(true, "chat");
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(num);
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

    @Override // com.seven.movie.commonservice.p071im.service.IMModelService
    public void getImToken(@Nullable final NetModelCallback<ImTokenInfo> netModelCallback) {
        ((Api) getApi(Api.class)).getImToken(convertBaseReq("")).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<ImTokenInfo>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$getImToken$1
            public void onSuccessHandler(@Nullable ImTokenInfo imTokenInfo) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(imTokenInfo);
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

    @Override // com.seven.movie.commonservice.p071im.service.IMModelService
    public void saveUserLog(@Nullable final NetModelCallback<Boolean> netModelCallback, @NotNull ArrayList<LogInfo> logInfo) {
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        ((Api) getApi(Api.class)).saveUserLog(convertBaseReq(logInfo)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Boolean>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$saveUserLog$1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(@Nullable String str) {
            }

            public void onSuccessHandler(@Nullable Boolean bool) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(bool);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerMsg(@NotNull String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onFail(msg);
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
        ((Api) getApi(Api.class)).msgRead(convertBaseReq(msgReadReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$msgRead$1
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

    @Override // com.seven.movie.commonservice.p071im.service.IMModelService
    public void recommendChatInfoList(@Nullable final NetModelCallback<List<ChatInfo>> netModelCallback) {
        if (!IMService.INSTANCE.isRecommendChat()) {
            ((Api) getApi(Api.class)).recommendChatInfoList(convertReq()).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<ChatInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$recommendChatInfoList$1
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
        } else if (netModelCallback != null) {
            netModelCallback.onFail("100");
        }
    }

    @Override // com.seven.movie.p084im.app.service.IMChatService
    public void removeChat(@NotNull List<String> chatIds, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatIds, "chatIds");
        if (!chatIds.isEmpty()) {
            ((Api) getApi(Api.class)).removeChat(convertBaseReq(chatIds)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$removeChat$1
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

    @Override // com.seven.movie.commonservice.p071im.service.IMModelService
    public void sayHello(@NotNull List<Integer> uIds, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(uIds, "uIds");
        if (!uIds.isEmpty()) {
            ((Api) getApi(Api.class)).sayHello(convertBaseReq(uIds)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$sayHello$1
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onSuccessHandler(@Nullable Object obj) {
                    NetModelCallback netModelCallback2 = NetModelCallback.this;
                    if (netModelCallback2 != null) {
                        netModelCallback2.onSuccess(obj);
                    }
                    IMService.INSTANCE.readRecommendChat();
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
    public void sendMsg(int i, @NotNull String content, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(content, "content");
        SendMsgReq sendMsgReq = new SendMsgReq();
        sendMsgReq.setContent(content);
        sendMsgReq.setSeq(Long.valueOf(System.currentTimeMillis()));
        sendMsgReq.setToUid(Integer.valueOf(i));
        ((Api) getApi(Api.class)).sendMsg(convertBaseReq(sendMsgReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$sendMsg$1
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
    public void watchChatMsg(@NotNull String chatId, int i, @Nullable final NetModelCallback<List<MsgInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        ChatReq chatReq = new ChatReq();
        chatReq.setChatId(chatId);
        chatReq.setMaxMsgId(Integer.valueOf(i));
        ((Api) getApi(Api.class)).watchChatMsg(convertBaseReq(chatReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$watchChatMsg$1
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

    public final void enterWorkOrderChat(@NotNull String workCode, @Nullable final NetModelCallback<EnterChatOrder> netModelCallback) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        ((Api) getApi(Api.class)).enterWorkOrderChat(convertBaseReq(workCode)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<EnterChatOrder>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$enterWorkOrderChat$1
            public void onSuccessHandler(@Nullable EnterChatOrder enterChatOrder) {
                NetModelCallback netModelCallback2 = NetModelCallback.this;
                if (netModelCallback2 != null) {
                    netModelCallback2.onSuccess(enterChatOrder);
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

    public final void chatOrderNewMsgPage(@NotNull String workCode, int i, @Nullable final NetModelCallback<List<MsgOrderInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        ChatOrderReq chatOrderReq = new ChatOrderReq();
        chatOrderReq.setMaxMsgId(Integer.valueOf(i));
        chatOrderReq.setWorkCode(workCode);
        ((Api) getApi(Api.class)).chatOrderNewMsgPage(convertBaseReq(chatOrderReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgOrderInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$chatOrderNewMsgPage$1
            public void onSuccessHandler(@Nullable List<MsgOrderInfo> list) {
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

    public final void chatOrderOldMsgPage(@NotNull String workCode, int i, @Nullable final NetModelCallback<List<MsgOrderInfo>> netModelCallback) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        ChatOrderReq chatOrderReq = new ChatOrderReq();
        chatOrderReq.setMinMsgId(Integer.valueOf(i));
        chatOrderReq.setWorkCode(workCode);
        ((Api) getApi(Api.class)).chatOrderOldMsgPage(convertBaseReq(chatOrderReq)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<List<MsgOrderInfo>>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$chatOrderOldMsgPage$1
            public void onSuccessHandler(@Nullable List<MsgOrderInfo> list) {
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

    public final void workOrderMsgRead(@NotNull String workCode, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(workCode, "workCode");
        ((Api) getApi(Api.class)).workOrderMsgRead(convertBaseReq(workCode)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$workOrderMsgRead$1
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

    public final void sendOrderMsg(@NotNull SendOrderMsgReq request, @Nullable final NetModelCallback<Object> netModelCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        ((Api) getApi(Api.class)).sendOrderMsg(convertBaseReq(request)).compose(Transformer.getInstance().composeNoLoading()).subscribe(new ResultHandleSubscriber<Object>() { // from class: com.seven.movie.im.app.service.IMModelServiceImpl$sendOrderMsg$1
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
