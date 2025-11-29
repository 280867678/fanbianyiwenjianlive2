package com.seven.movie.p084im.mvp.model.api;

import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.commonservice.p071im.bean.ImTokenInfo;
import com.seven.movie.commonservice.p071im.bean.LogInfo;
import com.seven.movie.commonservice.p071im.bean.SendOrderMsgReq;
import com.seven.movie.p084im.mvp.model.entity.EnterChatResult;
import com.seven.movie.p084im.mvp.model.entity.rep.EnterChatOrder;
import com.seven.movie.p084im.mvp.model.entity.rep.MsgOrderInfo;
import com.seven.movie.p084im.mvp.model.entity.req.ChatOrderReq;
import com.seven.movie.p084im.mvp.model.entity.req.ChatReq;
import com.seven.movie.p084im.mvp.model.entity.req.MsgInfo;
import com.seven.movie.p084im.mvp.model.entity.req.MsgReadReq;
import com.seven.movie.p084im.mvp.model.entity.req.SendMsgReq;
import com.seven.movie.p084im.mvp.model.entity.req.UserReq;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* renamed from: com.seven.movie.im.mvp.model.api.Api */
/* loaded from: classes13.dex */
public interface Api {
    @POST("/api/app/member/im/blockUser")
    Observable<BaseRep<Object>> blockUser(@Body BaseReq<UserReq> baseReq);

    @POST("/api/app/member/im/chatList")
    Observable<BaseRep<List<ChatInfo>>> chatList(@Body BasePageReq basePageReq);

    @POST("/api/app/member/im/chatListById")
    Observable<BaseRep<List<ChatInfo>>> chatListById(@Body BasePageReq<String> basePageReq);

    @POST("/api/app/member/im/lf/chatListById")
    Observable<BaseRep<List<ChatInfo>>> chatListByIdlf(@Body BasePageReq<String> basePageReq);

    @POST("/api/app/member/im/chatListByNoPoll")
    Observable<BaseRep<List<ChatInfo>>> chatListByNoPoll(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/member/im/lf/chatListByNoPoll")
    Observable<BaseRep<List<ChatInfo>>> chatListByNoPolllf(@Body BaseReq<Integer> baseReq);

    @POST("/api/app/member/im/chatNewMsgPage")
    Observable<BaseRep<List<MsgInfo>>> chatNewMsgPage(@Body BaseReq<ChatReq> baseReq);

    @POST("/api/app/member/im/lf/chatNewMsgPage")
    Observable<BaseRep<List<MsgInfo>>> chatNewMsgPagelf(@Body BaseReq<ChatReq> baseReq);

    @POST("/api/app/member/im/chatOldMsgPage")
    Observable<BaseRep<List<MsgInfo>>> chatOldMsgPage(@Body BaseReq<ChatReq> baseReq);

    @POST("/api/app/member/im/lf/chatOldMsgPage")
    Observable<BaseRep<List<MsgInfo>>> chatOldMsgPagelf(@Body BaseReq<ChatReq> baseReq);

    @POST("/api/app/member/workorder/chatNewMsgPage")
    Observable<BaseRep<List<MsgOrderInfo>>> chatOrderNewMsgPage(@Body BaseReq<ChatOrderReq> baseReq);

    @POST("/api/app/member/workorder/chatOldMsgPage")
    Observable<BaseRep<List<MsgOrderInfo>>> chatOrderOldMsgPage(@Body BaseReq<ChatOrderReq> baseReq);

    @POST("/api/app/member/im/enterChat")
    Observable<BaseRep<EnterChatResult>> enterChat(@Body BaseReq<ChatReq> baseReq);

    @POST("/api/app/member/im/lf/enterChat")
    Observable<BaseRep<EnterChatResult>> enterChatlf(@Body BaseReq<ChatReq> baseReq);

    @POST("/api/app/member/workorder/enterWorkOrderChat")
    Observable<BaseRep<EnterChatOrder>> enterWorkOrderChat(@Body BaseReq<String> baseReq);

    @POST("/api/app/member/im/getImToken")
    Observable<BaseRep<ImTokenInfo>> getImToken(@Body BaseReq baseReq);

    @POST("/api/app/member/im/getUserLastMsgTime")
    Observable<BaseRep<Integer>> getUserLastMsgTime(@Body BaseReq baseReq);

    @POST("/api/app/member/im/lf/getUserLastMsgTime")
    Observable<BaseRep<Integer>> getUserLastMsgTimelf(@Body BaseReq baseReq);

    @POST("/api/app/member/im/hasNoReadMsg")
    Observable<BaseRep<Integer>> hasNoReadMsg(@Body BaseReq baseReq);

    @POST("/api/app/member/im/lf/hasNoReadMsg")
    Observable<BaseRep<Integer>> hasNoReadMsglf(@Body BaseReq baseReq);

    @POST("/api/app/member/im/msgRead")
    Observable<BaseRep<Object>> msgRead(@Body BaseReq<MsgReadReq> baseReq);

    @POST("/api/app/member/im/lf/msgRead")
    Observable<BaseRep<Object>> msgReadlf(@Body BaseReq<MsgReadReq> baseReq);

    @POST("/api/app/member/workorder/queryHistoryPage")
    Observable<BaseRep<Object>> queryHistoryPage(@Body BaseReq baseReq);

    @POST("/api/app/member/workorder/queryQaTypePage")
    Observable<BaseRep<Object>> queryQaTypePage(@Body BaseReq baseReq);

    @POST("/api/app/member/im/recommendChatInfoList")
    Observable<BaseRep<List<ChatInfo>>> recommendChatInfoList(@Body BaseReq baseReq);

    @POST("/api/app/member/im/removeChat")
    Observable<BaseRep<Object>> removeChat(@Body BaseReq<List<String>> baseReq);

    @POST("/api/app/member/im/lf/removeChat")
    Observable<BaseRep<Object>> removeChatlf(@Body BaseReq<List<String>> baseReq);

    @POST("/api/app/member/workorder/saveUserLog")
    Observable<BaseRep<Boolean>> saveUserLog(@Body BaseReq<ArrayList<LogInfo>> baseReq);

    @POST("/api/app/member/im/sayHello")
    Observable<BaseRep<Object>> sayHello(@Body BaseReq<List<Integer>> baseReq);

    @POST("/api/app/member/im/sendMsg")
    Observable<BaseRep<Object>> sendMsg(@Body BaseReq<SendMsgReq> baseReq);

    @POST("/api/app/member/im/lf/sendMsg")
    Observable<BaseRep<Object>> sendMsglf(@Body BaseReq<SendMsgReq> baseReq);

    @POST("/api/app/member/workorder/sendMsg")
    Observable<BaseRep<Object>> sendOrderMsg(@Body BaseReq<SendOrderMsgReq> baseReq);

    @POST("/api/app/member/im/watch/watchChatMsg")
    Observable<BaseRep<List<MsgInfo>>> watchChatMsg(@Body BaseReq<ChatReq> baseReq);

    @POST("/api/app/member/workorder/workOrderMsgCount")
    Observable<BaseRep<Object>> workOrderMsgCount(@Body BaseReq baseReq);

    @POST("/api/app/member/workorder/workOrderMsgRead")
    Observable<BaseRep<Object>> workOrderMsgRead(@Body BaseReq<String> baseReq);
}
