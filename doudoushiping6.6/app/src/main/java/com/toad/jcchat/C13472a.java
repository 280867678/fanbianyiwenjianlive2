package com.toad.jcchat;

import android.app.Activity;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.PromisedReply;
import co.tinode.tinodesdk.SPUtils;
import co.tinode.tinodesdk.ServerResponseException;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.GroupBean;
import co.tinode.tinodesdk.model.JCCoreUserData;
import co.tinode.tinodesdk.model.MsgServerCtrl;
import co.tinode.tinodesdk.model.MsgServerData;
import co.tinode.tinodesdk.model.MsgServerInfo;
import co.tinode.tinodesdk.model.MsgServerMeta;
import co.tinode.tinodesdk.model.MsgServerPres;
import co.tinode.tinodesdk.model.PromisedMessage;
import co.tinode.tinodesdk.model.ServerMessage;
import co.tinode.tinodesdk.model.Subscription;
import co.tinode.tinodesdk.model.TopicData;
import co.tinode.tinodesdk.model.VCard;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jcchat.bean.FriendRequestBean;
import com.toad.jcchat.p397a.AbstractC13495b;
import com.toad.jcchat.p397a.AbstractC13498e;
import com.toad.jcchat.p397a.AbstractC13499f;
import com.toad.jcchat.view.MessageActivity;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p477jc.chat.p478a.C18767b;

/* renamed from: com.toad.jcchat.a */
/* loaded from: classes5.dex */
public class C13472a extends Tinode.EventListener {

    /* renamed from: a */
    public static final String f47082a = "HH:mm";

    /* renamed from: c */
    private static final String f47083c = "com.toad.jcchat.a";

    /* renamed from: d */
    private static C13472a f47084d;

    /* renamed from: e */
    private static SimpleDateFormat f47085e;

    /* renamed from: b */
    CountDownTimer f47086b;

    /* renamed from: f */
    private HashMap<String, JCCoreUserData> f47087f;

    /* renamed from: g */
    private List<JCCoreUserData> f47088g;

    /* renamed from: h */
    private List<GroupBean> f47089h;

    /* renamed from: i */
    private List<Topic> f47090i;

    /* renamed from: k */
    private Topic f47092k;

    /* renamed from: l */
    private List<String> f47093l;

    /* renamed from: m */
    private AbstractC13498e f47094m;

    /* renamed from: n */
    private AbstractC13495b f47095n;

    /* renamed from: j */
    private int f47091j = 0;

    /* renamed from: o */
    private int f47096o = 0;

    /* renamed from: a */
    public static C13472a m26100a() {
        if (f47084d == null) {
            f47084d = new C13472a();
        }
        Cache.getTinode().setListener(f47084d);
        return f47084d;
    }

    /* renamed from: b */
    public static SimpleDateFormat m26065b() {
        if (f47085e == null) {
            f47085e = new SimpleDateFormat("HH:mm");
        }
        return f47085e;
    }

    /* renamed from: a */
    public JCCoreUserData m26071a(String str) {
        if (this.f47088g != null && !JCCoreHttpInterface.isNull(str)) {
            for (JCCoreUserData jCCoreUserData : this.f47088g) {
                if (("" + jCCoreUserData.getId()).equals(str)) {
                    return jCCoreUserData;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C13472a m26077a(AbstractC13498e eVar) {
        this.f47094m = eVar;
        return this;
    }

    /* renamed from: a */
    public String m26066a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        String str = "" + JCCoreInterface.getInstance().getJcCoreUserData().getTinodeIdDecode();
        Iterator<String> keys = jSONObject.keys();
        StringBuffer stringBuffer = new StringBuffer();
        while (keys.hasNext()) {
            if (stringBuffer.toString().length() > 0) {
                stringBuffer.append(C16737c.f52602r);
            }
            String next = keys.next();
            if (str.equals("" + next)) {
                stringBuffer.append("您");
            } else {
                try {
                    stringBuffer.append(jSONObject.getString(next));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public void m26099a(int i) {
        this.f47096o = i;
    }

    /* renamed from: a */
    public void m26098a(int i, int i2, RequestCallback requestCallback) {
        new C18767b().mo14701a(i, i2, requestCallback);
    }

    /* renamed from: a */
    public void m26097a(long j) {
        new C18767b().m14683c(j, new RequestCallback() { // from class: com.toad.jcchat.a.14
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13472a.this.f47091j = 0;
                if (C13472a.this.f47094m != null) {
                    C13472a.this.f47094m.mo26017b();
                }
            }
        });
    }

    /* renamed from: a */
    public void m26096a(long j, int i, RequestCallback requestCallback) {
        new C18767b().mo14700a(j, i, requestCallback);
    }

    /* renamed from: a */
    public void m26095a(long j, RequestCallback requestCallback) {
        new C18767b().mo14697a(j, requestCallback);
    }

    /* renamed from: a */
    public void m26094a(long j, String str, String str2, RequestCallback requestCallback) {
        new C18767b().mo14686b(j, str, str2, requestCallback);
    }

    /* renamed from: a */
    public void m26093a(long j, Long[] lArr, int i, RequestCallback requestCallback) {
        new C18767b().mo14694a(j, lArr, i, requestCallback);
    }

    /* renamed from: a */
    public void m26092a(long j, Long[] lArr, RequestCallback requestCallback) {
        new C18767b().mo14693a(j, lArr, requestCallback);
    }

    /* renamed from: a */
    public void m26091a(Activity activity) {
        activity.startActivity(new Intent(activity, MainActivity.class));
    }

    /* renamed from: a */
    public void m26090a(final Activity activity, final Topic topic, final AbstractC13499f fVar) {
        Topic topic2 = this.f47092k;
        if (topic2 == null || !topic2.isAttached()) {
            this.f47092k = topic;
            activity.startActivity(new Intent(activity, MessageActivity.class));
            if (fVar != null) {
                fVar.mo25620a();
                return;
            }
            return;
        }
        this.f47092k.leave().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.a.15
            /* renamed from: a */
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                Log.e("取消订阅", "成功");
                Activity activity2 = activity;
                if (activity2 == null || activity2.isFinishing() || activity.isDestroyed()) {
                    AbstractC13499f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.mo25619a(400, "取消订阅异常");
                    }
                    return null;
                }
                C13472a.this.f47092k = topic;
                activity.startActivity(new Intent(activity, MessageActivity.class));
                AbstractC13499f fVar3 = fVar;
                if (fVar3 != null) {
                    fVar3.mo25620a();
                }
                return null;
            }
        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jcchat.a.16
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                Log.e("取消订阅", "失败");
                AbstractC13499f fVar2 = fVar;
                if (fVar2 == null) {
                    return null;
                }
                fVar2.mo25619a(400, "取消订阅失败");
                return null;
            }
        });
    }

    /* renamed from: a */
    public void m26089a(final Activity activity, GroupBean groupBean, final AbstractC13499f fVar) {
        final TopicData group2Object = TopicData.group2Object(groupBean.getId(), groupBean.getLogo(), groupBean.getName(), groupBean.getTopic());
        Topic topic = Cache.getTinode().getTopic(group2Object);
        if (topic == null) {
            Cache.getTinode();
            Tinode.newTopicTmp(group2Object, null).subscribeNoGetData().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.a.5
                /* renamed from: a */
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Log.e("临时会话", "订阅成功");
                    Activity activity2 = activity;
                    if (activity2 == null || activity2.isFinishing() || activity.isDestroyed()) {
                        AbstractC13499f fVar2 = fVar;
                        if (fVar2 != null) {
                            fVar2.mo25619a(400, "订阅失败");
                        }
                        return null;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.a.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C134885 r0 = C134885.this;
                            C13472a.this.m26087a(activity, group2Object, fVar);
                        }
                    });
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jcchat.a.6
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public PromisedReply<ServerMessage> onFailure(Exception exc) {
                    Log.e("临时会话", "订阅失败" + exc.toString());
                    if (exc instanceof ServerResponseException) {
                        ServerResponseException serverResponseException = (ServerResponseException) exc;
                        AbstractC13499f fVar2 = fVar;
                        if (fVar2 == null) {
                            return null;
                        }
                        fVar2.mo25619a(serverResponseException.getCode(), serverResponseException.getMessage());
                        return null;
                    }
                    AbstractC13499f fVar3 = fVar;
                    if (fVar3 == null) {
                        return null;
                    }
                    fVar3.mo25619a(400, "订阅失败");
                    return null;
                }
            });
            return;
        }
        m26063b(activity, topic, fVar);
    }

    /* renamed from: a */
    public void m26088a(final Activity activity, JCCoreUserData jCCoreUserData, final AbstractC13499f fVar) {
        final TopicData user2Object = TopicData.user2Object(jCCoreUserData);
        Topic topic = Cache.getTinode().getTopic(user2Object);
        if (topic == null) {
            Cache.getTinode();
            Tinode.newTopicTmp(user2Object, null).subscribeNoGetData().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.a.3
                /* renamed from: a */
                public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                    Log.e("临时会话", "订阅成功" + user2Object.topicType);
                    Activity activity2 = activity;
                    if (activity2 == null || activity2.isFinishing() || activity.isDestroyed()) {
                        AbstractC13499f fVar2 = fVar;
                        if (fVar2 != null) {
                            fVar2.mo25619a(400, "订阅失败");
                        }
                        return null;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: com.toad.jcchat.a.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C134853 r0 = C134853.this;
                            C13472a.this.m26087a(activity, user2Object, fVar);
                        }
                    });
                    return null;
                }
            }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jcchat.a.4
                @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
                public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                    Log.e("临时会话", "订阅失败");
                    AbstractC13499f fVar2 = fVar;
                    if (fVar2 == null) {
                        return null;
                    }
                    fVar2.mo25619a(400, "订阅失败");
                    return null;
                }
            });
            return;
        }
        m26063b(activity, topic, fVar);
    }

    /* renamed from: a */
    public void m26087a(final Activity activity, final TopicData topicData, final AbstractC13499f fVar) {
        CountDownTimer countDownTimer = this.f47086b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f47086b = new CountDownTimer(10000L, 1000L) { // from class: com.toad.jcchat.a.7
            @Override // android.os.CountDownTimer
            public void onFinish() {
                AbstractC13499f fVar2 = fVar;
                if (fVar2 != null) {
                    fVar2.mo25619a(400, "订阅失败");
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                Topic topic = Cache.getTinode().getTopic(topicData);
                if (topic != null) {
                    C13472a.this.m26063b(activity, topic, fVar);
                    CountDownTimer countDownTimer2 = C13472a.this.f47086b;
                    if (countDownTimer2 != null) {
                        countDownTimer2.cancel();
                    }
                }
            }
        }.start();
    }

    /* renamed from: a */
    public void m26086a(SpannableString spannableString, String str, String str2, int i) {
        if (str.contains(str2)) {
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new ForegroundColorSpan(i), indexOf, str2.length() + indexOf, 17);
        }
    }

    /* renamed from: a */
    public void m26085a(Topic topic) {
        this.f47092k = topic;
    }

    /* renamed from: a */
    public void m26084a(Topic topic, long j, RequestCallback requestCallback) {
        new C18767b().mo14698a(topic.getGroupId(), j, requestCallback);
    }

    /* renamed from: a */
    public void m26083a(final Topic topic, final RequestCallback requestCallback) {
        topic.del().thenApply(new PromisedReply.SuccessListener<PromisedMessage>() { // from class: com.toad.jcchat.a.8
            /* renamed from: a */
            public PromisedReply<PromisedMessage> onSuccess(PromisedMessage promisedMessage) {
                Log.e("删除群组结果", "成功 ");
                new C18767b().mo14698a(topic.getGroupId(), JCCoreInterface.getInstance().getJcCoreUserData().getId(), requestCallback);
                return null;
            }
        }, new PromisedReply.FailureListener<PromisedMessage>() { // from class: com.toad.jcchat.a.9
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public <E extends Exception> PromisedReply<PromisedMessage> onFailure(E e) {
                Log.e("删除群组结果", "失败" + e.getMessage());
                new C18767b().mo14698a(topic.getGroupId(), JCCoreInterface.getInstance().getJcCoreUserData().getId(), requestCallback);
                return null;
            }
        });
    }

    /* renamed from: a */
    public void m26082a(RequestCallback requestCallback) {
        new C18767b().mo14692a(requestCallback);
    }

    /* renamed from: a */
    public void m26081a(GroupBean groupBean, RequestCallback requestCallback) {
        new C18767b().mo14696a(groupBean.getId(), groupBean.getName(), groupBean.getOwner(), requestCallback);
    }

    /* renamed from: a */
    public void m26080a(JCCoreUserData jCCoreUserData) {
        if (!(this.f47088g == null || jCCoreUserData == null)) {
            for (int i = 0; i < this.f47088g.size(); i++) {
                if (this.f47088g.get(i).getId() == jCCoreUserData.getId()) {
                    this.f47088g.set(i, jCCoreUserData);
                    Topic topic = Cache.getTinode().getTopic(TopicData.user2Object(jCCoreUserData));
                    if (topic != null) {
                        topic.updateVCard("" + jCCoreUserData.getId(), jCCoreUserData.getNickname(), jCCoreUserData.getLogo());
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m26079a(JCCoreUserData jCCoreUserData, RequestCallback requestCallback) {
        new C18767b().mo14695a(jCCoreUserData.getId(), jCCoreUserData.getName(), jCCoreUserData.getTinodeIdEncode(), requestCallback);
    }

    /* renamed from: a */
    public void m26078a(AbstractC13495b bVar) {
        this.f47095n = bVar;
    }

    /* renamed from: a */
    public void m26072a(FriendRequestBean friendRequestBean, int i, RequestCallback requestCallback) {
        new C18767b().mo14699a(friendRequestBean.getId(), friendRequestBean.getApplicantId(), friendRequestBean.getGroupsId(), i, friendRequestBean.getType(), requestCallback);
    }

    /* renamed from: a */
    public void m26070a(String str, RequestCallback requestCallback) {
        new C18767b().uploadFile(str, requestCallback);
    }

    /* renamed from: a */
    public void m26069a(String str, String str2, long[] jArr, RequestCallback requestCallback) {
        new C18767b().mo14689a(str, str2, jArr, requestCallback);
    }

    /* renamed from: a */
    public void m26068a(HashMap<String, Object> hashMap, RequestCallback requestCallback) {
        new C18767b().mo14688a(hashMap, requestCallback);
    }

    /* renamed from: a */
    public void m26067a(List<String> list) {
        this.f47093l = list;
    }

    /* renamed from: b */
    public JCCoreUserData m26060b(String str) {
        if (this.f47088g != null && !JCCoreHttpInterface.isNull(str)) {
            for (JCCoreUserData jCCoreUserData : this.f47088g) {
                if (("" + jCCoreUserData.getTinodeIdEncode()).equals(str)) {
                    return jCCoreUserData;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m26064b(long j, RequestCallback requestCallback) {
        new C18767b().mo14687b(j, requestCallback);
    }

    /* renamed from: b */
    public void m26063b(final Activity activity, final Topic topic, final AbstractC13499f fVar) {
        Topic topic2 = this.f47092k;
        if (topic2 == null || !topic2.isAttached()) {
            this.f47092k = topic;
            if (fVar != null) {
                fVar.mo25620a();
                return;
            }
            return;
        }
        this.f47092k.leave().thenApply(new PromisedReply.SuccessListener<ServerMessage>() { // from class: com.toad.jcchat.a.17
            /* renamed from: a */
            public PromisedReply<ServerMessage> onSuccess(ServerMessage serverMessage) {
                Log.e("取消订阅", "成功");
                Activity activity2 = activity;
                if (activity2 == null || activity2.isFinishing() || activity.isDestroyed()) {
                    AbstractC13499f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.mo25619a(400, "取消订阅异常");
                    }
                    return null;
                }
                C13472a.this.f47092k = topic;
                AbstractC13499f fVar3 = fVar;
                if (fVar3 != null) {
                    fVar3.mo25620a();
                }
                return null;
            }
        }, new PromisedReply.FailureListener<ServerMessage>() { // from class: com.toad.jcchat.a.2
            @Override // co.tinode.tinodesdk.PromisedReply.FailureListener
            public <E extends Exception> PromisedReply<ServerMessage> onFailure(E e) {
                Log.e("取消订阅", "失败");
                AbstractC13499f fVar2 = fVar;
                if (fVar2 == null) {
                    return null;
                }
                fVar2.mo25619a(400, "取消订阅失败");
                return null;
            }
        });
    }

    /* renamed from: b */
    public void m26062b(JCCoreUserData jCCoreUserData) {
        Topic topic = this.f47092k;
        if (topic != null && topic.isGrpType()) {
            Subscription subscriptionNoCreate = this.f47092k.getSubscriptionNoCreate(Tinode.TOPIC_USR_PREFIX + jCCoreUserData.getTinodeIdEncode());
            if (subscriptionNoCreate != null) {
                VCard vCard = (VCard) subscriptionNoCreate.pub;
                if (vCard == null) {
                    vCard = new VCard();
                }
                vCard.appuid = "" + jCCoreUserData.getId();
                vCard.f3996fn = jCCoreUserData.getNickname();
                vCard.name = jCCoreUserData.getName();
                if (vCard.photo == null) {
                    vCard.photo = new VCard.Photo();
                }
                vCard.photo.url = jCCoreUserData.getLogo();
                this.f47092k.updateUser(subscriptionNoCreate);
            }
        }
    }

    /* renamed from: b */
    public void m26059b(String str, RequestCallback requestCallback) {
        new C18767b().mo14681c(str, requestCallback);
    }

    /* renamed from: c */
    public C13472a m26058c() {
        m26100a().m26034y();
        m26100a().m26043p();
        m26100a().m26039t();
        m26100a().m26038u();
        m26100a().m26042q();
        m26100a().m26053f();
        m26100a().m26051h();
        m26100a().m26041r();
        return this;
    }

    /* renamed from: c */
    public void m26057c(String str, RequestCallback requestCallback) {
        new C18767b().mo14684b(str, requestCallback);
    }

    /* renamed from: d */
    public Topic m26056d() {
        return this.f47092k;
    }

    /* renamed from: d */
    public void m26055d(String str, RequestCallback requestCallback) {
        new C18767b().mo14690a(str, requestCallback);
    }

    /* renamed from: e */
    public Topic m26054e() {
        if (JCCoreHttpInterface.isNull(JCCoreInterface.getTopic())) {
            return null;
        }
        return Cache.getTinode().getTopic(TopicData.getChatWorldData(JCCoreInterface.getTopic()));
    }

    /* renamed from: f */
    public void m26053f() {
        Topic e = m26054e();
        if (e != null) {
            e.delLocalMessage(false);
        }
    }

    /* renamed from: g */
    public List<String> m26052g() {
        return this.f47093l;
    }

    /* renamed from: h */
    public void m26051h() {
        String str = "friendlist_" + JCCoreInterface.getInstance().getJcCoreUserData().getId();
        String str2 = "" + SPUtils.getData(str, "");
        if (!JCCoreHttpInterface.isNull(str2)) {
            this.f47088g = (List) new Gson().fromJson(str2, new TypeToken<List<JCCoreUserData>>() { // from class: com.toad.jcchat.a.1
            }.getType());
        }
    }

    /* renamed from: i */
    public void m26050i() {
        if (this.f47088g != null) {
            SPUtils.putData("friendlist_" + JCCoreInterface.getInstance().getJcCoreUserData().getId(), new Gson().toJson(this.f47088g));
        }
    }

    /* renamed from: j */
    public List<JCCoreUserData> m26049j() {
        if (this.f47088g == null) {
            this.f47088g = new ArrayList();
        }
        return this.f47088g;
    }

    /* renamed from: k */
    public List<GroupBean> m26048k() {
        if (this.f47089h == null) {
            this.f47089h = new ArrayList();
        }
        return this.f47089h;
    }

    /* renamed from: l */
    public int m26047l() {
        int i = 0;
        for (Topic topic : m26046m()) {
            i += topic.getUnreadCount();
        }
        return i;
    }

    /* renamed from: m */
    public List<Topic> m26046m() {
        m26043p();
        if (this.f47090i == null) {
            this.f47090i = new ArrayList();
        }
        return this.f47090i;
    }

    /* renamed from: n */
    public int m26045n() {
        return this.f47096o;
    }

    /* renamed from: o */
    public int m26044o() {
        return this.f47091j;
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onConnect(int i, String str, Map<String, Object> map) {
        AbstractC13498e eVar = this.f47094m;
        if (eVar != null) {
            eVar.mo26025a(i, str, map);
        }
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onCtrlMessage(MsgServerCtrl msgServerCtrl) {
        super.onCtrlMessage(msgServerCtrl);
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onDataMessage(MsgServerData msgServerData) {
        Topic topic = Cache.getTinode().getTopic(TopicData.data2Object(msgServerData));
        if (topic != null && this.f47094m != null && !topic.isChatWorldType()) {
            this.f47094m.mo26024a(msgServerData);
        }
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onDisconnect(boolean z, int i, String str) {
        AbstractC13498e eVar = this.f47094m;
        if (eVar != null) {
            eVar.mo26018a(z, i, str);
        }
        Topic topic = this.f47092k;
        if (topic != null) {
            topic.setmAttached(false);
        }
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onInfoMessage(MsgServerInfo msgServerInfo) {
        super.onInfoMessage(msgServerInfo);
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onLogin(int i, String str) {
        AbstractC13498e eVar = this.f47094m;
        if (eVar != null) {
            eVar.mo26026a(i, str);
        }
        Topic topic = this.f47092k;
        if (topic != null) {
            topic.reSubscribe();
        }
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onMessage(ServerMessage serverMessage) {
        super.onMessage(serverMessage);
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onMetaMessage(MsgServerMeta msgServerMeta) {
        AbstractC13498e eVar;
        super.onMetaMessage(msgServerMeta);
        if (Topic.getTopicTypeByName(msgServerMeta.topic) == Topic.TopicType.ME && (eVar = this.f47094m) != null) {
            eVar.mo26023a(msgServerMeta);
        }
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onPresMessage(MsgServerPres msgServerPres) {
        AbstractC13498e eVar;
        if (msgServerPres.what.equals("msg")) {
            m26043p();
            AbstractC13498e eVar2 = this.f47094m;
            if (eVar2 != null) {
                eVar2.mo26022a(msgServerPres);
                return;
            }
            return;
        }
        if (msgServerPres.what.equals("on")) {
            eVar = this.f47094m;
            if (eVar == null) {
                return;
            }
        } else if (msgServerPres.what.equals("off")) {
            eVar = this.f47094m;
            if (eVar == null) {
                return;
            }
        } else if (msgServerPres.what.equals("friend-request")) {
            m26038u();
            m26039t();
            return;
        } else if (msgServerPres.what.equals("friend-delete")) {
            Topic topic = Cache.getTinode().getTopic(TopicData.pres2Object(msgServerPres));
            if (topic != null) {
                Cache.getTinode().unregisterTopic(topic);
            }
            m26038u();
            m26039t();
            AbstractC13495b bVar = this.f47095n;
            if (bVar != null) {
                bVar.mo25622a(msgServerPres);
                return;
            }
            return;
        } else if (msgServerPres.what.equals("topic-delete")) {
            AbstractC13498e eVar3 = this.f47094m;
            if (eVar3 != null) {
                eVar3.mo26016b(msgServerPres);
                return;
            }
            return;
        } else if (!msgServerPres.what.equals("acs")) {
            Log.e("未知pres", "" + msgServerPres.what);
            return;
        } else if (msgServerPres.src.startsWith(Tinode.TOPIC_GRP_PREFIX)) {
            m26042q();
            return;
        } else {
            return;
        }
        eVar.mo26022a(msgServerPres);
        this.f47094m.mo26013d();
    }

    @Override // co.tinode.tinodesdk.Tinode.EventListener
    public void onRawMessage(String str) {
        super.onRawMessage(str);
    }

    /* renamed from: p */
    public void m26043p() {
        this.f47090i = Cache.getTinode().loadTopicsConversation();
    }

    /* renamed from: q */
    public void m26042q() {
        new C18767b().mo14692a(new RequestCallback() { // from class: com.toad.jcchat.a.10
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<GroupBean>>() { // from class: com.toad.jcchat.a.10.1
                }.getType());
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    GroupBean groupBean = (GroupBean) it2.next();
                    if (groupBean.getTopic().equals(JCCoreInterface.getInstance().getJcAppConfigData().getTopic())) {
                        list.remove(groupBean);
                        break;
                    }
                }
                C13472a.this.f47089h = list;
                C13472a.this.m26050i();
                if (C13472a.this.f47094m != null) {
                    C13472a.this.f47094m.mo26012e();
                }
            }
        });
    }

    /* renamed from: r */
    public void m26041r() {
        String str = "grouplist_" + JCCoreInterface.getInstance().getJcCoreUserData().getId();
        String str2 = "" + SPUtils.getData(str, "");
        if (!JCCoreHttpInterface.isNull(str2)) {
            this.f47089h = (List) new Gson().fromJson(str2, new TypeToken<List<GroupBean>>() { // from class: com.toad.jcchat.a.11
            }.getType());
        }
    }

    /* renamed from: s */
    public void m26040s() {
        if (this.f47089h != null) {
            SPUtils.putData("grouplist_" + JCCoreInterface.getInstance().getJcCoreUserData().getId(), new Gson().toJson(this.f47089h));
        }
    }

    /* renamed from: t */
    public void m26039t() {
        new C18767b().m14682c(new RequestCallback() { // from class: com.toad.jcchat.a.12
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13472a.this.f47088g = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<JCCoreUserData>>() { // from class: com.toad.jcchat.a.12.1
                }.getType());
                if (C13472a.this.f47094m != null) {
                    C13472a.this.f47094m.mo26014c();
                    C13472a.this.f47094m.mo26027a();
                }
                C13472a.m26100a().m26050i();
            }
        });
    }

    /* renamed from: u */
    public void m26038u() {
        new C18767b().m14680d(new RequestCallback() { // from class: com.toad.jcchat.a.13
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                C13472a.this.f47091j = responseBean.getDataJsonObjectIntValue("total");
                if (C13472a.this.f47094m != null) {
                    C13472a.this.f47094m.mo26017b();
                }
            }
        });
    }

    /* renamed from: v */
    public void m26037v() {
        if (this.f47087f != null) {
            this.f47087f = null;
        }
    }

    /* renamed from: w */
    public void m26036w() {
        if (this.f47088g != null) {
            this.f47088g = null;
        }
    }

    /* renamed from: x */
    public void m26035x() {
        if (this.f47090i != null) {
            this.f47090i = null;
        }
    }

    /* renamed from: y */
    public void m26034y() {
        m26037v();
        m26036w();
        this.f47091j = 0;
    }

    /* renamed from: z */
    public JCCoreUserData m26033z() {
        return JCCoreInterface.getInstance().getJcLoginUser();
    }
}
