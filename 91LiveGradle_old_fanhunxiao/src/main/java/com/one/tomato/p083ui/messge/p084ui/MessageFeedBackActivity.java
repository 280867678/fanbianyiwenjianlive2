package com.one.tomato.p083ui.messge.p084ui;

import android.os.Bundle;
import com.one.tomato.p083ui.messge.adapter.FeedBackReplyAdapter;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_message_feed_back)
/* renamed from: com.one.tomato.ui.messge.ui.MessageFeedBackActivity */
public class MessageFeedBackActivity extends BaseMessageActivity {
    private FeedBackReplyAdapter adapter;

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public int getMsgType() {
        return 4;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity, com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.feedback_history_title2);
        this.adapter = new FeedBackReplyAdapter(this, 0, this.recyclerView, this);
        initView();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public BaseRecyclerViewAdapter setAdapter() {
        return this.adapter;
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public void refresh() {
        super.refresh();
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public void loadMore() {
        super.loadMore();
    }
}
