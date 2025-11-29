package com.one.tomato.thirdpart.jpush;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import com.tomatolive.library.utils.DateUtils;
import java.util.Locale;
import java.util.Set;

/* compiled from: TagAliasOperatorHelper.java */
/* loaded from: classes.dex */
public class c {
    public static int d = 1;
    private static c e;
    private Context a;
    private SparseArray<Object> b = new SparseArray<>();
    private Handler c = new a();

    /* compiled from: TagAliasOperatorHelper.java */
    /* loaded from: classes.dex */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Object obj = message.obj;
                if (obj == null || !(obj instanceof b)) {
                    com.one.tomato.thirdpart.jpush.b.d("JIGUANG-TagAliasHelper", "#unexcepted - msg obj was incorrect");
                    return;
                }
                com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "on delay time");
                c.d++;
                b bVar = (b) message.obj;
                c.this.b.put(c.d, bVar);
                if (c.this.a != null) {
                    c cVar = c.this;
                    cVar.a(cVar.a, c.d, bVar);
                    return;
                }
                com.one.tomato.thirdpart.jpush.b.b("JIGUANG-TagAliasHelper", "#unexcepted - context was null");
            } else if (i == 2) {
                Object obj2 = message.obj;
                if (obj2 == null || !(obj2 instanceof String)) {
                    com.one.tomato.thirdpart.jpush.b.d("JIGUANG-TagAliasHelper", "#unexcepted - msg obj was incorrect");
                    return;
                }
                com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "retry set mobile number");
                c.d++;
                String str = (String) message.obj;
                c.this.b.put(c.d, str);
                if (c.this.a != null) {
                    c cVar2 = c.this;
                    cVar2.a(cVar2.a, c.d, str);
                    return;
                }
                com.one.tomato.thirdpart.jpush.b.b("JIGUANG-TagAliasHelper", "#unexcepted - context was null");
            }
        }
    }

    /* compiled from: TagAliasOperatorHelper.java */
    /* loaded from: classes.dex */
    public static class b {
        int a;
        Set<String> b;
        String c;
        boolean d;

        public String toString() {
            return "TagAliasBean{action=" + this.a + ", tags=" + this.b + ", alias='" + this.c + "', isAliasAction=" + this.d + '}';
        }
    }

    private c() {
    }

    private String a(int i) {
        switch (i) {
            case 1:
                return "add";
            case 2:
                return "set";
            case 3:
                return "delete";
            case 4:
                return "clean";
            case 5:
                return "get";
            case 6:
                return "check";
            default:
                return "unkonw operation";
        }
    }

    public void c(Context context, JPushMessage jPushMessage) {
        int sequence = jPushMessage.getSequence();
        com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "action - onMobileNumberOperatorResult, sequence:" + sequence + ",mobileNumber:" + jPushMessage.getMobileNumber());
        a(context);
        if (jPushMessage.getErrorCode() == 0) {
            com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "action - set mobile number Success,sequence:" + sequence);
            this.b.remove(sequence);
            return;
        }
        String str = "Failed to set mobile number, errorCode:" + jPushMessage.getErrorCode();
        com.one.tomato.thirdpart.jpush.b.b("JIGUANG-TagAliasHelper", str);
        if (!a(jPushMessage.getErrorCode(), jPushMessage.getMobileNumber())) {
            com.one.tomato.thirdpart.jpush.a.a(str, context);
        }
    }

    public void d(Context context, JPushMessage jPushMessage) {
        int sequence = jPushMessage.getSequence();
        com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "action - onTagOperatorResult, sequence:" + sequence + ",tags:" + jPushMessage.getTags());
        StringBuilder sb = new StringBuilder();
        sb.append("tags size:");
        sb.append(jPushMessage.getTags().size());
        com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", sb.toString());
        a(context);
        b bVar = (b) this.b.get(sequence);
        if (bVar == null) {
            com.one.tomato.thirdpart.jpush.a.a("获取缓存记录失败", context);
        } else if (jPushMessage.getErrorCode() == 0) {
            com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "action - modify tag Success,sequence:" + sequence);
            this.b.remove(sequence);
            String str = a(bVar.a) + " tags success";
            com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", str);
            com.one.tomato.thirdpart.jpush.a.a(str, context);
        } else {
            String str2 = "Failed to " + a(bVar.a) + " tags";
            if (jPushMessage.getErrorCode() == 6018) {
                str2 = str2 + ", tags is exceed limit need to clean";
            }
            String str3 = str2 + ", errorCode:" + jPushMessage.getErrorCode();
            com.one.tomato.thirdpart.jpush.b.b("JIGUANG-TagAliasHelper", str3);
            if (!a(jPushMessage.getErrorCode(), bVar)) {
                com.one.tomato.thirdpart.jpush.a.a(str3, context);
            }
        }
    }

    public static c a() {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }

    public void b(Context context, JPushMessage jPushMessage) {
        int sequence = jPushMessage.getSequence();
        com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "action - onCheckTagOperatorResult, sequence:" + sequence + ",checktag:" + jPushMessage.getCheckTag());
        a(context);
        b bVar = (b) this.b.get(sequence);
        if (bVar == null) {
            com.one.tomato.thirdpart.jpush.a.a("获取缓存记录失败", context);
        } else if (jPushMessage.getErrorCode() == 0) {
            com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "tagBean:" + bVar);
            this.b.remove(sequence);
            String str = a(bVar.a) + " tag " + jPushMessage.getCheckTag() + " bind state success,state:" + jPushMessage.getTagCheckStateResult();
            com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", str);
            com.one.tomato.thirdpart.jpush.a.a(str, context);
        } else {
            String str2 = "Failed to " + a(bVar.a) + " tags, errorCode:" + jPushMessage.getErrorCode();
            com.one.tomato.thirdpart.jpush.b.b("JIGUANG-TagAliasHelper", str2);
            if (!a(jPushMessage.getErrorCode(), bVar)) {
                com.one.tomato.thirdpart.jpush.a.a(str2, context);
            }
        }
    }

    public void a(Context context) {
        if (context != null) {
            this.a = context.getApplicationContext();
        }
    }

    public void a(int i, Object obj) {
        this.b.put(i, obj);
    }

    public void a(Context context, int i, String str) {
        a(i, (Object) str);
        com.one.tomato.thirdpart.jpush.b.a("JIGUANG-TagAliasHelper", "sequence:" + i + ",mobileNumber:" + str);
        JPushInterface.setMobileNumber(context, i, str);
    }

    public void a(Context context, int i, b bVar) {
        a(context);
        if (bVar == null) {
            com.one.tomato.thirdpart.jpush.b.d("JIGUANG-TagAliasHelper", "tagAliasBean was null");
            return;
        }
        a(i, (Object) bVar);
        if (bVar.d) {
            int i2 = bVar.a;
            if (i2 == 2) {
                JPushInterface.setAlias(context, i, bVar.c);
            } else if (i2 == 3) {
                JPushInterface.deleteAlias(context, i);
            } else if (i2 != 5) {
                com.one.tomato.thirdpart.jpush.b.d("JIGUANG-TagAliasHelper", "unsupport alias action type");
            } else {
                JPushInterface.getAlias(context, i);
            }
        } else {
            switch (bVar.a) {
                case 1:
                    JPushInterface.addTags(context, i, bVar.b);
                    return;
                case 2:
                    JPushInterface.setTags(context, i, bVar.b);
                    return;
                case 3:
                    JPushInterface.deleteTags(context, i, bVar.b);
                    return;
                case 4:
                    JPushInterface.cleanTags(context, i);
                    return;
                case 5:
                    JPushInterface.getAllTags(context, i);
                    return;
                case 6:
                    Set<String> set = bVar.b;
                    if (set != null && !set.isEmpty()) {
                        JPushInterface.checkTagBindState(context, i, (String) bVar.b.toArray()[0]);
                        return;
                    }
                    return;
                default:
                    com.one.tomato.thirdpart.jpush.b.d("JIGUANG-TagAliasHelper", "unsupport tag action type");
                    return;
            }
        }
    }

    private boolean a(int i, b bVar) {
        if (!com.one.tomato.thirdpart.jpush.a.a(this.a)) {
            com.one.tomato.thirdpart.jpush.b.d("JIGUANG-TagAliasHelper", "no network");
            return false;
        } else if (i != 6002 && i != 6014) {
            return false;
        } else {
            com.one.tomato.thirdpart.jpush.b.a("JIGUANG-TagAliasHelper", "need retry");
            if (bVar == null) {
                return false;
            }
            Message message = new Message();
            message.what = 1;
            message.obj = bVar;
            this.c.sendMessageDelayed(message, DateUtils.ONE_MINUTE_MILLIONS);
            com.one.tomato.thirdpart.jpush.a.a(a(bVar.d, bVar.a, i), this.a);
            return true;
        }
    }

    private boolean a(int i, String str) {
        if (!com.one.tomato.thirdpart.jpush.a.a(this.a)) {
            com.one.tomato.thirdpart.jpush.b.d("JIGUANG-TagAliasHelper", "no network");
            return false;
        } else if (i != 6002 && i != 6024) {
            return false;
        } else {
            com.one.tomato.thirdpart.jpush.b.a("JIGUANG-TagAliasHelper", "need retry");
            Message message = new Message();
            message.what = 2;
            message.obj = str;
            this.c.sendMessageDelayed(message, DateUtils.ONE_MINUTE_MILLIONS);
            Locale locale = Locale.ENGLISH;
            Object[] objArr = new Object[1];
            objArr[0] = i == 6002 ? "timeout" : "server internal error”";
            com.one.tomato.thirdpart.jpush.a.a(String.format(locale, "Failed to set mobile number due to %s. Try again after 60s.", objArr), this.a);
            return true;
        }
    }

    private String a(boolean z, int i, int i2) {
        Locale locale = Locale.ENGLISH;
        Object[] objArr = new Object[3];
        objArr[0] = a(i);
        objArr[1] = z ? "alias" : " tags";
        objArr[2] = i2 == 6002 ? "timeout" : "server too busy";
        return String.format(locale, "Failed to %s %s due to %s. Try again after 60s.", objArr);
    }

    public void a(Context context, JPushMessage jPushMessage) {
        int sequence = jPushMessage.getSequence();
        com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "action - onAliasOperatorResult, sequence:" + sequence + ",alias:" + jPushMessage.getAlias());
        a(context);
        b bVar = (b) this.b.get(sequence);
        if (bVar == null) {
            com.one.tomato.thirdpart.jpush.a.a("获取缓存记录失败", context);
        } else if (jPushMessage.getErrorCode() == 0) {
            com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", "action - modify alias Success,sequence:" + sequence);
            this.b.remove(sequence);
            String str = a(bVar.a) + " alias success";
            com.one.tomato.thirdpart.jpush.b.c("JIGUANG-TagAliasHelper", str);
            com.one.tomato.thirdpart.jpush.a.a(str, context);
        } else {
            String str2 = "Failed to " + a(bVar.a) + " alias, errorCode:" + jPushMessage.getErrorCode();
            com.one.tomato.thirdpart.jpush.b.b("JIGUANG-TagAliasHelper", str2);
            if (!a(jPushMessage.getErrorCode(), bVar)) {
                com.one.tomato.thirdpart.jpush.a.a(str2, context);
            }
        }
    }
}
