package com.toad.jccustomer.view;

import android.os.Bundle;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ScrollView;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.MyGridView;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.presenter.FeedbackDetailPresenterImpl;
import com.toad.jccustomer.view.FeedbackImageDetailAdapter;
import java.util.ArrayList;
import java.util.Collections;
import p477jc.customer.p481c.AbstractC18833d;
import p477jc.customer.p482d.AbstractC18845c;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;

/* loaded from: classes5.dex */
public class FeedbackDetailActivity extends JCCoreBasicActivity implements FeedbackImageDetailAdapter.OnGridInterface, AbstractC18845c {

    /* renamed from: a */
    public TextView f48766a;

    /* renamed from: b */
    public TextView f48767b;

    /* renamed from: c */
    public Toolbar f48768c;

    /* renamed from: d */
    public MyGridView f48769d;

    /* renamed from: e */
    public FeedbackImageDetailAdapter f48770e;

    /* renamed from: f */
    public TextView f48771f;

    /* renamed from: g */
    public AbstractC18833d f48772g;

    /* renamed from: h */
    public ScrollView f48773h;

    /* renamed from: i */
    public LinearLayout f48774i;

    /* renamed from: j */
    public TextView f48775j;

    /* renamed from: k */
    public View f48776k;

    /* renamed from: l */
    public LinearLayout f48777l;

    /* renamed from: com.toad.jccustomer.view.FeedbackDetailActivity$3 */
    /* loaded from: classes5.dex */
    public class RunnableC141903 implements Runnable {
        public final /* synthetic */ boolean val$isShow;

        public RunnableC141903(boolean z) {
            this.val$isShow = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FeedbackDetailActivity.this.f48774i.getVisibility() == 0) {
                FeedbackDetailActivity.this.f48774i.setVisibility(8);
            }
            FeedbackDetailActivity.this.f48776k.setVisibility(this.val$isShow ? 0 : 8);
            if (!this.val$isShow) {
                FeedbackDetailActivity.this.f48773h.setVisibility(0);
            } else {
                FeedbackDetailActivity.this.f48773h.setVisibility(8);
            }
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C14030R.C14034layout.jccustomer_activity_feedback_detail);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48768c = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48768c.setTitle("反馈问题");
        String stringExtra = getIntent().getStringExtra("id");
        if (JCCoreHttpInterface.isNull(stringExtra)) {
            finish();
        }
        this.f48773h = (ScrollView) findViewById(C14030R.C14033id.layout_scroll);
        this.f48771f = (TextView) findViewById(C14030R.C14033id.tv_problemtype);
        this.f48766a = (TextView) findViewById(C14030R.C14033id.et_title);
        this.f48767b = (TextView) findViewById(C14030R.C14033id.et_desc);
        this.f48769d = (MyGridView) findViewById(C14030R.C14033id.gridView);
        this.f48776k = findViewById(C14030R.C14033id.jccore_layout_progressBar);
        this.f48774i = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_error);
        this.f48775j = (TextView) findViewById(C14030R.C14033id.tv_retry);
        this.f48777l = (LinearLayout) findViewById(C14030R.C14033id.layout_images);
        this.f48775j.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FeedbackDetailActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((FeedbackDetailPresenterImpl) FeedbackDetailActivity.this.f48772g).m25365a();
            }
        });
        FeedbackImageDetailAdapter feedbackImageDetailAdapter = new FeedbackImageDetailAdapter(this, this);
        this.f48770e = feedbackImageDetailAdapter;
        this.f48769d.setAdapter((ListAdapter) feedbackImageDetailAdapter);
        this.f48772g = new FeedbackDetailPresenterImpl(this, stringExtra);
    }

    @Override // com.toad.jccustomer.view.FeedbackImageDetailAdapter.OnGridInterface
    public void onItemClick(int i) {
        ArrayList<Object> arrayList = new ArrayList<>();
        FeedbackImageDetailAdapter feedbackImageDetailAdapter = this.f48770e;
        if (feedbackImageDetailAdapter.f48782a == null) {
            feedbackImageDetailAdapter.f48782a = new ArrayList<>();
        }
        arrayList.addAll(feedbackImageDetailAdapter.f48782a);
        Collections.reverse(arrayList);
        startActivity(new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList).currentPosition((i < 0 || i >= arrayList.size()) ? arrayList.size() - 1 : (arrayList.size() - 1) - i).build());
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
