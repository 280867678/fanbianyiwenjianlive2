package com.one.tomato.mvp.p080ui.feedback.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p005v7.widget.RecyclerView;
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
/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackEnterActivity */
public class FeedbackEnterActivity extends BaseActivity {
    private List<FeedbackType> list = new ArrayList();
    @ViewInject(R.id.recyclerView)
    RecyclerView recyclerView;

    public static void startActivity(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, FeedbackEnterActivity.class);
        context.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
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
        C24441 r0 = new BaseRecyclerViewAdapter<FeedbackType>(this.mContext, R.layout.item_feedback_type, this.list, this.recyclerView) {
            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackEnterActivity.C24441 */

            /* access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, FeedbackType feedbackType) {
                super.convert(baseViewHolder, (Object) feedbackType);
                ((ImageView) baseViewHolder.getView(R.id.iv_img)).setImageResource(feedbackType.getImgResId());
                ((TextView) baseViewHolder.getView(R.id.tv_title)).setText(feedbackType.getTitle());
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.onRecyclerItemClick(baseQuickAdapter, view, i);
                if (i == 0) {
                    FeedbackType feedbackType = (FeedbackType) FeedbackEnterActivity.this.list.get(0);
                    FeedbackActionActivity.startActivity(this.mContext, feedbackType.getType(), feedbackType.getTitle());
                } else if (i == 1) {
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
        this.recyclerView.setAdapter(r0);
        r0.setEnableLoadMore(false);
        this.rightTV.setOnClickListener(new View.OnClickListener() {
            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackEnterActivity.View$OnClickListenerC24452 */

            public void onClick(View view) {
                FeedbackHistoryListActivity.startActivity(FeedbackEnterActivity.this);
            }
        });
    }
}
