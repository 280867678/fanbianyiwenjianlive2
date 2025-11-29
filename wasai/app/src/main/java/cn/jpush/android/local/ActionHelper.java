package cn.jpush.android.local;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.api.TagAliasCallback;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p141ad.AbstractRunnableC1327e;
import cn.jpush.android.p152l.C1389a;
import cn.jpush.android.p167z.C1537a;
import cn.jpush.android.service.JPushMessageReceiver;
import java.util.Set;

/* loaded from: classes.dex */
public class ActionHelper {
    private static final String TAG = "ActionHelper";
    private static volatile ActionHelper actionHelper;
    private static final Object locker = new Object();
    private JPushAction jPushAction;
    private C1537a loadedResource;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jpush.android.local.ActionHelper$a */
    /* loaded from: classes.dex */
    public class C1390a extends AbstractRunnableC1327e {

        /* renamed from: b */
        private Context f6824b;

        /* renamed from: c */
        private String f6825c;

        /* renamed from: d */
        private Object f6826d;

        public C1390a(Context context, String str, Object obj) {
            this.f6824b = context;
            this.f6825c = str;
            this.f6826d = obj;
            this.f6526f = "ActionHelper#Action";
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            try {
                ActionHelper.this.initLoad(this.f6824b);
                ActionHelper.this.jPushAction.handleAction(this.f6824b, this.f6825c, this.f6826d);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.jpush.android.local.ActionHelper$b */
    /* loaded from: classes.dex */
    public class C1391b extends AbstractRunnableC1327e {

        /* renamed from: b */
        private Context f6828b;

        /* renamed from: c */
        private String f6829c;

        /* renamed from: d */
        private int f6830d;

        /* renamed from: e */
        private Set<String> f6831e;

        /* renamed from: g */
        private CallBackParams f6832g;

        public C1391b(Context context, String str, Set<String> set, int i, CallBackParams callBackParams) {
            this.f6832g = callBackParams;
            this.f6829c = str;
            this.f6830d = i;
            this.f6828b = context;
            this.f6831e = set;
            this.f6526f = "ActionHelper#TagAliasAction";
        }

        @Override // cn.jpush.android.p141ad.AbstractRunnableC1327e
        /* renamed from: a */
        public void mo17533a() {
            try {
                ActionHelper.this.initLoad(this.f6828b);
                ActionHelper.this.jPushAction.setAliasAndTags(this.f6828b, this.f6829c, this.f6831e, this.f6832g);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private ActionHelper() {
        JCoreManager.onEvent(null, JPushConstants.SDK_TYPE, 13, TAG, null, new Object[0]);
    }

    public static ActionHelper getInstance() {
        if (actionHelper == null) {
            synchronized (locker) {
                if (actionHelper == null) {
                    actionHelper = new ActionHelper();
                }
            }
        }
        return actionHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void initLoad(Context context) {
        if (this.jPushAction == null) {
            if (JPushConstants.SUPPORT_DY && JConstants.SDK_VERSION_INT >= 220) {
                long currentTimeMillis = System.currentTimeMillis();
                this.loadedResource = C1537a.m17497a(context);
                Logger.m18398d(TAG, "load use time:" + (System.currentTimeMillis() - currentTimeMillis) + ",lr:" + this.loadedResource);
                if (this.loadedResource != null) {
                    Class b = this.loadedResource.m17490b("cn.p.jpush.JPushActionImpl");
                    Logger.m18398d(TAG, "load from cloud");
                    this.jPushAction = (JPushAction) b.newInstance();
                }
            }
            if (this.jPushAction == null) {
                Logger.m18398d(TAG, "load from local");
                this.jPushAction = new C1389a();
            }
        }
    }

    public Object beforLogin(Context context, String str, int i, String str2) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.beforLogin(context, str, i, str2);
        }
        return null;
    }

    public void doAction(Context context, String str, Object obj) {
        Logger.m18397dd(TAG, "doAction:" + str);
        JCoreHelper.majorExecutor(context, TAG, new C1390a(context, str, obj));
    }

    public void doSingleAction(Context context, String str, Object obj) {
        Logger.m18397dd(TAG, "doSingleAction: " + str);
        JCoreHelper.futureExecutor(context, TAG, new C1390a(context, str, obj));
    }

    public Class getClassInPlugin(String str) {
        try {
            if (this.loadedResource == null) {
                return null;
            }
            Class b = this.loadedResource.m17490b(str);
            Logger.m18398d(TAG, "load class from p");
            if (b != null) {
                return b;
            }
            return null;
        } catch (Throwable th) {
            Logger.m18388w(TAG, "[getClassInPlugin] error:" + th);
            return null;
        }
    }

    public ProxyActivityAction getPopWinActivity(Context context) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.getPopWinActivity(context);
        }
        return null;
    }

    public ProxyActivityAction getPushActivity(Context context) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.getPushActivity(context);
        }
        return null;
    }

    public int getResourceID(Context context, String str, String str2, String str3) {
        String str4;
        StringBuilder sb;
        String str5;
        int i;
        C1537a aVar = this.loadedResource;
        if (aVar != null) {
            i = aVar.m17491a(str2, str);
            str5 = TAG;
            sb = new StringBuilder();
            str4 = "[getResourceID] try load:";
        } else {
            i = context.getResources().getIdentifier(str, str2, str3);
            str5 = TAG;
            sb = new StringBuilder();
            str4 = "[getResourceID]:";
        }
        sb.append(str4);
        sb.append(i);
        Logger.m18398d(str5, sb.toString());
        return i;
    }

    public String getSdkVersion(String str) {
        JPushAction jPushAction = this.jPushAction;
        return jPushAction != null ? jPushAction.getSdkVersion(str) : JPushConstants.SDK_VERSION_NAME;
    }

    public void handleNotificationIntent(Context context, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.handleNotificationIntent(context, intent);
        }
    }

    public boolean isSupportedCMD(String str, int i) {
        JPushAction jPushAction = this.jPushAction;
        return jPushAction != null ? jPushAction.isSupportedCMD(str, i) : i == 3 || i == 29 || i == 28 || i == 27 || i == 10 || i == 26 || i == 25 || i == 34 || i == 36 || i == 37;
    }

    public void onActivityLifeCallback(Activity activity, String str) {
        if (activity != null) {
            initLoad(activity.getApplicationContext());
            JPushAction jPushAction = this.jPushAction;
            if (jPushAction != null) {
                jPushAction.onActivityLifeCallback(activity, str);
            }
        }
    }

    public void onInAppMessageArrived(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onInAppMessageArrived(context, notificationMessage);
        }
    }

    public void onInAppMessageClick(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onInAppMessageClick(context, notificationMessage);
        }
    }

    public void onJPushMessageReceive(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onJPushMessageReceive(context, jPushMessageReceiver, intent);
        }
    }

    public void onMessage(Context context, CustomMessage customMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onMessage(context, customMessage);
        }
    }

    public void onMultiAction(Context context, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onMultiAction(context, intent);
        }
    }

    public void onNotifyMessageArrived(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onNotifyMessageArrived(context, notificationMessage);
        }
    }

    public void onNotifyMessageOpened(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onNotifyMessageOpened(context, notificationMessage);
        }
    }

    public void onTagAliasResponse(Context context, long j, int i, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onTagAliasResponse(context, j, i, intent);
        }
    }

    public void setAliasAndTagsWithCallBack(Context context, String str, Set<String> set, TagAliasCallback tagAliasCallback, int i, int i2) {
        JCoreHelper.majorExecutor(context, TAG, new C1391b(context, str, set, 0, new CallBackParams(str, set, tagAliasCallback, System.currentTimeMillis(), i, i2)));
    }

    public void setAliasWithCallBack(Context context, int i, String str, int i2, int i3) {
        JCoreHelper.majorExecutor(context, TAG, new C1391b(context, str, null, i, new CallBackParams(i, str, System.currentTimeMillis(), i2, i3)));
    }

    public void setTagsWithCallBack(Context context, int i, Set<String> set, int i2, int i3) {
        JCoreHelper.majorExecutor(context, TAG, new C1391b(context, null, set, i, new CallBackParams(i, set, System.currentTimeMillis(), i2, i3)));
    }
}
