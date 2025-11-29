package com.seven.movie.user.mvp.model.entity.rep;

import com.seven.movie.commonservice.user.bean.FeedBackMessageInfo;
import com.seven.movie.commonservice.user.bean.MessageListp;
import java.util.List;

/* loaded from: classes5.dex */
public class SystemMessagep {
    private List<FeedBackMessageInfo> FEEDBACK;
    private List<MessageListp> SYSTEM;

    public List<MessageListp> getSYSTEM() {
        return this.SYSTEM;
    }

    public void setSYSTEM(List<MessageListp> list) {
        this.SYSTEM = list;
    }

    public List<FeedBackMessageInfo> getFEEDBACK() {
        return this.FEEDBACK;
    }

    public void setFEEDBACK(List<FeedBackMessageInfo> list) {
        this.FEEDBACK = list;
    }
}
