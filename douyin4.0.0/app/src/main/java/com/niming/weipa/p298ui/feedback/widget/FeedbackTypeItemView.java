package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.FeedbackType;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackTypeItemView */
/* loaded from: classes2.dex */
public class FeedbackTypeItemView extends BaseView<FeedbackType> {

    /* renamed from: a */
    AbstractC5438a f29757a;

    /* renamed from: b */
    private TextView f29758b;

    /* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackTypeItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5438a {
        /* renamed from: a */
        void mo10678a(FeedbackTypeItemView feedbackTypeItemView, FeedbackType feedbackType);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_feedback_type;
    }

    public TextView getTvTag() {
        return this.f29758b;
    }

    public FeedbackTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29758b = (TextView) findViewById(R.id.tv_tag);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29758b.setText(((FeedbackType) this.data).getValue());
        this.f29758b.setSelected(((FeedbackType) this.data).isSelect());
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5438a aVar = this.f29757a;
        if (aVar != null) {
            aVar.mo10678a(this, (FeedbackType) this.data);
        }
    }

    public void setFeedbackTypeItemViewListener(AbstractC5438a aVar) {
        this.f29757a = aVar;
    }
}
