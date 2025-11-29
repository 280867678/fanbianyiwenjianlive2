package cn.jpush.android.p139ab;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.C1382g;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p138aa.C1304c;
import cn.jpush.android.p141ad.C1330f;
import cn.jpush.android.service.TagAliasReceiver;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.huawei.hms.aaid.HmsInstanceId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.ab.a */
/* loaded from: classes.dex */
public class C1308a {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<Long> f6472a = new ConcurrentLinkedQueue<>();

    /* renamed from: a */
    private static int m18757a(long j) {
        if (f6472a.size() >= 10) {
            long longValue = j - f6472a.element().longValue();
            if (longValue < 0) {
                f6472a.clear();
                return 2;
            } else if (longValue <= 10000) {
                return 1;
            } else {
                while (f6472a.size() >= 10) {
                    f6472a.poll();
                }
            }
        }
        f6472a.offer(Long.valueOf(j));
        return 0;
    }

    /* renamed from: a */
    public static long m18751a(Context context, String str, int i, long j) {
        Logger.m18398d("TagAliasHelper", "action - onRecvTagAliasCallBack");
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE, JPushInterface.ErrorCode.UNKNOWN_ERROR);
            if (i == 0) {
                j = jSONObject.optLong("sequence");
            }
            Intent intent = new Intent();
            if (i == 0) {
                intent.setAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
            } else {
                String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
                if (!TextUtils.isEmpty(messageReceiverClass)) {
                    intent = new Intent(context, Class.forName(messageReceiverClass));
                }
                intent.setAction("cn.jpush.android.intent.RECEIVE_MESSAGE");
                if (i == 1) {
                    intent.putExtra("message_type", 1);
                } else {
                    intent.putExtra("message_type", 2);
                }
            }
            intent.addCategory(context.getPackageName());
            intent.putExtra("proto_type", i);
            intent.setPackage(context.getPackageName());
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, optInt);
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, j);
            Intent a = C1309b.m18739a().m18732a(context, j, optInt, jSONObject, intent);
            if (a != null) {
                context.sendBroadcast(a);
            }
            return j;
        } catch (Throwable unused) {
            Logger.m18388w("TagAliasHelper", "tagalias msgContent:" + str);
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static String m18750a(Context context, String str, long j, int i) {
        String jSONObject;
        if (m18740c(i)) {
            try {
                JSONObject a = m18759a(i);
                if (m18743b(2, i)) {
                    if (TextUtils.isEmpty(str)) {
                        Logger.m18394ee("TagAliasHelper", "alias was empty. Give up action.");
                        m18756a(context, 2, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j);
                        return null;
                    } else if (!m18754a(context, 2, str, j)) {
                        return null;
                    } else {
                        a.put("alias", str);
                    }
                }
                jSONObject = a.toString();
                Logger.m18398d("TagAliasHelper", "alias str:" + jSONObject);
            } catch (Throwable th) {
                Logger.m18388w("TagAliasHelper", "alias exception:" + th);
            }
            if (!TextUtils.isEmpty(jSONObject)) {
                return jSONObject;
            }
            Logger.m18398d("TagAliasHelper", "alias request action was empty");
            return null;
        }
        Logger.m18396e("TagAliasHelper", "unsupport alias action type");
        m18756a(context, 2, JPushInterface.ErrorCode.UNKNOWN_ERROR, j);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static String m18748a(Context context, List<String> list, long j, int i, int i2, int i3) {
        String jSONObject;
        String str;
        String str2;
        if (i != 0) {
            try {
                JSONObject a = m18759a(i);
                if (m18758a(1, i)) {
                    if (list != null && !list.isEmpty()) {
                        HashSet hashSet = new HashSet(list);
                        if (!m18753a(context, 1, hashSet, j)) {
                            return null;
                        }
                        String b = m18741b(hashSet);
                        if (!m18742b(context, b, j, 1)) {
                            return null;
                        }
                        if (i != 6) {
                            JSONArray jSONArray = new JSONArray();
                            for (String str3 : list) {
                                jSONArray.put(str3);
                            }
                            str = "tags";
                            str2 = jSONArray;
                        } else if (TextUtils.isEmpty(b)) {
                            Logger.m18394ee("TagAliasHelper", "stags was empty. Give up action.");
                            m18756a(context, 1, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j);
                            return null;
                        } else {
                            str = "tags";
                            str2 = b;
                        }
                        a.put(str, str2);
                    }
                    Logger.m18394ee("TagAliasHelper", "tags was empty. Give up action.");
                    m18756a(context, 1, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j);
                    return null;
                }
                if (i == 5) {
                    if (i3 == -1) {
                        i3 = 1;
                    }
                    a.put("curr", i3);
                }
                jSONObject = a.toString();
                Logger.m18398d("TagAliasHelper", "tag str:" + jSONObject);
            } catch (Throwable th) {
                Logger.m18388w("TagAliasHelper", "tag exception:" + th);
            }
            if (!TextUtils.isEmpty(jSONObject)) {
                return jSONObject;
            }
            Logger.m18398d("TagAliasHelper", "tag request action was empty");
            return null;
        }
        Logger.m18396e("TagAliasHelper", "unsupport tag action type");
        m18756a(context, 1, JPushInterface.ErrorCode.UNKNOWN_ERROR, j);
        return null;
    }

    /* renamed from: a */
    private static String m18747a(Context context, List<String> list, String str, long j) {
        String jSONObject;
        HashSet hashSet = list != null ? new HashSet(list) : null;
        if (str != null && !m18754a(context, 0, str, j)) {
            return null;
        }
        if (hashSet != null && !m18753a(context, 0, hashSet, j)) {
            return null;
        }
        String b = m18741b(hashSet);
        if (!m18742b(context, b, j, 0)) {
            return null;
        }
        if (b == null && str == null) {
            Logger.m18394ee("TagAliasHelper", "NULL alias and tags. Give up action.");
            m18756a(context, 0, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j);
            return null;
        }
        Logger.m18397dd("TagAliasHelper", "action:setAliasAndTags - alias:" + str + ", tags:" + b);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("platform", HmsInstanceId.f15345a);
            if (str != null) {
                jSONObject2.put("alias", str);
            }
            if (hashSet != null) {
                jSONObject2.put("tags", b);
            }
            jSONObject = jSONObject2.toString();
            Logger.m18398d("TagAliasHelper", "tagalias str:" + jSONObject);
        } catch (Throwable th) {
            Logger.m18388w("TagAliasHelper", "tagalias exception:" + th);
            m18756a(context, 0, JPushInterface.ErrorCode.UNKNOWN_ERROR, j);
        }
        if (!TextUtils.isEmpty(jSONObject)) {
            return jSONObject;
        }
        Logger.m18398d("TagAliasHelper", "tagalias request action was empty");
        return null;
    }

    /* renamed from: a */
    public static Set<String> m18745a(Set<String> set) {
        if (set == null) {
            return null;
        }
        if (set.isEmpty()) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        for (String str : set) {
            if (TextUtils.isEmpty(str) || !C1330f.m18599a(str)) {
                Logger.m18394ee("TagAliasHelper", "Invalid tag : " + str);
            } else {
                linkedHashSet.add(str);
                i++;
                if (i >= 1000) {
                    Logger.m18387ww("TagAliasHelper", "The lenght of tags maybe more than 1000.");
                    return linkedHashSet;
                }
            }
        }
        return linkedHashSet;
    }

    /* renamed from: a */
    private static JSONObject m18759a(int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("platform", HmsInstanceId.f15345a);
        jSONObject.put("op", m18744b(i));
        return jSONObject;
    }

    /* renamed from: a */
    public static void m18756a(Context context, int i, int i2, long j) {
        try {
            Intent intent = new Intent();
            intent.addCategory(context.getPackageName());
            intent.setPackage(context.getPackageName());
            if (i == 0) {
                intent.setAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
            } else {
                intent.setAction("cn.jpush.android.intent.RECEIVE_MESSAGE");
                intent.setClass(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
                if (i == 1) {
                    intent.putExtra("message_type", 1);
                } else {
                    intent.putExtra("message_type", 2);
                }
            }
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, i2);
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, j);
            context.sendBroadcast(intent);
        } catch (Throwable th) {
            Logger.m18387ww("TagAliasHelper", "NotifyTagAliasError:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m18755a(Context context, int i, long j, String str) {
        Logger.m18397dd("TagAliasHelper", "tagalias:" + str);
        if (str != null) {
            int i2 = i == 0 ? 10 : i == 1 ? 28 : 29;
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, i2, i == 0 ? 4 : i == 1 ? 1 : 2, j, 20000L, C1304c.m18775a(JCoreHelper.getAppKey(context), i2, str));
            return;
        }
        Logger.m18388w("TagAliasHelper", "tagaliasRequest was null");
    }

    /* renamed from: a */
    public static void m18752a(Context context, Bundle bundle) {
        int i;
        int i2;
        String str;
        int i3;
        String str2;
        String str3;
        String string = bundle.getString("alias");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("tags");
        long j = bundle.getLong("seq", 0L);
        try {
            i = Integer.parseInt(bundle.getString("proto_type"));
        } catch (Throwable th) {
            Logger.m18388w("TagAliasHelper", "load tag/alias proto type failed - error:" + th);
            m18756a(context, 0, JPushInterface.ErrorCode.UNKNOWN_ERROR, j);
            i = 0;
        }
        try {
            i2 = Integer.parseInt(bundle.getString("action_type"));
        } catch (Throwable th2) {
            Logger.m18388w("TagAliasHelper", "load tag/alias action type failed - error:" + th2);
            m18756a(context, i, JPushInterface.ErrorCode.UNKNOWN_ERROR, j);
            i2 = 0;
        }
        if (C1352a.m18471d(context)) {
            i3 = JPushInterface.ErrorCode.PUSH_STOPED;
        } else {
            int a = m18757a(System.currentTimeMillis());
            if (a != 0) {
                if (a == 1) {
                    str3 = "TagAliasHelper";
                    str2 = "set tags/alias too soon,over 10 times in 10s";
                } else {
                    str3 = "TagAliasHelper";
                    str2 = "set tags/alias failed,time shaft error，please try again";
                }
                Logger.m18388w(str3, str2);
                m18756a(context, i, a == 1 ? JPushInterface.ErrorCode.INVOKE_TOO_SOON : JPushInterface.ErrorCode.INCORRECT_TIME, j);
                return;
            } else if (C1309b.m18739a().m18734a(context, i, j)) {
                i3 = JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE;
            } else {
                String str4 = null;
                if (i == 0) {
                    Logger.m18398d("TagAliasHelper", "old tag/alias proto");
                    str4 = m18747a(context, stringArrayList, string, j);
                } else if (i == 1) {
                    str4 = m18748a(context, stringArrayList, j, i2, -1, -1);
                } else if (i == 2) {
                    str4 = m18750a(context, string, j, i2);
                }
                if (str4 == null || !(i == 1 || i == 2)) {
                    str = str4;
                } else if (C1309b.m18739a().m18738a(i)) {
                    str = str4;
                    C1309b.m18739a().m18736a(i, i2, j, stringArrayList, string);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i == 1 ? "tag" : "alias");
                    sb.append(" is operatoring, please wait last operator complete");
                    Logger.m18388w("TagAliasHelper", sb.toString());
                    m18756a(context, i, i == 1 ? JPushInterface.ErrorCode.ERROR_CODE_TAG_OPERATORING : JPushInterface.ErrorCode.ERROR_CODE_ALIAS_OPERATORING, j);
                    return;
                }
                m18755a(context, i, j, str);
                return;
            }
        }
        m18756a(context, i, i3, j);
    }

    /* renamed from: a */
    public static void m18749a(Context context, String str, Set<String> set, CallBackParams callBackParams) {
        long a = C1382g.m18350a();
        if (callBackParams != null) {
            C1311c.m18728a().m18720a(context, Long.valueOf(a), callBackParams);
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        if (callBackParams != null && callBackParams.protoType == 0) {
            C1311c.m18728a().m18726a(context);
        }
        Bundle bundle = new Bundle();
        bundle.putString("alias", str);
        ArrayList<String> arrayList = null;
        if (set != null) {
            arrayList = new ArrayList<>(set);
        }
        bundle.putStringArrayList("tags", arrayList);
        bundle.putLong("seq", a);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        sb.append(callBackParams != null ? callBackParams.protoType : 0);
        sb.append("");
        bundle.putString("proto_type", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        if (callBackParams != null) {
            i = callBackParams.action;
        }
        sb2.append(i);
        sb2.append("");
        bundle.putString("action_type", sb2.toString());
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "tagalis", bundle);
    }

    /* renamed from: a */
    private static boolean m18758a(int i, int i2) {
        return i == 1 && (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 6);
    }

    /* renamed from: a */
    private static boolean m18754a(Context context, int i, String str, long j) {
        int b = C1330f.m18597b(str);
        if (b == 0) {
            return true;
        }
        Logger.m18397dd("TagAliasHelper", "Invalid alias: " + str + ", will not set alias this time.");
        m18756a(context, i, b, j);
        return false;
    }

    /* renamed from: a */
    private static boolean m18753a(Context context, int i, Set<String> set, long j) {
        int a = C1330f.m18598a(set);
        if (a == 0) {
            return true;
        }
        Logger.m18397dd("TagAliasHelper", "Invalid tags, will not set tags this time.");
        m18756a(context, i, a, j);
        return false;
    }

    /* renamed from: a */
    private static boolean m18746a(String str, boolean z) {
        int length = !TextUtils.isEmpty(str) ? str.getBytes().length + 0 : 0;
        Logger.m18390v("TagAliasHelper", "tags length:" + length);
        if (z) {
            if (length <= 5000) {
                return true;
            }
        } else if (length <= 7000) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private static String m18744b(int i) {
        switch (i) {
            case 1:
                return "add";
            case 2:
                return "set";
            case 3:
                return "del";
            case 4:
                return "clean";
            case 5:
                return "get";
            case 6:
                return "valid";
            default:
                return null;
        }
    }

    /* renamed from: b */
    public static String m18741b(Set<String> set) {
        String str = null;
        if (set == null) {
            return null;
        }
        if (set.isEmpty()) {
            return "";
        }
        int i = 0;
        for (String str2 : set) {
            if (TextUtils.isEmpty(str2) || !C1330f.m18599a(str2)) {
                Logger.m18394ee("TagAliasHelper", "Invalid tag: " + str2);
            } else {
                if (str != null) {
                    str2 = str + "," + str2;
                }
                i++;
                if (i >= 1000) {
                    return str2;
                }
                str = str2;
            }
        }
        return str;
    }

    /* renamed from: b */
    private static boolean m18743b(int i, int i2) {
        return i == 2 && i2 == 2;
    }

    /* renamed from: b */
    private static boolean m18742b(Context context, String str, long j, int i) {
        if (str != null) {
            if (!m18746a(str.replaceAll(",", ""), i != 0)) {
                m18756a(context, i, JPushInterface.ErrorCode.TOO_LONG_TAGALIAS, j);
                StringBuilder sb = new StringBuilder();
                sb.append("The length of tags should be less than ");
                sb.append(i != 0 ? GLMapStaticValue.TMC_REFRESH_TIMELIMIT : 7000);
                sb.append(" bytes.");
                Logger.m18387ww("TagAliasHelper", sb.toString());
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m18740c(int i) {
        return i == 2 || i == 3 || i == 5;
    }
}
