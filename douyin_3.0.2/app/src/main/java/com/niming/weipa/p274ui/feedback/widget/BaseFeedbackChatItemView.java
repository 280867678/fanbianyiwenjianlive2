package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.niming.framework.base.BaseView;

/* renamed from: com.niming.weipa.ui.feedback.widget.BaseFeedbackChatItemView */
/* loaded from: classes2.dex */
public abstract class BaseFeedbackChatItemView<T> extends BaseView<T> {

    /* renamed from: a */
    protected FeedbackChatItemListener f27328a;

    public BaseFeedbackChatItemView(Context context) {
        super(context);
    }

    public BaseFeedbackChatItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseFeedbackChatItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setFeedbackChatItemListener(FeedbackChatItemListener aVar) {
        this.f27328a = aVar;
    }
}
