package com.seven.movie.msg.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.message.service.MessageBizService;
import kotlin.Metadata;

@Route(name = "红点", path = RouterHub.RedPointComponent.RED_POINT_BIZ_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/msg/app/service/MessageBizServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/message/service/MessageBizService;", "()V", "destoryRedPointTimer", "", "initMessageService", "module_msg_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class MessageBizServiceImpl extends HBizService implements MessageBizService {
    @Override // com.seven.movie.commonservice.message.service.MessageBizService
    public void initMessageService() {
        MessageEventService.INSTANCE.startService();
    }

    @Override // com.seven.movie.commonservice.message.service.MessageBizService
    public void destoryRedPointTimer() {
        MessageEventService.INSTANCE.destoryRedPointTimer();
    }
}
