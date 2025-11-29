package com.toad.jccustomer.presenter;

import android.app.Activity;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.util.Log;
import co.tinode.tinodesdk.ACache;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.ComTopic;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.NotConnectedException;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.advancedluban.Luban;
import co.tinode.tinodesdk.basic.advancedluban.OnCompressListener;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.media.SpanFormatter;
import co.tinode.tinodesdk.media.VxCard;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.PrivateType;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.TopicData;
import co.tinode.tinodesdk.p041db.BaseDb;
import co.tinode.tinodesdk.p041db.MessageDb;
import co.tinode.tinodesdk.p041db.SqlStore;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.StoredMessageContainer;
import co.tinode.tinodesdk.p041db.StoredTopic;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tencent.rtmp.TXLivePushConfig;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.MessagePresenterImpl;
import com.toad.jccustomer.util.JCCustomerUiUtils;
import com.toad.jccustomer.view.MessageActivity;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import p477jc.customer.p480b.AbstractC18818a;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p481c.AbstractC18838i;
import p477jc.customer.p482d.AbstractC18848f;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.messages.MsgListAdapter;

/* loaded from: classes5.dex */
public class MessagePresenterImpl extends ComTopic.ComListener<VxCard> implements AbstractC18838i {

    /* renamed from: x */
    public static final String f48664x = "com.toad.jccustomer.presenter.MessagePresenterImpl";

    /* renamed from: c */
    public Activity f48667c;

    /* renamed from: d */
    public AbstractC18848f f48668d;

    /* renamed from: f */
    public String f48670f;

    /* renamed from: g */
    public OrderWorkBean f48671g;

    /* renamed from: i */
    public long f48673i;

    /* renamed from: j */
    public Timer f48674j;

    /* renamed from: o */
    public int f48679o;

    /* renamed from: p */
    public CountDownTimer f48680p;

    /* renamed from: r */
    public List<AsyncTask> f48682r;

    /* renamed from: s */
    public CountDownTimer f48683s;

    /* renamed from: a */
    public Topic f48665a = null;

    /* renamed from: b */
    public Topic f48666b = null;

    /* renamed from: h */
    public boolean f48672h = true;

    /* renamed from: k */
    public int f48675k = 0;

    /* renamed from: l */
    public int f48676l = 0;

    /* renamed from: m */
    public Handler f48677m = new Handler();

    /* renamed from: n */
    public Handler f48678n = new Handler();

    /* renamed from: q */
    public boolean f48681q = false;

    /* renamed from: t */
    public int f48684t = -1;

    /* renamed from: u */
    public Runnable f48685u = new Runnable() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.21
        @Override // java.lang.Runnable
        public void run() {
            MessagePresenterImpl.this.m25345k();
        }
    };

    /* renamed from: v */
    public Runnable f48686v = new Runnable() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.22
        @Override // java.lang.Runnable
        public void run() {
            MessagePresenterImpl.this.m25359a(3);
        }
    };

    /* renamed from: w */
    public Tinode.EventListener f48687w = new Tinode.EventListener() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.31
        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onConnect(int i, String str, Map<String, Object> map) {
            super.onConnect(i, str, map);
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onDisconnect(boolean z, int i, String str) {
            super.onDisconnect(z, i, str);
            Topic topic = MessagePresenterImpl.this.f48665a;
            if (topic != null) {
                topic.setmAttached(false);
            }
        }

        @Override // co.tinode.tinodesdk.Tinode.EventListener
        public void onLogin(int i, String str) {
            super.onLogin(i, str);
            MessagePresenterImpl.this.m25346j();
        }
    };

    /* renamed from: e */
    public AbstractC18818a f48669e = new C18819b();

    public MessagePresenterImpl(Activity activity, AbstractC18848f fVar, String str) {
        this.f48670f = "";
        this.f48673i = -1L;
        this.f48679o = 0;
        this.f48667c = activity;
        this.f48668d = fVar;
        this.f48670f = str;
        this.f48679o = MessageDb.getCustomerMessageCount(str);
        this.f48673i = m25353c();
        Timer timer = new Timer();
        this.f48674j = timer;
        timer.schedule(new TimerTask() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                MessagePresenterImpl.this.m25348h();
            }
        }, C6676a.f21793f, C6676a.f21793f);
    }

    /* renamed from: a */
    public void m25360a() {
        long j;
        if (this.f48671g.getSolveWay() == 1) {
            ((MessageActivity) this.f48668d).m25313a(this.f48671g.getSolveWay(), this.f48671g.getStatus(), 0L, 0L);
        } else if (this.f48671g.getWorkOrderTimeoutSwitch() != 1) {
            ((MessageActivity) this.f48668d).m25313a(this.f48671g.getSolveWay(), this.f48671g.getStatus(), 0L, 0L);
        } else if (this.f48671g.getStatus() == 2 && this.f48671g.getSolveWay() == 2) {
            CountDownTimer countDownTimer = this.f48680p;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.f48680p = null;
            }
            ((MessageActivity) this.f48668d).m25313a(this.f48671g.getSolveWay(), this.f48671g.getStatus(), 0L, 0L);
        } else {
            if (!(this.f48671g.getStatus() == 1 && this.f48671g.getSolveWay() == 2)) {
                CountDownTimer countDownTimer2 = this.f48680p;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                    this.f48680p = null;
                }
                ((MessageActivity) this.f48668d).m25313a(this.f48671g.getSolveWay(), this.f48671g.getStatus(), 0L, 0L);
            }
            CountDownTimer countDownTimer3 = this.f48680p;
            if (countDownTimer3 != null) {
                countDownTimer3.cancel();
                this.f48680p = null;
            }
            String hangTime = this.f48671g.getHangTime();
            String currentTime = this.f48671g.getCurrentTime();
            long duration = this.f48671g.getDuration();
            Date a = JCCustomerUiUtils.m25339a(hangTime, "yyyy-MM-dd HH:mm:ss");
            if (a != null) {
                Date date = new Date();
                date.setTime(((a.getTime() + ((duration * 60) * 1000)) + TimeZone.getDefault().getRawOffset()) - 28800000);
                Date a2 = JCCustomerUiUtils.m25339a(currentTime, "yyyy-MM-dd HH:mm:ss");
                a2.setTime((a2.getTime() + TimeZone.getDefault().getRawOffset()) - 28800000);
                if (a2.getTime() <= date.getTime()) {
                    j = date.getTime() - a2.getTime();
                    long j2 = j;
                    final long duration2 = this.f48671g.getDuration() * 60000;
                    CountDownTimer countDownTimer4 = new CountDownTimer(j2, 1000L) { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.19
                        @Override // android.os.CountDownTimer
                        public void onFinish() {
                            MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                            ((MessageActivity) messagePresenterImpl.f48668d).m25313a(messagePresenterImpl.f48671g.getSolveWay(), MessagePresenterImpl.this.f48671g.getStatus(), 0L, 0L);
                            CountDownTimer countDownTimer5 = MessagePresenterImpl.this.f48680p;
                            if (countDownTimer5 != null) {
                                countDownTimer5.cancel();
                            }
                            MessagePresenterImpl messagePresenterImpl2 = MessagePresenterImpl.this;
                            if (!messagePresenterImpl2.f48681q) {
                                messagePresenterImpl2.f48681q = true;
                                messagePresenterImpl2.m25345k();
                            }
                        }

                        @Override // android.os.CountDownTimer
                        public void onTick(long j3) {
                            MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                            ((MessageActivity) messagePresenterImpl.f48668d).m25313a(messagePresenterImpl.f48671g.getSolveWay(), MessagePresenterImpl.this.f48671g.getStatus(), j3, duration2);
                        }
                    };
                    this.f48680p = countDownTimer4;
                    countDownTimer4.start();
                }
            }
            j = 0;
            long j22 = j;
            final long duration22 = this.f48671g.getDuration() * 60000;
            CountDownTimer countDownTimer42 = new CountDownTimer(j22, 1000L) { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.19
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                    ((MessageActivity) messagePresenterImpl.f48668d).m25313a(messagePresenterImpl.f48671g.getSolveWay(), MessagePresenterImpl.this.f48671g.getStatus(), 0L, 0L);
                    CountDownTimer countDownTimer5 = MessagePresenterImpl.this.f48680p;
                    if (countDownTimer5 != null) {
                        countDownTimer5.cancel();
                    }
                    MessagePresenterImpl messagePresenterImpl2 = MessagePresenterImpl.this;
                    if (!messagePresenterImpl2.f48681q) {
                        messagePresenterImpl2.f48681q = true;
                        messagePresenterImpl2.m25345k();
                    }
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j3) {
                    MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                    ((MessageActivity) messagePresenterImpl.f48668d).m25313a(messagePresenterImpl.f48671g.getSolveWay(), MessagePresenterImpl.this.f48671g.getStatus(), j3, duration22);
                }
            };
            this.f48680p = countDownTimer42;
            countDownTimer42.start();
        }
    }

    /* renamed from: a */
    public void m25359a(final int i) {
        OrderWorkBean orderWorkBean = this.f48671g;
        if (orderWorkBean != null && orderWorkBean.getSolveWay() == 1 && this.f48671g.getStatus() == 1) {
            if (i == 1) {
                ((MessageActivity) this.f48668d).m25295h();
            }
            ((C18819b) this.f48669e).m14679a(new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.15
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i2, String str, ResponseBean responseBean) {
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25307b();
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    MessagePresenterImpl messagePresenterImpl;
                    Topic topic;
                    MessagePresenterImpl messagePresenterImpl2;
                    Topic topic2;
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25307b();
                    OrderWorkBean orderWorkBean2 = (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.15.1
                    }.getType());
                    if (orderWorkBean2.getResultStatus() == 0 || orderWorkBean2.getResultStatus() == 2) {
                        MessagePresenterImpl.this.f48671g.setSolveWay(2);
                        MessagePresenterImpl.this.f48671g.setStatus(1);
                        ((MessageActivity) MessagePresenterImpl.this.f48668d).m25297f();
                        MessagePresenterImpl.this.m25352d();
                    } else if (orderWorkBean2.getResultStatus() == 1 || orderWorkBean2.getResultStatus() == 3) {
                        MessagePresenterImpl.this.f48671g.setResultStatus(orderWorkBean2.getResultStatus());
                        MessagePresenterImpl.this.f48671g.setWaitingCount(orderWorkBean2.getWaitingCount());
                        if (i == 1) {
                            HashMap hashMap = new HashMap();
                            hashMap.put("msgType", 23);
                            hashMap.put(C16398a.f51310e, "当前排队人数：" + orderWorkBean2.getWaitingCount() + "  \n抱歉，当前客服坐席全忙，请耐心等候\n我们将尽快为您服务。");
                            hashMap.put("waitingCount", Integer.valueOf(orderWorkBean2.getWaitingCount()));
                            String queueMessage = JCCoreInterface.getInstance().getJcCoreUserData().getQueueMessage();
                            if (!JCCoreHttpInterface.isNull(queueMessage)) {
                                hashMap.put("queueMessage", queueMessage);
                            }
                            SqlStore store = BaseDb.getInstance().getStore();
                            if (store != null && store.isReady() && (topic = (messagePresenterImpl = MessagePresenterImpl.this).f48665a) != null) {
                                messagePresenterImpl.f48673i = store.msgDraft(topic, Drafty.parseWorkOrder(messagePresenterImpl.f48670f, 1, new Gson().toJson(hashMap)));
                                MessagePresenterImpl messagePresenterImpl3 = MessagePresenterImpl.this;
                                messagePresenterImpl3.m25357a(messagePresenterImpl3.f48673i);
                                MessagePresenterImpl messagePresenterImpl4 = MessagePresenterImpl.this;
                                AbstractC18848f fVar = messagePresenterImpl4.f48668d;
                                final long j = messagePresenterImpl4.f48673i;
                                final MessageActivity messageActivity = (MessageActivity) fVar;
                                if (messageActivity != null) {
                                    messageActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.36
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            Topic topic3 = ((MessagePresenterImpl) MessageActivity.this.f48836s).f48665a;
                                            if (topic3 != null) {
                                                StoredMessage loadMessageById = MessageDb.loadMessageById(topic3, j);
                                                if (loadMessageById.msgType != 21) {
                                                    MessageActivity.this.m25304b(topic3, loadMessageById);
                                                    MessageActivity.this.m25311a(topic3, loadMessageById);
                                                    MessageActivity.this.m25310a(loadMessageById);
                                                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.36.1
                                                        @Override // java.lang.Runnable
                                                        public void run() {
                                                            MessageActivity.this.f48826i.getMessageListView().smoothScrollToPosition(0);
                                                        }
                                                    }, 100L);
                                                    topic3.cleanSendingkey();
                                                }
                                            }
                                        }
                                    });
                                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25297f();
                                } else {
                                    throw null;
                                }
                            } else {
                                return;
                            }
                        } else {
                            MessagePresenterImpl messagePresenterImpl5 = MessagePresenterImpl.this;
                            AbstractC18848f fVar2 = messagePresenterImpl5.f48668d;
                            final long j2 = messagePresenterImpl5.f48673i;
                            final MessageActivity messageActivity2 = (MessageActivity) fVar2;
                            if (messageActivity2 != null) {
                                messageActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.38
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        MsgListAdapter msgListAdapter = MessageActivity.this.f48828k;
                                        msgListAdapter.updateMessagePosition("" + j2);
                                    }
                                });
                            } else {
                                throw null;
                            }
                        }
                        MessagePresenterImpl messagePresenterImpl6 = MessagePresenterImpl.this;
                        Handler handler = messagePresenterImpl6.f48677m;
                        if (handler != null) {
                            handler.postDelayed(messagePresenterImpl6.f48686v, C6240h.f19327a);
                        }
                    } else if (orderWorkBean2.getResultStatus() == 4) {
                        ((MessageActivity) MessagePresenterImpl.this.f48668d).m25297f();
                        MessagePresenterImpl.this.m25352d();
                    } else if (orderWorkBean2.getResultStatus() == 7) {
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("msgType", 30);
                        hashMap2.put(C16398a.f51310e, "抱歉，当前没有客服值班");
                        String queueMessage2 = JCCoreInterface.getInstance().getJcCoreUserData().getQueueMessage();
                        if (!JCCoreHttpInterface.isNull(queueMessage2)) {
                            hashMap2.put("queueMessage", queueMessage2);
                        }
                        SqlStore store2 = BaseDb.getInstance().getStore();
                        if (store2 != null && store2.isReady() && (topic2 = (messagePresenterImpl2 = MessagePresenterImpl.this).f48665a) != null) {
                            final long msgDraft = store2.msgDraft(topic2, Drafty.parseWorkOrder(messagePresenterImpl2.f48670f, 1, new Gson().toJson(hashMap2)));
                            MessagePresenterImpl.this.m25357a(-1L);
                            final MessageActivity messageActivity3 = (MessageActivity) MessagePresenterImpl.this.f48668d;
                            if (messageActivity3 != null) {
                                messageActivity3.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.36
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Topic topic3 = ((MessagePresenterImpl) MessageActivity.this.f48836s).f48665a;
                                        if (topic3 != null) {
                                            StoredMessage loadMessageById = MessageDb.loadMessageById(topic3, msgDraft);
                                            if (loadMessageById.msgType != 21) {
                                                MessageActivity.this.m25304b(topic3, loadMessageById);
                                                MessageActivity.this.m25311a(topic3, loadMessageById);
                                                MessageActivity.this.m25310a(loadMessageById);
                                                new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.36.1
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        MessageActivity.this.f48826i.getMessageListView().smoothScrollToPosition(0);
                                                    }
                                                }, 100L);
                                                topic3.cleanSendingkey();
                                            }
                                        }
                                    }
                                });
                                ((MessageActivity) MessagePresenterImpl.this.f48668d).m25297f();
                                return;
                            }
                            throw null;
                        }
                    } else {
                        Log.e("linkinkService", "" + orderWorkBean2.getResultStatus());
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m25358a(final int i, String str, final int i2, int i3, final StoredMessage storedMessage) {
        File file = new File(str);
        if (this.f48667c == null || !file.exists() || file.length() < 1) {
            JCCoreApplication.showJcToast("文件不存在！");
        } else {
            Luban.compress(this.f48667c, new File(str)).putGear(i3).setMaxSize(140).setMaxWidth(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE).setMaxHeight(800).launch(new OnCompressListener() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.24
                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onError(Throwable th) {
                    Log.e("luban", "onError" + th.toString());
                }

                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onStart() {
                }

                @Override // co.tinode.tinodesdk.basic.advancedluban.OnCompressListener
                public void onSuccess(final File file2) {
                    int i4;
                    int i5 = ((file2.length() / 1024) > 140L ? 1 : ((file2.length() / 1024) == 140L ? 0 : -1));
                    if (i5 <= 0 || (i4 = i2) >= 4) {
                        if (i2 <= 3 || i5 <= 0) {
                            new AsyncTask<Object, Object, Object>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.24.1
                                @Override // android.os.AsyncTask
                                public Object doInBackground(Object[] objArr) {
                                    Topic topic;
                                    String str2;
                                    String str3;
                                    final MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                                    Uri fromFile = Uri.fromFile(file2);
                                    StoredMessage storedMessage2 = storedMessage;
                                    if (messagePresenterImpl != null) {
                                        SqlStore store = BaseDb.getInstance().getStore();
                                        if (messagePresenterImpl.f48667c == null || (topic = messagePresenterImpl.f48665a) == null || !topic.isAttached() || store == null || !store.isReady() || messagePresenterImpl.f48665a == null) {
                                            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
                                        } else {
                                            try {
                                                Bundle fileDetails = JCCoreInterface.getFileDetails(messagePresenterImpl.f48667c, fromFile);
                                                String string = fileDetails.getString("name");
                                                long j = fileDetails.getLong("size");
                                                String string2 = fileDetails.getString("mime");
                                                if (j == 0) {
                                                    String str4 = MessagePresenterImpl.f48664x;
                                                    Log.d(str4, "File size is zero " + fromFile);
                                                } else {
                                                    InputStream openInputStream = messagePresenterImpl.f48667c.getContentResolver().openInputStream(fromFile);
                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                    byte[] bArr = new byte[16384];
                                                    while (true) {
                                                        int read = openInputStream.read(bArr);
                                                        if (read <= 0) {
                                                            break;
                                                        }
                                                        byteArrayOutputStream.write(bArr, 0, read);
                                                    }
                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                                    options.inJustDecodeBounds = true;
                                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                                                    BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                                                    byteArrayInputStream.close();
                                                    int i6 = options.outWidth;
                                                    int i7 = options.outHeight;
                                                    Drafty parseWorkOrder = Drafty.parseWorkOrder(messagePresenterImpl.f48670f, 1, ConstantUtils.PLACEHOLDER_STR_ONE);
                                                    parseWorkOrder.setWorkOrderId(messagePresenterImpl.f48670f);
                                                    parseWorkOrder.insertImage(0, string2, byteArray, i6, i7, string);
                                                    parseWorkOrder.setWorkOrderId(messagePresenterImpl.f48670f);
                                                    if (storedMessage2 != null) {
                                                        parseWorkOrder.attachEnt(SpanFormatter.parseReply(storedMessage2));
                                                    }
                                                    final long msgDraft = store.msgDraft(messagePresenterImpl.f48665a, parseWorkOrder);
                                                    store.msgReady(messagePresenterImpl.f48665a, msgDraft, null);
                                                    ((MessageActivity) messagePresenterImpl.f48668d).m25312a(msgDraft);
                                                    try {
                                                        messagePresenterImpl.f48665a.syncOne(msgDraft, false).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.27
                                                            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                                                ((MessageActivity) MessagePresenterImpl.this.f48668d).m25305b(msgDraft);
                                                                return null;
                                                            }
                                                        });
                                                    } catch (NotConnectedException e) {
                                                        e = e;
                                                        str2 = MessagePresenterImpl.f48664x;
                                                        str3 = "sendMessage -- NotConnectedException";
                                                        Log.d(str2, str3, e);
                                                        openInputStream.close();
                                                        byteArrayOutputStream.close();
                                                        ((MessageActivity) messagePresenterImpl.f48668d).m25305b(msgDraft);
                                                        return null;
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        str2 = MessagePresenterImpl.f48664x;
                                                        str3 = "sendMessage -- Exception";
                                                        Log.d(str2, str3, e);
                                                        openInputStream.close();
                                                        byteArrayOutputStream.close();
                                                        ((MessageActivity) messagePresenterImpl.f48668d).m25305b(msgDraft);
                                                        return null;
                                                    }
                                                    openInputStream.close();
                                                    byteArrayOutputStream.close();
                                                    ((MessageActivity) messagePresenterImpl.f48668d).m25305b(msgDraft);
                                                }
                                            } catch (Exception e3) {
                                                e3.printStackTrace();
                                            }
                                        }
                                        return null;
                                    }
                                    throw null;
                                }
                            }.execute(new Object[0]);
                        } else {
                            JCCoreApplication.showJcToast("文件超出最大限制");
                        }
                    } else if (i4 == 1) {
                        MessagePresenterImpl.this.m25358a(i, file2.getPath(), i2 + 1, 1, storedMessage);
                    } else {
                        MessagePresenterImpl.this.m25358a(i, file2.getPath(), i2 + 1, 4, storedMessage);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m25357a(long j) {
        this.f48673i = j;
        ACache.get(this.f48667c).put("queue" + this.f48670f, "" + j);
    }

    /* renamed from: a */
    public void m25356a(AsyncTask asyncTask) {
        if (this.f48682r == null) {
            this.f48682r = new ArrayList();
        }
        this.f48682r.add(asyncTask);
    }

    /* renamed from: b */
    public void m25354b() {
        ((MessageActivity) this.f48668d).m25298e(1);
        ((C18819b) this.f48669e).m14677a(this.f48670f, new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                ((MessageActivity) MessagePresenterImpl.this.f48668d).m25298e(2);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                if (messagePresenterImpl.f48679o > 0) {
                    ((MessageActivity) messagePresenterImpl.f48668d).m25298e(0);
                }
                MessagePresenterImpl.this.f48671g = (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.2.1
                }.getType());
                if (JCCoreApplication.getAppContext() != null) {
                    if (!JCCoreHttpInterface.isNull(MessagePresenterImpl.this.f48671g.getAssistantIdEncode()) && !JCCoreHttpInterface.isNull(MessagePresenterImpl.this.f48671g.getAssistantLogo())) {
                        ACache.get(JCCoreApplication.getAppContext()).put(MessagePresenterImpl.this.f48671g.getAssistantIdEncode(), MessagePresenterImpl.this.f48671g.getAssistantLogo());
                    }
                    if (!JCCoreHttpInterface.isNull(MessagePresenterImpl.this.f48671g.getCstServiceTinodeIdEncode()) && !JCCoreHttpInterface.isNull(MessagePresenterImpl.this.f48671g.getCstServiceLogo())) {
                        ACache.get(JCCoreApplication.getAppContext()).put(MessagePresenterImpl.this.f48671g.getCstServiceTinodeIdEncode(), MessagePresenterImpl.this.f48671g.getCstServiceLogo());
                    }
                }
                MessageActivity messageActivity = (MessageActivity) MessagePresenterImpl.this.f48668d;
                if (messageActivity != null) {
                    messageActivity.runOnUiThread(new MessageActivity.RunnableC1424832());
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25299e();
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25296g();
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25301d();
                    final MessageActivity messageActivity2 = (MessageActivity) MessagePresenterImpl.this.f48668d;
                    if (messageActivity2 != null) {
                        messageActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.11
                            @Override // java.lang.Runnable
                            public void run() {
                                Topic topic = ((MessagePresenterImpl) MessageActivity.this.f48836s).f48665a;
                                if (topic != null) {
                                    StoredMessageContainer loadCustomerMessage = MessageDb.loadCustomerMessage(topic.getWorkOrderId(), -1L);
                                    if ((loadCustomerMessage.getMessageCount() < 20 && loadCustomerMessage.getList().size() > 0) || (loadCustomerMessage.getList().size() > 0 && StoredTopic.isAllDataLoaded(topic))) {
                                        StoredMessage storedMessage = new StoredMessage();
                                        storedMessage.msgType = -100;
                                        storedMessage.f3987ts = loadCustomerMessage.getList().get(loadCustomerMessage.getList().size() - 1).f3987ts;
                                        loadCustomerMessage.getList().add(storedMessage);
                                    }
                                    for (int i = 0; i < loadCustomerMessage.getList().size(); i++) {
                                        StoredMessage storedMessage2 = loadCustomerMessage.getList().get(i);
                                        MessageActivity.this.m25304b(topic, storedMessage2);
                                        MessageActivity.this.m25311a(topic, storedMessage2);
                                    }
                                    if (MessageActivity.this.f48828k.getItemCount() > 0) {
                                        MessageActivity.this.f48828k.clear();
                                    }
                                    MessageActivity.this.f48828k.addToEnd(loadCustomerMessage.getList());
                                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.11.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            MessageActivity.this.f48826i.getMessageListView().scrollToPosition(0);
                                        }
                                    }, 100L);
                                    MessageActivity.this.m25294i();
                                }
                            }
                        });
                        MessagePresenterImpl.this.m25347i();
                        MessagePresenterImpl messagePresenterImpl2 = MessagePresenterImpl.this;
                        if (messagePresenterImpl2.f48673i > 0 && messagePresenterImpl2.f48671g.getSolveWay() == 1 && MessagePresenterImpl.this.f48671g.getStatus() == 1) {
                            MessagePresenterImpl.this.m25359a(2);
                        }
                        MessagePresenterImpl messagePresenterImpl3 = MessagePresenterImpl.this;
                        if (messagePresenterImpl3.f48672h && messagePresenterImpl3.f48671g.getSolveWay() == 2 && MessagePresenterImpl.this.f48671g.getStatus() == 3 && MessagePresenterImpl.this.f48671g.getStar() <= 0.0f) {
                            MessageActivity messageActivity3 = (MessageActivity) MessagePresenterImpl.this.f48668d;
                            if (messageActivity3 != null) {
                                messageActivity3.runOnUiThread(new MessageActivity.RunnableC1426647());
                                MessagePresenterImpl.this.f48672h = false;
                            } else {
                                throw null;
                            }
                        }
                        if (MessagePresenterImpl.this.f48671g.getType() == 2) {
                            MessagePresenterImpl messagePresenterImpl4 = MessagePresenterImpl.this;
                            AbstractC18848f fVar = messagePresenterImpl4.f48668d;
                            int status = messagePresenterImpl4.f48671g.getStatus();
                            MessageActivity messageActivity4 = (MessageActivity) fVar;
                            if (messageActivity4 != null) {
                                messageActivity4.runOnUiThread(new MessageActivity.RunnableC1424127(status));
                                return;
                            }
                            throw null;
                        }
                        MessagePresenterImpl.this.m25360a();
                        return;
                    }
                    throw null;
                }
                throw null;
            }
        });
    }

    /* renamed from: c */
    public long m25353c() {
        SqlStore store;
        StoredMessage storedMessage;
        ACache aCache = ACache.get(this.f48667c);
        String asString = aCache.getAsString("queue" + this.f48670f);
        if (JCCoreHttpInterface.isNull(asString)) {
            return -1L;
        }
        long parseLong = Long.parseLong(asString);
        if (parseLong >= 1 && (store = BaseDb.getInstance().getStore()) != null && store.isReady() && (storedMessage = (StoredMessage) store.getMessageById(this.f48665a, parseLong)) != null && storedMessage.msgType == 23) {
            return parseLong;
        }
        return -1L;
    }

    /* renamed from: d */
    public void m25352d() {
        ((C18819b) this.f48669e).m14677a(this.f48670f, new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.3
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                MessagePresenterImpl.this.f48671g = (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.3.1
                }.getType());
                MessageActivity messageActivity = (MessageActivity) MessagePresenterImpl.this.f48668d;
                if (messageActivity != null) {
                    messageActivity.runOnUiThread(new MessageActivity.RunnableC1424832());
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25299e();
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25296g();
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25301d();
                    MessagePresenterImpl.this.m25347i();
                    MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                    if (messagePresenterImpl.f48672h && messagePresenterImpl.f48671g.getSolveWay() == 2 && MessagePresenterImpl.this.f48671g.getStatus() == 3 && MessagePresenterImpl.this.f48671g.getStar() <= 0.0f) {
                        MessageActivity messageActivity2 = (MessageActivity) MessagePresenterImpl.this.f48668d;
                        if (messageActivity2 != null) {
                            messageActivity2.runOnUiThread(new MessageActivity.RunnableC1426647());
                            MessagePresenterImpl.this.f48672h = false;
                        } else {
                            throw null;
                        }
                    }
                    if (MessagePresenterImpl.this.f48671g.getType() == 2) {
                        MessagePresenterImpl messagePresenterImpl2 = MessagePresenterImpl.this;
                        AbstractC18848f fVar = messagePresenterImpl2.f48668d;
                        int status = messagePresenterImpl2.f48671g.getStatus();
                        MessageActivity messageActivity3 = (MessageActivity) fVar;
                        if (messageActivity3 != null) {
                            messageActivity3.runOnUiThread(new MessageActivity.RunnableC1424127(status));
                            return;
                        }
                        throw null;
                    }
                    MessagePresenterImpl.this.m25360a();
                    return;
                }
                throw null;
            }
        });
    }

    /* renamed from: e */
    public boolean m25351e() {
        OrderWorkBean orderWorkBean = this.f48671g;
        if (orderWorkBean != null && this.f48673i <= 0) {
            return (orderWorkBean.getStatus() == 1 || this.f48671g.getStatus() == 2) && this.f48671g.getSolveWay() == 1;
        }
        return false;
    }

    /* renamed from: f */
    public boolean m25350f() {
        OrderWorkBean orderWorkBean = this.f48671g;
        if (orderWorkBean == null) {
            return false;
        }
        return (orderWorkBean.getStatus() == 1 || this.f48671g.getStatus() == 2) && this.f48671g.getSolveWay() == 1;
    }

    /* renamed from: g */
    public boolean m25349g() {
        OrderWorkBean orderWorkBean;
        return JCCoreInterface.getInstance().getJcCoreUserData().getWorkOrderQueueWay() == 1 && this.f48673i > 0 && (orderWorkBean = this.f48671g) != null && orderWorkBean.getSolveWay() == 1 && this.f48671g.getStatus() == 1;
    }

    /* renamed from: h */
    public void m25348h() {
        Topic topic = this.f48665a;
        if (topic != null) {
            topic.noteRead();
        }
    }

    /* renamed from: i */
    public void m25347i() {
        if (this.f48671g != null) {
            String str = Tinode.TOPIC_USR_PREFIX + this.f48671g.getCstServiceTinodeIdEncode();
            Topic topic = this.f48665a;
            if (topic == null || !topic.getName().equals(str)) {
                Topic topic2 = this.f48665a;
                if (topic2 != null) {
                    topic2.leave();
                }
                TopicData workOrderData = TopicData.getWorkOrderData(str, this.f48671g.getId());
                Topic topic3 = Cache.getTinode().getTopic(workOrderData);
                this.f48665a = topic3;
                if (topic3 == null) {
                    Cache.getTinode();
                    Topic newTopicTmp = Tinode.newTopicTmp(workOrderData, null);
                    this.f48666b = newTopicTmp;
                    if (newTopicTmp != null) {
                        newTopicTmp.subscribe(null, newTopicTmp.getMetaGetBuilder().withGetDesc().withGetSub().build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.7
                            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                                MsgServerCtrl msgServerCtrl;
                                if (!(serverMessage == null || (msgServerCtrl = serverMessage.ctrl) == null || msgServerCtrl.code != 304)) {
                                    Topic topic4 = MessagePresenterImpl.this.f48666b;
                                    if (topic4 == null) {
                                        return null;
                                    }
                                    topic4.reSubscribe();
                                }
                                Activity activity = MessagePresenterImpl.this.f48667c;
                                if (activity != null && !activity.isFinishing() && !MessagePresenterImpl.this.f48667c.isDestroyed()) {
                                    MessagePresenterImpl.this.f48667c.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.7.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            final MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                                            final TopicData workOrderData2 = TopicData.getWorkOrderData(messagePresenterImpl.f48666b.getName(), MessagePresenterImpl.this.f48666b.getWorkOrderId());
                                            CountDownTimer countDownTimer = messagePresenterImpl.f48683s;
                                            if (countDownTimer != null) {
                                                countDownTimer.cancel();
                                            }
                                            messagePresenterImpl.f48683s = new CountDownTimer(10000L, 600L) { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.9
                                                @Override // android.os.CountDownTimer
                                                public void onFinish() {
                                                    JCCoreApplication.showJcToast("订阅失败");
                                                }

                                                @Override // android.os.CountDownTimer
                                                public void onTick(long j) {
                                                    Topic topic5 = Cache.getTinode().getTopic(workOrderData2);
                                                    if (topic5 != null) {
                                                        CountDownTimer countDownTimer2 = MessagePresenterImpl.this.f48683s;
                                                        if (countDownTimer2 != null) {
                                                            countDownTimer2.cancel();
                                                        }
                                                        MessagePresenterImpl messagePresenterImpl2 = MessagePresenterImpl.this;
                                                        messagePresenterImpl2.f48665a = topic5;
                                                        topic5.setListener(messagePresenterImpl2);
                                                        MessagePresenterImpl.this.m25346j();
                                                    }
                                                }
                                            }.start();
                                        }
                                    });
                                }
                                return null;
                            }
                        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.8
                            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                            public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                                Log.e("我失败了", "" + e);
                                return null;
                            }
                        });
                        return;
                    }
                    return;
                }
                topic3.setListener(this);
                m25346j();
            }
        }
    }

    /* renamed from: j */
    public void m25346j() {
        Topic topic = this.f48665a;
        if (topic != null && !topic.isAttached() && Cache.getTinode().isConnected()) {
            this.f48665a.cleanSendingkey();
            Topic topic2 = this.f48665a;
            topic2.subscribe(null, topic2.getMetaGetBuilder().withGetDesc().withGetSub().withGetData().withGetDel().build()).thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.5
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    MsgServerCtrl msgServerCtrl;
                    Topic topic3;
                    if (serverMessage == null || (msgServerCtrl = serverMessage.ctrl) == null || msgServerCtrl.code != 304 || (topic3 = MessagePresenterImpl.this.f48665a) == null) {
                        return null;
                    }
                    topic3.reSubscribe();
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.6
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                    Log.e("我失败了", "" + e);
                    return null;
                }
            });
        }
    }

    /* renamed from: k */
    public void m25345k() {
        OrderWorkBean orderWorkBean = this.f48671g;
        if (orderWorkBean != null && orderWorkBean.getSolveWay() != 1 && this.f48671g.getSolveWay() == 2 && this.f48671g.getStatus() == 1) {
            if (this.f48675k < 1) {
                Handler handler = this.f48678n;
                if (handler != null) {
                    handler.postDelayed(this.f48685u, C6240h.f19327a);
                    return;
                }
                return;
            }
            ((C18819b) this.f48669e).m14675b(this.f48670f, this.f48671g.getUserTinodeIdEncode(), this.f48671g.getCstServiceTinodeIdEncode(), new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.20
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    Log.e(MessagePresenterImpl.f48664x, "取消工单失败");
                    if (i == 100302) {
                        MessagePresenterImpl.this.m25352d();
                        return;
                    }
                    MessagePresenterImpl messagePresenterImpl = MessagePresenterImpl.this;
                    Handler handler2 = messagePresenterImpl.f48678n;
                    if (handler2 != null) {
                        handler2.postDelayed(messagePresenterImpl.f48685u, C6240h.f19327a);
                    }
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    MessagePresenterImpl.this.f48671g.setStatus(5);
                    MessagePresenterImpl.this.m25352d();
                }
            });
        }
    }

    /* renamed from: l */
    public void m25344l() {
        if (m25349g()) {
            ((MessageActivity) this.f48668d).m25295h();
            AbstractC18818a aVar = this.f48669e;
            RequestCallback requestCallback = new RequestCallback() { // from class: com.toad.jccustomer.presenter.MessagePresenterImpl.23
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25307b();
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25315a();
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    MessagePresenterImpl.this.m25357a(0L);
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25307b();
                    ((MessageActivity) MessagePresenterImpl.this.f48668d).m25315a();
                }
            };
            C18819b bVar = (C18819b) aVar;
            if (bVar != null) {
                bVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.DELETE, "/application/api/work/queue/delete", null)).mo8430a(requestCallback);
                return;
            }
            throw null;
        }
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onData(MsgServerData msgServerData) {
        super.onData(msgServerData);
        if (msgServerData != null) {
            final StoredMessage storedMessage = new StoredMessage(msgServerData);
            if (this.f48675k < 0) {
                this.f48676l = 1;
            } else {
                int i = storedMessage.msgType;
                if (i == 24) {
                    final MessageActivity messageActivity = (MessageActivity) this.f48668d;
                    if (messageActivity != null) {
                        messageActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.14
                            @Override // java.lang.Runnable
                            public void run() {
                                MessageActivity.this.f48826i.getChatInputView().setReplyMessage(null);
                            }
                        });
                    } else {
                        throw null;
                    }
                } else if (i == 25) {
                    m25354b();
                } else if (i != 26) {
                    if (i == 29) {
                        final MessageActivity messageActivity2 = (MessageActivity) this.f48668d;
                        if (messageActivity2 != null) {
                            messageActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.14
                                @Override // java.lang.Runnable
                                public void run() {
                                    MessageActivity.this.f48826i.getChatInputView().setReplyMessage(null);
                                }
                            });
                        } else {
                            throw null;
                        }
                    }
                }
                m25352d();
            }
            final MessageActivity messageActivity3 = (MessageActivity) this.f48668d;
            if (messageActivity3 != null) {
                messageActivity3.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.15
                    @Override // java.lang.Runnable
                    public void run() {
                        MessageActivity messageActivity4 = MessageActivity.this;
                        Topic topic = ((MessagePresenterImpl) messageActivity4.f48836s).f48665a;
                        if (topic != null) {
                            StoredMessage storedMessage2 = (StoredMessage) messageActivity4.f48828k.getFirstMessage();
                            if (storedMessage2 == null || storedMessage.f3987ts.after(storedMessage2.f3987ts)) {
                                MessageActivity.this.m25304b(topic, storedMessage);
                                MessageActivity.this.m25311a(topic, storedMessage);
                                if (storedMessage2 == null) {
                                    StoredMessage storedMessage3 = new StoredMessage();
                                    storedMessage3.msgType = -100;
                                    storedMessage3.f3987ts = storedMessage.f3987ts;
                                    MessageActivity.this.m25304b(topic, storedMessage3);
                                    MessageActivity.this.f48828k.addToStart(storedMessage3, false);
                                }
                                MessageActivity.this.f48828k.addToStart(storedMessage, true);
                                new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.15.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        MessageActivity.this.f48826i.getMessageListView().smoothScrollToPosition(0);
                                    }
                                }, 100L);
                                MessageActivity.this.m25294i();
                                return;
                            }
                            Log.e("旧息消息", "" + storedMessage.seq + ConstantUtils.PLACEHOLDER_STR_TWO + storedMessage.f3987ts + ConstantUtils.PLACEHOLDER_STR_ONE + storedMessage.content);
                        }
                    }
                });
                return;
            }
            throw null;
        }
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onInfo(MsgServerInfo msgServerInfo) {
        final MessageActivity messageActivity = (MessageActivity) this.f48668d;
        if (messageActivity != null) {
            messageActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.26
                @Override // java.lang.Runnable
                public void run() {
                    MessageActivity messageActivity2 = MessageActivity.this;
                    Topic topic = ((MessagePresenterImpl) messageActivity2.f48836s).f48665a;
                    if (topic != null) {
                        for (StoredMessage storedMessage : messageActivity2.f48828k.getMessageList()) {
                            if (storedMessage.getMessageStatus() != IMessage.MessageStatus.SEND_READ) {
                                MessageActivity.this.m25311a(topic, storedMessage);
                            }
                        }
                        MessageActivity.this.f48828k.notifyDataSetChanged();
                    }
                }
            });
            return;
        }
        throw null;
    }

    @Override // co.tinode.tinodesdk.ComTopic.ComListener, co.tinode.tinodesdk.Topic.JcTopicListener
    public void onMeta(MsgServerMeta<VxCard, PrivateType, VxCard, PrivateType> msgServerMeta) {
        super.onMeta(msgServerMeta);
        if (!(msgServerMeta == null || msgServerMeta.desc == null)) {
            ((MessageActivity) this.f48668d).m25299e();
            final MessageActivity messageActivity = (MessageActivity) this.f48668d;
            if (messageActivity != null) {
                messageActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.MessageActivity.51
                    @Override // java.lang.Runnable
                    public void run() {
                        MessageActivity.this.f48828k.notifyDataSetChanged();
                    }
                });
            } else {
                throw null;
            }
        }
        if (msgServerMeta.sub != null && this.f48679o < 1) {
            ((MessageActivity) this.f48668d).m25298e(0);
        }
        m25348h();
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onOnline(boolean z) {
        ((MessageActivity) this.f48668d).m25296g();
    }

    @Override // co.tinode.tinodesdk.Topic.JcTopicListener
    public void onPres(MsgServerPres msgServerPres) {
        super.onPres(msgServerPres);
        ((MessageActivity) this.f48668d).m25296g();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104 A[Catch: IOException -> 0x010c, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x010c, blocks: (B:26:0x00a2, B:33:0x00bc, B:36:0x00c6, B:52:0x00e9, B:60:0x0104), top: B:109:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0185 A[Catch: IOException -> 0x0180, TryCatch #1 {IOException -> 0x0180, blocks: (B:72:0x016e, B:76:0x0185, B:77:0x018b, B:79:0x01a7, B:84:0x01b2, B:85:0x01e5, B:87:0x01eb, B:88:0x01ef, B:90:0x0213, B:91:0x021a, B:92:0x023e, B:93:0x0246, B:95:0x024a, B:97:0x024f), top: B:104:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a7 A[Catch: IOException -> 0x0180, TryCatch #1 {IOException -> 0x0180, blocks: (B:72:0x016e, B:76:0x0185, B:77:0x018b, B:79:0x01a7, B:84:0x01b2, B:85:0x01e5, B:87:0x01eb, B:88:0x01ef, B:90:0x0213, B:91:0x021a, B:92:0x023e, B:93:0x0246, B:95:0x024a, B:97:0x024f), top: B:104:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b2 A[Catch: IOException -> 0x0180, TryCatch #1 {IOException -> 0x0180, blocks: (B:72:0x016e, B:76:0x0185, B:77:0x018b, B:79:0x01a7, B:84:0x01b2, B:85:0x01e5, B:87:0x01eb, B:88:0x01ef, B:90:0x0213, B:91:0x021a, B:92:0x023e, B:93:0x0246, B:95:0x024a, B:97:0x024f), top: B:104:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023e A[Catch: IOException -> 0x0180, TryCatch #1 {IOException -> 0x0180, blocks: (B:72:0x016e, B:76:0x0185, B:77:0x018b, B:79:0x01a7, B:84:0x01b2, B:85:0x01e5, B:87:0x01eb, B:88:0x01ef, B:90:0x0213, B:91:0x021a, B:92:0x023e, B:93:0x0246, B:95:0x024a, B:97:0x024f), top: B:104:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024f A[Catch: IOException -> 0x0180, TRY_LEAVE, TryCatch #1 {IOException -> 0x0180, blocks: (B:72:0x016e, B:76:0x0185, B:77:0x018b, B:79:0x01a7, B:84:0x01b2, B:85:0x01e5, B:87:0x01eb, B:88:0x01ef, B:90:0x0213, B:91:0x021a, B:92:0x023e, B:93:0x0246, B:95:0x024a, B:97:0x024f), top: B:104:0x016e }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25355a(java.lang.String r28, co.tinode.tinodesdk.p041db.StoredMessage r29) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.presenter.MessagePresenterImpl.m25355a(java.lang.String, co.tinode.tinodesdk.db.StoredMessage):void");
    }
}
