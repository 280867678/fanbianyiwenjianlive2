package com.one.tomato.mvp.ui.feedback.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.FeedbackType;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.List;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_feedback_enter)
/* loaded from: classes3.dex */
public class FeedbackEnterActivity extends BaseActivity {
    private List<FeedbackType> list = new ArrayList();
    @ViewInject(R.id.recyclerView)
    RecyclerView recyclerView;

    public static void startActivity(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, FeedbackEnterActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.feedback_type_title);
        this.rightTV.setText(R.string.feedback_history);
        this.rightTV.setVisibility(0);
        initGridView();
    }

    private void initGridView() {
        String[] strArr = {"suggest", "recharge"};
        int[] iArr = {R.drawable.feedback_suggest, R.drawable.feedback_recharge};
        String[] strArr2 = {AppUtil.getString(R.string.feedback_type_suggest), AppUtil.getString(R.string.feedback_type_recharge)};
        for (int i = 0; i < strArr.length; i++) {
            FeedbackType feedbackType = new FeedbackType();
            feedbackType.setType(strArr[i]);
            feedbackType.setImgResId(iArr[i]);
            feedbackType.setTitle(strArr2[i]);
            this.list.add(feedbackType);
        }
        BaseRecyclerViewAdapter<FeedbackType> baseRecyclerViewAdapter = new BaseRecyclerViewAdapter<FeedbackType>(this.mContext, R.layout.item_feedback_type, this.list, this.recyclerView) { // from class: com.one.tomato.mvp.ui.feedback.view.FeedbackEnterActivity.1
            /* JADX INFO: Access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, FeedbackType feedbackType2) {
                super.convert(baseViewHolder, (BaseViewHolder) feedbackType2);
                ((ImageView) baseViewHolder.getView(R.id.iv_img)).setImageResource(feedbackType2.getImgResId());
                ((TextView) baseViewHolder.getView(R.id.tv_title)).setText(feedbackType2.getTitle());
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                super.onRecyclerItemClick(baseQuickAdapter, view, i2);
                if (i2 == 0) {
                    FeedbackType feedbackType2 = (FeedbackType) FeedbackEnterActivity.this.list.get(0);
                    FeedbackActionActivity.startActivity(this.mContext, feedbackType2.getType(), feedbackType2.getTitle());
                } else if (i2 == 1) {
                    FeedbackRechargeIssuesActivity.Companion.startActivity(this.mContext, 1);
                }
            }
        };
        this.recyclerView.setLayoutManager(new FullyGridLayoutManager(this.mContext, 2));
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(this.mContext);
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.common_divider);
        builder.setVerticalSpan(R.dimen.common_divider);
        this.recyclerView.addItemDecoration(builder.build());
        this.recyclerView.setAdapter(baseRecyclerViewAdapter);
        baseRecyclerViewAdapter.setEnableLoadMore(false);
        this.rightTV.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.feedback.view.FeedbackEnterActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FeedbackHistoryListActivity.startActivity(FeedbackEnterActivity.this);
            }
        });
    }
}
