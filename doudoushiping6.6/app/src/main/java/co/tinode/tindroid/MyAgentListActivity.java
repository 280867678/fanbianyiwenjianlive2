package co.tinode.tindroid;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.MyAgentListAdapter;
import co.tinode.tindroid.bean.MyAgent;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.listener.JcOperateListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;

/* loaded from: classes2.dex */
public class MyAgentListActivity extends JCCoreBasicActivity {

    /* renamed from: a */
    public Toolbar f3743a;

    /* renamed from: b */
    public LoadRecyclerView f3744b;

    /* renamed from: c */
    public MyAgentListAdapter f3745c;

    /* renamed from: d */
    public View f3746d;

    /* renamed from: e */
    public View f3747e;

    /* renamed from: f */
    public View f3748f;

    /* renamed from: g */
    public TextView f3749g;

    /* renamed from: h */
    public String f3750h;

    /* renamed from: i */
    public String f3751i;

    /* renamed from: j */
    public String f3752j;

    /* renamed from: k */
    public String f3753k;

    /* renamed from: l */
    public String f3754l;

    /* renamed from: m */
    public int f3755m;

    /* renamed from: n */
    public String f3756n;

    /* renamed from: o */
    public String f3757o;

    /* renamed from: p */
    public int f3758p;

    /* renamed from: q */
    public int f3759q;

    /* renamed from: a */
    public void m68533a() {
        m68532a(1);
        JCCoreHttpInterface.getInstance().agentList(this.f3750h, this.f3751i, this.f3752j, this.f3753k, this.f3754l, this.f3755m, this.f3756n, this.f3757o, this.f3758p, this.f3759q, new RequestCallback() { // from class: co.tinode.tindroid.MyAgentListActivity.3
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                MyAgentListActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentListActivity.3.3
                    @Override // java.lang.Runnable
                    public void run() {
                        MyAgentListActivity.this.m68532a(3);
                    }
                });
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                final List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<MyAgent>>() { // from class: co.tinode.tindroid.MyAgentListActivity.3.1
                }.getType());
                MyAgentListActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentListActivity.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        List list2 = list;
                        if (list2 == null || list2.size() < 0) {
                            MyAgentListActivity.this.m68532a(2);
                            return;
                        }
                        MyAgentListActivity.this.m68532a(0);
                        MyAgentListAdapter myAgentListAdapter = MyAgentListActivity.this.f3745c;
                        List list3 = list;
                        myAgentListAdapter.f3762c.clear();
                        myAgentListAdapter.f3762c.addAll(list3);
                        myAgentListAdapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public void m68532a(int i) {
        if (i == 0) {
            this.f3746d.setVisibility(8);
        } else if (i == 1) {
            this.f3746d.setVisibility(8);
            this.f3747e.setVisibility(0);
            this.f3748f.setVisibility(8);
        } else if (i == 2) {
            this.f3746d.setVisibility(0);
        } else if (i == 3) {
            this.f3746d.setVisibility(8);
            this.f3747e.setVisibility(8);
            this.f3748f.setVisibility(0);
            return;
        } else {
            return;
        }
        this.f3747e.setVisibility(8);
        this.f3748f.setVisibility(8);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_myagent);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3743a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("全部代理");
        this.f3746d = findViewById(C1528R.C1531id.jccore_layout_empty);
        this.f3747e = findViewById(C1528R.C1531id.jccore_layout_progressBar);
        this.f3748f = findViewById(C1528R.C1531id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3749g = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MyAgentListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MyAgentListActivity.this.m68533a();
            }
        });
        this.f3750h = getIntent().getStringExtra("appFlag");
        this.f3751i = getIntent().getStringExtra("appKey");
        this.f3752j = getIntent().getStringExtra("appSecret");
        this.f3753k = getIntent().getStringExtra("appUserId");
        this.f3754l = getIntent().getStringExtra("name");
        this.f3755m = getIntent().getIntExtra("level", -1);
        this.f3756n = getIntent().getStringExtra("logo");
        this.f3757o = getIntent().getStringExtra("nickname");
        this.f3758p = getIntent().getIntExtra("onlineStatus", -1);
        this.f3759q = getIntent().getIntExtra("workStatus", -1);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C1528R.C1531id.recycleVieworder);
        this.f3744b = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        MyAgentListAdapter myAgentListAdapter = new MyAgentListAdapter(this, new MyAgentListAdapter.OnWidgetsClickListener() { // from class: co.tinode.tindroid.MyAgentListActivity.2
            @Override // co.tinode.tindroid.MyAgentListAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                MyAgent a = MyAgentListActivity.this.f3745c.m68531a(i);
                MyAgentListActivity.this.showWaitDialog();
                JCUIInterface.getInstance().jcAgentChat(MyAgentListActivity.this, Tinode.TOPIC_USR_PREFIX + a.getTinodeIdEncode(), "" + a.getId(), new JcOperateListener() { // from class: co.tinode.tindroid.MyAgentListActivity.2.1
                    @Override // co.tinode.tinodesdk.listener.JcOperateListener
                    public void onJcError(int i2, String str) {
                        MyAgentListActivity.this.hideWwatDialog();
                    }

                    @Override // co.tinode.tinodesdk.listener.JcOperateListener
                    public void onJcSuccess(int i2, Object obj) {
                        MyAgentListActivity.this.hideWwatDialog();
                    }
                });
            }
        });
        this.f3745c = myAgentListAdapter;
        this.f3744b.setAdapter(myAgentListAdapter);
        m68533a();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
