package com.one.tomato.p083ui.messge.p084ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.p083ui.messge.bean.PostReviewBean;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_message_feed_back)
/* renamed from: com.one.tomato.ui.messge.ui.MessageSystemActivity */
public class MessageSystemActivity extends BaseMessageActivity {
    private BaseRecyclerViewAdapter<PostReviewBean.DataBean> adapter;

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
    public int getMsgType() {
        return 8;
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewActivity, android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity, com.one.tomato.p083ui.messge.p084ui.BaseMessageActivity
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

    private void getAdapter() {
        this.adapter = new BaseRecyclerViewAdapter<PostReviewBean.DataBean>(this, R.layout.item_sysyteam_notice, this.recyclerView) {
            /* class com.one.tomato.p083ui.messge.p084ui.MessageSystemActivity.C25671 */

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onEmptyRefresh(int i) {
                MessageSystemActivity.this.refresh();
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onLoadMore() {
                MessageSystemActivity.this.loadMore();
            }

            /* access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, PostReviewBean.DataBean dataBean) {
                super.convert(baseViewHolder, (Object) dataBean);
                ((TextView) baseViewHolder.getView(R.id.text_title)).setText(dataBean.getMsgTitle());
                ((TextView) baseViewHolder.getView(R.id.text_time)).setText(dataBean.getCreateTime());
                ((TextView) baseViewHolder.getView(R.id.text_content)).setText(dataBean.getMsgContent());
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.onRecyclerItemClick(baseQuickAdapter, view, i);
                Intent intent = new Intent(this.mContext, MessageSystemDetailActivity.class);
                intent.putExtra("system_notice", (PostReviewBean.DataBean) getData().get(i));
                this.mContext.startActivity(intent);
            }
        };
    }
}
