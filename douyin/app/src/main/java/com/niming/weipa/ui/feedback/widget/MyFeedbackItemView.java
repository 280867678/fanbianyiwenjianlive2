package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.Feedback;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class MyFeedbackItemView extends BaseView<Feedback> {
    private TextView o0;
    private TextView p0;
    a q0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(Feedback feedback);
    }

    public MyFeedbackItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_my_feed_back;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (TextView) findViewById(R.id.tv_content);
        this.p0 = (TextView) findViewById(R.id.tv_time);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.q0;
        if (aVar != null) {
            aVar.a((Feedback) this.data);
        }
    }

    public void setMyFeedbackItemViewListener(a aVar) {
        this.q0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.o0.setText(((Feedback) this.data).getTitle());
        this.p0.setText(((Feedback) this.data).getCreated_at());
    }
}
