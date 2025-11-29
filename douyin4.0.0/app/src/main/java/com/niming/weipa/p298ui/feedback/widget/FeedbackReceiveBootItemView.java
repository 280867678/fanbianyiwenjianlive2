package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.niming.weipa.p298ui.feedback.adapter.FeedbackReceiveBootAdapter;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackReceiveBootItemView */
/* loaded from: classes2.dex */
public class FeedbackReceiveBootItemView extends BaseFeedbackChatItemView<List<FeedbackReplyBotModel>> {

    /* renamed from: b */
    private RecyclerView f29738b;

    /* renamed from: c */
    private FeedbackReceiveBootAdapter f29739c;

    /* renamed from: d */
    private AbstractC5435a f29740d;

    /* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackReceiveBootItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5435a {
        /* renamed from: a */
        void mo10703a(FeedbackReplyBotModel feedbackReplyBotModel);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_boot_reply_receive;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public FeedbackReceiveBootItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29738b = (RecyclerView) findViewById(R.id.recyclerView);
        m10706a();
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29739c.replaceAll((List) this.data);
    }

    /* renamed from: a */
    private void m10706a() {
        this.f29739c = new FeedbackReceiveBootAdapter(this.context);
        this.f29738b.setLayoutManager(new LinearLayoutManager(this.context));
        this.f29738b.setAdapter(this.f29739c);
        this.f29739c.setOnItemClickListener(new BaseAdapter.AbstractC5107a() { // from class: com.niming.weipa.ui.feedback.widget.FeedbackReceiveBootItemView.1
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
            /* renamed from: a */
            public void mo6818a(int i, int i2, int i3) {
                if (FeedbackReceiveBootItemView.this.f29740d != null) {
                    FeedbackReceiveBootItemView.this.f29740d.mo10703a((FeedbackReplyBotModel) ((List) FeedbackReceiveBootItemView.this.data).get(i));
                }
            }
        });
    }

    public void setOnItemClickListener(AbstractC5435a aVar) {
        this.f29740d = aVar;
    }
}
