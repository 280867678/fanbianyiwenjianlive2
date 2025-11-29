package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.niming.baseadapter.a;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class FeedbackReceiveBootItemView extends BaseFeedbackChatItemView<List<FeedbackReplyBotModel>> {
    private RecyclerView p0;
    private com.niming.weipa.ui.feedback.a.b q0;
    private b r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements a.b {
        a() {
        }

        @Override // com.niming.baseadapter.a.b
        public void a(int i, int i2, int i3) {
            if (FeedbackReceiveBootItemView.this.r0 != null) {
                FeedbackReceiveBootItemView.this.r0.a((FeedbackReplyBotModel) ((List) ((BaseView) FeedbackReceiveBootItemView.this).data).get(i));
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(FeedbackReplyBotModel feedbackReplyBotModel);
    }

    public FeedbackReceiveBootItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_boot_reply_receive;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.p0 = (RecyclerView) findViewById(R.id.recyclerView);
        a();
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public void setOnItemClickListener(b bVar) {
        this.r0 = bVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.q0.replaceAll((List) this.data);
    }

    private void a() {
        this.q0 = new com.niming.weipa.ui.feedback.a.b(this.context);
        this.p0.setLayoutManager(new LinearLayoutManager(this.context));
        this.p0.setAdapter(this.q0);
        this.q0.setOnItemClickListener(new a());
    }
}
