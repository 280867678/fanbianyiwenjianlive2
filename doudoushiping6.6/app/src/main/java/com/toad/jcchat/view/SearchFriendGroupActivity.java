package com.toad.jcchat.view;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.TopicData;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.p398b.AbstractC13510ah;
import com.toad.jcchat.p398b.C13572o;
import com.toad.jcchat.view.SearchFriendGroupAdapter;
import java.util.List;

/* loaded from: classes5.dex */
public class SearchFriendGroupActivity extends JCCoreBasicActivity implements SearchFriendGroupAdapter.AbstractC13911c, AbstractC13960o {

    /* renamed from: a */
    LoadRecyclerView f48179a;

    /* renamed from: b */
    SearchFriendGroupAdapter f48180b;

    /* renamed from: c */
    EditText f48181c;

    /* renamed from: d */
    AbstractC13510ah f48182d;

    /* renamed from: e */
    GestureDetector f48183e;

    /* renamed from: f */
    LinearLayout f48184f;

    /* renamed from: g */
    JCCoreUserData f48185g;

    /* renamed from: h */
    GroupBean f48186h;

    @Override // com.toad.jcchat.view.AbstractC13960o
    /* renamed from: a */
    public void mo25563a() {
        showWaitDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13960o
    /* renamed from: a */
    public void mo25562a(final int i) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.8
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 1) {
                    JCCoreUserData jCCoreUserData = SearchFriendGroupActivity.this.f48185g;
                    if (jCCoreUserData != null) {
                        jCCoreUserData.setApplyCount(1);
                    } else {
                        return;
                    }
                } else if (i2 == 100301) {
                    JCCoreUserData jCCoreUserData2 = SearchFriendGroupActivity.this.f48185g;
                    if (jCCoreUserData2 != null) {
                        jCCoreUserData2.setAllowFriend(0);
                    } else {
                        return;
                    }
                } else if (i2 == 100306) {
                    SearchFriendGroupActivity.this.startActivity(new Intent(SearchFriendGroupActivity.this, FriendRequestListActivity.class));
                    return;
                } else {
                    SearchFriendGroupActivity.this.f48185g.setApplyCount(0);
                }
                SearchFriendGroupActivity searchFriendGroupActivity = SearchFriendGroupActivity.this;
                searchFriendGroupActivity.f48180b.m25630a(searchFriendGroupActivity.f48185g);
            }
        });
    }

    /* renamed from: a */
    public void m25635a(MotionEvent motionEvent) {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && (currentFocus instanceof EditText)) {
            int[] iArr = {0, 0};
            currentFocus.getLocationInWindow(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int height = currentFocus.getHeight() + i2;
            int width = currentFocus.getWidth() + i;
            if (motionEvent.getX() <= i || motionEvent.getX() >= width || motionEvent.getY() <= i2 || motionEvent.getY() >= height) {
                hideSoftInput();
            }
        }
    }

    /* renamed from: a */
    public void m25634a(GroupBean groupBean) {
        if (groupBean != null && groupBean.getBeMember() == 1) {
            Topic topic = Cache.getTinode().getTopic(TopicData.group2Object(groupBean.getId(), groupBean.getLogo(), groupBean.getName(), groupBean.getTopic()));
            if (topic != null) {
                showWaitDialog();
                C13472a.m26100a().m26063b(this, topic, new AbstractC13499f() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.11
                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25620a() {
                        SearchFriendGroupActivity.this.startActivity(new Intent(SearchFriendGroupActivity.this, MessageActivity.class));
                        SearchFriendGroupActivity.this.hideWwatDialog();
                    }

                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25619a(int i, String str) {
                        JCCoreApplication.showJcToast(str);
                        SearchFriendGroupActivity.this.hideWwatDialog();
                    }
                });
                return;
            }
            showWaitDialog();
            C13472a.m26100a().m26089a(this, groupBean, new AbstractC13499f() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.2
                @Override // com.toad.jcchat.p397a.AbstractC13499f
                /* renamed from: a */
                public void mo25620a() {
                    SearchFriendGroupActivity.this.startActivity(new Intent(SearchFriendGroupActivity.this, MessageActivity.class));
                    SearchFriendGroupActivity.this.hideWwatDialog();
                }

                @Override // com.toad.jcchat.p397a.AbstractC13499f
                /* renamed from: a */
                public void mo25619a(int i, String str) {
                    JCCoreApplication.showJcToast(str);
                    SearchFriendGroupActivity.this.hideWwatDialog();
                }
            });
        }
    }

    @Override // com.toad.jcchat.view.AbstractC13960o
    /* renamed from: a */
    public void mo25561a(final JCCoreUserData jCCoreUserData) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.10
            @Override // java.lang.Runnable
            public void run() {
                JCCoreUserData jCCoreUserData2 = jCCoreUserData;
                if (jCCoreUserData2 != null) {
                    if (jCCoreUserData2.getAllowStranger() != 1) {
                        JCCoreApplication.showJcToast("该用户禁用临时会话");
                        return;
                    }
                    SearchFriendGroupActivity.this.mo25563a();
                    C13472a.m26100a().m26088a(SearchFriendGroupActivity.this, jCCoreUserData, new AbstractC13499f() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.10.1
                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25620a() {
                            SearchFriendGroupActivity.this.startActivity(new Intent(SearchFriendGroupActivity.this, MessageActivity.class));
                            SearchFriendGroupActivity.this.mo25559b();
                        }

                        @Override // com.toad.jcchat.p397a.AbstractC13499f
                        /* renamed from: a */
                        public void mo25619a(int i, String str) {
                            JCCoreApplication.showJcToast(str);
                            SearchFriendGroupActivity.this.mo25559b();
                        }
                    });
                }
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13960o
    /* renamed from: a */
    public void mo25560a(final List<Object> list) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.7
            @Override // java.lang.Runnable
            public void run() {
                SearchFriendGroupActivity.this.f48180b.m25629a(list);
            }
        });
    }

    @Override // com.toad.jcchat.view.AbstractC13960o
    /* renamed from: b */
    public void mo25559b() {
        hideWwatDialog();
    }

    @Override // com.toad.jcchat.view.AbstractC13960o
    /* renamed from: b */
    public void mo25558b(final int i) {
        runOnUiThread(new Runnable() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.9
            @Override // java.lang.Runnable
            public void run() {
                GroupBean groupBean;
                int i2 = 1;
                if (i == 1) {
                    groupBean = SearchFriendGroupActivity.this.f48186h;
                    if (groupBean == null) {
                        return;
                    }
                } else {
                    groupBean = SearchFriendGroupActivity.this.f48186h;
                    i2 = 0;
                }
                groupBean.setApplyCount(i2);
                SearchFriendGroupActivity searchFriendGroupActivity = SearchFriendGroupActivity.this;
                searchFriendGroupActivity.f48180b.m25630a(searchFriendGroupActivity.f48186h);
            }
        });
    }

    @Override // com.toad.jcchat.view.SearchFriendGroupAdapter.AbstractC13911c
    /* renamed from: c */
    public void mo25628c(int i) {
        Object a = this.f48180b.m25632a(i);
        if (a instanceof JCCoreUserData) {
            JCCoreUserData jCCoreUserData = (JCCoreUserData) a;
            this.f48185g = jCCoreUserData;
            this.f48182d.mo25959a(jCCoreUserData);
        } else if (a instanceof GroupBean) {
            m25634a((GroupBean) a);
        }
    }

    @Override // com.toad.jcchat.view.SearchFriendGroupAdapter.AbstractC13911c
    /* renamed from: d */
    public void mo25627d(int i) {
        Object a = this.f48180b.m25632a(i);
        if (a instanceof JCCoreUserData) {
            this.f48185g = (JCCoreUserData) a;
            Intent intent = new Intent(this, UserDetailActivity.class);
            intent.putExtra(TopicDb.COLUMN_NAME_USERID, this.f48185g.getId());
            startActivity(intent);
        }
    }

    @Override // com.toad.jcchat.view.SearchFriendGroupAdapter.AbstractC13911c
    /* renamed from: e */
    public void mo25626e(int i) {
        Object a = this.f48180b.m25632a(i);
        if (a instanceof JCCoreUserData) {
            JCCoreUserData jCCoreUserData = (JCCoreUserData) a;
            this.f48185g = jCCoreUserData;
            if (jCCoreUserData.getFriendCount() > 0) {
                C13472a.m26100a().m26088a(this, this.f48185g, new AbstractC13499f() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.3
                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25620a() {
                        SearchFriendGroupActivity.this.startActivity(new Intent(SearchFriendGroupActivity.this, MessageActivity.class));
                    }

                    @Override // com.toad.jcchat.p397a.AbstractC13499f
                    /* renamed from: a */
                    public void mo25619a(int i2, String str) {
                        JCCoreApplication.showJcToast(str);
                    }
                });
            } else if (this.f48185g.getAllowFriend() == 1) {
                this.f48182d.mo25956b(this.f48185g);
            } else {
                JCCoreApplication.showJcToast("该用户不允许被加好友");
            }
        } else if (a instanceof GroupBean) {
            GroupBean groupBean = (GroupBean) a;
            this.f48186h = groupBean;
            this.f48182d.mo25960a(groupBean);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        hideSoftInput(this.f48181c);
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    public void onCreate(@AbstractC0209ag Bundle bundle) {
        EditText editText;
        String str;
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C13465R.C13469layout.jcchat_activity_searchgamer);
        findViewById(C13465R.C13468id.action_up_btn).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchFriendGroupActivity.this.finish();
            }
        });
        this.f48183e = new GestureDetector(this, new GestureDetector.OnGestureListener() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.4
            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                SearchFriendGroupActivity.this.m25635a(motionEvent);
                return false;
            }
        });
        this.f48180b = new SearchFriendGroupAdapter(this, this);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C13465R.C13468id.recycler_view_list);
        this.f48179a = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f48179a.setAdapter(this.f48180b);
        this.f48179a.setEmptyView(findViewById(C13465R.C13468id.jccore_layout_empty));
        this.f48181c = (EditText) findViewById(C13465R.C13468id.searchTextView);
        if (JCCoreInterface.getInstance().getJcAppConfigData().getOpenFriend() == 1) {
            editText = this.f48181c;
            str = "输入用户ID/群ID搜索";
        } else {
            editText = this.f48181c;
            str = "输入用户ID";
        }
        editText.setHint(str);
        this.f48184f = (LinearLayout) findViewById(C13465R.C13468id.layout_root);
        this.f48181c.addTextChangedListener(new TextWatcher() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.5
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String str2 = "" + ((Object) charSequence);
                if (JCCoreHttpInterface.isNull(str2) || str2.startsWith("0")) {
                    SearchFriendGroupActivity.this.f48182d.mo25961a();
                    SearchFriendGroupActivity.this.f48180b.m25633a();
                    return;
                }
                SearchFriendGroupActivity.this.f48182d.mo25958a(str2);
            }
        });
        this.f48182d = new C13572o(this, this);
        this.f48184f.setOnTouchListener(new View.OnTouchListener() { // from class: com.toad.jcchat.view.SearchFriendGroupActivity.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchFriendGroupActivity.this.f48183e.onTouchEvent(motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        this.f48182d.mo25957b();
        super.onResume();
    }
}
