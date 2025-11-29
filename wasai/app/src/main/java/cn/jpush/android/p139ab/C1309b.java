package cn.jpush.android.p139ab;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.TagAliasReceiver;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.ab.b */
/* loaded from: classes.dex */
public class C1309b {

    /* renamed from: a */
    private static volatile C1309b f6473a;

    /* renamed from: b */
    private static final Object f6474b = new Object();

    /* renamed from: c */
    private ConcurrentHashMap<Long, C1310a> f6475c = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jpush.android.ab.b$a */
    /* loaded from: classes.dex */
    public class C1310a {

        /* renamed from: a */
        public int f6476a;

        /* renamed from: b */
        public int f6477b;

        /* renamed from: c */
        public long f6478c;

        /* renamed from: d */
        public ArrayList<String> f6479d;

        /* renamed from: e */
        public String f6480e;

        /* renamed from: f */
        public int f6481f = -1;

        /* renamed from: g */
        public int f6482g = -1;

        /* renamed from: h */
        public int f6483h = 0;

        /* renamed from: i */
        public int f6484i;

        public C1310a(int i, int i2, long j, ArrayList<String> arrayList, String str) {
            this.f6484i = 0;
            this.f6476a = i;
            this.f6477b = i2;
            this.f6478c = j;
            this.f6479d = arrayList;
            if (i == 1 && this.f6479d == null) {
                this.f6479d = new ArrayList<>();
            }
            this.f6480e = str;
            this.f6484i = 1;
        }

        public String toString() {
            return "TagAliasCacheBean{protoType=" + this.f6476a + ", actionType=" + this.f6477b + ", seqID=" + this.f6478c + ", tags=" + this.f6479d + ", alias='" + this.f6480e + "', totalPage=" + this.f6481f + ", currPage=" + this.f6482g + ", retryCount=" + this.f6483h + '}';
        }
    }

    /* renamed from: a */
    private C1310a m18730a(JSONObject jSONObject, C1310a aVar) {
        Logger.m18398d("TagAliasNewProtoRetryHelper", "action - onUpdateCacheNode,responseJson:" + jSONObject + ",tagAliasCacheNode:" + aVar);
        if (aVar == null) {
            Logger.m18388w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return null;
        }
        if (TextUtils.equals(jSONObject.optString("op"), "get")) {
            if (aVar.f6476a == 1) {
                try {
                    JSONArray optJSONArray = jSONObject.optJSONArray("tags");
                    if (!(optJSONArray == null || optJSONArray.length() == 0)) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            arrayList.add(optJSONArray.getString(i));
                        }
                        if (arrayList.size() > 0) {
                            aVar.f6479d.addAll(arrayList);
                        }
                    }
                } catch (Throwable th) {
                    Logger.m18396e("TagAliasNewProtoRetryHelper", "parse tag list failed - error:" + th);
                }
            } else {
                String optString = jSONObject.optString("alias");
                if (optString != null) {
                    aVar.f6480e = optString;
                }
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public static C1309b m18739a() {
        if (f6473a == null) {
            synchronized (f6474b) {
                if (f6473a == null) {
                    f6473a = new C1309b();
                }
            }
        }
        return f6473a;
    }

    /* renamed from: a */
    private boolean m18733a(Context context, int i, C1310a aVar) {
        Logger.m18398d("TagAliasNewProtoRetryHelper", "action - CheckAndSendAgain, errorCode:" + i + ",tagAliasCacheNode:" + aVar);
        if (i != 1 || aVar.f6483h != 0) {
            return false;
        }
        aVar.f6483h++;
        if (m18734a(context, aVar.f6476a, aVar.f6478c)) {
            return true;
        }
        return m18729b(context, aVar);
    }

    /* renamed from: a */
    private boolean m18731a(Context context, C1310a aVar) {
        String str;
        String str2;
        if (aVar == null) {
            str = "TagAliasNewProtoRetryHelper";
            str2 = "tagAlias cache was null";
        } else {
            Logger.m18398d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, tagAliasCacheNode:" + aVar);
            if (aVar.f6482g < aVar.f6481f) {
                return true;
            }
            str = "TagAliasNewProtoRetryHelper";
            str2 = "all tags info was loaded";
        }
        Logger.m18398d(str, str2);
        return false;
    }

    /* renamed from: b */
    private boolean m18729b(Context context, C1310a aVar) {
        String str;
        String str2;
        String str3;
        Logger.m18398d("TagAliasNewProtoRetryHelper", "action - onSendAgain, tagAliasCacheNode:" + aVar);
        if (aVar == null) {
            Logger.m18388w("TagAliasNewProtoRetryHelper", "onSendAgain - tagAliasCacheNode was null");
            return false;
        }
        if (aVar.f6476a == 1) {
            str = C1308a.m18748a(context, aVar.f6479d, aVar.f6478c, aVar.f6477b, aVar.f6481f, aVar.f6482g);
        } else if (aVar.f6476a == 2) {
            str = C1308a.m18750a(context, aVar.f6480e, aVar.f6478c, aVar.f6476a);
        } else {
            Logger.m18398d("TagAliasNewProtoRetryHelper", "unsupport proto type");
            return false;
        }
        if (str == null) {
            return false;
        }
        if (aVar.f6483h > 200) {
            this.f6475c.remove(Long.valueOf(aVar.f6478c));
            C1308a.m18756a(context, aVar.f6476a, JPushInterface.ErrorCode.ERROR_CODE_TOO_BUSY, aVar.f6478c);
            str3 = "TagAliasNewProtoRetryHelper";
            str2 = "same tag/alias request times greate than 200";
        } else {
            C1308a.m18755a(context, aVar.f6476a, aVar.f6478c, str);
            aVar.f6483h++;
            this.f6475c.put(Long.valueOf(aVar.f6478c), aVar);
            str3 = "TagAliasNewProtoRetryHelper";
            str2 = "send request success";
        }
        Logger.m18398d(str3, str2);
        return true;
    }

    /* renamed from: a */
    public int m18737a(int i, int i2) {
        if (i == 0) {
            return i2;
        }
        if (i2 == 17) {
            try {
                return JPushInterface.ErrorCode.ERROR_CODE_ALIAS_LIMIT;
            } catch (Throwable unused) {
                return JPushInterface.ErrorCode.ERROR_CODE_INVALIDREQ;
            }
        } else if (i2 == 100) {
            return JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE;
        } else {
            switch (i2) {
                case 0:
                    return i2;
                case 1:
                case 2:
                    return JPushInterface.ErrorCode.ERROR_CODE_TOO_BUSY;
                case 3:
                    return JPushInterface.ErrorCode.ERROR_CODE_BLACKLIST;
                case 4:
                    return JPushInterface.ErrorCode.ERROR_CODE_INVALIDUSER;
                case 5:
                    return JPushInterface.ErrorCode.ERROR_CODE_INVALIDREQ;
                case 6:
                    return JPushInterface.ErrorCode.ERROR_CODE_INTERNEL_SERVER_ERROR;
                case 7:
                case 8:
                    return JPushInterface.ErrorCode.ERROR_CODE_GET_FAILED;
                case 9:
                    return JPushInterface.ErrorCode.ERROR_CODE_TOO_MANY_TAGS;
                default:
                    return i2;
            }
        }
    }

    /* renamed from: a */
    public int m18735a(long j) {
        Logger.m18398d("TagAliasNewProtoRetryHelper", "action - onTagAliasTimeOut :" + j);
        C1310a remove = this.f6475c.remove(Long.valueOf(j));
        Logger.m18398d("TagAliasNewProtoRetryHelper", "onTagAliasTimeOut,removed cachenode:" + remove);
        if (remove != null) {
            return remove.f6476a;
        }
        return 0;
    }

    /* renamed from: a */
    public Intent m18732a(Context context, long j, int i, JSONObject jSONObject, Intent intent) {
        String str;
        String str2;
        Logger.m18398d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, seqID:" + j + ",errorCode:" + i + ",intent:" + intent);
        C1310a aVar = this.f6475c.get(Long.valueOf(j));
        StringBuilder sb = new StringBuilder();
        sb.append("tagAliasCacheNode:");
        sb.append(aVar);
        Logger.m18398d("TagAliasNewProtoRetryHelper", sb.toString());
        this.f6475c.remove(Long.valueOf(j));
        if (jSONObject == null) {
            Logger.m18388w("TagAliasNewProtoRetryHelper", "responseJson was null");
            return intent;
        } else if (aVar == null) {
            Logger.m18388w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return intent;
        } else {
            if (m18733a(context, i, aVar)) {
                str = "TagAliasNewProtoRetryHelper";
                str2 = "retry action was sended";
            } else if (i != 0) {
                if (i == 100) {
                    long optLong = jSONObject.optLong("wait", -1L);
                    Logger.m18387ww("TagAliasNewProtoRetryHelper", "set tag/alias action will freeze " + optLong + " seconds");
                    if (optLong > 0) {
                        C1352a.m18485a(context, optLong);
                    }
                }
                int a = m18737a(aVar.f6476a, i);
                intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, a);
                Logger.m18398d("TagAliasNewProtoRetryHelper", "mapped errorCode:" + a);
                return intent;
            } else {
                aVar.f6483h = 0;
                if (aVar.f6477b == 5) {
                    aVar.f6481f = jSONObject.optInt("total", -1);
                    aVar.f6482g = jSONObject.optInt("curr", -1);
                    m18730a(jSONObject, aVar);
                }
                if (m18731a(context, aVar)) {
                    aVar.f6482g++;
                    Logger.m18398d("TagAliasNewProtoRetryHelper", "load next page, currpage:" + aVar.f6482g + ",totalPage:" + aVar.f6481f);
                    if (m18734a(context, aVar.f6476a, aVar.f6478c)) {
                        return null;
                    }
                    if (m18729b(context, aVar)) {
                        str = "TagAliasNewProtoRetryHelper";
                        str2 = "get next page request was sended";
                    }
                }
                if (aVar.f6477b == 5) {
                    if (aVar.f6476a == 1) {
                        if (aVar.f6479d.size() > 0) {
                            intent.putStringArrayListExtra("tags", aVar.f6479d);
                        }
                    } else if (aVar.f6476a == 2 && aVar.f6480e != null) {
                        intent.putExtra("alias", aVar.f6480e);
                    }
                } else if (aVar.f6477b == 6) {
                    if (aVar.f6476a == 1) {
                        intent.putExtra("validated", jSONObject.optBoolean("validated", false));
                    } else {
                        Logger.m18388w("TagAliasNewProtoRetryHelper", "unsupport  proto type");
                    }
                }
                return intent;
            }
            Logger.m18398d(str, str2);
            return null;
        }
    }

    /* renamed from: a */
    public void m18736a(int i, int i2, long j, ArrayList<String> arrayList, String str) {
        C1310a aVar = new C1310a(i, i2, j, arrayList, str);
        Logger.m18398d("TagAliasNewProtoRetryHelper", "action - createNewCacheNode, tagAliasCacheNode:" + aVar);
        this.f6475c.put(Long.valueOf(j), aVar);
    }

    /* renamed from: a */
    public boolean m18738a(int i) {
        ConcurrentHashMap<Long, C1310a> concurrentHashMap = this.f6475c;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return true;
        }
        for (Map.Entry<Long, C1310a> entry : this.f6475c.entrySet()) {
            C1310a value = entry.getValue();
            if (value != null && value.f6476a == i) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m18734a(Context context, int i, long j) {
        if ((i != 1 && i != 2) || !C1352a.m18456j(context)) {
            return false;
        }
        Logger.m18388w("TagAliasNewProtoRetryHelper", "tag/alias action was freezed");
        C1308a.m18756a(context, i, JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE, j);
        return true;
    }
}
