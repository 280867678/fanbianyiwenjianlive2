package com.one.tomato.mvp.ui.topic;

import android.widget.TextView;
import com.one.tomato.entity.VideoCommentList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: ReplyCommentCallBack.kt */
/* loaded from: classes3.dex */
public class ReplyCommentCallBack {
    private Function2<? super Integer, ? super VideoCommentList, Unit> onItemContentClick;
    private Function2<? super VideoCommentList, ? super Integer, Unit> sendRetryCommentReply;
    private Function2<? super VideoCommentList, ? super TextView, Unit> setReply;

    public final void addThumb(Function0<Unit> function0) {
    }

    public final Function2<VideoCommentList, TextView, Unit> getSetReply() {
        return this.setReply;
    }

    public final Function2<Integer, VideoCommentList, Unit> getOnItemContentClick() {
        return this.onItemContentClick;
    }

    public final Function2<VideoCommentList, Integer, Unit> getSendRetryCommentReply() {
        return this.sendRetryCommentReply;
    }

    public void addSetReply(Function2<? super VideoCommentList, ? super TextView, Unit> function2) {
        this.setReply = function2;
    }

    public void addOnItemContentClick(Function2<? super Integer, ? super VideoCommentList, Unit> function2) {
        this.onItemContentClick = function2;
    }

    public void addSendRetryCommentReply(Function2<? super VideoCommentList, ? super Integer, Unit> function2) {
        this.sendRetryCommentReply = function2;
    }
}
