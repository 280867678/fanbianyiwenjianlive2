package com.toad.jccustomer;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import co.tinode.tinodesdk.ACache;
import co.tinode.tinodesdk.AppManager;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.Topic;
import co.tinode.tinodesdk.basic.ConmonCallback;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.model.TopicData;
import co.tinode.tinodesdk.p041db.BaseDb;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.constants.C8903d;
import com.toad.jccustomer.bean.CustomerBean;
import com.toad.jccustomer.bean.EvaluationConfigBean;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.view.FAQActivity;
import com.toad.jccustomer.view.FeedbackActivity;
import com.toad.jccustomer.view.HelpCenterActivity;
import com.toad.jccustomer.view.MessageActivity;
import com.toad.jccustomer.view.NoCustomerActivity;
import com.toad.jccustomer.view.WaitActivity;
import com.toad.jccustomer.view.WorkOrderActivity;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import p477jc.customer.p480b.AbstractC18828k;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p480b.C18821d;
import p477jc.customer.p480b.C18823f;
import p477jc.customer.p480b.C18825h;
import p477jc.customer.p480b.C18827j;
import p477jc.customer.p480b.C18829l;

/* loaded from: classes5.dex */
public class JCCustomerInterface {
    public static final String TAG = "com.toad.jccustomer.JCCustomerInterface";
    public static JCCustomerInterface instance;
    public String appCode;
    public String appVersion;
    public String customerHomeTitle;
    public CustomerModule customerModule = CustomerModule.HELPCENTER;
    public EvaluationConfigBean evaluationConfigBean;
    public HelpCenterUnreadInterface helpCenterUnreadInterface;
    public OrderWorkBean orderWorkBeanListener;
    public AbstractC18828k recordListModel;
    public String sourceCodeValue;
    public WaitCallBackListener waitCallBackListener;
    public OrderWorkBean waitOrderWorkBean;
    public CountDownTimer waitTimer;

    /* loaded from: classes5.dex */
    public enum CustomerModule {
        HELPCENTER,
        CUSTOMERSERVICE,
        FAQ,
        WORKORDERRECORD_ADVISORY,
        WORKORDERRECORD_FEEDBACK,
        FEEDBACK
    }

    /* loaded from: classes5.dex */
    public interface HelpCenterUnreadInterface {
        void onUnreadServiceChange();

        void onUnreadWorkorderRecordChange();
    }

    /* loaded from: classes5.dex */
    public interface LoadCallBackListener {
        void loadedCallBack();
    }

    /* loaded from: classes5.dex */
    public interface OpenInterface {
        void openError(String str);

        void openSuccess();
    }

    /* loaded from: classes5.dex */
    public interface WaitCallBackListener {
        void waitCallBack(OrderWorkBean orderWorkBean);

        void waitNoCustomer();

        void waitQueueOver(OrderWorkBean orderWorkBean);
    }

    public static int getGrayColor() {
        return Color.parseColor("#cccccc");
    }

    public static JCCustomerInterface getInstance() {
        if (instance == null) {
            instance = new JCCustomerInterface();
        }
        return instance;
    }

    public static int getLinkServiceColor() {
        return Color.parseColor("#FFAC48");
    }

    public static int getProblemColor() {
        return Color.parseColor("#FFAC48");
    }

    public String getAppCode() {
        return this.appCode;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getCustomerHomeTitle() {
        return this.customerHomeTitle;
    }

    public CustomerModule getCustomerModule() {
        return this.customerModule;
    }

    public EvaluationConfigBean getEvaluationConfigBean() {
        return this.evaluationConfigBean;
    }

    public List<String> getEvaluationConfigList() {
        ArrayList arrayList = new ArrayList();
        EvaluationConfigBean evaluationConfigBean = this.evaluationConfigBean;
        if (evaluationConfigBean != null) {
            if (!JCCoreHttpInterface.isNull(evaluationConfigBean.getFirstCommendatory())) {
                arrayList.add(this.evaluationConfigBean.getFirstCommendatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getSecondCommendatory())) {
                arrayList.add(this.evaluationConfigBean.getSecondCommendatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getThirdCommendatory())) {
                arrayList.add(this.evaluationConfigBean.getThirdCommendatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getFourthCommendatory())) {
                arrayList.add(this.evaluationConfigBean.getFourthCommendatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getFifthCommendatory())) {
                arrayList.add(this.evaluationConfigBean.getFifthCommendatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getFirstDerogatory())) {
                arrayList.add(this.evaluationConfigBean.getFirstDerogatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getSecondDerogatory())) {
                arrayList.add(this.evaluationConfigBean.getSecondDerogatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getThirdDerogatory())) {
                arrayList.add(this.evaluationConfigBean.getThirdDerogatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getFourthDerogatory())) {
                arrayList.add(this.evaluationConfigBean.getFourthDerogatory());
            }
            if (!JCCoreHttpInterface.isNull(this.evaluationConfigBean.getFifthDerogatory())) {
                arrayList.add(this.evaluationConfigBean.getFifthDerogatory());
            }
        }
        return arrayList;
    }

    public HelpCenterUnreadInterface getHelpCenterUnreadInterface() {
        return this.helpCenterUnreadInterface;
    }

    public OrderWorkBean getOrderWorkBeanListener() {
        return this.orderWorkBeanListener;
    }

    public void getServiceUnread(final ConmonCallback conmonCallback) {
        if (this.recordListModel == null) {
            this.recordListModel = new C18829l();
        }
        ((C18829l) this.recordListModel).m14668a(1, 1, 1, new RequestCallback() { // from class: com.toad.jccustomer.JCCustomerInterface.7
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                ConmonCallback conmonCallback2 = conmonCallback;
                if (conmonCallback2 != null) {
                    conmonCallback2.onConmonCallback(-1, "失败");
                }
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<OrderWorkBean>>() { // from class: com.toad.jccustomer.JCCustomerInterface.7.1
                }.getType());
                OrderWorkBean orderWorkBean = (list == null || list.size() <= 0) ? null : (OrderWorkBean) list.get(0);
                JCCustomerInterface jCCustomerInterface = JCCustomerInterface.this;
                jCCustomerInterface.orderWorkBeanListener = orderWorkBean;
                HelpCenterUnreadInterface helpCenterUnreadInterface = jCCustomerInterface.helpCenterUnreadInterface;
                if (helpCenterUnreadInterface != null) {
                    helpCenterUnreadInterface.onUnreadServiceChange();
                    JCCustomerInterface.this.helpCenterUnreadInterface.onUnreadWorkorderRecordChange();
                }
                ConmonCallback conmonCallback2 = conmonCallback;
                if (conmonCallback2 != null) {
                    conmonCallback2.onConmonCallback(1, "成功");
                }
            }
        });
    }

    public String getSourceCodeValue() {
        return this.sourceCodeValue;
    }

    public int getUnreadAdvisory() {
        if (this.orderWorkBeanListener == null) {
            return 0;
        }
        String id = this.orderWorkBeanListener.getId();
        Topic topic = Cache.getTinode().getTopic(TopicData.getWorkOrderData(Tinode.TOPIC_USR_PREFIX + this.orderWorkBeanListener.getCstServiceTinodeIdEncode(), id));
        if (topic == null) {
            return 0;
        }
        for (Topic topic2 : Cache.getTinode().getTopicListGDRun(id)) {
            if (topic.getSeq() > topic2.getSeq()) {
                if (topic2.getRead() > topic.getRead()) {
                    topic.setRead(topic2.getRead());
                }
                if (topic2.getRecv() > topic.getRecv()) {
                    topic.setRecv(topic2.getRecv());
                }
            }
        }
        return topic.getUnreadCount();
    }

    public int getUnreadFeedback() {
        List<Topic> topicListFK = Cache.getTinode().getTopicListFK();
        HashMap hashMap = new HashMap();
        for (Topic topic : topicListFK) {
            Topic topic2 = (Topic) hashMap.get(topic.getWorkOrderId());
            if (topic2 != null) {
                if (topic.getSeq() > topic2.getSeq()) {
                    if (topic2.getRead() > topic.getRead()) {
                        topic.setRead(topic2.getRead());
                    }
                    if (topic2.getRecv() > topic.getRecv()) {
                        topic.setRecv(topic2.getRecv());
                    }
                }
            }
            hashMap.put(topic.getWorkOrderId(), topic);
        }
        int i = 0;
        for (String str : hashMap.keySet()) {
            Topic topic3 = (Topic) hashMap.get(str);
            if (topic3 != null) {
                i += topic3.getUnreadCount();
            }
        }
        return i;
    }

    public int getUnreadWorkOrderFk(String str, String str2) {
        Topic topicWork;
        if (BaseDb.getInstance().getmAcc() == null || (topicWork = Cache.getTinode().getTopicWork(str, str2)) == null) {
            return 0;
        }
        for (Topic topic : Cache.getTinode().getTopicListFk(str2)) {
            if (!topic.getName().equals(topicWork.getName()) && topic.getSeq() > topicWork.getSeq()) {
                if (topic.getRead() > topicWork.getRead()) {
                    topicWork.setRead(topic.getRead());
                }
                if (topic.getRecv() > topicWork.getRecv()) {
                    topicWork.setRecv(topic.getRecv());
                }
            }
        }
        return topicWork.getUnreadCount();
    }

    public int getUnreadWorkOrderGD(String str, String str2) {
        Topic topicWork;
        if (BaseDb.getInstance().getmAcc() == null || (topicWork = Cache.getTinode().getTopicWork(str, str2)) == null) {
            return 0;
        }
        for (Topic topic : Cache.getTinode().getTopicListGDRun(str2)) {
            if (topicWork.getSeq() > topic.getSeq()) {
                if (topic.getRead() > topicWork.getRead()) {
                    topicWork.setRead(topic.getRead());
                }
                if (topic.getRecv() > topicWork.getRecv()) {
                    topicWork.setRecv(topic.getRecv());
                }
            }
        }
        return topicWork.getUnreadCount();
    }

    public int getUnreadWorkorderRecord() {
        return getUnreadAdvisory() + getUnreadFeedback();
    }

    public WaitCallBackListener getWaitCallBackListener() {
        return this.waitCallBackListener;
    }

    public OrderWorkBean getWaitOrderWorkBean() {
        return this.waitOrderWorkBean;
    }

    public void jcContactService(RequestCallback requestCallback) {
        new C18819b().m14679a(requestCallback);
    }

    public void jcLoadProblemList(String str, String str2, int i, int i2, RequestCallback requestCallback) {
        new C18821d().m14673a(str, str2, i, i2, requestCallback);
    }

    public void jcLoadProblemTypes(int i, int i2, RequestCallback requestCallback) {
        new C18821d().m14674a(i, i2, requestCallback);
    }

    public void jcProblemGet(String str, RequestCallback requestCallback) {
        new C18827j().m14669a(str, requestCallback);
    }

    public void jcProblemRelated(String str, int i, String str2, int i2, int i3, RequestCallback requestCallback) {
        new C18827j().m14670a(str, i, str2, i2, i3, requestCallback);
    }

    public void jcWorkAdd(RequestCallback requestCallback) {
        new C18825h().m14671a(requestCallback);
    }

    public void jcWorkCancle(String str, RequestCallback requestCallback) {
        new C18819b().m14676a(str, (String) null, (String) null, requestCallback);
    }

    public void jcWorkGet(String str, RequestCallback requestCallback) {
        new C18819b().m14677a(str, requestCallback);
    }

    public void jcWorkInsert(String str, String str2, String str3, String str4, String str5, RequestCallback requestCallback) {
        new C18823f().m14672a(str, str2, str3, str4, str5, requestCallback);
    }

    public void jcWorkList(int i, int i2, int i3, RequestCallback requestCallback) {
        new C18829l().m14668a(i, i2, i3, requestCallback);
    }

    public void jcWorkQueueDelete(RequestCallback requestCallback) {
        C18825h hVar = new C18825h();
        hVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.DELETE, "/application/api/work/queue/delete", null)).mo8430a(requestCallback);
    }

    public void jcWorkTimeout(String str, String str2, String str3, RequestCallback requestCallback) {
        new C18819b().m14675b(str, str2, str3, requestCallback);
    }

    public void jcWorkUpdate(String str, float f, String str2, RequestCallback requestCallback) {
        new C18819b().m14678a(str, f, str2, requestCallback);
    }

    public void markMessageActivityOld() {
        Activity activity;
        ArrayList<SoftReference<Activity>> arrayList = AppManager.getsActivityStack();
        if (arrayList != null) {
            Iterator<SoftReference<Activity>> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                SoftReference<Activity> next = it2.next();
                if (!(next == null || (activity = next.get()) == null || !(activity instanceof MessageActivity))) {
                    ((MessageActivity) activity).f48843z = true;
                }
            }
        }
    }

    public void open(final Activity activity, final OpenInterface openInterface) {
        CustomerModule customerModule = this.customerModule;
        if (customerModule == null || customerModule == CustomerModule.HELPCENTER) {
            startHelpCenterActivity(activity, getSourceCodeValue());
            if (openInterface == null) {
                return;
            }
        } else if (customerModule == CustomerModule.FAQ) {
            startFAQActivity(activity);
            if (openInterface == null) {
                return;
            }
        } else if (customerModule == CustomerModule.CUSTOMERSERVICE) {
            if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
                JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
                return;
            } else {
                new C18825h().m14671a(new RequestCallback() { // from class: com.toad.jccustomer.JCCustomerInterface.1
                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onFailure(int i, String str, ResponseBean responseBean) {
                        OpenInterface openInterface2 = openInterface;
                        if (openInterface2 != null) {
                            openInterface2.openError(str);
                        }
                    }

                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onSuccess(ResponseBean responseBean) {
                        OpenInterface openInterface2;
                        OpenInterface openInterface3;
                        String str;
                        OrderWorkBean orderWorkBean = (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.JCCustomerInterface.1.1
                        }.getType());
                        if (orderWorkBean.getResultStatus() != 0) {
                            if (orderWorkBean.getResultStatus() == 1) {
                                JCCustomerInterface.getInstance().startWait();
                                activity.startActivity(new Intent(activity, WaitActivity.class));
                                openInterface2 = openInterface;
                                if (openInterface2 == null) {
                                    return;
                                }
                            } else if (orderWorkBean.getResultStatus() == 3) {
                                if (JCCoreHttpInterface.isNull(orderWorkBean.getId())) {
                                    JCCustomerInterface.getInstance().startWait();
                                    activity.startActivity(new Intent(activity, WaitActivity.class));
                                    openInterface2 = openInterface;
                                    if (openInterface2 == null) {
                                        return;
                                    }
                                } else if (orderWorkBean.getStatus() == 0 || orderWorkBean.getStatus() == 1 || orderWorkBean.getStatus() == 2) {
                                    JCCustomerInterface.getInstance().startJCCustomerActivity(activity, orderWorkBean.getId());
                                    openInterface2 = openInterface;
                                    if (openInterface2 == null) {
                                        return;
                                    }
                                } else {
                                    openInterface3 = openInterface;
                                    if (openInterface3 == null) {
                                        return;
                                    }
                                    str = "工单异常";
                                }
                            } else if (orderWorkBean.getResultStatus() == 2) {
                                if (orderWorkBean.getStatus() == 0 || orderWorkBean.getStatus() == 1 || orderWorkBean.getStatus() == 2) {
                                    JCCustomerInterface.this.startJCCustomerActivity(activity, orderWorkBean.getId());
                                    openInterface2 = openInterface;
                                    if (openInterface2 == null) {
                                        return;
                                    }
                                } else {
                                    openInterface3 = openInterface;
                                    if (openInterface3 == null) {
                                        return;
                                    }
                                    str = "工单异常";
                                }
                            } else if (orderWorkBean.getResultStatus() == 7) {
                                activity.startActivity(new Intent(activity, NoCustomerActivity.class));
                                openInterface2 = openInterface;
                                if (openInterface2 == null) {
                                    return;
                                }
                            } else {
                                openInterface3 = openInterface;
                                if (openInterface3 != null) {
                                    str = "抱歉，接入人工客服失败，请稍后重试！～";
                                } else {
                                    return;
                                }
                            }
                            openInterface2.openSuccess();
                            return;
                        } else if (orderWorkBean.getStatus() == 0 || orderWorkBean.getStatus() == 1 || orderWorkBean.getStatus() == 2) {
                            JCCustomerInterface.this.startJCCustomerActivity(activity, orderWorkBean.getId());
                            openInterface2 = openInterface;
                            if (openInterface2 == null) {
                                return;
                            }
                            openInterface2.openSuccess();
                            return;
                        } else {
                            openInterface3 = openInterface;
                            if (openInterface3 == null) {
                                return;
                            }
                            str = "工单异常";
                        }
                        openInterface3.openError(str);
                    }
                });
                return;
            }
        } else if (customerModule == CustomerModule.WORKORDERRECORD_ADVISORY) {
            startRecordListActivity(activity);
            if (openInterface == null) {
                return;
            }
        } else if (customerModule == CustomerModule.WORKORDERRECORD_FEEDBACK) {
            startRecordListFeedbackActivity(activity);
            if (openInterface == null) {
                return;
            }
        } else if (customerModule == CustomerModule.FEEDBACK) {
            startFeedbackActivity(activity);
            if (openInterface == null) {
                return;
            }
        } else {
            return;
        }
        openInterface.openSuccess();
    }

    public void removeWaitCallBackListener(WaitCallBackListener waitCallBackListener) {
        if (this.waitCallBackListener == waitCallBackListener) {
            this.waitCallBackListener = null;
        }
    }

    public void requestEvaluationConfig() {
        C18819b bVar = new C18819b();
        RequestCallback requestCallback = new RequestCallback() { // from class: com.toad.jccustomer.JCCustomerInterface.5
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                JCCustomerInterface.this.evaluationConfigBean = (EvaluationConfigBean) new Gson().fromJson(responseBean.getData(), new TypeToken<EvaluationConfigBean>() { // from class: com.toad.jccustomer.JCCustomerInterface.5.1
                }.getType());
            }
        };
        HashMap hashMap = new HashMap();
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        bVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/evaluation/config/" + JCCoreInterface.getInstance().getJcAppConfigData().getAppId(), hashMap)).mo8430a(requestCallback);
    }

    public void requestUserLogos(Map<String, String> map, LoadCallBackListener loadCallBackListener) {
        LinkedList linkedList = new LinkedList();
        for (String str : map.keySet()) {
            linkedList.offer(str);
        }
        requestUserLogos(linkedList, loadCallBackListener);
    }

    public void requestUserLogos(final Queue<String> queue, final LoadCallBackListener loadCallBackListener) {
        C18819b bVar = new C18819b();
        RequestCallback requestCallback = new RequestCallback() { // from class: com.toad.jccustomer.JCCustomerInterface.6
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                if (queue.size() < 1) {
                    LoadCallBackListener loadCallBackListener2 = loadCallBackListener;
                    if (loadCallBackListener2 != null) {
                        loadCallBackListener2.loadedCallBack();
                        return;
                    }
                    return;
                }
                JCCustomerInterface.this.requestUserLogos(queue, loadCallBackListener);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                CustomerBean customerBean = (CustomerBean) new Gson().fromJson(responseBean.getData(), new TypeToken<CustomerBean>() { // from class: com.toad.jccustomer.JCCustomerInterface.6.1
                }.getType());
                if (JCCoreApplication.getAppContext() != null) {
                    ACache.get(JCCoreApplication.getAppContext()).put(customerBean.getTinodeIdEncode(), customerBean.getLogo());
                }
                if (queue.size() < 1) {
                    LoadCallBackListener loadCallBackListener2 = loadCallBackListener;
                    if (loadCallBackListener2 != null) {
                        loadCallBackListener2.loadedCallBack();
                        return;
                    }
                    return;
                }
                JCCustomerInterface.this.requestUserLogos(queue, loadCallBackListener);
            }
        };
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        bVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/agent/get/" + queue.poll(), null)).mo8430a(requestCallback);
    }

    public void requestWait() {
        new C18825h().m14671a(new RequestCallback() { // from class: com.toad.jccustomer.JCCustomerInterface.4
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0089, code lost:
                if (r3.this$0.waitCallBackListener != null) goto L28;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x00c0, code lost:
                if (r3.this$0.waitCallBackListener != null) goto L28;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x00c2, code lost:
                r3.this$0.waitCallBackListener.waitQueueOver(r3.this$0.waitOrderWorkBean);
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x00d1, code lost:
                r3.this$0.stopWait();
                r3.this$0.getServiceUnread(null);
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x00dc, code lost:
                return;
             */
            @Override // co.tinode.tinodesdk.http.RequestCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onSuccess(co.tinode.tinodesdk.http.ResponseBean r4) {
                /*
                    r3 = this;
                    com.toad.jccustomer.JCCustomerInterface r0 = com.toad.jccustomer.JCCustomerInterface.this
                    com.google.gson.Gson r1 = new com.google.gson.Gson
                    r1.<init>()
                    java.lang.String r4 = r4.getData()
                    com.toad.jccustomer.JCCustomerInterface$4$1 r2 = new com.toad.jccustomer.JCCustomerInterface$4$1
                    r2.<init>()
                    java.lang.reflect.Type r2 = r2.getType()
                    java.lang.Object r4 = r1.fromJson(r4, r2)
                    com.toad.jccustomer.bean.OrderWorkBean r4 = (com.toad.jccustomer.bean.OrderWorkBean) r4
                    com.toad.jccustomer.JCCustomerInterface.access$102(r0, r4)
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r4 = com.toad.jccustomer.JCCustomerInterface.access$100(r4)
                    int r4 = r4.getResultStatus()
                    if (r4 == 0) goto Lba
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r4 = com.toad.jccustomer.JCCustomerInterface.access$100(r4)
                    int r4 = r4.getResultStatus()
                    r0 = 2
                    if (r4 != r0) goto L38
                    goto Lba
                L38:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r4 = com.toad.jccustomer.JCCustomerInterface.access$100(r4)
                    int r4 = r4.getResultStatus()
                    r0 = 1
                    if (r4 != r0) goto L4e
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    if (r4 == 0) goto Ldc
                    goto L73
                L4e:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r4 = com.toad.jccustomer.JCCustomerInterface.access$100(r4)
                    int r4 = r4.getResultStatus()
                    r0 = 3
                    if (r4 != r0) goto L8c
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r4 = com.toad.jccustomer.JCCustomerInterface.access$100(r4)
                    java.lang.String r4 = r4.getId()
                    boolean r4 = co.tinode.tinodesdk.JCCoreHttpInterface.isNull(r4)
                    if (r4 == 0) goto L83
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    if (r4 == 0) goto Ldc
                L73:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    com.toad.jccustomer.JCCustomerInterface r0 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r0 = com.toad.jccustomer.JCCustomerInterface.access$100(r0)
                    r4.waitCallBack(r0)
                    goto Ldc
                L83:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    if (r4 == 0) goto Ld1
                    goto Lc2
                L8c:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r4 = com.toad.jccustomer.JCCustomerInterface.access$100(r4)
                    int r4 = r4.getResultStatus()
                    r0 = 7
                    if (r4 != r0) goto Lb0
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    if (r4 == 0) goto Laa
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    r4.waitNoCustomer()
                Laa:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    r4.stopWait()
                    goto Ldc
                Lb0:
                    java.lang.String r4 = com.toad.jccustomer.JCCustomerInterface.access$300()
                    java.lang.String r0 = "workAdd 异常！"
                    android.util.Log.e(r4, r0)
                    goto Ldc
                Lba:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    if (r4 == 0) goto Ld1
                Lc2:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.JCCustomerInterface$WaitCallBackListener r4 = com.toad.jccustomer.JCCustomerInterface.access$200(r4)
                    com.toad.jccustomer.JCCustomerInterface r0 = com.toad.jccustomer.JCCustomerInterface.this
                    com.toad.jccustomer.bean.OrderWorkBean r0 = com.toad.jccustomer.JCCustomerInterface.access$100(r0)
                    r4.waitQueueOver(r0)
                Ld1:
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    r4.stopWait()
                    com.toad.jccustomer.JCCustomerInterface r4 = com.toad.jccustomer.JCCustomerInterface.this
                    r0 = 0
                    r4.getServiceUnread(r0)
                Ldc:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.JCCustomerInterface.C140224.onSuccess(co.tinode.tinodesdk.http.ResponseBean):void");
            }
        });
    }

    public void richTextSub(SpannableString spannableString, String str, String str2, int i) {
        if (str.contains(str2)) {
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new ForegroundColorSpan(i), indexOf, str2.length() + indexOf, 17);
        }
    }

    public JCCustomerInterface setAppCode(String str) {
        this.appCode = str;
        return this;
    }

    public JCCustomerInterface setAppVersion(String str) {
        this.appVersion = str;
        return this;
    }

    public JCCustomerInterface setCustomerHomeTitle(String str) {
        this.customerHomeTitle = str;
        return this;
    }

    public JCCustomerInterface setCustomerModule(CustomerModule customerModule) {
        this.customerModule = customerModule;
        return this;
    }

    public void setEvaluationConfigBean(EvaluationConfigBean evaluationConfigBean) {
        this.evaluationConfigBean = evaluationConfigBean;
    }

    public void setHelpCenterUnreadInterface(HelpCenterUnreadInterface helpCenterUnreadInterface) {
        this.helpCenterUnreadInterface = helpCenterUnreadInterface;
    }

    public void setOrderWorkBeanListener(OrderWorkBean orderWorkBean) {
        this.orderWorkBeanListener = orderWorkBean;
    }

    public void setServiceUnread(OrderWorkBean orderWorkBean) {
        this.orderWorkBeanListener = orderWorkBean;
    }

    public JCCustomerInterface setSourceCodeValue(String str) {
        this.sourceCodeValue = str;
        return this;
    }

    public void setWaitCallBackListener(WaitCallBackListener waitCallBackListener) {
        OrderWorkBean orderWorkBean;
        this.waitCallBackListener = waitCallBackListener;
        if (waitCallBackListener != null && (orderWorkBean = this.waitOrderWorkBean) != null) {
            if (orderWorkBean.getResultStatus() == 0 || this.waitOrderWorkBean.getResultStatus() == 2) {
                if (waitCallBackListener != null) {
                    waitCallBackListener.waitQueueOver(this.waitOrderWorkBean);
                }
                stopWait();
            } else if (this.waitOrderWorkBean.getResultStatus() != 1 && this.waitOrderWorkBean.getResultStatus() != 3) {
                Log.e(TAG, "workAdd 异常！");
            } else if (waitCallBackListener != null) {
                waitCallBackListener.waitCallBack(this.waitOrderWorkBean);
            }
        }
    }

    public void setWaitOrderWorkBean(OrderWorkBean orderWorkBean) {
        this.waitOrderWorkBean = orderWorkBean;
    }

    public int startFAQActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, FAQActivity.class));
        return 1;
    }

    public int startFeedbackActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, FeedbackActivity.class));
        return 1;
    }

    public int startHelpCenterActivity(Activity activity, String str) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        setSourceCodeValue(str);
        activity.startActivity(new Intent(activity, HelpCenterActivity.class));
        return 1;
    }

    public int startJCCustomerActivity(Activity activity, final String str) {
        if (JCCoreInterface.getInstance().isJCUILogin()) {
            Intent intent = new Intent(activity, MessageActivity.class);
            intent.putExtra("id", str);
            activity.startActivity(intent);
            return 1;
        } else if (!NetUtil.isNetConnect()) {
            JCCoreApplication.showJcToast("操作失败，网络或服务器异常");
            return 0;
        } else if (JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreInterface.getInstance().jcReIMLogin(new JCCoreInterface.JCIMLoginListener() { // from class: com.toad.jccustomer.JCCustomerInterface.2
                @Override // co.tinode.tinodesdk.JCCoreInterface.JCIMLoginListener
                public void jcIMLoginError(int i, String str2) {
                    JCCoreApplication.showJcToast("抱歉，网络链接失败！");
                }

                @Override // co.tinode.tinodesdk.JCCoreInterface.JCIMLoginListener
                public void jcIMLoginSuccess(HashMap<String, Object> hashMap) {
                    if (JCCoreApplication.getAppContext() != null) {
                        Intent intent2 = new Intent(JCCoreApplication.getAppContext(), MessageActivity.class);
                        intent2.putExtra("id", str);
                        intent2.addFlags(C16398a.f51297ad);
                        JCCoreApplication.getAppContext().startActivity(intent2);
                    }
                }
            });
            return 0;
        } else {
            activity.finish();
            return 0;
        }
    }

    public int startRecordListActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        activity.startActivity(new Intent(activity, WorkOrderActivity.class));
        return 1;
    }

    public int startRecordListFeedbackActivity(Activity activity) {
        if (!JCCoreInterface.getInstance().isJCUIHttpLogin()) {
            JCCoreApplication.showJcToast(!NetUtil.isNetConnect() ? "操作失败，网络或服务器异常" : "抱歉，网络异常或未登录！");
            return -1;
        }
        Intent intent = new Intent(activity, WorkOrderActivity.class);
        intent.putExtra(C8903d.f28972f, 1);
        activity.startActivity(intent);
        return 1;
    }

    public void startWait() {
        if (this.waitTimer == null) {
            CountDownTimer countDownTimer = new CountDownTimer(604800000L, 8000L) { // from class: com.toad.jccustomer.JCCustomerInterface.3
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    if (JCCustomerInterface.this.waitTimer != null) {
                        JCCustomerInterface.this.waitTimer = null;
                    }
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    JCCustomerInterface.this.requestWait();
                }
            };
            this.waitTimer = countDownTimer;
            countDownTimer.start();
        }
    }

    public void stopWait() {
        CountDownTimer countDownTimer = this.waitTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.waitTimer = null;
        }
        this.waitOrderWorkBean = null;
    }
}
