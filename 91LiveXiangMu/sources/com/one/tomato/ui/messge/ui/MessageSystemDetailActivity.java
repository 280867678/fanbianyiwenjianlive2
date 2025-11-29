package com.one.tomato.ui.messge.ui;

import android.os.Bundle;
import android.widget.TextView;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.ui.messge.bean.PostReviewBean;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_message_system_detail)
/* loaded from: classes3.dex */
public class MessageSystemDetailActivity extends BaseActivity {
    private TextView textContent;
    private TextView textTime;
    private TextView textTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.circle_notice_subtitle);
        this.textTitle = (TextView) findViewById(R.id.text_title);
        this.textTime = (TextView) findViewById(R.id.text_time);
        this.textContent = (TextView) findViewById(R.id.text_content);
        PostReviewBean.DataBean dataBean = (PostReviewBean.DataBean) getIntent().getSerializableExtra("system_notice");
        if (dataBean != null) {
            this.textTitle.setText(dataBean.getMsgTitle());
            this.textTime.setText(dataBean.getCreateTime());
            this.textContent.setText(dataBean.getMsgContent());
        }
    }
}
