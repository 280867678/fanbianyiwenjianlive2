package com.toad.jccustomer.view;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.presenter.ProblemDetailPresenterImpl;
import com.toad.jccustomer.view.ProblemDetailAdapter;
import java.util.List;
import p477jc.customer.p480b.C18827j;
import p477jc.customer.p481c.AbstractC18839j;
import p477jc.customer.p482d.AbstractC18849g;

/* loaded from: classes5.dex */
public class ProblemDetailActivity extends JCCoreBasicActivity implements AbstractC18849g {

    /* renamed from: a */
    public String f48849a;

    /* renamed from: b */
    public AbstractC18839j f48850b;

    /* renamed from: c */
    public TextView f48851c;

    /* renamed from: d */
    public LoadRecyclerView f48852d;

    /* renamed from: e */
    public ProblemDetailAdapter f48853e;

    /* renamed from: f */
    public LinearLayout f48854f;

    /* renamed from: g */
    public LinearLayout f48855g;

    /* renamed from: h */
    public LinearLayout f48856h;

    /* renamed from: i */
    public LinearLayout f48857i;

    /* renamed from: j */
    public Drawable f48858j;

    /* renamed from: k */
    public Drawable f48859k;

    /* renamed from: l */
    public Toolbar f48860l;

    /* renamed from: m */
    public LinearLayout f48861m;

    /* renamed from: n */
    public TextView f48862n;

    /* renamed from: com.toad.jccustomer.view.ProblemDetailActivity$10 */
    /* loaded from: classes5.dex */
    public class RunnableC1427910 implements Runnable {
        public final /* synthetic */ List val$data;

        public RunnableC1427910(List list) {
            this.val$data = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            ProblemDetailAdapter problemDetailAdapter = ProblemDetailActivity.this.f48853e;
            problemDetailAdapter.f48865c.addAll(this.val$data);
            problemDetailAdapter.notifyDataSetChanged();
            ProblemDetailActivity problemDetailActivity = ProblemDetailActivity.this;
            problemDetailActivity.f48852d.setAdapter(problemDetailActivity.f48853e);
        }
    }

    /* renamed from: a */
    public void m25293a() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.7
            @Override // java.lang.Runnable
            public void run() {
                ProblemDetailActivity problemDetailActivity = ProblemDetailActivity.this;
                problemDetailActivity.f48852d.setEmptyView(problemDetailActivity.findViewById(C14030R.C14033id.jccore_layout_empty));
            }
        });
    }

    /* renamed from: b */
    public void m25292b() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.6
            @Override // java.lang.Runnable
            public void run() {
                ProblemDetailActivity problemDetailActivity = ProblemDetailActivity.this;
                problemDetailActivity.f48852d.setEmptyView(problemDetailActivity.findViewById(C14030R.C14033id.jccore_layout_progressBar));
            }
        });
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C14030R.C14034layout.jccustomer_activity_problemdetail);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48860l = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        Drawable drawable = getResources().getDrawable(C14030R.C14032drawable.jccustomer_icon_like_orange_full);
        this.f48858j = drawable;
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.f48858j.getMinimumHeight());
        Drawable drawable2 = getResources().getDrawable(C14030R.C14032drawable.jccustomer_icon_unlike_black_full);
        this.f48859k = drawable2;
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), this.f48859k.getMinimumHeight());
        this.f48861m = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C14030R.C14033id.tv_retry);
        this.f48862n = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ProblemDetailActivity problemDetailActivity = ProblemDetailActivity.this;
                AbstractC18839j jVar = problemDetailActivity.f48850b;
                String str = problemDetailActivity.f48849a;
                ProblemDetailPresenterImpl problemDetailPresenterImpl = (ProblemDetailPresenterImpl) jVar;
                ((ProblemDetailActivity) problemDetailPresenterImpl.f48688a).m25292b();
                ((C18827j) problemDetailPresenterImpl.f48689b).m14669a(str, new ProblemDetailPresenterImpl.C141381());
            }
        });
        this.f48849a = getIntent().getStringExtra("id");
        this.f48851c = (TextView) findViewById(C14030R.C14033id.tv_result);
        this.f48854f = (LinearLayout) findViewById(C14030R.C14033id.layout_pinglun);
        this.f48855g = (LinearLayout) findViewById(C14030R.C14033id.layout_dounlike);
        this.f48856h = (LinearLayout) findViewById(C14030R.C14033id.layout_dolike);
        this.f48857i = (LinearLayout) findViewById(C14030R.C14033id.layout_result);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C14030R.C14033id.recycler_view_list);
        this.f48852d = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f48853e = new ProblemDetailAdapter(this);
        this.f48856h.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ProblemDetailActivity problemDetailActivity = ProblemDetailActivity.this;
                ((ProblemDetailPresenterImpl) problemDetailActivity.f48850b).m25343a(1, problemDetailActivity.f48849a, "");
                ProblemDetailActivity.this.f48854f.setVisibility(8);
                ProblemDetailActivity.this.f48857i.setVisibility(0);
                ProblemDetailActivity problemDetailActivity2 = ProblemDetailActivity.this;
                problemDetailActivity2.f48851c.setCompoundDrawables(problemDetailActivity2.f48858j, null, null, null);
                ProblemDetailActivity.this.f48851c.setText("有用   +1");
                ProblemDetailActivity.this.f48851c.setTextColor(Color.parseColor("#FFAC48"));
            }
        });
        this.f48855g.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ProblemDetailActivity problemDetailActivity = ProblemDetailActivity.this;
                ((ProblemDetailPresenterImpl) problemDetailActivity.f48850b).m25343a(2, problemDetailActivity.f48849a, "");
                ProblemDetailActivity.this.f48854f.setVisibility(8);
                ProblemDetailActivity.this.f48857i.setVisibility(0);
                ProblemDetailActivity problemDetailActivity2 = ProblemDetailActivity.this;
                problemDetailActivity2.f48851c.setCompoundDrawables(problemDetailActivity2.f48859k, null, null, null);
                ProblemDetailActivity.this.f48851c.setText("无用   +1");
                ProblemDetailActivity.this.f48851c.setTextColor(Color.parseColor("#999999"));
            }
        });
        this.f48854f.setVisibility(8);
        this.f48853e.f48866d = new ProblemDetailAdapter.OnWidgetsClickListener() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.4
            @Override // com.toad.jccustomer.view.ProblemDetailAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                Intent intent = new Intent(ProblemDetailActivity.this, ProblemDetailActivity.class);
                intent.putExtra("id", ((ProblemBean) ProblemDetailActivity.this.f48853e.f48865c.get(i)).getId());
                ProblemDetailActivity.this.startActivity(intent);
            }
        };
        this.f48850b = new ProblemDetailPresenterImpl(this);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C14030R.C14035menu.jccustomer_menu_feedback, menu);
        menu.findItem(C14030R.C14033id.id_menu_feedback).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.5
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                JCCustomerInterface.getInstance().startFeedbackActivity(ProblemDetailActivity.this);
                return false;
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AbstractC18839j jVar = this.f48850b;
        String str = this.f48849a;
        ProblemDetailPresenterImpl problemDetailPresenterImpl = (ProblemDetailPresenterImpl) jVar;
        ((ProblemDetailActivity) problemDetailPresenterImpl.f48688a).m25292b();
        ((C18827j) problemDetailPresenterImpl.f48689b).m14669a(str, new ProblemDetailPresenterImpl.C141381());
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
