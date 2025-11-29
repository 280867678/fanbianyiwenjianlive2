package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Feedback;

/* renamed from: com.niming.weipa.ui.feedback.widget.MyFeedbackItemView */
/* loaded from: classes2.dex */
public class MyFeedbackItemView extends BaseView<Feedback> {

    /* renamed from: a */
    AbstractC4952a f27361a;

    /* renamed from: b */
    private TextView f27362b;

    /* renamed from: c */
    private TextView f27363c;

    /* renamed from: com.niming.weipa.ui.feedback.widget.MyFeedbackItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4952a {
        /* renamed from: a */
        void mo8547a(Feedback feedback);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_my_feed_back;
    }

    public MyFeedbackItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f27362b = (TextView) findViewById(R.id.tv_content);
        this.f27363c = (TextView) findViewById(R.id.tv_time);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f27362b.setText(((Feedback) this.data).getTitle());
        this.f27363c.setText(((Feedback) this.data).getCreated_at());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC4952a aVar = this.f27361a;
        if (aVar != null) {
            aVar.mo8547a((Feedback) this.data);
        }
    }

    public void setMyFeedbackItemViewListener(AbstractC4952a aVar) {
        this.f27361a = aVar;
    }
}
