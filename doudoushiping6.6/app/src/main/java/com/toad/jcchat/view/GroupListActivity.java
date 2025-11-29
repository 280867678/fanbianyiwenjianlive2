package com.toad.jcchat.view;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.TopicData;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.p398b.AbstractC13601z;
import com.toad.jcchat.p398b.C13536f;
import com.toad.jcchat.view.GroupListAdapter;
import java.util.List;
import p477jc.slidebar.SlideBar;

/* loaded from: classes5.dex */
public class GroupListActivity extends JCCoreBasicActivity implements AbstractC13954i {

    /* renamed from: a */
    Toolbar f47942a;

    /* renamed from: b */
    LoadRecyclerView f47943b;

    /* renamed from: c */
    GroupListAdapter f47944c;

    /* renamed from: d */
    TextView f47945d;

    /* renamed from: e */
    TextView f47946e;

    /* renamed from: f */
    TextView f47947f;

    /* renamed from: g */
    AbstractC13601z f47948g;

    /* renamed from: h */
    LinearLayout f47949h;

    /* renamed from: i */
    MenuItem f47950i;

    /* renamed from: j */
    RelativeLayout f47951j;

    /* renamed from: k */
    ImageButton f47952k;

    /* renamed from: l */
    ImageButton f47953l;

    /* renamed from: m */
    EditText f47954m;

    /* renamed from: n */
    InputMethodManager f47955n;

    /* renamed from: o */
    SlideBar f47956o;

    /* renamed from: p */
    String f47957p = null;

    /* renamed from: q */
    private Handler f47958q;

    /* renamed from: a */
    public void m25701a() {
        startActivity(new Intent(this, GroupCreateSelectMenberActivity.class));
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: a */
    public void m25699a(String str) {
        this.f47957p = str;
        if (this.f47958q == null) {
            this.f47958q = new Handler() { // from class: com.toad.jcchat.view.GroupListActivity.2
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    super.handleMessage(message);
                    int i = message.what;
                    if (i == 1) {
                        GroupListActivity groupListActivity = GroupListActivity.this;
                        groupListActivity.f47947f.setText(groupListActivity.f47957p);
                        if (GroupListActivity.this.f47947f.getVisibility() != 0) {
                            GroupListActivity.this.f47947f.setVisibility(0);
                        }
                        GroupListActivity.this.f47958q.removeMessages(2);
                        GroupListActivity.this.f47958q.sendEmptyMessageDelayed(2, 500L);
                    } else if (i == 2) {
                        GroupListActivity.this.f47947f.setVisibility(8);
                        GroupListActivity.this.f47947f.setText("");
                    }
                }
            };
        }
        this.f47958q.sendEmptyMessage(1);
    }

    @Override // com.toad.jcchat.view.AbstractC13954i
    /* renamed from: a */
    public void mo25589a(final List<GroupBean> list) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.GroupListActivity.10
            @Override // java.lang.Runnable
            public void run() {
                LoadRecyclerView loadRecyclerView;
                TextView textView;
                if (JCCoreHttpInterface.isNull(GroupListActivity.this.f47954m.getText().toString().trim())) {
                    GroupListActivity groupListActivity = GroupListActivity.this;
                    loadRecyclerView = groupListActivity.f47943b;
                    textView = groupListActivity.f47945d;
                } else {
                    GroupListActivity groupListActivity2 = GroupListActivity.this;
                    loadRecyclerView = groupListActivity2.f47943b;
                    textView = groupListActivity2.f47946e;
                }
                loadRecyclerView.setEmptyView(textView);
                GroupListActivity.this.f47944c.m25695a(list);
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13954i
    /* renamed from: b */
    public void mo25588b() {
        mo25589a(this.f47948g.mo25927a(this.f47954m.getText().toString().trim()));
    }

    @Override // android.app.Activity
    public void finish() {
        InputMethodManager inputMethodManager = this.f47955n;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.f47954m.getWindowToken(), 0);
        }
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_groupchat);
        Toolbar toolbar = (Toolbar) findViewById(C13465R.C13468id.toolbar);
        this.f47942a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("群聊");
        this.f47955n = (InputMethodManager) getSystemService("input_method");
        SlideBar slideBar = (SlideBar) findViewById(C13465R.C13468id.slideBar);
        this.f47956o = slideBar;
        slideBar.setOnTouchLetterChangeListenner(new SlideBar.OnTouchLetterChangeListenner() { // from class: com.toad.jcchat.view.GroupListActivity.1
            @Override // p477jc.slidebar.SlideBar.OnTouchLetterChangeListenner
            public void onTouchLetterChange(boolean z, String str) {
                GroupListActivity.this.f47943b.scrollToPosition(GroupListActivity.this.f47944c.m25696a(str));
                GroupListActivity.this.m25699a(str);
            }
        });
        this.f47947f = (TextView) findViewById(C13465R.C13468id.tvLetter);
        this.f47953l = (ImageButton) findViewById(C13465R.C13468id.action_empty_btn);
        this.f47949h = (LinearLayout) findViewById(C13465R.C13468id.layout_create);
        this.f47951j = (RelativeLayout) findViewById(C13465R.C13468id.search_top_bar);
        this.f47952k = (ImageButton) findViewById(C13465R.C13468id.action_up_btn);
        this.f47954m = (EditText) findViewById(C13465R.C13468id.searchTextView);
        this.f47945d = (TextView) findViewById(C13465R.C13468id.tv_empty);
        this.f47946e = (TextView) findViewById(C13465R.C13468id.tv_empty_notfond);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C13465R.C13468id.recycleVieworder);
        this.f47943b = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        GroupListAdapter groupListAdapter = new GroupListAdapter(this, this.f47956o);
        this.f47944c = groupListAdapter;
        this.f47943b.setAdapter(groupListAdapter);
        this.f47943b.setEmptyView(this.f47945d);
        this.f47954m.addTextChangedListener(new TextWatcher() { // from class: com.toad.jcchat.view.GroupListActivity.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                int i4;
                ImageButton imageButton;
                String str = "" + ((Object) charSequence);
                if (JCCoreHttpInterface.isNull(str)) {
                    imageButton = GroupListActivity.this.f47953l;
                    i4 = 8;
                } else {
                    imageButton = GroupListActivity.this.f47953l;
                    i4 = 0;
                }
                imageButton.setVisibility(i4);
                GroupListActivity.this.mo25589a(GroupListActivity.this.f47948g.mo25927a(str));
            }
        });
        this.f47953l.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupListActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupListActivity.this.f47954m.setText("");
            }
        });
        this.f47948g = new C13536f(this);
        this.f47943b.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.toad.jcchat.view.GroupListActivity.5
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (recyclerView != null && recyclerView.getChildCount() > 0) {
                    int viewAdapterPosition = ((RecyclerView.LayoutParams) recyclerView.getChildAt(0).getLayoutParams()).getViewAdapterPosition();
                    Log.e("当前位置", "" + viewAdapterPosition);
                    GroupListActivity.this.f47956o.setLetter(GroupListActivity.this.f47944c.m25698a(viewAdapterPosition));
                }
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }
        });
        this.f47944c.m25697a(new GroupListAdapter.AbstractC13822b() { // from class: com.toad.jcchat.view.GroupListActivity.6
            @Override // com.toad.jcchat.view.GroupListAdapter.AbstractC13822b
            /* renamed from: a */
            public void mo25690a(int i) {
                final GroupBean b = GroupListActivity.this.f47944c.m25694b(i);
                if (b != null) {
                    Topic topic = Cache.getTinode().getTopic(TopicData.group2Object(b.getId(), b.getLogo(), b.getName(), b.getTopic()));
                    if (topic != null) {
                        GroupListActivity.this.showWaitDialog();
                        C13472a.m26100a().m26063b(GroupListActivity.this, topic, new AbstractC13499f() { // from class: com.toad.jcchat.view.GroupListActivity.6.1
                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25620a() {
                                GroupListActivity.this.startActivity(new Intent(GroupListActivity.this, MessageActivity.class));
                                GroupListActivity.this.hideWwatDialog();
                            }

                            @Override // com.toad.jcchat.p397a.AbstractC13499f
                            /* renamed from: a */
                            public void mo25619a(int i2, String str) {
                                JCCoreApplication.showJcToast(str);
                                GroupListActivity.this.hideWwatDialog();
                            }
                        });
                        return;
                    }
                    GroupListActivity.this.showWaitDialog();
                    C13472a.m26100a().m26089a(GroupListActivity.this, b, new AbstractC13499f() { // from class: com.toad.jcchat.view.GroupListActivity.6.2
                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25620a() {
                            GroupListActivity.this.startActivity(new Intent(GroupListActivity.this, MessageActivity.class));
                            GroupListActivity.this.hideWwatDialog();
                        }

                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25619a(int i2, String str) {
                            if (i2 == 404) {
                                GroupListActivity.this.f47948g.mo25928a(b);
                                return;
                            }
                            JCCoreApplication.showJcToast(str);
                            GroupListActivity.this.hideWwatDialog();
                        }
                    });
                }
            }
        });
        this.f47949h.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupListActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupListActivity.this.m25701a();
            }
        });
        this.f47952k.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupListActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GroupListActivity.this.f47951j.setVisibility(8);
                GroupListActivity.this.getSupportActionBar().show();
                GroupListActivity groupListActivity = GroupListActivity.this;
                InputMethodManager inputMethodManager = groupListActivity.f47955n;
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(groupListActivity.f47954m.getWindowToken(), 0);
                }
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C13465R.C13470menu.jcchat_menu_grouplist, menu);
        MenuItem findItem = menu.findItem(C13465R.C13468id.action_search);
        this.f47950i = findItem;
        findItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jcchat.view.GroupListActivity.9
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                GroupListActivity.this.f47951j.setVisibility(0);
                GroupListActivity.this.getSupportActionBar().hide();
                return false;
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f47948g.mo25929a();
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
