package com.one.tomato.ui.messge.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.ui.messge.bean.PostReviewBean;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_message_feed_back)
/* loaded from: classes3.dex */
public class MessageSystemActivity extends BaseMessageActivity {
    private BaseRecyclerViewAdapter<PostReviewBean.DataBean> adapter;

    @Override // com.one.tomato.ui.messge.ui.BaseMessageActivity
    protected int getMsgType() {
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.ui.messge.ui.BaseMessageActivity, com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.string_system_gonggao);
        this.rightTV.setVisibility(0);
        this.rightTV.setText(R.string.my_message_clear);
        this.rightTV.setTextColor(this.mContext.getResources().getColor(R.color.text_999ead));
        getAdapter();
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

    private void getAdapter() {
        this.adapter = new BaseRecyclerViewAdapter<PostReviewBean.DataBean>(this, R.layout.item_sysyteam_notice, this.recyclerView) { // from class: com.one.tomato.ui.messge.ui.MessageSystemActivity.1
            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onEmptyRefresh(int i) {
                MessageSystemActivity.this.refresh();
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onLoadMore() {
                MessageSystemActivity.this.loadMore();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, PostReviewBean.DataBean dataBean) {
                super.convert(baseViewHolder, (BaseViewHolder) dataBean);
                ((TextView) baseViewHolder.getView(R.id.text_title)).setText(dataBean.getMsgTitle());
                ((TextView) baseViewHolder.getView(R.id.text_time)).setText(dataBean.getCreateTime());
                ((TextView) baseViewHolder.getView(R.id.text_content)).setText(dataBean.getMsgContent());
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.onRecyclerItemClick(baseQuickAdapter, view, i);
                Intent intent = new Intent(this.mContext, MessageSystemDetailActivity.class);
                intent.putExtra("system_notice", getData().get(i));
                this.mContext.startActivity(intent);
            }
        };
    }
}
