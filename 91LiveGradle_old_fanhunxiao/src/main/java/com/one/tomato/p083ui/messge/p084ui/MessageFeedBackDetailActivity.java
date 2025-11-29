package com.one.tomato.p083ui.messge.p084ui;

import android.os.Bundle;
import android.support.p005v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.mvp.p080ui.showimage.ImageShowActivity;
import com.one.tomato.p083ui.messge.bean.PostReviewBean;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.ViewUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.tencent.smtt.sdk.TbsListener;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.Date;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_message_feed_back_detail)
/* renamed from: com.one.tomato.ui.messge.ui.MessageFeedBackDetailActivity */
public class MessageFeedBackDetailActivity extends BaseActivity {
    @ViewInject(R.id.recyclerView)
    RecyclerView recyclerView;
    @ViewInject(R.id.text_content_time)
    TextView textContentTime;
    @ViewInject(R.id.text_reason)
    TextView textReason;
    @ViewInject(R.id.text_reply)
    TextView textReply;
    @ViewInject(R.id.text_time)
    TextView textTime;
    @ViewInject(R.id.text_title)
    TextView textTitle;
    @ViewInject(R.id.text_order)
    TextView text_order;

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        setData((PostReviewBean.DataBean) getIntent().getSerializableExtra("data"));
    }

    private void setData(PostReviewBean.DataBean dataBean) {
        if (dataBean != null) {
            this.titleTV.setText(dataBean.getMsgTitle());
            switch (dataBean.getMsgType()) {
                case TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER /*{ENCODED_INT: 401}*/:
                case TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER /*{ENCODED_INT: 402}*/:
                case TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR /*{ENCODED_INT: 403}*/:
                    this.textTitle.setText(R.string.string_reply_des);
                    break;
                case TbsListener.ErrorCode.INFO_DISABLE_X5 /*{ENCODED_INT: 404}*/:
                    this.textTitle.setText(R.string.string_jubao_reason);
                    break;
            }
            this.textTime.setText(dataBean.getExt1());
            if (!TextUtils.isEmpty(dataBean.getExt3())) {
                this.text_order.setVisibility(0);
                ViewUtil.initTextViewWithSpannableString(this.text_order, new String[]{AppUtil.getString(R.string.feedback_recharge_order_num), dataBean.getExt3()}, new String[]{String.valueOf(getResources().getColor(R.color.text_dark)), String.valueOf(getResources().getColor(R.color.text_dark))}, new String[]{"14", "14"});
            }
            this.textReason.setText(dataBean.getFeedbackMsg());
            this.textContentTime.setText(FormatUtil.formatTime(FormatUtil.formatTimeToDate("yyyy-MM-dd HH:mm:ss", dataBean.getCreateTime()), new Date()));
            String feedbackMsgReply = dataBean.getFeedbackMsgReply();
            String string = this.mContext.getResources().getString(R.string.string_feedback_reply_me);
            int length = string.length();
            SpannableString spannableString = new SpannableString(string + feedbackMsgReply);
            spannableString.setSpan(new StyleSpan(1), 0, length, 17);
            this.textReply.setText(spannableString);
            final ArrayList arrayList = new ArrayList();
            try {
                if (!TextUtils.isEmpty(dataBean.getArticleCover())) {
                    String[] split = dataBean.getArticleCover().split(";");
                    for (String str : split) {
                        ImageBean imageBean = new ImageBean();
                        imageBean.setImage(str);
                        arrayList.add(imageBean);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            C25661 r14 = new BaseRecyclerViewAdapter<ImageBean>(this.mContext, R.layout.itme_suggest, this.recyclerView, arrayList) {
                /* class com.one.tomato.p083ui.messge.p084ui.MessageFeedBackDetailActivity.C25661 */

                /* access modifiers changed from: protected */
                public void convert(BaseViewHolder baseViewHolder, ImageBean imageBean) {
                    super.convert(baseViewHolder, (Object) imageBean);
                    ImageLoaderUtil.loadRecyclerThumbImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.image_content_i), new ImageBean(imageBean.getImage()));
                }

                @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
                public void onRecyclerItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    super.onRecyclerItemClick(baseQuickAdapter, view, i);
                    ImageShowActivity.Companion.startActivity(MessageFeedBackDetailActivity.this, arrayList, i);
                }
            };
            this.recyclerView.setLayoutManager(new FullyGridLayoutManager(this.mContext, 3));
            GridItemDecoration.Builder builder = new GridItemDecoration.Builder(this.mContext);
            builder.setColorResource(R.color.transparent);
            builder.setHorizontalSpan(R.dimen.dimen_5);
            builder.setVerticalSpan(R.dimen.dimen_5);
            this.recyclerView.addItemDecoration(builder.build());
            this.recyclerView.setAdapter(r14);
            r14.setEnableLoadMore(false);
            if (arrayList.isEmpty()) {
                this.recyclerView.setVisibility(8);
            } else {
                this.recyclerView.setAdapter(r14);
            }
        }
    }
}
