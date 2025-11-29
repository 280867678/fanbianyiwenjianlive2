package com.one.tomato.p083ui.messge.p084ui;

import android.os.Bundle;
import com.one.tomato.p083ui.messge.adapter.PostReviewMessageAdapter;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_post_review_message)
/* renamed from: com.one.tomato.ui.messge.ui.PostReviewMessageActivity */
public class PostReviewMessageActivity extends BaseMessageActivity {
    private PostReviewMessageAdapter adapter;
    private int type;

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity, com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.type = getIntent().getIntExtra("post_or_weigui", 0);
        int i = this.type;
        if (i == 1) {
            this.titleTV.setText(AppUtil.getString(R.string.string_post_review));
        } else if (i == 2) {
            this.titleTV.setText(AppUtil.getString(R.string.string_weigui_and_chufa));
        } else if (i != 9) {
            if (i == 10) {
                this.titleTV.setText(AppUtil.getString(R.string.message_review_title));
            } else if (i == 3) {
                this.titleTV.setText(AppUtil.getString(R.string.message_reward_title));
            }
        }
        this.rightTV.setVisibility(0);
        this.rightTV.setText(R.string.my_message_clear);
        this.rightTV.setTextColor(this.mContext.getResources().getColor(R.color.text_999ead));
        this.adapter = new PostReviewMessageAdapter(this, R.layout.item_post_revicew, this.recyclerView, this.refreshLayout);
        this.adapter.setType(this.type);
        initView();
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public BaseRecyclerViewAdapter setAdapter() {
        return this.adapter;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public int getMsgType() {
        return this.type;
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
