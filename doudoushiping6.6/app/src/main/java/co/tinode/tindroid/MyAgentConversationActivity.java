package co.tinode.tindroid;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.text.SpannableString;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import co.tinode.tindroid.MyAgentConversationAdapter;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.ServerResponseException;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.listener.JcOperateListener;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.PromisedMessage;
import co.tinode.tinodesdk.model.ServerMessage;
import java.util.Map;
import p477jc.helper.WeSwipe;

/* loaded from: classes2.dex */
public class MyAgentConversationActivity extends JCCoreBasicActivity implements MyAgentConversationAdapter.OnWidgetsClickListener {

    /* renamed from: a */
    public Toolbar f3735a;

    /* renamed from: b */
    public LoadRecyclerView f3736b;

    /* renamed from: c */
    public MyAgentConversationAdapter f3737c;

    /* renamed from: d */
    public Tinode.EventListener f3738d = new Tinode.EventListener() { // from class: co.tinode.tindroid.MyAgentConversationActivity.1
        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onConnect(int i, String str, Map<String, Object> map) {
            super.onConnect(i, str, map);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onCtrlMessage(MsgServerCtrl msgServerCtrl) {
            super.onCtrlMessage(msgServerCtrl);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDataMessage(MsgServerData msgServerData) {
            super.onDataMessage(msgServerData);
            MyAgentConversationActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentConversationActivity.1.1
                @Override // java.lang.Runnable
                public void run() {
                    MyAgentConversationActivity.this.f3737c.m68534a(JCUIInterface.getInstance().getJCAgentConcersation());
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDisconnect(boolean z, int i, String str) {
            super.onDisconnect(z, i, str);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onInfoMessage(MsgServerInfo msgServerInfo) {
            super.onInfoMessage(msgServerInfo);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onLogin(int i, String str) {
            super.onLogin(i, str);
            MyAgentConversationActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentConversationActivity.1.4
                @Override // java.lang.Runnable
                public void run() {
                    MyAgentConversationActivity.this.f3737c.m68534a(JCUIInterface.getInstance().getJCAgentConcersation());
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onMessage(ServerMessage serverMessage) {
            super.onMessage(serverMessage);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onMetaMessage(MsgServerMeta msgServerMeta) {
            super.onMetaMessage(msgServerMeta);
            MyAgentConversationActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentConversationActivity.1.2
                @Override // java.lang.Runnable
                public void run() {
                    MyAgentConversationActivity.this.f3737c.m68534a(JCUIInterface.getInstance().getJCAgentConcersation());
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onPresMessage(final MsgServerPres msgServerPres) {
            MyAgentConversationActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentConversationActivity.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (msgServerPres.what.equals("msg")) {
                        MyAgentConversationActivity.this.f3737c.m68534a(JCUIInterface.getInstance().getJCAgentConcersation());
                    } else if (msgServerPres.what.equals("off") || msgServerPres.what.equals("on")) {
                        MyAgentConversationActivity.this.f3737c.notifyDataSetChanged();
                    }
                }
            });
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onRawMessage(String str) {
            super.onRawMessage(str);
        }
    };

    /* renamed from: co.tinode.tindroid.MyAgentConversationActivity$4 */
    /* loaded from: classes2.dex */
    public class DialogInterface$OnClickListenerC14534 implements DialogInterface.OnClickListener {
        public final /* synthetic */ int val$position;

        public DialogInterface$OnClickListenerC14534(int i) {
            this.val$position = i;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            MyAgentConversationAdapter myAgentConversationAdapter = MyAgentConversationActivity.this.f3737c;
            Topic topic = myAgentConversationAdapter.f3741c.get(this.val$position);
            if (topic instanceof Topic) {
                final Topic topic2 = topic;
                topic2.delConversation().thenApply(new PromisedReply.SuccessListener<PromisedMessage>() { // from class: co.tinode.tindroid.MyAgentConversationActivity.4.1
                    public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) {
                        Log.e("删除结果", "成功");
                        topic2.noteReadStore();
                        topic2.removeContent();
                        MyAgentConversationActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentConversationActivity.4.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DialogInterface$OnClickListenerC14534 r0 = DialogInterface$OnClickListenerC14534.this;
                                MyAgentConversationActivity.this.f3737c.m68535a(r0.val$position);
                            }
                        });
                        topic2.leave();
                        return null;
                    }
                }, new PromisedReply.FailureListener<PromisedMessage>() { // from class: co.tinode.tindroid.MyAgentConversationActivity.4.2
                    @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                    public PromisedReply<PromisedMessage> onFailure(Exception exc) {
                        Log.e("删除结果", "失败");
                        if (!(exc instanceof ServerResponseException) || ((ServerResponseException) exc).getCode() != 404) {
                            JCCoreApplication.showJcToast(exc.getMessage());
                        } else {
                            topic2.noteReadStore();
                            topic2.removeContent();
                            Cache.getTinode().unregisterTopic(topic2);
                            MyAgentConversationActivity.this.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MyAgentConversationActivity.4.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    DialogInterface$OnClickListenerC14534 r0 = DialogInterface$OnClickListenerC14534.this;
                                    MyAgentConversationActivity.this.f3737c.m68535a(r0.val$position);
                                }
                            });
                        }
                        topic2.leave();
                        return null;
                    }
                });
            }
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_myagent_conversation);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3735a = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        String mallHomeTitle = JCCoreHttpInterface.isNull(JCUIInterface.getInstance().getMallHomeTitle()) ? "官方代理充值" : JCUIInterface.getInstance().getMallHomeTitle();
        SpannableString spannableString = new SpannableString(mallHomeTitle);
        JCUIInterface.getInstance().richTextSub(spannableString, mallHomeTitle, mallHomeTitle, Color.parseColor("#333333"));
        getSupportActionBar().setTitle(spannableString);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C1528R.C1531id.recycleVieworder);
        this.f3736b = loadRecyclerView;
        loadRecyclerView.setEmptyView(findViewById(C1528R.C1531id.tv_empty));
        this.f3736b.setLayoutManager(new LinearLayoutManager(this));
        MyAgentConversationAdapter myAgentConversationAdapter = new MyAgentConversationAdapter(this, JCUIInterface.getInstance().getJCAgentConcersation(), this);
        this.f3737c = myAgentConversationAdapter;
        this.f3736b.setAdapter(myAgentConversationAdapter);
        WeSwipe.attach(this.f3736b).setType(2);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1528R.C1533menu.ui_mall_menu_allagent, menu);
        menu.findItem(C1528R.C1531id.id_menu_allagent).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: co.tinode.tindroid.MyAgentConversationActivity.2
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                JCUIInterface.getInstance().jcAgentList(MyAgentConversationActivity.this, JCCoreInterface.getInstance().getJcAppConfigData().getAppFlag(), JCCoreInterface.getInstance().getJcAppConfigData().getAppKey(), JCCoreInterface.getInstance().getJcAppConfigData().getAppSecret(), JCCoreInterface.getInstance().getJcCoreUserData().getAppUserId(), JCCoreInterface.getInstance().getJcCoreUserData().getName(), JCCoreInterface.getInstance().getJcCoreUserData().getLevel(), JCCoreInterface.getInstance().getJcCoreUserData().getLogo(), JCCoreInterface.getInstance().getJcCoreUserData().getNickname(), -1, -1);
                return false;
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Cache.getTinode().setListener(null);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f3737c.m68534a(JCUIInterface.getInstance().getJCAgentConcersation());
        Cache.getTinode().setListener(this.f3738d);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override // co.tinode.tindroid.MyAgentConversationAdapter.OnWidgetsClickListener
    public void onWidgetsClick(int i) {
        Topic topic = this.f3737c.f3741c.get(i);
        JCUIInterface.getInstance().jcAgentChat(this, topic.getName(), topic.getUserId(), new JcOperateListener() { // from class: co.tinode.tindroid.MyAgentConversationActivity.3
            @Override // co.tinode.tinodesdk.listener.JcOperateListener
            public void onJcError(int i2, String str) {
                JCCoreApplication.showJcToast(str);
            }

            @Override // co.tinode.tinodesdk.listener.JcOperateListener
            public void onJcSuccess(int i2, Object obj) {
            }
        });
    }

    @Override // co.tinode.tindroid.MyAgentConversationAdapter.OnWidgetsClickListener
    public void onWidgetsLongClick(int i) {
        DialogUtil.showDeleteConversationDialog(this, new DialogInterface$OnClickListenerC14534(i));
    }
}
