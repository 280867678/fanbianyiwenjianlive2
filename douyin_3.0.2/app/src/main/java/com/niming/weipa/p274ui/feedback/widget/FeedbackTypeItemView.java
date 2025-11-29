package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.FeedbackType;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackTypeItemView */
/* loaded from: classes2.dex */
public class FeedbackTypeItemView extends BaseView<FeedbackType> {

    /* renamed from: a */
    AbstractC4950a f27353a;

    /* renamed from: b */
    private TextView f27354b;

    /* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackTypeItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4950a {
        /* renamed from: a */
        void mo8530a(FeedbackTypeItemView feedbackTypeItemView, FeedbackType feedbackType);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_feedback_type;
    }

    public TextView getTvTag() {
        return this.f27354b;
    }

    public FeedbackTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f27354b = (TextView) findViewById(R.id.tv_tag);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f27354b.setText(((FeedbackType) this.data).getValue());
        this.f27354b.setSelected(((FeedbackType) this.data).isSelect());
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC4950a aVar = this.f27353a;
        if (aVar != null) {
            aVar.mo8530a(this, (FeedbackType) this.data);
        }
    }

    public void setFeedbackTypeItemViewListener(AbstractC4950a aVar) {
        this.f27353a = aVar;
    }
}
