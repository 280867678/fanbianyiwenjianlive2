package com.one.tomato.p083ui.messge.p084ui;

import android.os.Bundle;
import android.widget.TextView;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.p083ui.messge.bean.PostReviewBean;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;

@ContentView(R.layout.activity_message_system_detail)
/* renamed from: com.one.tomato.ui.messge.ui.MessageSystemDetailActivity */
public class MessageSystemDetailActivity extends BaseActivity {
    private TextView textContent;
    private TextView textTime;
    private TextView textTitle;

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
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
