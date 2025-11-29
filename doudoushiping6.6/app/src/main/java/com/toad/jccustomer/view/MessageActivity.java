package com.toad.jccustomer.view;

import android.content.BroadcastReceiver;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.Toolbar;
import android.text.SpannableString;
import android.text.format.DateFormat;
import android.util.Base64;
import android.util.Log;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import co.tinode.tinodesdk.ACache;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PathUtils;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.basic.PopupList;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.model.DefaultUser;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredMessageContainer;
import co.tinode.tinodesdk.p041db.StoredTopic;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultMetaLineUpViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultMetaNoCustomerViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultMetaViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultProblemListViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultPushProblemViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultRecvIReplyImageSourceViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultRecvIReplyImageViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultRecvIReplyTextViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultRecvImageSourceViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultRecvImageViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultRecvTxtViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultSendImageSourceViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultSendImageViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultSendReplyImageSourceViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultSendReplyImageViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultSendReplyTextViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultSendTxtViewHolder;
import com.toad.jccustomer.holder.ViewHoldUtil$DefaultWelcomeViewHolder;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.view.MessageActivity;
import com.toad.jccustomer.widgets.BottomDialog;
import com.toad.jccustomer.widgets.JCCustomerDialog;
import com.toad.jccustomer.widgets.WorkOrderDetailDialog;
import com.toad.jccustomer.widgets.androidtagview.Utils;
import com.toad.jccustomer.widgets.input.ChatInputViewCustomer;
import com.toad.jccustomer.widgets.input.ChatViewCustomer;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import p477jc.chatinput.listener.OnCameraCallbackListener;
import p477jc.chatinput.listener.OnMenuClickListener;
import p477jc.chatinput.listener.RecordVoiceListener;
import p477jc.chatinput.model.FileItem;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p481c.AbstractC18838i;
import p477jc.customer.p482d.AbstractC18848f;
import p477jc.glide.Glide;
import p477jc.glide.RequestBuilder;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.request.RequestOptions;
import p477jc.glide.request.target.SimpleTarget;
import p477jc.glide.request.transition.Transition;
import p477jc.imui.commons.ImageLoader;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.commons.models.IUser;
import p477jc.imui.messages.CustomMsgConfig;
import p477jc.imui.messages.MsgListAdapter;
import p477jc.imui.messages.ViewHolderController;
import p477jc.imui.messages.ptr.PtrHandler;
import p477jc.imui.messages.ptr.PullToRefreshLayout;
import p477jc.imui.utils.SoftKeyBoardListener;
import p477jc.imui.view.RoundDateTextView;
import p477jc.photopicker.activity.BGAPhotoPickerActivity;
import p477jc.photopicker.activity.BGAPhotoPreviewActivity;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes5.dex */
public class MessageActivity extends JCCoreBasicActivity implements SensorEventListener, View.OnTouchListener, JCCustomerInterface.LoadCallBackListener, AbstractC18848f, MsgListAdapter.OnMsgLongClickListener {

    /* renamed from: B */
    public static final String f48815B = "com.toad.jccustomer.view.MessageActivity";

    /* renamed from: C */
    public static MessageActivity f48816C;

    /* renamed from: A */
    public ImageButton f48817A;

    /* renamed from: b */
    public TextView f48819b;

    /* renamed from: c */
    public TextView f48820c;

    /* renamed from: d */
    public ImageView f48821d;

    /* renamed from: e */
    public RoundDateTextView f48822e;

    /* renamed from: f */
    public BGAPhotoHelper f48823f;

    /* renamed from: g */
    public Toolbar f48824g;

    /* renamed from: h */
    public InputMethodManager f48825h;

    /* renamed from: i */
    public ChatViewCustomer f48826i;

    /* renamed from: j */
    public HeadsetDetectReceiver f48827j;

    /* renamed from: k */
    public MsgListAdapter f48828k;

    /* renamed from: l */
    public PowerManager f48829l;

    /* renamed from: m */
    public PowerManager.WakeLock f48830m;

    /* renamed from: n */
    public SensorManager f48831n;

    /* renamed from: o */
    public Sensor f48832o;

    /* renamed from: p */
    public RoundedImageView f48833p;

    /* renamed from: q */
    public LinearLayout f48834q;

    /* renamed from: r */
    public TextView f48835r;

    /* renamed from: s */
    public AbstractC18838i f48836s;

    /* renamed from: t */
    public int f48837t;

    /* renamed from: u */
    public WorkOrderDetailDialog f48838u;

    /* renamed from: w */
    public ClipboardManager f48840w;

    /* renamed from: x */
    public SkeletonScreen f48841x;

    /* renamed from: y */
    public View f48842y;

    /* renamed from: a */
    public int f48818a = 2;

    /* renamed from: v */
    public Map<String, String> f48839v = new HashMap();

    /* renamed from: z */
    public boolean f48843z = false;

    /* renamed from: com.toad.jccustomer.view.MessageActivity$22 */
    /* loaded from: classes5.dex */
    public class C1423622 implements BottomDialog.OnBottonItemClickListener {
        public C1423622() {
        }

        @Override // com.toad.jccustomer.widgets.BottomDialog.OnBottonItemClickListener
        public void itemclick(BottomDialog.ITEM item, int i, Map<String, Object> map) {
            if (i != 1) {
                return;
            }
            if (BottomDialog.ITEM.ITEM1 == item) {
                MessageActivity.this.m25302c(101);
            } else if (BottomDialog.ITEM.ITEM2 == item) {
                MessageActivity.this.m25306b(103);
            }
        }
    }

    /* renamed from: com.toad.jccustomer.view.MessageActivity$27 */
    /* loaded from: classes5.dex */
    public class RunnableC1424127 implements Runnable {
        public final /* synthetic */ int val$status;

        public RunnableC1424127(int i) {
            this.val$status = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoundDateTextView roundDateTextView;
            int parseColor;
            RoundDateTextView roundDateTextView2;
            String str;
            int i = this.val$status;
            if (i == 1) {
                MessageActivity.this.f48822e.setText("进行中");
                MessageActivity.this.f48822e.setTextColor(Color.parseColor("#22BB43"));
                roundDateTextView = MessageActivity.this.f48822e;
                parseColor = Color.parseColor("#DFEFE3");
            } else {
                if (i == 3) {
                    roundDateTextView2 = MessageActivity.this.f48822e;
                    str = "工单已完成";
                } else if (i == 4) {
                    roundDateTextView2 = MessageActivity.this.f48822e;
                    str = "工单已关闭";
                } else if (i == 6) {
                    MessageActivity.this.f48822e.setText("工单已取消");
                    MessageActivity.this.f48822e.setTextColor(Color.parseColor("#666666"));
                    roundDateTextView = MessageActivity.this.f48822e;
                    parseColor = Color.parseColor("#DDDDDD");
                } else {
                    MessageActivity.this.f48822e.setText("");
                    MessageActivity.this.f48822e.setVisibility(8);
                    return;
                }
                roundDateTextView2.setText(str);
                MessageActivity.this.f48822e.setTextColor(Color.parseColor("#666666"));
                MessageActivity.this.f48822e.setBgColor(Color.parseColor("#DDDDDD"));
                MessageActivity.this.f48822e.setVisibility(0);
                return;
            }
            roundDateTextView.setBgColor(parseColor);
        }
    }

    /* renamed from: com.toad.jccustomer.view.MessageActivity$32 */
    /* loaded from: classes5.dex */
    public class RunnableC1424832 implements Runnable {
        public RunnableC1424832() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MessageActivity messageActivity = MessageActivity.this;
            TextView textView = messageActivity.f48820c;
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) messageActivity.f48836s;
            OrderWorkBean orderWorkBean = messagePresenterImpl.f48671g;
            int i = 0;
            boolean z = true;
            if (orderWorkBean == null || (orderWorkBean.getType() != 2 ? !(messagePresenterImpl.f48671g.getStatus() == 1 || messagePresenterImpl.f48671g.getStatus() == 2) : messagePresenterImpl.f48671g.getStatus() != 1)) {
                z = false;
            }
            if (!z) {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    /* renamed from: com.toad.jccustomer.view.MessageActivity$40 */
    /* loaded from: classes5.dex */
    public class RunnableC1425940 implements Runnable {
        public final /* synthetic */ long val$msgId;

        public RunnableC1425940(long j) {
            this.val$msgId = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            Topic topic = ((MessagePresenterImpl) MessageActivity.this.f48836s).f48665a;
            if (topic != null) {
                StoredMessage loadMessageById = MessageDb.loadMessageById(topic, this.val$msgId);
                MessageActivity.this.m25304b(topic, loadMessageById);
                MessageActivity.this.m25311a(topic, loadMessageById);
                MessageActivity.this.f48828k.updateByMessage(loadMessageById);
                MessageActivity.this.m25294i();
            }
        }
    }

    /* renamed from: com.toad.jccustomer.view.MessageActivity$47 */
    /* loaded from: classes5.dex */
    public class RunnableC1426647 implements Runnable {
        public RunnableC1426647() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MessageActivity messageActivity = MessageActivity.this;
            OrderWorkBean orderWorkBean = ((MessagePresenterImpl) messageActivity.f48836s).f48671g;
            if (orderWorkBean != null) {
                WorkOrderDetailDialog workOrderDetailDialog = messageActivity.f48838u;
                if (workOrderDetailDialog != null) {
                    workOrderDetailDialog.hideDialog();
                }
                MessageActivity messageActivity2 = MessageActivity.this;
                messageActivity2.f48838u = new WorkOrderDetailDialog(messageActivity2, orderWorkBean);
                MessageActivity.this.f48838u.showDialog();
            }
        }
    }

    /* loaded from: classes5.dex */
    public class HeadsetDetectReceiver extends BroadcastReceiver {
        public HeadsetDetectReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.HEADSET_PLUG") && intent.hasExtra(TransferTable.f7661e)) {
                MessageActivity.this.f48828k.setAudioPlayByEarPhone(intent.getIntExtra(TransferTable.f7661e, 0));
            }
        }
    }

    /* renamed from: a */
    public static void m25309a(MessageActivity messageActivity) {
        messageActivity.f48826i.setMsgListHeight(false);
        new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.24
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.f48826i.getMessageListView().smoothScrollToPosition(0);
            }
        }, 200L);
    }

    /* renamed from: a */
    public void m25315a() {
        View currentFocus = getCurrentFocus();
        InputMethodManager inputMethodManager = this.f48825h;
        if (!(inputMethodManager == null || currentFocus == null)) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        super.finish();
    }

    /* renamed from: a */
    public void m25314a(int i) {
        MsgListAdapter msgListAdapter = this.f48828k;
        if (msgListAdapter != null) {
            List messageList = msgListAdapter.getMessageList();
            if (this.f48828k != null) {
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
                    this.f48826i.getMessageListView().scrollToPosition(i2);
                    this.f48828k.notifyItemChanged(i2);
                }
            }
        }
    }

    /* renamed from: a */
    public void m25313a(final int i, final int i2, final long j, final long j2) {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.28
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0094, code lost:
                if (r4 > 9) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x00c0, code lost:
                if (r4 > 9) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x00c2, code lost:
                r6 = "";
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
                r6 = "0";
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 416
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.MessageActivity.RunnableC1424228.run():void");
            }
        });
    }

    /* renamed from: a */
    public void m25312a(final long j) {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.12
            @Override // java.lang.Runnable
            public void run() {
                MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f48836s;
                Topic topic = messagePresenterImpl.f48665a;
                if (topic != null) {
                    StoredMessage loadMessageById = MessageDb.loadMessageById(messagePresenterImpl.f48665a, j);
                    MessageActivity.this.m25304b(topic, loadMessageById);
                    MessageActivity.this.m25310a(loadMessageById);
                }
            }
        });
    }

    /* renamed from: a */
    public void m25311a(Topic topic, StoredMessage storedMessage) {
        IMessage.MessageStatus messageStatus;
        int i = storedMessage.status;
        if (i <= 3) {
            if (topic.comtainsSendingKey(storedMessage.getId())) {
                messageStatus = IMessage.MessageStatus.SEND_GOING;
            } else {
                topic.comtainsSendingSuccessKey(storedMessage.getId());
                messageStatus = IMessage.MessageStatus.SEND_SUCCEED;
            }
        } else if (i == 8) {
            messageStatus = IMessage.MessageStatus.SEND_FAILED;
        } else if (topic.msgReadCount(storedMessage.seq) > 0) {
            messageStatus = IMessage.MessageStatus.SEND_READ;
        } else {
            topic.msgRecvCount(storedMessage.seq);
            messageStatus = IMessage.MessageStatus.SEND_SUCCEED;
        }
        storedMessage.setMessageStatus(messageStatus);
    }

    /* renamed from: a */
    public void m25308a(String str) {
        if (!NetUtil.isNetConnect()) {
            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            return;
        }
        Intent intent = new Intent(this, ProblemDetailActivity.class);
        intent.putExtra("id", str);
        startActivity(intent);
    }

    /* renamed from: b */
    public void m25307b() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.34
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.hideWwatDialog();
            }
        });
    }

    /* renamed from: b */
    public void m25306b(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE"}, i);
            return;
        }
        BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
        this.f48823f = bGAPhotoHelper;
        try {
            startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
        } catch (Exception unused) {
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    /* renamed from: b */
    public void m25305b(final long j) {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.13
            @Override // java.lang.Runnable
            public void run() {
                StoredMessage loadMessageById;
                MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f48836s;
                Topic topic = messagePresenterImpl.f48665a;
                if (topic != null && (loadMessageById = MessageDb.loadMessageById(messagePresenterImpl.f48665a, j)) != null) {
                    MessageActivity.this.m25304b(topic, loadMessageById);
                    MessageActivity.this.f48828k.updateMessage(loadMessageById);
                }
            }
        });
    }

    /* renamed from: b */
    public void m25304b(Topic topic, StoredMessage storedMessage) {
        String str;
        SpannableString spannableString;
        String str2;
        int i;
        int i2;
        int i3 = storedMessage.msgType;
        String str3 = "R.drawable.jccustomer_photo_left";
        if (i3 == 0) {
            Drafty.DraftyType draftyType = SpanFormatter.getDraftyType(storedMessage);
            if (draftyType == Drafty.DraftyType.SENT_TEXT) {
                storedMessage.setType(25);
            } else {
                if (draftyType == Drafty.DraftyType.SENT_IMAGE) {
                    i2 = 36;
                } else if (draftyType == Drafty.DraftyType.SENT_IMAGE_SOURCE) {
                    i2 = 38;
                } else if (draftyType == Drafty.DraftyType.RECV_TEXT) {
                    storedMessage.setType(26);
                } else if (draftyType == Drafty.DraftyType.RECV_IMAGE) {
                    i2 = 37;
                } else if (draftyType == Drafty.DraftyType.RECV_IMAGE_SOURCE) {
                    i2 = 39;
                } else if (draftyType == Drafty.DraftyType.SENT_REPLY_TEXT) {
                    storedMessage.setType(30);
                } else if (draftyType == Drafty.DraftyType.SENT_REPLY_IMAGE) {
                    storedMessage.setType(31);
                } else if (draftyType == Drafty.DraftyType.SENT_REPLY_IMAGE_SOURCE) {
                    i2 = 32;
                } else if (draftyType == Drafty.DraftyType.RECV_REPLY_TEXT) {
                    i2 = 33;
                } else if (draftyType == Drafty.DraftyType.RECV_REPLY_IMAGE) {
                    i2 = 34;
                } else if (draftyType == Drafty.DraftyType.RECV_REPLY_IMAGE_SOURCE) {
                    i2 = 35;
                }
                storedMessage.setType(i2);
            }
            if (storedMessage.isMine()) {
                storedMessage.setUserInfo(new DefaultUser("", "", JCCoreHttpInterface.isNull(JCCoreInterface.getInstance().getJcCoreUserData().getLogo()) ? "R.drawable.jccustomer_photo_right" : JCCoreInterface.getInstance().getJcCoreUserData().getLogo()));
                return;
            }
            String asString = ACache.get(this).getAsString(storedMessage.getFromEnd());
            if (!JCCoreHttpInterface.isNull(asString)) {
                str3 = asString;
            }
            storedMessage.setUserInfo(new DefaultUser("", "", str3));
            if (JCCoreHttpInterface.isNull(asString)) {
                str = storedMessage.getFromEnd();
                if (this.f48839v == null) {
                    this.f48839v = new HashMap();
                }
            } else {
                return;
            }
        } else {
            if (i3 == 9) {
                storedMessage.setType(18);
                String str4 = "" + storedMessage.getJsonString(C16398a.f51310e);
                spannableString = new SpannableString(str4);
                if (str4.contains("：")) {
                    JCCustomerInterface.getInstance().richTextSub(spannableString, str4, str4.substring(str4.indexOf("：") + 1), Color.parseColor("#151515"));
                }
            } else {
                if (i3 == 20) {
                    i = 15;
                } else if (i3 == 21) {
                    storedMessage.setTypeBuildIn(IMessage.MessageType.EVENT.ordinal());
                    storedMessage.setText("隐藏");
                    return;
                } else if (i3 == 22) {
                    i = 16;
                } else if (i3 == 23) {
                    i = 19;
                } else if (i3 == 30) {
                    storedMessage.setType(20);
                    return;
                } else if (i3 == 24) {
                    storedMessage.setType(18);
                    JCCoreHttpInterface.isNull("已与客服断开连接");
                    SpannableString spannableString2 = new SpannableString("已与客服断开连接");
                    JCCustomerInterface.getInstance().richTextSub(spannableString2, "已与客服断开连接", "工单已完成", Color.parseColor("#22BB43"));
                    storedMessage.setSpannableString(spannableString2);
                    return;
                } else if (i3 == 25 || i3 == 27) {
                    storedMessage.setType(18);
                    String str5 = "已为您接入客服：" + storedMessage.getJsonString("customerNickname");
                    spannableString = new SpannableString(str5);
                    if (str5.contains("：")) {
                        JCCustomerInterface.getInstance().richTextSub(spannableString, str5, str5.substring(str5.indexOf("：") + 1), Color.parseColor("#FFAC48"));
                    }
                } else if (i3 == 26) {
                    storedMessage.setType(18);
                    SpannableString spannableString3 = new SpannableString("问题已记录，您可在“工单记录”中关注后续反馈");
                    JCCustomerInterface.getInstance().richTextSub(spannableString3, "问题已记录，您可在“工单记录”中关注后续反馈", "工单记录", Color.parseColor("#151515"));
                    storedMessage.setSpannableString(spannableString3);
                    return;
                } else if (i3 == 28) {
                    String jsonString = storedMessage.getJsonString("name");
                    storedMessage.getJsonString("id");
                    storedMessage.setType(17);
                    storedMessage.setText(jsonString);
                    String asString2 = ACache.get(this).getAsString(storedMessage.getFromEnd());
                    if (!JCCoreHttpInterface.isNull(asString2)) {
                        str3 = asString2;
                    }
                    storedMessage.setUserInfo(new DefaultUser("", "", str3));
                    if (JCCoreHttpInterface.isNull(asString2)) {
                        str = storedMessage.getFromEnd();
                        if (this.f48839v == null) {
                            this.f48839v = new HashMap();
                        }
                    } else {
                        return;
                    }
                } else if (i3 == 29) {
                    storedMessage.setType(18);
                    String jsonString2 = storedMessage.getJsonString("reason");
                    String str6 = "工单已关闭，原因：" + jsonString2;
                    SpannableString spannableString4 = new SpannableString(str6);
                    JCCustomerInterface.getInstance().richTextSub(spannableString4, str6, jsonString2, Color.parseColor("#FFAC48"));
                    storedMessage.setSpannableString(spannableString4);
                    return;
                } else {
                    if (i3 == -100) {
                        storedMessage.setTypeBuildIn(IMessage.MessageType.EVENT.ordinal());
                        str2 = JCUtil.getAutoTime(storedMessage.f3987ts);
                    } else if (i3 == 31) {
                        storedMessage.setType(18);
                        str2 = "" + storedMessage.getJsonString(C16398a.f51310e);
                    } else {
                        storedMessage.setTypeBuildIn(IMessage.MessageType.EVENT.ordinal());
                        str2 = "当前版本不兼容,请联系客服升级最新版本";
                    }
                    storedMessage.setText(str2);
                    return;
                }
                storedMessage.setType(i);
                return;
            }
            storedMessage.setSpannableString(spannableString);
            return;
        }
        this.f48839v.put(str, "");
    }

    /* renamed from: c */
    public void m25303c() {
        this.f48826i.getPtrLayout().refreshComplete();
    }

    /* renamed from: c */
    public void m25302c(int i) {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, i);
        } else {
            startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f48818a).selectedPhotos(null).pauseOnScroll(false).build(), i);
        }
    }

    /* renamed from: d */
    public void m25301d() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.31
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.f48826i.initModel(ChatInputViewCustomer.ChatInputModel.MODELA);
                MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f48836s;
                OrderWorkBean orderWorkBean = messagePresenterImpl.f48671g;
                if (orderWorkBean != null && (orderWorkBean.getType() != 2 ? messagePresenterImpl.f48671g.getStatus() == 1 || messagePresenterImpl.f48671g.getStatus() == 2 : messagePresenterImpl.f48671g.getStatus() == 1 || messagePresenterImpl.f48671g.getStatus() == 2)) {
                    MessageActivity.this.f48826i.getChatInputView().setLock(false);
                    MessageActivity.this.f48826i.getChatInputView().getInputView().setText("");
                    MessageActivity.this.f48826i.getChatInputView().getInputView().setHint("请输入文字");
                    return;
                }
                MessageActivity.this.f48826i.getChatInputView().setLock(true);
                MessageActivity.this.f48826i.getChatInputView().getInputView().setText("");
                MessageActivity.this.f48826i.getChatInputView().getInputView().setHint("已锁定  工单已完结");
            }
        });
    }

    /* renamed from: d */
    public void m25300d(int i) {
        ArrayList<Object> arrayList = new ArrayList<>();
        List messageList = this.f48828k.getMessageList();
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

    /* renamed from: e */
    public void m25299e() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.29
            @Override // java.lang.Runnable
            public void run() {
                int i;
                RequestOptions requestOptions;
                RequestBuilder<Drawable> requestBuilder;
                OrderWorkBean orderWorkBean = ((MessagePresenterImpl) MessageActivity.this.f48836s).f48671g;
                if (orderWorkBean != null) {
                    if (orderWorkBean.getSolveWay() == 1) {
                        String userNickname = Cache.getTinode().getUserNickname(Tinode.TOPIC_USR_PREFIX + orderWorkBean.getAssistantIdEncode());
                        TextView textView = MessageActivity.this.f48819b;
                        if (JCCoreHttpInterface.isNull(userNickname)) {
                            userNickname = "智能助手";
                        }
                        textView.setText(userNickname);
                        requestBuilder = Glide.with((FragmentActivity) MessageActivity.this).load(orderWorkBean.getAssistantLogo());
                        requestOptions = new RequestOptions().placeholder(C14030R.C14032drawable.jccustomer_photo_ai);
                        i = C14030R.C14032drawable.jccustomer_photo_ai;
                    } else {
                        String userNickname2 = Cache.getTinode().getUserNickname(Tinode.TOPIC_USR_PREFIX + orderWorkBean.getCstServiceTinodeIdEncode());
                        TextView textView2 = MessageActivity.this.f48819b;
                        if (JCCoreHttpInterface.isNull(userNickname2)) {
                            userNickname2 = "" + orderWorkBean.getCstServiceNickname();
                        }
                        textView2.setText(userNickname2);
                        requestBuilder = Glide.with((FragmentActivity) MessageActivity.this).load(orderWorkBean.getCstServiceLogo());
                        requestOptions = new RequestOptions().placeholder(C14030R.C14032drawable.jccustomer_photo_left);
                        i = C14030R.C14032drawable.jccustomer_photo_left;
                    }
                    requestBuilder.apply(requestOptions.error(i)).into(MessageActivity.this.f48833p);
                }
            }
        });
    }

    /* renamed from: e */
    public void m25298e(final int i) {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.39
            @Override // java.lang.Runnable
            public void run() {
                LinearLayout linearLayout;
                int i2 = i;
                if (i2 == 0) {
                    SkeletonScreen skeletonScreen = MessageActivity.this.f48841x;
                    if (skeletonScreen != null) {
                        skeletonScreen.hide();
                    }
                    linearLayout = MessageActivity.this.f48834q;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 1) {
                    MessageActivity messageActivity = MessageActivity.this;
                    SkeletonScreen skeletonScreen2 = messageActivity.f48841x;
                    if (skeletonScreen2 == null) {
                        messageActivity.f48841x = Skeleton.bind(messageActivity.f48842y).load(C14030R.C14034layout.jccustomer_activity_view_skeleton_message).duration(1800).color(C14030R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen2.show();
                    }
                    linearLayout = MessageActivity.this.f48834q;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    LinearLayout linearLayout2 = MessageActivity.this.f48834q;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    SkeletonScreen skeletonScreen3 = MessageActivity.this.f48841x;
                    if (skeletonScreen3 != null) {
                        skeletonScreen3.hide();
                        return;
                    }
                    return;
                } else {
                    return;
                }
                linearLayout.setVisibility(8);
            }
        });
    }

    /* renamed from: f */
    public void m25297f() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.37
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.f48828k.notifyDataSetChanged();
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        if (!((MessagePresenterImpl) this.f48836s).m25349g()) {
            m25315a();
        } else if (this.f48843z) {
            ((MessagePresenterImpl) this.f48836s).m25344l();
        } else {
            JCCustomerDialog.showCancleWaitDialog(this, new DialogInterface.OnClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.25
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ((MessagePresenterImpl) MessageActivity.this.f48836s).m25344l();
                }
            });
        }
    }

    /* renamed from: g */
    public void m25296g() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.30
            @Override // java.lang.Runnable
            public void run() {
                OrderWorkBean orderWorkBean = ((MessagePresenterImpl) MessageActivity.this.f48836s).f48671g;
                if (orderWorkBean != null) {
                    if (orderWorkBean.getSolveWay() == 1) {
                        MessageActivity.this.f48821d.setVisibility(8);
                        return;
                    }
                    boolean z = false;
                    MessageActivity.this.f48821d.setVisibility(0);
                    MessageActivity messageActivity = MessageActivity.this;
                    ImageView imageView = messageActivity.f48821d;
                    MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) messageActivity.f48836s;
                    if (messagePresenterImpl.f48665a != null) {
                        z = Cache.getTinode().isTopicOnline(messagePresenterImpl.f48665a.getName());
                    }
                    imageView.setBackgroundResource(z ? C14030R.C14032drawable.jccustomer_shape_icon_online : C14030R.C14032drawable.jccustomer_shape_icon_offline);
                }
            }
        });
    }

    /* renamed from: h */
    public void m25295h() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.33
            @Override // java.lang.Runnable
            public void run() {
                MessageActivity.this.showWaitDialog();
            }
        });
    }

    /* renamed from: i */
    public void m25294i() {
        Map<String, String> map = this.f48839v;
        if (map != null && map.size() > 0) {
            JCCustomerInterface.getInstance().requestUserLogos(this.f48839v, this);
        }
    }

    @Override // com.toad.jccustomer.JCCustomerInterface.LoadCallBackListener
    public void loadedCallBack() {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.23
            @Override // java.lang.Runnable
            public void run() {
                Map<String, String> map = MessageActivity.this.f48839v;
                if (map != null) {
                    map.clear();
                }
                MessageActivity messageActivity = MessageActivity.this;
                for (StoredMessage storedMessage : messageActivity.f48828k.getMessageList()) {
                    if ((!storedMessage.isMine() && storedMessage.msgType == 0) || storedMessage.msgType == 28) {
                        String asString = ACache.get(messageActivity).getAsString(storedMessage.getFromEnd());
                        if (!JCCoreHttpInterface.isNull(asString)) {
                            IUser fromUser = storedMessage.getFromUser();
                            if (fromUser == null) {
                                new DefaultUser("", "", asString);
                            } else {
                                fromUser.setAvatar(asString);
                            }
                        }
                    }
                }
                messageActivity.f48828k.notifyDataSetChanged();
            }
        });
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
        if (r0 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
        if (r3 != null) goto L40;
     */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(final int r9, int r10, android.content.Intent r11) {
        /*
            r8 = this;
            r0 = -1
            if (r10 != r0) goto Led
            r0 = 101(0x65, float:1.42E-43)
            java.lang.String r1 = "操作失败，网络或服务器异常"
            java.lang.String r2 = "issource"
            r3 = 1
            r4 = 0
            r5 = 0
            if (r9 == r0) goto L7e
            r0 = 103(0x67, float:1.44E-43)
            if (r9 == r0) goto L14
            goto Led
        L14:
            if (r11 != 0) goto L18
            r0 = 0
            goto L1c
        L18:
            boolean r0 = r11.getBooleanExtra(r2, r5)
        L1c:
            java.util.ArrayList r2 = new java.util.ArrayList
            java.lang.String[] r6 = new java.lang.String[r3]
            jc.photopicker.util.BGAPhotoHelper r7 = r8.f48823f
            java.lang.String r7 = r7.getCameraFilePath()
            r6[r5] = r7
            java.util.List r6 = java.util.Arrays.asList(r6)
            r2.<init>(r6)
            int r6 = r2.size()
            if (r6 >= r3) goto L36
            return
        L36:
            boolean r3 = co.tinode.tinodesdk.basic.network.NetUtil.isNetConnect()
            if (r3 != 0) goto L40
            co.tinode.tinodesdk.JCCoreApplication.showJcToast(r1)
            return
        L40:
            java.lang.Object r1 = r2.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            if (r0 == 0) goto L67
            com.toad.jccustomer.widgets.input.ChatViewCustomer r0 = r8.f48826i
            com.toad.jccustomer.widgets.input.ChatInputViewCustomer r0 = r0.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r0 = r0.getReplyMessage()
            com.toad.jccustomer.view.MessageActivity$43 r2 = new com.toad.jccustomer.view.MessageActivity$43
            r2.<init>()
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r2.execute(r0)
        L5c:
            com.toad.jccustomer.widgets.input.ChatViewCustomer r0 = r8.f48826i
            com.toad.jccustomer.widgets.input.ChatInputViewCustomer r0 = r0.getChatInputView()
            r0.setReplyMessage(r4)
            goto Led
        L67:
            com.toad.jccustomer.widgets.input.ChatViewCustomer r0 = r8.f48826i
            com.toad.jccustomer.widgets.input.ChatInputViewCustomer r0 = r0.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r0 = r0.getReplyMessage()
            com.toad.jccustomer.view.MessageActivity$44 r2 = new com.toad.jccustomer.view.MessageActivity$44
            r2.<init>()
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r2.execute(r1)
            if (r0 == 0) goto Led
            goto L5c
        L7e:
            if (r11 != 0) goto L82
            r0 = 0
            goto L86
        L82:
            boolean r0 = r11.getBooleanExtra(r2, r5)
        L86:
            java.util.ArrayList r2 = p477jc.photopicker.activity.BGAPhotoPickerActivity.getSelectedPhotos(r11)
            int r6 = r2.size()
            if (r6 >= r3) goto L91
            return
        L91:
            boolean r3 = co.tinode.tinodesdk.basic.network.NetUtil.isNetConnect()
            if (r3 != 0) goto L9b
            co.tinode.tinodesdk.JCCoreApplication.showJcToast(r1)
            return
        L9b:
            java.util.Iterator r1 = r2.iterator()
        L9f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Led
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r0 == 0) goto Lcb
            com.toad.jccustomer.widgets.input.ChatViewCustomer r3 = r8.f48826i
            com.toad.jccustomer.widgets.input.ChatInputViewCustomer r3 = r3.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r3 = r3.getReplyMessage()
            com.toad.jccustomer.view.MessageActivity$41 r6 = new com.toad.jccustomer.view.MessageActivity$41
            r6.<init>()
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r6.execute(r2)
        Lc1:
            com.toad.jccustomer.widgets.input.ChatViewCustomer r2 = r8.f48826i
            com.toad.jccustomer.widgets.input.ChatInputViewCustomer r2 = r2.getChatInputView()
            r2.setReplyMessage(r4)
            goto Le2
        Lcb:
            com.toad.jccustomer.widgets.input.ChatViewCustomer r3 = r8.f48826i
            com.toad.jccustomer.widgets.input.ChatInputViewCustomer r3 = r3.getChatInputView()
            co.tinode.tinodesdk.db.StoredMessage r3 = r3.getReplyMessage()
            com.toad.jccustomer.view.MessageActivity$42 r6 = new com.toad.jccustomer.view.MessageActivity$42
            r6.<init>()
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r6.execute(r2)
            if (r3 == 0) goto Le2
            goto Lc1
        Le2:
            r2 = 200(0xc8, double:9.9E-322)
            java.lang.Thread.sleep(r2)     // Catch: java.lang.InterruptedException -> Le8
            goto L9f
        Le8:
            r2 = move-exception
            r2.printStackTrace()
            goto L9f
        Led:
            super.onActivityResult(r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.MessageActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        this.f48840w = (ClipboardManager) getSystemService("clipboard");
        setContentView(C14030R.C14034layout.jccustomer_activity_msg);
        ImageButton imageButton = (ImageButton) findViewById(C14030R.C14033id.ib_down);
        this.f48817A = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MessageActivity.m25309a(MessageActivity.this);
            }
        });
        this.f48842y = findViewById(C14030R.C14033id.rootView);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48824g = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setElevation(1.0f);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        f48816C = this;
        this.f48837t = (int) Utils.dp2px(this, 240.0f);
        String stringExtra = getIntent().getStringExtra("id");
        Log.e("跳转客服workOrderId", "" + stringExtra);
        if (JCCoreHttpInterface.isNull(stringExtra)) {
            finish();
            return;
        }
        this.f48825h = (InputMethodManager) getSystemService("input_method");
        getWindow();
        try {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            this.f48829l = powerManager;
            this.f48830m = powerManager.newWakeLock(32, f48815B);
            SensorManager sensorManager = (SensorManager) getSystemService(C16041ao.f49848aa);
            this.f48831n = sensorManager;
            Sensor defaultSensor = sensorManager.getDefaultSensor(8);
            this.f48832o = defaultSensor;
            this.f48831n.registerListener(this, defaultSensor, 3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f48826i = (ChatViewCustomer) findViewById(C14030R.C14033id.chat_view);
        this.f48834q = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C14030R.C14033id.tv_retry);
        this.f48835r = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((MessagePresenterImpl) MessageActivity.this.f48836s).m25354b();
            }
        });
        this.f48822e = (RoundDateTextView) findViewById(C14030R.C14033id.tv_state);
        this.f48819b = (TextView) findViewById(C14030R.C14033id.tv_agentNickname);
        this.f48821d = (ImageView) findViewById(C14030R.C14033id.iv_online_status);
        TextView textView2 = (TextView) findViewById(C14030R.C14033id.tv_cancle);
        this.f48820c = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JCCustomerDialog.showDialog(MessageActivity.this, "取消工单", "确定取消这笔工单吗？", "取消", "确定", null, new DialogInterface.OnClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.3.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f48836s;
                        OrderWorkBean orderWorkBean = messagePresenterImpl.f48671g;
                        if (orderWorkBean != null) {
                            if (orderWorkBean.getSolveWay() != 1) {
                                if (messagePresenterImpl.f48671g.getSolveWay() != 2) {
                                    return;
                                }
                                if (!(messagePresenterImpl.f48671g.getStatus() == 1 || messagePresenterImpl.f48671g.getStatus() == 2)) {
                                    return;
                                }
                            }
                            Handler handler = messagePresenterImpl.f48677m;
                            if (handler != null) {
                                handler.removeCallbacks(messagePresenterImpl.f48686v);
                            }
                            ((MessageActivity) messagePresenterImpl.f48668d).m25295h();
                            ((C18819b) messagePresenterImpl.f48669e).m14676a(messagePresenterImpl.f48670f, messagePresenterImpl.f48671g.getUserTinodeIdEncode(), messagePresenterImpl.f48671g.getCstServiceTinodeIdEncode(), new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.4
                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onFailure(int i2, String str, ResponseBean responseBean) {
                                    ((MessageActivity) messagePresenterImpl.f48668d).m25307b();
                                    JCCoreApplication.showJcToast("" + str);
                                }

                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onSuccess(ResponseBean responseBean) {
                                    messagePresenterImpl.f48671g.setStatus(6);
                                    ((MessageActivity) messagePresenterImpl.f48668d).m25297f();
                                    messagePresenterImpl.m25352d();
                                    ((MessageActivity) messagePresenterImpl.f48668d).m25307b();
                                }
                            });
                        }
                    }
                });
            }
        });
        this.f48833p = (RoundedImageView) findViewById(C14030R.C14033id.head_logo);
        this.f48826i.initModule();
        float f = getResources().getDisplayMetrics().density;
        MsgListAdapter msgListAdapter = new MsgListAdapter("0", new MsgListAdapter.HoldersConfig(), new ImageLoader() { // from class: com.toad.jccustomer.view.MessageActivity.16
            @Override // p477jc.imui.commons.ImageLoader
            public void loadAvatarImage(ImageView imageView, String str) {
                if (str.contains("R.drawable")) {
                    imageView.setImageResource(Integer.valueOf(MessageActivity.this.getResources().getIdentifier(str.replace("R.drawable.", ""), "drawable", MessageActivity.this.getPackageName())).intValue());
                } else {
                    Glide.with((FragmentActivity) MessageActivity.this).load(str).apply(new RequestOptions().placeholder(C14030R.C14032drawable.jccustomer_photo_left).error(C14030R.C14032drawable.jccustomer_photo_left)).into(imageView);
                }
            }

            @Override // p477jc.imui.commons.ImageLoader
            public void loadImageMulti(int i, final ImageView imageView, String str) {
                RequestBuilder<Bitmap> apply;
                SimpleTarget<Bitmap> simpleTarget;
                BitmapDrawable bitmapDrawable;
                try {
                    if (i == 1) {
                        byte[] decode = Base64.decode(str, 0);
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                        float dp2px = JCUtil.dp2px(MessageActivity.this, 256.0f);
                        float dp2px2 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.width = (int) dp2px;
                        layoutParams.height = (int) dp2px2;
                        imageView.setLayoutParams(layoutParams);
                        bitmapDrawable = new BitmapDrawable(MessageActivity.this.getResources(), decodeByteArray);
                    } else {
                        if (i == 2) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C14030R.C14032drawable.jccore_aurora_picture_not_found).error(C14030R.C14032drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jccustomer.view.MessageActivity.16.1
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px4 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = MessageActivity.f48815B;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams2.width + " imageview height:" + layoutParams2.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px3 / ((float) width), dp2px4 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 3) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C14030R.C14032drawable.jccore_aurora_picture_not_found).error(C14030R.C14032drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jccustomer.view.MessageActivity.16.2
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px3 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px4 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                                    layoutParams2.width = (int) dp2px3;
                                    layoutParams2.height = (int) dp2px4;
                                    imageView.setLayoutParams(layoutParams2);
                                    String str2 = MessageActivity.f48815B;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams2.width + " imageview height:" + layoutParams2.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px3 / ((float) width), dp2px4 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 4) {
                            byte[] decode2 = Base64.decode(str, 0);
                            bitmapDrawable = new BitmapDrawable(MessageActivity.this.getResources(), BitmapFactory.decodeByteArray(decode2, 0, decode2.length));
                        } else if (i == 5) {
                            byte[] decode3 = Base64.decode(str, 0);
                            Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(decode3, 0, decode3.length);
                            float dp2px3 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                            float dp2px4 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                            layoutParams2.width = (int) dp2px3;
                            layoutParams2.height = (int) dp2px4;
                            imageView.setLayoutParams(layoutParams2);
                            bitmapDrawable = new BitmapDrawable(MessageActivity.this.getResources(), decodeByteArray2);
                        } else if (i == 6) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C14030R.C14032drawable.jccore_aurora_picture_not_found).error(C14030R.C14032drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jccustomer.view.MessageActivity.16.3
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = MessageActivity.f48815B;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 7) {
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C14030R.C14032drawable.jccore_aurora_picture_not_found).error(C14030R.C14032drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jccustomer.view.MessageActivity.16.4
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = MessageActivity.f48815B;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else if (i == 8 && str != null) {
                            if (str.startsWith("file")) {
                                Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load(str).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C14030R.C14032drawable.jccore_aurora_picture_not_found).error(C14030R.C14032drawable.jccore_aurora_picture_not_found)).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.toad.jccustomer.view.MessageActivity.16.5
                                    public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                        int width = bitmap.getWidth();
                                        int height = bitmap.getHeight();
                                        float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                        float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                        layoutParams3.width = (int) dp2px5;
                                        layoutParams3.height = (int) dp2px6;
                                        imageView.setLayoutParams(layoutParams3);
                                        String str2 = MessageActivity.f48815B;
                                        Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                        Matrix matrix = new Matrix();
                                        matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                        imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                    }

                                    @Override // p477jc.glide.request.target.Target
                                    public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                    }
                                });
                                return;
                            }
                            apply = Glide.with((FragmentActivity) MessageActivity.this).asBitmap().load((Object) new GlideUrl(str, JCCoreInterface.getLazyHeaders())).thumbnail(0.1f).apply(new RequestOptions().fitCenter().placeholder(C14030R.C14032drawable.jccore_aurora_picture_not_found).error(C14030R.C14032drawable.jccore_aurora_picture_not_found));
                            simpleTarget = new SimpleTarget<Bitmap>() { // from class: com.toad.jccustomer.view.MessageActivity.16.6
                                public void onResourceReady(@AbstractC0208af Bitmap bitmap, @AbstractC0209ag Transition<? super Bitmap> transition) {
                                    int width = bitmap.getWidth();
                                    int height = bitmap.getHeight();
                                    float dp2px5 = JCUtil.dp2px(MessageActivity.this, 256.0f);
                                    float dp2px6 = JCUtil.dp2px(MessageActivity.this, 228.0f);
                                    ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
                                    layoutParams3.width = (int) dp2px5;
                                    layoutParams3.height = (int) dp2px6;
                                    imageView.setLayoutParams(layoutParams3);
                                    String str2 = MessageActivity.f48815B;
                                    Log.d(str2, "Image width " + width + " height: " + height + "imageview width:" + layoutParams3.width + " imageview height:" + layoutParams3.height);
                                    Matrix matrix = new Matrix();
                                    matrix.postScale(dp2px5 / ((float) width), dp2px6 / ((float) height));
                                    imageView.setImageBitmap(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
                                }

                                @Override // p477jc.glide.request.target.Target
                                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                                }
                            };
                        } else {
                            return;
                        }
                        apply.into((RequestBuilder<Bitmap>) simpleTarget);
                        return;
                    }
                    imageView.setBackground(bitmapDrawable);
                } catch (ClassCastException | IllegalArgumentException | NullPointerException unused) {
                    imageView.setBackgroundColor(Color.parseColor("#FAFAFA"));
                }
            }
        });
        this.f48828k = msgListAdapter;
        msgListAdapter.setOnMsgClickListener(new MsgListAdapter.OnMsgClickListener<StoredMessage>() { // from class: com.toad.jccustomer.view.MessageActivity.17
            public void onMessageClick(StoredMessage storedMessage) {
                if (storedMessage.getType() != IMessage.MessageType.RECEIVE_VIDEO.ordinal() && storedMessage.getType() != IMessage.MessageType.SEND_VIDEO.ordinal()) {
                    if (storedMessage.getType() == IMessage.MessageType.RECEIVE_IMAGE.ordinal() || storedMessage.getType() == IMessage.MessageType.SEND_IMAGE.ordinal()) {
                        MessageActivity.this.m25300d(storedMessage.seq);
                    }
                }
            }
        });
        this.f48828k.setMsgStatusViewClickListener(new MsgListAdapter.OnMsgStatusViewClickListener<StoredMessage>() { // from class: com.toad.jccustomer.view.MessageActivity.18
            public void onStatusViewClick(final StoredMessage storedMessage) {
                JCCustomerDialog.showReSendDialog(MessageActivity.this, new DialogInterface.OnClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.18.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        SqlStore store;
                        AbstractC18838i iVar = MessageActivity.this.f48836s;
                        final StoredMessage storedMessage2 = storedMessage;
                        final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) iVar;
                        if (messagePresenterImpl == null) {
                            throw null;
                        } else if (storedMessage2.status == 8 && messagePresenterImpl.f48665a != null && (store = BaseDb.getInstance().getStore()) != null && store.isReady() && store.msgReady(messagePresenterImpl.f48665a, storedMessage2.getId(), null)) {
                            messagePresenterImpl.f48665a.syncOne(storedMessage2.getId(), false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.16
                                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                    AbstractC18848f fVar = messagePresenterImpl.f48668d;
                                    long id = storedMessage2.getId();
                                    MessageActivity messageActivity = (MessageActivity) fVar;
                                    if (messageActivity != null) {
                                        messageActivity.runOnUiThread(new MessageActivity.RunnableC1425940(id));
                                        return null;
                                    }
                                    throw null;
                                }
                            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.17
                                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e2) {
                                    return null;
                                }
                            });
                        }
                    }
                });
            }
        });
        this.f48828k.addCustomMsgType(15, new CustomMsgConfig(15, C14030R.C14034layout.jccustomer_message_chat_left_welcome, true, ViewHoldUtil$DefaultWelcomeViewHolder.class));
        this.f48828k.addCustomMsgType(16, new CustomMsgConfig(16, C14030R.C14034layout.jccustomer_message_chat_left_problemlist, true, ViewHoldUtil$DefaultProblemListViewHolder.class));
        this.f48828k.addCustomMsgType(17, new CustomMsgConfig(17, C14030R.C14034layout.jccustomer_message_chat_left_single_problem, true, ViewHoldUtil$DefaultPushProblemViewHolder.class));
        this.f48828k.addCustomMsgType(18, new CustomMsgConfig(18, C14030R.C14034layout.jccustomer_message_meta, true, ViewHoldUtil$DefaultMetaViewHolder.class));
        this.f48828k.addCustomMsgType(19, new CustomMsgConfig(19, C14030R.C14034layout.jccustomer_message_meta_html, true, ViewHoldUtil$DefaultMetaLineUpViewHolder.class));
        this.f48828k.addCustomMsgType(20, new CustomMsgConfig(20, C14030R.C14034layout.jccustomer_message_meta_html, true, ViewHoldUtil$DefaultMetaNoCustomerViewHolder.class));
        this.f48828k.addCustomMsgType(25, new CustomMsgConfig(25, C14030R.C14034layout.jccustomer_message_right_single_text, true, ViewHoldUtil$DefaultSendTxtViewHolder.class));
        this.f48828k.addCustomMsgType(26, new CustomMsgConfig(26, C14030R.C14034layout.jccustomer_message_left_single_text, true, ViewHoldUtil$DefaultRecvTxtViewHolder.class));
        this.f48828k.addCustomMsgType(30, new CustomMsgConfig(30, C14030R.C14034layout.jccustomer_message_right_reply_text2text, true, ViewHoldUtil$DefaultSendReplyTextViewHolder.class));
        this.f48828k.addCustomMsgType(31, new CustomMsgConfig(31, C14030R.C14034layout.jccustomer_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageViewHolder.class));
        this.f48828k.addCustomMsgType(32, new CustomMsgConfig(32, C14030R.C14034layout.jccustomer_message_right_reply_image2text, true, ViewHoldUtil$DefaultSendReplyImageSourceViewHolder.class));
        this.f48828k.addCustomMsgType(33, new CustomMsgConfig(33, C14030R.C14034layout.jccustomer_message_left_reply_text2text, true, ViewHoldUtil$DefaultRecvIReplyTextViewHolder.class));
        this.f48828k.addCustomMsgType(34, new CustomMsgConfig(34, C14030R.C14034layout.jccustomer_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageViewHolder.class));
        this.f48828k.addCustomMsgType(35, new CustomMsgConfig(35, C14030R.C14034layout.jccustomer_message_left_single_reply_image2text, true, ViewHoldUtil$DefaultRecvIReplyImageSourceViewHolder.class));
        this.f48828k.addCustomMsgType(36, new CustomMsgConfig(36, C14030R.C14034layout.jccustomer_message_right_single_image, true, ViewHoldUtil$DefaultSendImageViewHolder.class));
        this.f48828k.addCustomMsgType(37, new CustomMsgConfig(37, C14030R.C14034layout.jccustomer_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageViewHolder.class));
        this.f48828k.addCustomMsgType(38, new CustomMsgConfig(38, C14030R.C14034layout.jccustomer_message_right_single_image, true, ViewHoldUtil$DefaultSendImageSourceViewHolder.class));
        this.f48828k.addCustomMsgType(39, new CustomMsgConfig(39, C14030R.C14034layout.jccustomer_message_left_single_image, true, ViewHoldUtil$DefaultRecvImageSourceViewHolder.class));
        this.f48826i.getPtrLayout().setPtrHandler(new PtrHandler() { // from class: com.toad.jccustomer.view.MessageActivity.19
            @Override // p477jc.imui.messages.ptr.PtrHandler
            public void onRefreshBegin(PullToRefreshLayout pullToRefreshLayout) {
                StoredMessage storedMessage;
                final MessageActivity messageActivity = MessageActivity.this;
                Topic topic = ((MessagePresenterImpl) messageActivity.f48836s).f48665a;
                if (topic == null || (storedMessage = (StoredMessage) messageActivity.f48828k.getLastMessage()) == null) {
                    messageActivity.f48826i.getPtrLayout().refreshComplete();
                    return;
                }
                StoredMessageContainer loadCustomerMessage = MessageDb.loadCustomerMessage(topic.getWorkOrderId(), storedMessage.f3987ts.getTime());
                if (loadCustomerMessage.getMessageCount() < 20 && loadCustomerMessage.getList().size() > 0 && StoredTopic.isAllDataLoaded(topic)) {
                    StoredMessage storedMessage2 = new StoredMessage();
                    storedMessage2.msgType = -100;
                    storedMessage2.f3987ts = loadCustomerMessage.getList().get(loadCustomerMessage.getList().size() - 1).f3987ts;
                    loadCustomerMessage.getList().add(storedMessage2);
                }
                StoredMessage storedMessage3 = (StoredMessage) messageActivity.f48828k.getLastMessage();
                if (loadCustomerMessage.getMessageCount() > 0 && storedMessage3 != null && !JCUtil.isSameDay(storedMessage3.f3987ts, loadCustomerMessage.getList().get(0).f3987ts)) {
                    StoredMessage storedMessage4 = new StoredMessage();
                    storedMessage4.msgType = -100;
                    storedMessage4.f3987ts = storedMessage3.f3987ts;
                    loadCustomerMessage.getList().add(0, storedMessage4);
                }
                for (StoredMessage storedMessage5 : loadCustomerMessage.getList()) {
                    messageActivity.m25304b(topic, storedMessage5);
                    messageActivity.m25311a(topic, storedMessage5);
                }
                messageActivity.f48828k.addToEnd(loadCustomerMessage.getList());
                messageActivity.m25294i();
                if (loadCustomerMessage.getMessageCount() < 20) {
                    final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) messageActivity.f48836s;
                    Topic topic2 = messagePresenterImpl.f48665a;
                    if (topic2 != null && !StoredTopic.isAllDataLoaded(topic2)) {
                        try {
                            messagePresenterImpl.f48665a.getMeta(messagePresenterImpl.f48665a.getMetaGetBuilder().withGetEarlierData(20).build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.29
                                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                    final MessageActivity messageActivity2 = (MessageActivity) messagePresenterImpl.f48668d;
                                    if (messageActivity2 != null) {
                                        messageActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.49
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                MessageActivity messageActivity3 = MessageActivity.this;
                                                Topic topic3 = ((MessagePresenterImpl) messageActivity3.f48836s).f48665a;
                                                if (topic3 == null) {
                                                    messageActivity3.m25303c();
                                                    return;
                                                }
                                                StoredMessage storedMessage6 = (StoredMessage) messageActivity3.f48828k.getLastMessage();
                                                if (storedMessage6 == null) {
                                                    MessageActivity.this.m25303c();
                                                    return;
                                                }
                                                StoredMessageContainer loadCustomerMessage2 = MessageDb.loadCustomerMessage(topic3.getWorkOrderId(), storedMessage6.f3987ts.getTime());
                                                if (loadCustomerMessage2.getMessageCount() < 20 && loadCustomerMessage2.getList().size() > 0 && StoredTopic.isAllDataLoaded(topic3)) {
                                                    StoredMessage storedMessage7 = new StoredMessage();
                                                    storedMessage7.msgType = -100;
                                                    storedMessage7.f3987ts = loadCustomerMessage2.getList().get(loadCustomerMessage2.getList().size() - 1).f3987ts;
                                                    loadCustomerMessage2.getList().add(storedMessage7);
                                                }
                                                StoredMessage storedMessage8 = (StoredMessage) MessageActivity.this.f48828k.getLastMessage();
                                                if (loadCustomerMessage2.getMessageCount() > 0 && storedMessage8 != null && !JCUtil.isSameDay(storedMessage8.f3987ts, loadCustomerMessage2.getList().get(0).f3987ts)) {
                                                    StoredMessage storedMessage9 = new StoredMessage();
                                                    storedMessage9.msgType = -100;
                                                    storedMessage9.f3987ts = storedMessage8.f3987ts;
                                                    loadCustomerMessage2.getList().add(0, storedMessage9);
                                                }
                                                for (StoredMessage storedMessage10 : loadCustomerMessage2.getList()) {
                                                    MessageActivity.this.m25304b(topic3, storedMessage10);
                                                    MessageActivity.this.m25311a(topic3, storedMessage10);
                                                }
                                                MessageActivity.this.f48828k.addToEnd(loadCustomerMessage2.getList());
                                                MessageActivity.this.m25303c();
                                                MessageActivity.this.m25294i();
                                            }
                                        });
                                        return null;
                                    }
                                    throw null;
                                }
                            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.30
                                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                                public PromisedReply<ServerMessage> onFailure(Exception exc) {
                                    ((MessageActivity) messagePresenterImpl.f48668d).m25303c();
                                    return null;
                                }
                            });
                        } catch (Exception e2) {
                            ((MessageActivity) messagePresenterImpl.f48668d).m25303c();
                            e2.printStackTrace();
                        }
                    } else {
                        ((MessageActivity) messagePresenterImpl.f48668d).m25303c();
                    }
                } else {
                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.21
                        @Override // java.lang.Runnable
                        public void run() {
                            MessageActivity.this.m25303c();
                        }
                    }, 300L);
                }
            }
        });
        this.f48826i.setAdapter(this.f48828k);
        this.f48828k.getLayoutManager().scrollToPosition(0);
        this.f48828k.setMsgLongClickListener(this);
        this.f48826i.getMessageListView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.toad.jccustomer.view.MessageActivity.20
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int i3;
                ImageButton imageButton2;
                super.onScrolled(recyclerView, i, i2);
                if (((LinearLayoutManager) MessageActivity.this.f48826i.getMessageListView().getLayoutManager()).findFirstCompletelyVisibleItemPosition() < 2) {
                    imageButton2 = MessageActivity.this.f48817A;
                    i3 = 8;
                } else {
                    imageButton2 = MessageActivity.this.f48817A;
                    i3 = 0;
                }
                imageButton2.setVisibility(i3);
            }
        });
        this.f48827j = new HeadsetDetectReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        registerReceiver(this.f48827j, intentFilter);
        this.f48826i.setOnTouchListener(this);
        this.f48826i.getChatInputView().getInputView().setOnTouchListener(new View.OnTouchListener() { // from class: com.toad.jccustomer.view.MessageActivity.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                MessageActivity.m25309a(MessageActivity.this);
                return false;
            }
        });
        this.f48826i.setMenuClickListener(new OnMenuClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.5
            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public void onSendFiles(List<FileItem> list) {
                if (list == null || list.isEmpty()) {
                }
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean onSendTextMessage(CharSequence charSequence) {
                String str;
                final String trim = charSequence.toString().trim();
                if (JCCoreHttpInterface.isNull(trim)) {
                    str = "消息内容不能为空！";
                } else if (!NetUtil.isNetConnect()) {
                    str = "操作失败，网络或服务器异常";
                } else {
                    final StoredMessage replyMessage = MessageActivity.this.f48826i.getChatInputView().getReplyMessage();
                    if (replyMessage != null) {
                        final MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f48836s;
                        if (messagePresenterImpl != null) {
                            new AsyncTask<Object, Object, Object>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.13
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    final MessagePresenterImpl messagePresenterImpl2 = messagePresenterImpl;
                                    StoredMessage storedMessage = replyMessage;
                                    String str2 = trim;
                                    if (messagePresenterImpl2 != null) {
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (!(store == null || !store.isReady() || messagePresenterImpl2.f48671g == null)) {
                                            Map<String, Object> parseReply = SpanFormatter.parseReply(storedMessage);
                                            Drafty parseWorkOrder = Drafty.parseWorkOrder(messagePresenterImpl2.f48670f, 1, str2);
                                            parseWorkOrder.attachEnt(parseReply);
                                            final long msgDraft = store.msgDraft(messagePresenterImpl2.f48665a, parseWorkOrder);
                                            store.msgReady(messagePresenterImpl2.f48665a, msgDraft, null);
                                            ((MessageActivity) messagePresenterImpl2.f48668d).m25312a(msgDraft);
                                            messagePresenterImpl2.f48665a.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.14
                                                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                    ((MessageActivity) messagePresenterImpl2.f48668d).m25305b(msgDraft);
                                                    return null;
                                                }
                                            });
                                        }
                                        return null;
                                    }
                                    throw null;
                                }
                            }.execute(new Object[0]);
                            MessageActivity.this.f48826i.getChatInputView().setReplyMessage(null);
                        } else {
                            throw null;
                        }
                    } else {
                        final MessagePresenterImpl messagePresenterImpl2 = (MessagePresenterImpl) MessageActivity.this.f48836s;
                        if (messagePresenterImpl2 != null) {
                            SqlStore store = BaseDb.getInstance().getStore();
                            if (store != null && store.isReady()) {
                                final long msgDraft = store.msgDraft(messagePresenterImpl2.f48665a, Drafty.parseWorkOrder(messagePresenterImpl2.f48670f, 1, trim));
                                ((MessageActivity) messagePresenterImpl2.f48668d).m25312a(msgDraft);
                                store.msgReady(messagePresenterImpl2.f48665a, msgDraft, null);
                                messagePresenterImpl2.f48665a.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.12
                                    public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                        ((MessageActivity) messagePresenterImpl2.f48668d).m25305b(msgDraft);
                                        return null;
                                    }
                                });
                            }
                        } else {
                            throw null;
                        }
                    }
                    return true;
                }
                JCCoreApplication.showJcToast(str);
                return false;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToCameraMode() {
                MessageActivity.m25309a(MessageActivity.this);
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToEmojiMode() {
                MessageActivity.m25309a(MessageActivity.this);
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToGalleryMode() {
                MessageActivity.m25309a(MessageActivity.this);
                MessageActivity.this.f48826i.getChatInputView().getSelectPhotoView().updateData();
                return true;
            }

            @Override // p477jc.chatinput.listener.OnMenuClickListener
            public boolean switchToMicrophoneMode() {
                MessageActivity.m25309a(MessageActivity.this);
                return true;
            }
        });
        this.f48826i.setRecordVoiceListener(new RecordVoiceListener() { // from class: com.toad.jccustomer.view.MessageActivity.6
            @Override // p477jc.chatinput.listener.RecordVoiceListener
            public void onCancelRecord() {
            }

            @Override // p477jc.chatinput.listener.RecordVoiceListener
            public void onFinishRecord(File file, int i) {
            }

            @Override // p477jc.chatinput.listener.RecordVoiceListener
            public void onPreviewCancel() {
            }

            @Override // p477jc.chatinput.listener.RecordVoiceListener
            public void onPreviewSend() {
            }

            @Override // p477jc.chatinput.listener.RecordVoiceListener
            public void onStartRecord() {
                File file = new File(Environment.getExternalStorageDirectory().getPath() + "/voice");
                if (!file.exists()) {
                    file.mkdirs();
                }
                ChatViewCustomer chatViewCustomer = MessageActivity.this.f48826i;
                String path = file.getPath();
                chatViewCustomer.setRecordVoiceFile(path, ((Object) DateFormat.format("yyyy-MM-dd-hhmmss", Calendar.getInstance(Locale.CHINA))) + "");
            }
        });
        this.f48826i.setOnCameraCallbackListener(new OnCameraCallbackListener() { // from class: com.toad.jccustomer.view.MessageActivity.7
            @Override // p477jc.chatinput.listener.OnCameraCallbackListener
            public void onCancelVideoRecord() {
            }

            @Override // p477jc.chatinput.listener.OnCameraCallbackListener
            public void onFinishVideoRecord(String str) {
            }

            @Override // p477jc.chatinput.listener.OnCameraCallbackListener
            public void onStartVideoRecord() {
            }

            @Override // p477jc.chatinput.listener.OnCameraCallbackListener
            public void onTakePictureCompleted(String str) {
            }
        });
        this.f48826i.getChatInputView().getInputView().setOnTouchListener(new View.OnTouchListener() { // from class: com.toad.jccustomer.view.MessageActivity.8
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                MessageActivity.m25309a(MessageActivity.this);
                return false;
            }
        });
        this.f48826i.getSelectAlbumBtn().setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.MessageActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Toast.makeText(MessageActivity.this, "OnClick select album button", 0).show();
            }
        });
        this.f48826i.getChatInputView().setShowBottomMenu(Boolean.FALSE);
        this.f48826i.getChatInputView().hideDefaultMenuLayout();
        SoftKeyBoardListener.setListener(this, new SoftKeyBoardListener.OnSoftKeyBoardChangeListener() { // from class: com.toad.jccustomer.view.MessageActivity.10
            @Override // p477jc.imui.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardHide(int i) {
                ChatInputViewCustomer chatInputView = MessageActivity.this.f48826i.getChatInputView();
                if (chatInputView.getMenuState() == 0) {
                    chatInputView.dismissMenuLayout();
                }
                MessageActivity.this.f48826i.setMsgListHeight(true);
            }

            @Override // p477jc.imui.utils.SoftKeyBoardListener.OnSoftKeyBoardChangeListener
            public void keyBoardShow(int i) {
                MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) MessageActivity.this.f48836s;
                if (messagePresenterImpl.f48684t != i) {
                    messagePresenterImpl.f48684t = i;
                    ACache aCache = ACache.get(messagePresenterImpl.f48667c);
                    aCache.put("keyboardHeight", "" + i);
                }
                MessageActivity.this.f48826i.getChatInputView().setMenuContainerHeight(i);
                MessageActivity.m25309a(MessageActivity.this);
            }
        });
        this.f48836s = new MessagePresenterImpl(this, this, stringExtra);
        m25301d();
        ((MessagePresenterImpl) this.f48836s).m25354b();
        MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f48836s;
        int i = messagePresenterImpl.f48684t;
        if (i <= 0) {
            String asString = ACache.get(messagePresenterImpl.f48667c).getAsString("keyboardHeight");
            if (JCCoreHttpInterface.isNull(asString)) {
                i = -1;
            } else {
                i = -1;
                try {
                    i = Integer.parseInt(asString);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        if (i > 0) {
            this.f48826i.getChatInputView().setMenuContainerHeight(i);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AbstractC18838i iVar = this.f48836s;
        if (iVar != null) {
            List<AsyncTask> list = ((MessagePresenterImpl) iVar).f48682r;
            if (list != null) {
                for (AsyncTask asyncTask : list) {
                    if (asyncTask != null) {
                        asyncTask.cancel(true);
                    }
                }
            }
            MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f48836s;
            Topic topic = messagePresenterImpl.f48665a;
            if (topic != null) {
                topic.setListener(null);
            }
            Timer timer = messagePresenterImpl.f48674j;
            if (timer != null) {
                timer.cancel();
            }
            Handler handler = messagePresenterImpl.f48677m;
            if (handler != null) {
                handler.removeCallbacks(messagePresenterImpl.f48686v);
            }
            Handler handler2 = messagePresenterImpl.f48678n;
            if (handler2 != null) {
                handler2.removeCallbacks(messagePresenterImpl.f48685u);
            }
            if (messagePresenterImpl.f48665a != null && Cache.getTinode().isConnected() && Cache.getTinode().isAuthenticated()) {
                try {
                    if (messagePresenterImpl.f48665a.isAttached()) {
                        messagePresenterImpl.f48665a.leave();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        super.onDestroy();
        HeadsetDetectReceiver headsetDetectReceiver = this.f48827j;
        if (headsetDetectReceiver != null) {
            unregisterReceiver(headsetDetectReceiver);
        }
        SensorManager sensorManager = this.f48831n;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override // p477jc.imui.messages.MsgListAdapter.OnMsgLongClickListener
    public void onMessageLongClick(View view, IMessage iMessage) {
        final StoredMessage storedMessage = (StoredMessage) iMessage;
        ArrayList arrayList = new ArrayList();
        arrayList.add("回复");
        if (SpanFormatter.isText(storedMessage)) {
            arrayList.add("复制");
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        PopupList popupList = new PopupList(view.getContext());
        int[] iArr2 = new int[2];
        this.f48842y.getLocationOnScreen(iArr2);
        popupList.setHeaderHeight(iArr2[1] + 240);
        popupList.showPopupListWindow(view, 0, iArr[0] + (view.getWidth() / 4), iArr[1], arrayList, new PopupList.PopupListListener() { // from class: com.toad.jccustomer.view.MessageActivity.50
            @Override // co.tinode.tinodesdk.basic.PopupList.PopupListListener
            public void onPopupListClick(View view2, int i, int i2) {
                ClipboardManager clipboardManager;
                StringBuilder sb;
                StoredMessage storedMessage2;
                String str;
                if (i2 == 0) {
                    MessageActivity.this.f48826i.getChatInputView().setReplyMessage(storedMessage);
                } else if (i2 == 1) {
                    StoredMessage storedMessage3 = storedMessage;
                    int i3 = storedMessage3.msgType;
                    if (i3 == 2) {
                        clipboardManager = MessageActivity.this.f48840w;
                        sb = new StringBuilder();
                        sb.append("");
                        storedMessage2 = storedMessage;
                        str = "welcome";
                    } else if (i3 == 12) {
                        storedMessage3.setType(24);
                        clipboardManager = MessageActivity.this.f48840w;
                        sb = new StringBuilder();
                        sb.append("");
                        storedMessage2 = storedMessage;
                        str = C16398a.f51310e;
                    } else {
                        if (i3 == 0) {
                            new AsyncTask<Object, Object, Object>() { // from class: com.toad.jccustomer.view.MessageActivity.50.1
                                public Map<String, Object> map = null;

                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    this.map = SpanFormatter.parseReply(storedMessage);
                                    return null;
                                }

                                @Override // android.os.AsyncTask
                                public void onPostExecute(Object obj) {
                                    if (this.map != null) {
                                        String str2 = "" + this.map.get("text");
                                        if (!JCCoreHttpInterface.isNull(str2)) {
                                            MessageActivity.this.f48840w.setText(str2);
                                        }
                                        super.onPostExecute(obj);
                                    }
                                }
                            }.execute(new Object[0]);
                        } else {
                            MessageActivity.this.f48840w.setText("");
                        }
                        JCCoreApplication.showJcToast("复制成功");
                    }
                    sb.append(storedMessage2.getJsonString(str));
                    clipboardManager.setText(sb.toString());
                    JCCoreApplication.showJcToast("复制成功");
                }
            }

            @Override // co.tinode.tinodesdk.basic.PopupList.PopupListListener
            public boolean showPopupList(View view2, View view3, int i) {
                return true;
            }
        });
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f48836s;
        messagePresenterImpl.m25348h();
        messagePresenterImpl.f48675k = -1;
        super.onPause();
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 103) {
            if (iArr.length > 0 && iArr[0] == 0) {
                BGAPhotoHelper bGAPhotoHelper = new BGAPhotoHelper(PathUtils.getPathFile());
                this.f48823f = bGAPhotoHelper;
                try {
                    startActivityForResult(bGAPhotoHelper.getTakePhotoIntent(this), i);
                    return;
                } catch (Exception unused) {
                    BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
                    return;
                }
            }
        } else if (i != 101) {
            return;
        } else {
            if (iArr.length > 0 && iArr[0] == 0) {
                startActivityForResult(new BGAPhotoPickerActivity.IntentBuilder(this).maxChooseCount(this.f48818a).selectedPhotos(null).pauseOnScroll(false).build(), i);
                return;
            }
        }
        JCCoreApplication.showJcToast("权限被拒绝");
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        MessagePresenterImpl messagePresenterImpl = (MessagePresenterImpl) this.f48836s;
        if (messagePresenterImpl != null) {
            Cache.getTinode().setListener(messagePresenterImpl.f48687w);
            messagePresenterImpl.f48675k = 1;
            if (messagePresenterImpl.f48676l > 0) {
                messagePresenterImpl.m25352d();
            }
            super.onResume();
            return;
        }
        throw null;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        try {
            if (!audioManager.isBluetoothA2dpOn() && !audioManager.isWiredHeadsetOn()) {
                if (this.f48828k.getMediaPlayer().isPlaying()) {
                    if (sensorEvent.values[0] >= this.f48832o.getMaximumRange()) {
                        this.f48828k.setAudioPlayByEarPhone(0);
                        PowerManager.WakeLock wakeLock = this.f48830m;
                        if (wakeLock != null) {
                            wakeLock.setReferenceCounted(false);
                            this.f48830m.release();
                            this.f48830m = null;
                            return;
                        }
                        return;
                    }
                    this.f48828k.setAudioPlayByEarPhone(2);
                    ViewHolderController.getInstance().replayVoice();
                    if (this.f48830m == null) {
                        this.f48830m = this.f48829l.newWakeLock(32, f48815B);
                    }
                    this.f48830m.acquire();
                } else if (this.f48830m != null && this.f48830m.isHeld()) {
                    this.f48830m.release();
                    this.f48830m = null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            ChatInputViewCustomer chatInputView = this.f48826i.getChatInputView();
            if (chatInputView.getMenuState() == 0) {
                chatInputView.dismissMenuLayout();
            }
            this.f48826i.setMsgListHeight(true);
            try {
                View currentFocus = getCurrentFocus();
                if (!(this.f48825h == null || currentFocus == null)) {
                    this.f48825h.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                    view.clearFocus();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (action == 1) {
            view.performClick();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25310a(co.tinode.tinodesdk.p041db.StoredMessage r9) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.MessageActivity.m25310a(co.tinode.tinodesdk.db.StoredMessage):void");
    }
}
