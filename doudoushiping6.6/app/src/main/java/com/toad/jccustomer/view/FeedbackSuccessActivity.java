package com.toad.jccustomer.view;

import android.content.Intent;
import android.os.Bundle;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import com.one.cucumber.constants.C8903d;
import com.toad.jccustomer.C14030R;

/* loaded from: classes5.dex */
public class FeedbackSuccessActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    public Toolbar f48804a;

    /* renamed from: b */
    public TextView f48805b;

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C14030R.C14034layout.jccustomer_activity_feedback_success);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48804a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48804a.setTitle("提交成功");
        TextView textView = (TextView) findViewById(C14030R.C14033id.tv_seeorder);
        this.f48805b = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackSuccessActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent(FeedbackSuccessActivity.this, WorkOrderActivity.class);
                intent.putExtra(C8903d.f28972f, 1);
                FeedbackSuccessActivity.this.startActivity(intent);
                FeedbackSuccessActivity.this.finish();
            }
        });
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
