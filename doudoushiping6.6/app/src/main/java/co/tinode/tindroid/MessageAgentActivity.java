package co.tinode.tindroid;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.Toolbar;
import android.util.Base64;
import android.view.ContextMenu;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.MessageAgentActivity;
import co.tinode.tindroid.presenter.MessageAgentPresenterImpl;
import co.tinode.tindroid.widgets.BottomDialog;
import co.tinode.tindroid.widgets.DialogUtil;
import co.tinode.tindroid.widgets.input.ChatViewAgent;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.JCPayTypeData;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.magicindicator.MagicIndicator;
import p477jc.magicindicator.ViewPagerHelper;
import p477jc.magicindicator.buildins.UIUtil;
import p477jc.magicindicator.buildins.commonnavigator.CommonNavigator;
import p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p477jc.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p477jc.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p477jc.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import p477jc.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import p477jc.mall.p487e.AbstractC18986c;
import p477jc.mall.p488f.AbstractC18997d;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class MessageAgentActivity extends JCCoreBasicActivity implements AbstractC18997d {

    /* renamed from: o */
    public static MessageAgentActivity f3720o;

    /* renamed from: b */
    public Toolbar f3722b;

    /* renamed from: c */
    public ViewPager f3723c;

    /* renamed from: d */
    public AbstractC18986c f3724d;

    /* renamed from: e */
    public AgentMessageChatFragment f3725e;

    /* renamed from: f */
    public TextView f3726f;

    /* renamed from: g */
    public ImageView f3727g;

    /* renamed from: h */
    public BottomDialog f3728h;

    /* renamed from: j */
    public BGAPhotoHelper f3730j;

    /* renamed from: k */
    public SkeletonScreen f3731k;

    /* renamed from: l */
    public LinearLayout f3732l;

    /* renamed from: m */
    public TextView f3733m;

    /* renamed from: a */
    public int f3721a = 9;

    /* renamed from: i */
    public boolean f3729i = false;

    /* renamed from: n */
    public DialogUtil.PaywayListListener f3734n = new DialogUtil.PaywayListListener() { // from class: co.tinode.tindroid.MessageAgentActivity.10
        @Override // co.tinode.tindroid.widgets.DialogUtil.PaywayListListener
        public void onSelectListener(String str) {
            if (!NetUtil.isNetConnect()) {
                JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            } else {
                MessageAgentActivity.this.m68543a(str);
            }
        }
    };

    /* renamed from: co.tinode.tindroid.MessageAgentActivity$18 */
    /* loaded from: classes2.dex */
    public class RunnableC142918 implements Runnable {
        public RunnableC142918() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC18986c cVar;
            Topic topic;
            AgentMessageChatFragment agentMessageChatFragment = MessageAgentActivity.this.f3725e;
            MessageAgentActivity messageAgentActivity = (MessageAgentActivity) agentMessageChatFragment.getActivity();
            if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null && (topic = ((MessageAgentPresenterImpl) cVar).f3887d) != null) {
                Queue<Long> sendQueueSuccess = topic.getSendQueueSuccess();
                while (true) {
                    Long poll = sendQueueSuccess.poll();
                    if (poll != null) {
                        StoredMessage loadMessageById = MessageDb.loadMessageById(((MessageAgentPresenterImpl) messageAgentActivity.f3724d).f3887d, poll.longValue());
                        agentMessageChatFragment.m68603b(loadMessageById);
                        agentMessageChatFragment.m68605a(loadMessageById);
                    } else {
                        agentMessageChatFragment.m68608a();
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: co.tinode.tindroid.MessageAgentActivity$20 */
    /* loaded from: classes2.dex */
    public class RunnableC143320 implements Runnable {
        public final /* synthetic */ StoredMessage val$sm;

        public RunnableC143320(StoredMessage storedMessage) {
            this.val$sm = storedMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC18986c cVar;
            AgentMessageChatFragment agentMessageChatFragment = MessageAgentActivity.this.f3725e;
            StoredMessage storedMessage = this.val$sm;
            MessageAgentActivity messageAgentActivity = (MessageAgentActivity) agentMessageChatFragment.getActivity();
            if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null && ((MessageAgentPresenterImpl) cVar).f3887d != null) {
                agentMessageChatFragment.m68603b(storedMessage);
                agentMessageChatFragment.f3507a.addToStart(storedMessage, true);
                agentMessageChatFragment.m68608a();
                agentMessageChatFragment.m68605a(storedMessage);
            }
        }
    }

    /* renamed from: co.tinode.tindroid.MessageAgentActivity$23 */
    /* loaded from: classes2.dex */
    public class RunnableC143623 implements Runnable {
        public RunnableC143623() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AgentMessageChatFragment agentMessageChatFragment = MessageAgentActivity.this.f3725e;
            if (agentMessageChatFragment != null) {
                agentMessageChatFragment.f3508b.getChatInputView().setReplyMessage(null);
            }
        }
    }

    /* renamed from: co.tinode.tindroid.MessageAgentActivity$25 */
    /* loaded from: classes2.dex */
    public class RunnableC143825 implements Runnable {
        public RunnableC143825() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MsgListAdapter msgListAdapter = MessageAgentActivity.this.f3725e.f3507a;
            if (msgListAdapter != null) {
                msgListAdapter.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: co.tinode.tindroid.MessageAgentActivity$6 */
    /* loaded from: classes2.dex */
    public class RunnableC14426 implements Runnable {
        public RunnableC14426() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MessageAgentActivity.this.f3725e.m68604b();
        }
    }

    /* renamed from: co.tinode.tindroid.MessageAgentActivity$8 */
    /* loaded from: classes2.dex */
    public class DialogInterface$OnClickListenerC14448 implements DialogInterface.OnClickListener {
        public DialogInterface$OnClickListenerC14448() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    /* loaded from: classes2.dex */
    public class SectionsPagerAdapter extends FragmentPagerAdapter {
        public final Context mContext;

        public SectionsPagerAdapter(Context context, FragmentManager fragmentManager) {
            super(fragmentManager);
            this.mContext = context;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return 1;
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return MessageAgentActivity.this.f3725e;
        }
    }

    /* renamed from: a */
    public void m68548a() {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.3
            @Override // java.lang.Runnable
            public void run() {
                Topic topic = ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).f3887d;
                if (topic != null) {
                    String userNickname = Cache.getTinode().getUserNickname(topic.getName());
                    TextView textView = MessageAgentActivity.this.f3726f;
                    textView.setText("" + userNickname);
                    MessageAgentActivity.this.f3727g.setBackgroundResource(Cache.getTinode().isTopicOnline(topic.getName()) ? C1528R.C1530drawable.ui_shape_icon_online : C1528R.C1530drawable.ui_shape_icon_offline);
                }
            }
        });
    }

    /* renamed from: a */
    public void m68547a(int i) {
        MsgListAdapter msgListAdapter;
        AgentMessageChatFragment agentMessageChatFragment = this.f3725e;
        if (agentMessageChatFragment != null && (msgListAdapter = agentMessageChatFragment.f3507a) != null) {
            List messageList = msgListAdapter.getMessageList();
            if (agentMessageChatFragment.f3507a != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= messageList.size()) {
                        i2 = -1;
                        break;
                    }
                    StoredMessage storedMessage = (StoredMessage) messageList.get(i2);
                    if (storedMessage.seq == i) {
                        storedMessage.setLight(true);
                        break;
                    }
                    i2++;
                }
                if (i2 != -1) {
                    agentMessageChatFragment.f3508b.getMessageListView().scrollToPosition(i2);
                    agentMessageChatFragment.f3507a.notifyItemChanged(i2);
                }
            }
        }
    }

    /* renamed from: a */
    public void m68546a(final long j) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.19
            @Override // java.lang.Runnable
            public void run() {
                AbstractC18986c cVar;
                Topic topic;
                AgentMessageChatFragment agentMessageChatFragment = MessageAgentActivity.this.f3725e;
                long j2 = j;
                MessageAgentActivity messageAgentActivity = (MessageAgentActivity) agentMessageChatFragment.getActivity();
                if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null && (topic = ((MessageAgentPresenterImpl) cVar).f3887d) != null) {
                    StoredMessage loadMessageById = MessageDb.loadMessageById(topic, j2);
                    agentMessageChatFragment.m68603b(loadMessageById);
                    agentMessageChatFragment.m68605a(loadMessageById);
                    agentMessageChatFragment.m68608a();
                }
            }
        });
    }

    /* renamed from: a */
    public void m68545a(Bundle bundle) {
        BGAPhotoPreviewActivity.IntentBuilder previewPhotosMulti;
        byte[] byteArray = bundle.getByteArray("image");
        if (byteArray != null) {
            previewPhotosMulti = new BGAPhotoPreviewActivity.IntentBuilder(this).saveImgDir(null);
            previewPhotosMulti.previewPhotosByte(byteArray);
        } else {
            String string = bundle.getString("ref");
            if (!JCCoreHttpInterface.isNull(string)) {
                ArrayList<Object> arrayList = new ArrayList<>();
                arrayList.add(string);
                previewPhotosMulti = new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList);
            } else {
                return;
            }
        }
        startActivity(previewPhotosMulti.build());
        this.f3729i = true;
    }

    /* renamed from: a */
    public void m68542a(final boolean z) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.4
            @Override // java.lang.Runnable
            public void run() {
                AgentMessageChatFragment agentMessageChatFragment = MessageAgentActivity.this.f3725e;
                agentMessageChatFragment.f3508b.getPtrLayout().setPullToRefresh(z);
            }
        });
    }

    /* renamed from: b */
    public void m68541b(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
            this.f3730j = bGAPhotoHelper;
            try {
                startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
            } catch (Exception unused) {
                BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
            }
        }
        this.f3729i = true;
    }

    /* renamed from: b */
    public void m68540b(final long j) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.22
            @Override // java.lang.Runnable
            public void run() {
                AbstractC18986c cVar;
                Topic topic;
                StoredMessage loadMessageById;
                AgentMessageChatFragment agentMessageChatFragment = MessageAgentActivity.this.f3725e;
                long j2 = j;
                MessageAgentActivity messageAgentActivity = (MessageAgentActivity) agentMessageChatFragment.getActivity();
                if (messageAgentActivity != null && !messageAgentActivity.isDestroyed() && (cVar = messageAgentActivity.f3724d) != null && (topic = ((MessageAgentPresenterImpl) cVar).f3887d) != null && (loadMessageById = MessageDb.loadMessageById(topic, j2)) != null) {
                    agentMessageChatFragment.m68603b(loadMessageById);
                    agentMessageChatFragment.f3507a.updateMessage(loadMessageById);
                }
            }
        });
    }

    /* renamed from: b */
    public void m68539b(final StoredMessage storedMessage) {
        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageAgentActivity.24
            /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0127 A[Catch: IOException -> 0x012f, all -> 0x01fa, Exception -> 0x01fc, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01fc, blocks: (B:20:0x0052, B:23:0x0069, B:24:0x006e, B:26:0x008c, B:27:0x00a5, B:28:0x00ab, B:30:0x00b4, B:32:0x00ba, B:33:0x00be, B:34:0x00c4, B:36:0x00cc, B:41:0x00d7, B:44:0x00e2, B:61:0x0107, B:62:0x0110, B:63:0x0113, B:70:0x0127, B:76:0x0135, B:78:0x013e, B:81:0x0154, B:83:0x015a, B:85:0x0170, B:90:0x017b, B:91:0x01b6, B:93:0x01bc, B:94:0x01c1, B:96:0x01f0, B:97:0x01f4), top: B:126:0x0052, outer: #7 }] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x013e A[Catch: all -> 0x01fa, Exception -> 0x01fc, TryCatch #2 {Exception -> 0x01fc, blocks: (B:20:0x0052, B:23:0x0069, B:24:0x006e, B:26:0x008c, B:27:0x00a5, B:28:0x00ab, B:30:0x00b4, B:32:0x00ba, B:33:0x00be, B:34:0x00c4, B:36:0x00cc, B:41:0x00d7, B:44:0x00e2, B:61:0x0107, B:62:0x0110, B:63:0x0113, B:70:0x0127, B:76:0x0135, B:78:0x013e, B:81:0x0154, B:83:0x015a, B:85:0x0170, B:90:0x017b, B:91:0x01b6, B:93:0x01bc, B:94:0x01c1, B:96:0x01f0, B:97:0x01f4), top: B:126:0x0052, outer: #7 }] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x0150  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0154 A[Catch: all -> 0x01fa, Exception -> 0x01fc, TryCatch #2 {Exception -> 0x01fc, blocks: (B:20:0x0052, B:23:0x0069, B:24:0x006e, B:26:0x008c, B:27:0x00a5, B:28:0x00ab, B:30:0x00b4, B:32:0x00ba, B:33:0x00be, B:34:0x00c4, B:36:0x00cc, B:41:0x00d7, B:44:0x00e2, B:61:0x0107, B:62:0x0110, B:63:0x0113, B:70:0x0127, B:76:0x0135, B:78:0x013e, B:81:0x0154, B:83:0x015a, B:85:0x0170, B:90:0x017b, B:91:0x01b6, B:93:0x01bc, B:94:0x01c1, B:96:0x01f0, B:97:0x01f4), top: B:126:0x0052, outer: #7 }] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x0170 A[Catch: all -> 0x01fa, Exception -> 0x01fc, TryCatch #2 {Exception -> 0x01fc, blocks: (B:20:0x0052, B:23:0x0069, B:24:0x006e, B:26:0x008c, B:27:0x00a5, B:28:0x00ab, B:30:0x00b4, B:32:0x00ba, B:33:0x00be, B:34:0x00c4, B:36:0x00cc, B:41:0x00d7, B:44:0x00e2, B:61:0x0107, B:62:0x0110, B:63:0x0113, B:70:0x0127, B:76:0x0135, B:78:0x013e, B:81:0x0154, B:83:0x015a, B:85:0x0170, B:90:0x017b, B:91:0x01b6, B:93:0x01bc, B:94:0x01c1, B:96:0x01f0, B:97:0x01f4), top: B:126:0x0052, outer: #7 }] */
            /* JADX WARN: Removed duplicated region for block: B:90:0x017b A[Catch: all -> 0x01fa, Exception -> 0x01fc, TryCatch #2 {Exception -> 0x01fc, blocks: (B:20:0x0052, B:23:0x0069, B:24:0x006e, B:26:0x008c, B:27:0x00a5, B:28:0x00ab, B:30:0x00b4, B:32:0x00ba, B:33:0x00be, B:34:0x00c4, B:36:0x00cc, B:41:0x00d7, B:44:0x00e2, B:61:0x0107, B:62:0x0110, B:63:0x0113, B:70:0x0127, B:76:0x0135, B:78:0x013e, B:81:0x0154, B:83:0x015a, B:85:0x0170, B:90:0x017b, B:91:0x01b6, B:93:0x01bc, B:94:0x01c1, B:96:0x01f0, B:97:0x01f4), top: B:126:0x0052, outer: #7 }] */
            /* JADX WARN: Removed duplicated region for block: B:97:0x01f4 A[Catch: all -> 0x01fa, Exception -> 0x01fc, TRY_LEAVE, TryCatch #2 {Exception -> 0x01fc, blocks: (B:20:0x0052, B:23:0x0069, B:24:0x006e, B:26:0x008c, B:27:0x00a5, B:28:0x00ab, B:30:0x00b4, B:32:0x00ba, B:33:0x00be, B:34:0x00c4, B:36:0x00cc, B:41:0x00d7, B:44:0x00e2, B:61:0x0107, B:62:0x0110, B:63:0x0113, B:70:0x0127, B:76:0x0135, B:78:0x013e, B:81:0x0154, B:83:0x015a, B:85:0x0170, B:90:0x017b, B:91:0x01b6, B:93:0x01bc, B:94:0x01c1, B:96:0x01f0, B:97:0x01f4), top: B:126:0x0052, outer: #7 }] */
            @Override // android.os.AsyncTask
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object doInBackground(java.lang.Object[] r21) {
                /*
                    Method dump skipped, instructions count: 618
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.MessageAgentActivity.AsyncTaskC143724.doInBackground(java.lang.Object[]):java.lang.Object");
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(Object obj) {
                List<AsyncTask> list;
                super.onPostExecute(obj);
                AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                if (cVar != null && (list = ((MessageAgentPresenterImpl) cVar).f3896m) != null) {
                    list.remove(this);
                }
            }

            @Override // android.os.AsyncTask
            public void onPreExecute() {
                super.onPreExecute();
                AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                if (cVar != null) {
                    ((MessageAgentPresenterImpl) cVar).m68508a(this);
                }
            }
        }.execute(new Object[0]);
    }

    /* renamed from: c */
    public void m68538c(int i) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).cameraFileDir(PathUtils.getPathFile()).maxChooseCount(i == 201 ? 1 : this.f3721a).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
        this.f3729i = true;
    }

    /* renamed from: d */
    public void m68537d(int i) {
        MsgListAdapter msgListAdapter = this.f3725e.f3507a;
        if (msgListAdapter != null) {
            ArrayList<Object> arrayList = new ArrayList<>();
            List messageList = msgListAdapter.getMessageList();
            int i2 = -1;
            boolean z = false;
            for (int i3 = 0; i3 < messageList.size(); i3++) {
                StoredMessage storedMessage = (StoredMessage) messageList.get(i3);
                SpanFormatter.getDraftyType(storedMessage);
                Drafty.Entity entityByTp = SpanFormatter.getEntityByTp(storedMessage, "IM");
                if (!(entityByTp == null || entityByTp.getData() == null)) {
                    String str = "" + entityByTp.getData().get("ref");
                    if (JCCoreHttpInterface.isNull(str)) {
                        arrayList.add(Base64.decode("" + entityByTp.getData().get("val"), 0));
                    } else {
                        if (!str.startsWith("file")) {
                            str = Cache.getTinode().getBaseUrlStr() + str;
                        }
                        arrayList.add(str);
                    }
                    if (!z) {
                        i2++;
                        if (storedMessage.seq == i) {
                            z = true;
                        }
                    }
                }
            }
            Collections.reverse(arrayList);
            startActivity(new BGAPhotoPreviewActivity.IntentBuilder(this).previewPhotosMulti(arrayList).currentPosition((i2 < 0 || i2 >= arrayList.size()) ? arrayList.size() - 1 : (arrayList.size() - 1) - i2).build());
        }
    }

    /* renamed from: e */
    public void m68536e(final int i) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.MessageAgentActivity.5
            @Override // java.lang.Runnable
            public void run() {
                SkeletonScreen skeletonScreen;
                int i2 = i;
                if (i2 == 0) {
                    LinearLayout linearLayout = MessageAgentActivity.this.f3732l;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    skeletonScreen = MessageAgentActivity.this.f3731k;
                    if (skeletonScreen == null) {
                        return;
                    }
                } else if (i2 == 1) {
                    MessageAgentActivity messageAgentActivity = MessageAgentActivity.this;
                    SkeletonScreen skeletonScreen2 = messageAgentActivity.f3731k;
                    if (skeletonScreen2 == null) {
                        messageAgentActivity.f3731k = Skeleton.bind(messageAgentActivity.findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton_message).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen2.show();
                    }
                    LinearLayout linearLayout2 = MessageAgentActivity.this.f3732l;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                        return;
                    }
                    return;
                } else if (i2 == 2) {
                    LinearLayout linearLayout3 = MessageAgentActivity.this.f3732l;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(0);
                    }
                    skeletonScreen = MessageAgentActivity.this.f3731k;
                    if (skeletonScreen == null) {
                        return;
                    }
                } else {
                    return;
                }
                skeletonScreen.hide();
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        hideSoftInput();
        super.finish();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(final int i, int i2, Intent intent) {
        final long j;
        final ArrayList<String> arrayList;
        if (i2 == -1) {
            if (i == 101) {
                boolean booleanExtra = intent == null ? false : intent.getBooleanExtra("issource", false);
                ArrayList<String> selectedPhotos = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                if (selectedPhotos.size() >= 1) {
                    if (!NetUtil.isNetConnect()) {
                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                        return;
                    }
                    Iterator<String> it2 = selectedPhotos.iterator();
                    while (it2.hasNext()) {
                        final String next = it2.next();
                        if (booleanExtra) {
                            ChatViewAgent chatViewAgent = this.f3725e.f3508b;
                            final StoredMessage replyMessage = chatViewAgent.getChatInputView().getReplyMessage();
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageAgentActivity.12
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).m68505a(next, replyMessage);
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null && (list = ((MessageAgentPresenterImpl) cVar).f3896m) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null) {
                                        ((MessageAgentPresenterImpl) cVar).m68508a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                            chatViewAgent.getChatInputView().setReplyMessage(null);
                        } else {
                            ChatViewAgent chatViewAgent2 = this.f3725e.f3508b;
                            final StoredMessage replyMessage2 = chatViewAgent2.getChatInputView().getReplyMessage();
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageAgentActivity.13
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).m68511a(i, next, 1, 3, replyMessage2);
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null && (list = ((MessageAgentPresenterImpl) cVar).f3896m) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null) {
                                        ((MessageAgentPresenterImpl) cVar).m68508a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                            if (replyMessage2 != null) {
                                chatViewAgent2.getChatInputView().setReplyMessage(null);
                            }
                        }
                        try {
                            Thread.sleep(200L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    return;
                }
            } else if (i == 103) {
                boolean booleanExtra2 = intent == null ? false : intent.getBooleanExtra("issource", false);
                ArrayList arrayList2 = new ArrayList(Arrays.asList(this.f3730j.getCameraFilePath()));
                if (arrayList2.size() >= 1) {
                    if (!NetUtil.isNetConnect()) {
                        JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                        return;
                    }
                    final String str = (String) arrayList2.get(0);
                    if (booleanExtra2) {
                        ChatViewAgent chatViewAgent3 = this.f3725e.f3508b;
                        final StoredMessage replyMessage3 = chatViewAgent3.getChatInputView().getReplyMessage();
                        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageAgentActivity.14
                            @Override // android.os.AsyncTask
                            public Object doInBackground(Object[] objArr) {
                                ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).m68505a(str, replyMessage3);
                                return null;
                            }

                            @Override // android.os.AsyncTask
                            public void onPostExecute(Object obj) {
                                List<AsyncTask> list;
                                super.onPostExecute(obj);
                                AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                if (cVar != null && (list = ((MessageAgentPresenterImpl) cVar).f3896m) != null) {
                                    list.remove(this);
                                }
                            }

                            @Override // android.os.AsyncTask
                            public void onPreExecute() {
                                super.onPreExecute();
                                AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                if (cVar != null) {
                                    ((MessageAgentPresenterImpl) cVar).m68508a(this);
                                }
                            }
                        }.execute(new Object[0]);
                        chatViewAgent3.getChatInputView().setReplyMessage(null);
                    } else {
                        ChatViewAgent chatViewAgent4 = this.f3725e.f3508b;
                        final StoredMessage replyMessage4 = chatViewAgent4.getChatInputView().getReplyMessage();
                        new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageAgentActivity.15
                            @Override // android.os.AsyncTask
                            public Object doInBackground(Object[] objArr) {
                                ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).m68511a(i, str, 1, 3, replyMessage4);
                                return null;
                            }

                            @Override // android.os.AsyncTask
                            public void onPostExecute(Object obj) {
                                List<AsyncTask> list;
                                super.onPostExecute(obj);
                                AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                if (cVar != null && (list = ((MessageAgentPresenterImpl) cVar).f3896m) != null) {
                                    list.remove(this);
                                }
                            }

                            @Override // android.os.AsyncTask
                            public void onPreExecute() {
                                super.onPreExecute();
                                AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                if (cVar != null) {
                                    ((MessageAgentPresenterImpl) cVar).m68508a(this);
                                }
                            }
                        }.execute(new Object[0]);
                        if (replyMessage4 != null) {
                            chatViewAgent4.getChatInputView().setReplyMessage(null);
                        }
                    }
                } else {
                    return;
                }
            } else if (i == 201) {
                boolean booleanExtra3 = intent == null ? false : intent.getBooleanExtra("issource", false);
                arrayList = BGAPhotoPickerActivity.getSelectedPhotos(intent);
                if (arrayList.size() >= 1) {
                    Map<String, Object> map = ((MessageAgentPresenterImpl) this.f3724d).f3889f;
                    if (map == null || !map.containsKey("msgId")) {
                        j = -1;
                    } else {
                        j = Long.parseLong("" + map.get("msgId"));
                    }
                    if (j >= 1) {
                        if (!NetUtil.isNetConnect()) {
                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                            return;
                        }
                        if (booleanExtra3) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageAgentActivity.16
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).m68510a(j, (String) arrayList.get(0));
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null && (list = ((MessageAgentPresenterImpl) cVar).f3896m) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null) {
                                        ((MessageAgentPresenterImpl) cVar).m68508a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                        }
                        ((MessageAgentPresenterImpl) this.f3724d).m68509a(j, arrayList.get(0), 1, 3);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (i == 202) {
                boolean booleanExtra4 = intent == null ? false : intent.getBooleanExtra("issource", false);
                arrayList = new ArrayList<>(Arrays.asList(this.f3730j.getCameraFilePath()));
                if (arrayList.size() >= 1) {
                    Map<String, Object> map2 = ((MessageAgentPresenterImpl) this.f3724d).f3889f;
                    if (map2 == null || !map2.containsKey("msgId")) {
                        j = -1;
                    } else {
                        j = Long.parseLong("" + map2.get("msgId"));
                    }
                    if (j >= 1) {
                        if (!NetUtil.isNetConnect()) {
                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                            return;
                        }
                        if (booleanExtra4) {
                            new AsyncTask<Object, Object, Object>() { // from class: co.tinode.tindroid.MessageAgentActivity.17
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).m68510a(j, (String) arrayList.get(0));
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    List<AsyncTask> list;
                                    super.onPostExecute(obj);
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null && (list = ((MessageAgentPresenterImpl) cVar).f3896m) != null) {
                                        list.remove(this);
                                    }
                                }

                                @Override // android.os.AsyncTask
                                public void onPreExecute() {
                                    super.onPreExecute();
                                    AbstractC18986c cVar = MessageAgentActivity.this.f3724d;
                                    if (cVar != null) {
                                        ((MessageAgentPresenterImpl) cVar).m68508a(this);
                                    }
                                }
                            }.execute(new Object[0]);
                        }
                        ((MessageAgentPresenterImpl) this.f3724d).m68509a(j, arrayList.get(0), 1, 3);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_message_agent);
        f3720o = this;
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3722b = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        LinearLayout linearLayout = (LinearLayout) findViewById(C1528R.C1531id.jccore_layout_error);
        this.f3732l = linearLayout;
        linearLayout.setVisibility(8);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3733m = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MessageAgentActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((MessageAgentPresenterImpl) MessageAgentActivity.this.f3724d).m68503c();
            }
        });
        this.f3726f = (TextView) findViewById(C1528R.C1531id.tv_agentNickname);
        this.f3727g = (ImageView) findViewById(C1528R.C1531id.iv_online_status);
        String stringExtra = getIntent().getStringExtra("topic");
        AgentMessageChatFragment agentMessageChatFragment = new AgentMessageChatFragment();
        agentMessageChatFragment.setArguments(new Bundle());
        this.f3725e = agentMessageChatFragment;
        this.f3724d = new MessageAgentPresenterImpl(this, this, stringExtra);
        SectionsPagerAdapter sectionsPagerAdapter = new SectionsPagerAdapter(this, getSupportFragmentManager());
        ViewPager viewPager = (ViewPager) findViewById(C1528R.C1531id.view_pager);
        this.f3723c = viewPager;
        viewPager.setAdapter(sectionsPagerAdapter);
        MagicIndicator magicIndicator = (MagicIndicator) findViewById(C1528R.C1531id.tabs);
        CommonNavigator commonNavigator = new CommonNavigator(this);
        commonNavigator.setAdapter(new CommonNavigatorAdapter() { // from class: co.tinode.tindroid.MessageAgentActivity.2
            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                return 1;
            }

            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
                linePagerIndicator.setMode(2);
                linePagerIndicator.setLineWidth(UIUtil.dip2px(context, 140.0d));
                linePagerIndicator.setYOffset(UIUtil.dip2px(context, 2.0d));
                linePagerIndicator.setColors(Integer.valueOf(JCUITemplateUtil.getInstance().getThemeColor()));
                return linePagerIndicator;
            }

            @Override // p477jc.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerTitleView getTitleView(Context context, final int i) {
                ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
                colorTransitionPagerTitleView.setText("代理会话");
                colorTransitionPagerTitleView.setNormalColor(Color.parseColor("#999999"));
                colorTransitionPagerTitleView.setSelectedColor(JCUITemplateUtil.getInstance().getThemeColor());
                colorTransitionPagerTitleView.setWidth(JCUtil.getScreenWidth(MessageAgentActivity.this) / 2);
                colorTransitionPagerTitleView.setTextSize(16.0f);
                colorTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MessageAgentActivity.2.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        MessageAgentActivity.this.f3723c.setCurrentItem(i);
                    }
                });
                if (Build.VERSION.SDK_INT >= 21) {
                    colorTransitionPagerTitleView.setBackgroundResource(C1528R.C1530drawable.jccore_button_tab);
                }
                return colorTransitionPagerTitleView;
            }
        });
        magicIndicator.setNavigator(commonNavigator);
        commonNavigator.getTitleContainer();
        ViewPagerHelper.bind(magicIndicator, this.f3723c);
        ((MessageAgentPresenterImpl) this.f3724d).m68503c();
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC18986c cVar = this.f3724d;
        if (cVar != null) {
            List<AsyncTask> list = ((MessageAgentPresenterImpl) cVar).f3896m;
            if (list != null) {
                for (AsyncTask asyncTask : list) {
                    if (asyncTask != null) {
                        asyncTask.cancel(true);
                    }
                }
            }
            MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) this.f3724d;
            if (messageAgentPresenterImpl.f3887d != null && Cache.getTinode().isConnected() && Cache.getTinode().isAuthenticated()) {
                try {
                    if (messageAgentPresenterImpl.f3887d.isAttached()) {
                        messageAgentPresenterImpl.f3887d.leave();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f3729i) {
            this.f3729i = false;
            return;
        }
        MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) this.f3724d;
        Timer timer = messageAgentPresenterImpl.f3892i;
        if (timer != null) {
            timer.cancel();
            messageAgentPresenterImpl.f3892i = null;
        }
        messageAgentPresenterImpl.m68512a();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103 || i == 202) {
            if (iArr.length > 0 && iArr[0] == 0) {
                BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                this.f3730j = bGAPhotoHelper;
                try {
                    startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
                } catch (Exception unused) {
                    BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
                }
                this.f3729i = true;
                return;
            }
        } else if (i != 101 && i != 201) {
            return;
        } else {
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).cameraFileDir(PathUtils.getPathFile()).maxChooseCount(i == 201 ? 1 : this.f3721a).selectedPhotos(null).pauseOnScroll(false).build(), i);
                this.f3729i = true;
                return;
            }
        }
        JCCoreApplication.showJcToast("权限被拒绝");
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.f3729i) {
            final MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) this.f3724d;
            if (messageAgentPresenterImpl != null) {
                Cache.getTinode().setListener(messageAgentPresenterImpl.f3897n);
                if (messageAgentPresenterImpl.f3890g) {
                    messageAgentPresenterImpl.m68502d();
                }
                Timer timer = messageAgentPresenterImpl.f3892i;
                if (timer != null) {
                    timer.cancel();
                }
                Timer timer2 = new Timer();
                messageAgentPresenterImpl.f3892i = timer2;
                timer2.schedule(new TimerTask() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.8
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        MessageAgentPresenterImpl.this.m68512a();
                    }
                }, C6676a.f21793f, C6676a.f21793f);
                new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.9
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                }, 3000L);
                return;
            }
            throw null;
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    /* renamed from: a */
    public void m68544a(StoredMessage storedMessage) {
        HashMap hashMap = new HashMap();
        hashMap.put("msgId", Long.valueOf(storedMessage.f3951id));
        BottomDialog bottomDialog = new BottomDialog(this, 2, new BottomDialog.OnBottonItemClickListener() { // from class: co.tinode.tindroid.MessageAgentActivity.11
            @Override // co.tinode.tindroid.widgets.BottomDialog.OnBottonItemClickListener
            public void itemclick(BottomDialog.ITEM item, int i, Map<String, Object> map) {
                int i2;
                int i3;
                MessageAgentActivity messageAgentActivity = MessageAgentActivity.this;
                ((MessageAgentPresenterImpl) messageAgentActivity.f3724d).f3889f = map;
                if (i == 1) {
                    if (BottomDialog.ITEM.ITEM1 == item) {
                        i3 = 101;
                        messageAgentActivity.m68538c(i3);
                    } else if (BottomDialog.ITEM.ITEM2 == item) {
                        i2 = 103;
                        messageAgentActivity.m68541b(i2);
                    }
                } else if (i != 2) {
                } else {
                    if (BottomDialog.ITEM.ITEM1 == item) {
                        i3 = 201;
                        messageAgentActivity.m68538c(i3);
                    } else if (BottomDialog.ITEM.ITEM2 == item) {
                        i2 = 202;
                        messageAgentActivity.m68541b(i2);
                    }
                }
            }
        }, hashMap);
        this.f3728h = bottomDialog;
        bottomDialog.showDialog();
    }

    /* renamed from: a */
    public void m68543a(String str) {
        JCPayTypeData payTypeByPayWayName = JCUIInterface.getPayTypeByPayWayName(str);
        final MessageAgentPresenterImpl messageAgentPresenterImpl = (MessageAgentPresenterImpl) this.f3724d;
        Topic topic = messageAgentPresenterImpl.f3887d;
        if (topic == null || !topic.isAttached() || JCCoreHttpInterface.isNull(messageAgentPresenterImpl.f3887d.getFastId())) {
            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            return;
        }
        ((MessageAgentActivity) messageAgentPresenterImpl.f3886c).showWaitDialog();
        Drafty parseDrafty4JCPayWayListFast = JCUIInterface.getInstance().parseDrafty4JCPayWayListFast(payTypeByPayWayName.getName());
        parseDrafty4JCPayWayListFast.setFastId(messageAgentPresenterImpl.f3887d.getFastId());
        try {
            messageAgentPresenterImpl.f3887d.publish(parseDrafty4JCPayWayListFast, true).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: co.tinode.tindroid.presenter.MessageAgentPresenterImpl.2
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Map<String, Object> map;
                    MsgServerCtrl msgServerCtrl = serverMessage.ctrl;
                    if (!(msgServerCtrl == null || (map = msgServerCtrl.params) == null || !map.containsKey(TopicDb.COLUMN_NAME_SEQ))) {
                        Object obj = serverMessage.ctrl.params.get(TopicDb.COLUMN_NAME_SEQ);
                        if (obj instanceof Integer) {
                            Integer num = (Integer) obj;
                        }
                    }
                    MessageAgentActivity messageAgentActivity = (MessageAgentActivity) MessageAgentPresenterImpl.this.f3886c;
                    if (messageAgentActivity != null) {
                        messageAgentActivity.runOnUiThread(new MessageAgentActivity.RunnableC142918());
                        return null;
                    }
                    throw null;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        ((MessageAgentActivity) messageAgentPresenterImpl.f3886c).hideWwatDialog();
    }
}
