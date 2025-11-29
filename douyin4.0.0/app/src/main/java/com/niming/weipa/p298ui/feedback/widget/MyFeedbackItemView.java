package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Feedback;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.feedback.widget.MyFeedbackItemView */
/* loaded from: classes2.dex */
public class MyFeedbackItemView extends BaseView<Feedback> {

    /* renamed from: a */
    AbstractC5440a f29765a;

    /* renamed from: b */
    private TextView f29766b;

    /* renamed from: c */
    private TextView f29767c;

    /* renamed from: com.niming.weipa.ui.feedback.widget.MyFeedbackItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5440a {
        /* renamed from: a */
        void mo10697a(Feedback feedback);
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
        this.f29766b = (TextView) findViewById(R.id.tv_content);
        this.f29767c = (TextView) findViewById(R.id.tv_time);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29766b.setText(((Feedback) this.data).getTitle());
        this.f29767c.setText(((Feedback) this.data).getCreated_at());
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5440a aVar = this.f29765a;
        if (aVar != null) {
            aVar.mo10697a((Feedback) this.data);
        }
    }

    public void setMyFeedbackItemViewListener(AbstractC5440a aVar) {
        this.f29765a = aVar;
    }
}
