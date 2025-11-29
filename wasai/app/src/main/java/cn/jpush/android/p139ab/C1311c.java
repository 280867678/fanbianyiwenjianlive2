package cn.jpush.android.p139ab;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.TagAliasReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.jpush.android.ab.c */
/* loaded from: classes.dex */
public class C1311c {

    /* renamed from: a */
    private static volatile C1311c f6486a;

    /* renamed from: d */
    private static final Object f6487d = new Object();

    /* renamed from: b */
    private TagAliasReceiver f6488b;

    /* renamed from: c */
    private ConcurrentHashMap<Long, CallBackParams> f6489c = new ConcurrentHashMap<>();

    /* renamed from: e */
    private AtomicBoolean f6490e = new AtomicBoolean(false);

    private C1311c() {
    }

    /* renamed from: a */
    public static C1311c m18728a() {
        if (f6486a == null) {
            synchronized (f6487d) {
                if (f6486a == null) {
                    f6486a = new C1311c();
                }
            }
        }
        return f6486a;
    }

    /* renamed from: a */
    private String m18719a(CallBackParams callBackParams) {
        if (callBackParams == null) {
            Logger.m18388w("TagAliasOperator", "callBack was null");
            return null;
        }
        try {
            if (callBackParams.tags != null && callBackParams.tags.size() > 0) {
                return (String) callBackParams.tags.toArray()[0];
            }
        } catch (Throwable th) {
            Logger.m18398d("TagAliasOperator", "get origin check tag failed, error:" + th);
        }
        return null;
    }

    /* renamed from: a */
    private void m18725a(Context context, int i, long j) {
        String str;
        String str2;
        if (i == JPushInterface.ErrorCode.TIMEOUT) {
            str2 = "TagAliasOperator";
            str = "action - onTimeout rid:" + j;
        } else {
            str2 = "TagAliasOperator";
            str = "action - on send data over limit";
        }
        Logger.m18390v(str2, str);
        CallBackParams a = m18727a(j);
        if (a == null) {
            Logger.m18388w("TagAliasOperator", "tagalias callback is null; rid=" + j);
            return;
        }
        m18717b(j);
        m18721a(context, a, i, false);
    }

    /* renamed from: a */
    private void m18724a(Context context, int i, long j, Intent intent) {
        String str;
        String str2;
        Logger.m18390v("TagAliasOperator", "SetAliasAndTags finish : errorCode:" + i + " rid:" + j);
        CallBackParams a = m18727a(j);
        if (a == null) {
            Logger.m18388w("TagAliasOperator", "tagalias callback is null; rid=" + j);
            return;
        }
        m18728a().m18717b(j);
        boolean z = false;
        if (intent != null) {
            try {
                if (a.action == 5) {
                    if (a.protoType == 1) {
                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("tags");
                        if (stringArrayListExtra != null) {
                            a.tags = new HashSet(stringArrayListExtra);
                            str = "TagAliasOperator";
                            str2 = "all tags was loaded, value:" + a.tags;
                        }
                    } else if (a.protoType == 2) {
                        a.alias = intent.getStringExtra("alias");
                        str = "TagAliasOperator";
                        str2 = "alias was loaded, value:" + a.tags;
                    }
                    Logger.m18398d(str, str2);
                } else if (a.action == 6) {
                    z = intent.getBooleanExtra("validated", false);
                }
            } catch (Throwable th) {
                Logger.m18398d("TagAliasOperator", "get tag or alias failed - error:" + th);
            }
        }
        m18721a(context, a, i, z);
    }

    /* renamed from: a */
    private void m18721a(Context context, CallBackParams callBackParams, int i, boolean z) {
        Logger.m18398d("TagAliasOperator", "action - invokeUserCallback, errorCode:" + i + ",callBack:" + callBackParams);
        if (callBackParams.protoType != 0) {
            Logger.m18388w("TagAliasOperator", "new proto type do not call user callback");
        } else if (callBackParams.tagAliasCallBack != null) {
            callBackParams.tagAliasCallBack.gotResult(i, callBackParams.alias, callBackParams.tags);
        }
    }

    /* renamed from: c */
    private void m18715c(Context context) {
        ConcurrentHashMap<Long, CallBackParams> concurrentHashMap = this.f6489c;
        if (!(concurrentHashMap == null || concurrentHashMap.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Long, CallBackParams> entry : this.f6489c.entrySet()) {
                if (entry.getValue().isTimeOut(20000L)) {
                    arrayList.add(entry.getKey());
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Long l = (Long) it2.next();
                Logger.m18388w("TagAliasOperator", "cleanTimeOutCallback timeout rid:" + l);
                m18725a(context, JPushInterface.ErrorCode.TIMEOUT, l.longValue());
            }
        }
    }

    /* renamed from: a */
    public CallBackParams m18727a(long j) {
        return this.f6489c.get(Long.valueOf(j));
    }

    /* renamed from: a */
    public JPushMessage m18722a(Context context, Intent intent) {
        String str;
        String str2;
        long longExtra = intent.getLongExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, -1L);
        boolean z = false;
        int intExtra = intent.getIntExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, 0);
        Logger.m18390v("TagAliasOperator", "parseTagAliasResponse2JPushMessage, errorCode:" + intExtra + " rid:" + longExtra);
        CallBackParams a = m18727a(longExtra);
        if (a == null) {
            Logger.m18388w("TagAliasOperator", "tagalias callback is null; rid=" + longExtra);
            return null;
        }
        m18728a().m18717b(longExtra);
        if (intExtra == 0) {
            try {
                if (a.action == 5) {
                    if (a.protoType == 1) {
                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("tags");
                        if (stringArrayListExtra != null) {
                            a.tags = new HashSet(stringArrayListExtra);
                            str = "TagAliasOperator";
                            str2 = "all tags was loaded, value:" + a.tags;
                        }
                    } else if (a.protoType == 2) {
                        a.alias = intent.getStringExtra("alias");
                        str = "TagAliasOperator";
                        str2 = "alias was loaded, value:" + a.tags;
                    }
                    Logger.m18398d(str, str2);
                } else if (a.action == 6) {
                    z = intent.getBooleanExtra("validated", false);
                }
            } catch (Throwable th) {
                Logger.m18398d("TagAliasOperator", "get tag or alias failed - error:" + th);
            }
        }
        JPushMessage jPushMessage = new JPushMessage();
        jPushMessage.setErrorCode(intExtra);
        jPushMessage.setSequence(a.sequence);
        if (a.protoType != 1) {
            jPushMessage.setAlias(a.alias);
        } else if (a.action == 6) {
            jPushMessage.setCheckTag(m18719a(a));
            jPushMessage.setTagCheckStateResult(z);
            jPushMessage.setTagCheckOperator(true);
        } else {
            jPushMessage.setTags(a.tags);
        }
        return jPushMessage;
    }

    /* renamed from: a */
    public synchronized void m18726a(Context context) {
        if (!this.f6490e.get()) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addCategory(context.getPackageName());
                intentFilter.addAction(TagAliasReceiver.ACTION_TAG_ALIAS_TIMEOUT);
                intentFilter.addAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
                if (this.f6488b == null) {
                    this.f6488b = new TagAliasReceiver();
                }
                context.registerReceiver(this.f6488b, intentFilter);
                this.f6490e.set(true);
            } catch (Exception e) {
                Logger.m18396e("TagAliasOperator", "setTagAndAlias e:" + e.getMessage());
            }
        } else {
            Logger.m18398d("TagAliasOperator", "tag alias callback register is called");
        }
    }

    /* renamed from: a */
    public void m18723a(Context context, long j, int i, Intent intent) {
        Logger.m18390v("TagAliasOperator", "action - onTagAliasResponse rid:" + j + " tagAliasCallbacks :" + m18728a().m18718b());
        if (TagAliasReceiver.ACTION_TAG_ALIAS_TIMEOUT.equals(intent.getAction())) {
            m18725a(context, i, j);
        } else {
            m18724a(context, i, j, intent);
        }
        m18716b(context);
    }

    /* renamed from: a */
    public void m18720a(Context context, Long l, CallBackParams callBackParams) {
        m18715c(context);
        this.f6489c.put(l, callBackParams);
    }

    /* renamed from: b */
    public ConcurrentHashMap<Long, CallBackParams> m18718b() {
        return this.f6489c;
    }

    /* renamed from: b */
    public void m18717b(long j) {
        this.f6489c.remove(Long.valueOf(j));
    }

    /* renamed from: b */
    public synchronized void m18716b(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        m18715c(context);
        if (!this.f6490e.get() || this.f6489c == null || !this.f6489c.isEmpty()) {
            str = "TagAliasOperator";
            str2 = "tagAliasCallbacks is not empty";
        } else {
            try {
                if (this.f6488b != null) {
                    context.unregisterReceiver(this.f6488b);
                    this.f6488b = null;
                }
            } catch (IllegalArgumentException e) {
                e = e;
                str3 = "TagAliasOperator";
                str4 = "Receiver not registered, cannot call unregisterReceiver";
                Logger.m18386ww(str3, str4, e);
                this.f6490e.set(false);
                str = "TagAliasOperator";
                str2 = "unRegister tag alias callback";
                Logger.m18390v(str, str2);
            } catch (Exception e2) {
                e = e2;
                str3 = "TagAliasOperator";
                str4 = "other exception";
                Logger.m18386ww(str3, str4, e);
                this.f6490e.set(false);
                str = "TagAliasOperator";
                str2 = "unRegister tag alias callback";
                Logger.m18390v(str, str2);
            }
            this.f6490e.set(false);
            str = "TagAliasOperator";
            str2 = "unRegister tag alias callback";
        }
        Logger.m18390v(str, str2);
    }
}
