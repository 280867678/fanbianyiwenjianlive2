package com.one.tomato.ui.messge.ui;

import android.os.Bundle;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.ui.messge.adapter.FeedBackReplyAdapter;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_message_feed_back)
/* loaded from: classes3.dex */
public class MessageFeedBackActivity extends BaseMessageActivity {
    private FeedBackReplyAdapter adapter;

    @Override // com.one.tomato.ui.messge.ui.BaseMessageActivity
    protected int getMsgType() {
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.ui.messge.ui.BaseMessageActivity, com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.feedback_history_title2);
        this.adapter = new FeedBackReplyAdapter(this, 0, this.recyclerView, this);
        initView();
    }

    @Override // com.one.tomato.ui.messge.ui.BaseMessageActivity
    protected BaseRecyclerViewAdapter setAdapter() {
        return this.adapter;
    }

    @Override // com.one.tomato.ui.messge.ui.BaseMessageActivity, com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity
    public void refresh() {
        super.refresh();
    }

    @Override // com.one.tomato.ui.messge.ui.BaseMessageActivity, com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity
    public void loadMore() {
        super.loadMore();
    }
}
