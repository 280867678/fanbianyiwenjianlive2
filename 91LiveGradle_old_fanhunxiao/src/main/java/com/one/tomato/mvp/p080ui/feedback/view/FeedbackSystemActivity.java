package com.one.tomato.mvp.p080ui.feedback.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import com.one.tomato.base.BaseActivity;
import com.one.tomato.entity.InteractiveSysBean;
import com.totfq.liverr.R;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.ViewInject;

@ContentView(R.layout.activity_feedback_system)
/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackSystemActivity */
public class FeedbackSystemActivity extends BaseActivity {
    private static InteractiveSysBean.SystemNoticeListBean data;
    @ViewInject(R.id.tv_content)
    private TextView tv_content;
    @ViewInject(R.id.tv_name)
    private TextView tv_name;
    @ViewInject(R.id.tv_time)
    private TextView tv_time;

    public static void startActivity(Context context, InteractiveSysBean.SystemNoticeListBean systemNoticeListBean) {
        Intent intent = new Intent();
        data = systemNoticeListBean;
        intent.setClass(context, FeedbackSystemActivity.class);
        context.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, com.one.tomato.base.BaseActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initTitleBar();
        this.titleTV.setText(R.string.my_message_detail_title);
        this.tv_name.setText(data.getNotice_title());
        this.tv_content.setText(data.getNotice_content());
        this.tv_time.setText(data.getCreate_time());
    }
}
