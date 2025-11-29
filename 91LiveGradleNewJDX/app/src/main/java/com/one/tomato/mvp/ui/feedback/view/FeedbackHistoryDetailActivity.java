package com.one.tomato.mvp.ui.feedback.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.InteractiveSysBean;
import com.one.tomato.mvp.ui.showimage.ImageShowActivity;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import java.util.ArrayList;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_feedback_history_detail)
/* loaded from: classes3.dex */
public class FeedbackHistoryDetailActivity extends BaseActivity {
    private static InteractiveSysBean.SystemNoticeListBean mydata;
    @ViewInject(R.id.recyclerView)
    RecyclerView recyclerView;
    @ViewInject(R.id.suggest_back_context_t)
    TextView suggest_back_context_t;
    @ViewInject(R.id.suggest_back_time_t)
    TextView suggest_back_time_t;
    @ViewInject(R.id.suggest_repaly_context_t)
    TextView suggest_repaly_context_t;
    @ViewInject(R.id.suggest_repaly_time_t)
    TextView suggest_repaly_time_t;
    @ViewInject(R.id.suggest_repaly_time_ts)
    TextView suggest_repaly_time_ts;

    public static void startActivity(Context context, InteractiveSysBean.SystemNoticeListBean systemNoticeListBean) {
        mydata = systemNoticeListBean;
        Intent intent = new Intent();
        intent.setClass(context, FeedbackHistoryDetailActivity.class);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        initView();
    }

    private void initView() {
        String str;
        if (mydata.getType().equals("2")) {
            if (TextUtils.isEmpty(mydata.getReply())) {
                str = AppUtil.getString(R.string.feedback_history_title2);
            } else {
                str = AppUtil.getString(R.string.feedback_history_title3);
            }
        } else if (TextUtils.isEmpty(mydata.getReply())) {
            str = AppUtil.getString(R.string.feedback_history_title4);
        } else {
            str = AppUtil.getString(R.string.feedback_history_title5);
        }
        this.titleTV.setText(str);
        this.suggest_back_context_t.setText(mydata.getNotice_content());
        this.suggest_back_time_t.setText(mydata.getCreate_time());
        if (mydata.getReply_time().equals("")) {
            this.suggest_repaly_time_ts.setVisibility(8);
            this.suggest_repaly_time_t.setVisibility(8);
            this.suggest_repaly_context_t.setVisibility(8);
        }
        this.suggest_repaly_time_t.setText(mydata.getReply_time());
        this.suggest_repaly_context_t.setText(mydata.getReply());
        final ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(mydata.getImage_url())) {
                String[] split = mydata.getImage_url().split(";");
                if (!split[0].equals("")) {
                    for (String str2 : split) {
                        ImageBean imageBean = new ImageBean();
                        imageBean.setImage(str2);
                        arrayList.add(imageBean);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        BaseRecyclerViewAdapter<ImageBean> baseRecyclerViewAdapter = new BaseRecyclerViewAdapter<ImageBean>(this.mContext, R.layout.itme_suggest, arrayList, this.recyclerView) { // from class: com.one.tomato.mvp.ui.feedback.view.FeedbackHistoryDetailActivity.1
            /* JADX INFO: Access modifiers changed from: protected */
            public void convert(BaseViewHolder baseViewHolder, ImageBean imageBean2) {
                super.convert(baseViewHolder, (BaseViewHolder) imageBean2);
                ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.image_content_i), new ImageBean(imageBean2.getImage()));
            }

            @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
            public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                super.onRecyclerItemClick(baseQuickAdapter, view, i);
                ImageShowActivity.Companion.startActivity(FeedbackHistoryDetailActivity.this, arrayList, i);
            }
        };
        this.recyclerView.setLayoutManager(new FullyGridLayoutManager(this.mContext, 3));
        GridItemDecoration.Builder builder = new GridItemDecoration.Builder(this.mContext);
        builder.setColorResource(R.color.transparent);
        builder.setHorizontalSpan(R.dimen.dimen_5);
        builder.setVerticalSpan(R.dimen.dimen_5);
        this.recyclerView.addItemDecoration(builder.build());
        this.recyclerView.setAdapter(baseRecyclerViewAdapter);
        baseRecyclerViewAdapter.setEnableLoadMore(false);
        if (arrayList.isEmpty()) {
            this.recyclerView.setVisibility(8);
        } else {
            this.recyclerView.setAdapter(baseRecyclerViewAdapter);
        }
    }
}
