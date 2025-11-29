package cn.jiguang.p103bi;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p096bb.C1029c;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p099be.C1054b;
import cn.jiguang.p105bk.C1120b;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.jiguang.bi.k */
/* loaded from: classes.dex */
public class C1114k {

    /* renamed from: a */
    private static volatile C1114k f5873a;

    /* renamed from: b */
    private static final Object f5874b = new Object();

    /* renamed from: c */
    private Map<Long, String> f5875c = new HashMap();

    /* renamed from: a */
    public static C1114k m19883a() {
        if (f5873a == null) {
            synchronized (f5874b) {
                if (f5873a == null) {
                    f5873a = new C1114k();
                }
            }
        }
        return f5873a;
    }

    /* renamed from: a */
    private String m19879a(Context context, String str, String str2) {
        String str3 = (String) C1193b.m19325a(context, C1192a.m19364a(str));
        if (!TextUtils.isEmpty(str2) && !str2.equals(str3)) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("need not ");
        sb.append(str);
        sb.append(" userctrl,newest version:");
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        sb.append(str2);
        C1037c.m20348a("UserCtrlHelper", sb.toString());
        return "";
    }

    /* renamed from: a */
    private void m19878a(Context context, short s, String str, String str2) {
        C1037c.m20344c("UserCtrlHelper", "sendUserCtrlInfo sdkType:" + str2 + ",property:" + ((int) s) + ",verInfo:" + str);
        long b = C1112j.m19885b();
        C1054b.m20248a(context, JConstants.SDK_TYPE, 26, 0, b, 10000L, C1120b.m19845a(s, (short) 1, str));
        this.f5875c.put(Long.valueOf(b), str2);
    }

    /* renamed from: a */
    public void m19882a(Context context) {
        if (context == null) {
            C1037c.m20337g("UserCtrlHelper", "handleUserCtrl failed,context is null");
            return;
        }
        HashMap<String, JDispatchAction> hashMap = C1099b.f5805a;
        if (!(hashMap == null || hashMap.isEmpty())) {
            for (Map.Entry<String, JDispatchAction> entry : hashMap.entrySet()) {
                JDispatchAction value = entry.getValue();
                if (value != null) {
                    String a = m19879a(context, entry.getKey(), value.getSdkVersion(entry.getKey()));
                    if (!TextUtils.isEmpty(a)) {
                        m19878a(context, value.getUserCtrlProperty(entry.getKey()), a, entry.getKey());
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m19881a(Context context, long j) {
        String remove = this.f5875c.remove(Long.valueOf(j));
        if (!TextUtils.isEmpty(remove)) {
            C1037c.m20344c("UserCtrlHelper", "userCtrlSuccess rid:" + j + ",sdkType:" + remove);
            String b = C1099b.m19994a().m19980b(remove, "");
            if (!TextUtils.isEmpty(b)) {
                C1193b.m19321a(context, C1192a.m19364a(remove).m19365a((C1192a<String>) b));
            } else {
                C1037c.m20344c("UserCtrlHelper", "userCtrlSuccess but not found sdkversion by sdkType:" + remove);
            }
        } else {
            C1037c.m20344c("UserCtrlHelper", "userCtrlSuccess but not found rid:" + j);
        }
        Map<Long, String> map = this.f5875c;
        if (map != null && map.isEmpty() && !C1029c.m20392a().m20391a(context)) {
            C1106h.m19962a().m19959a(context, "tcp_a21", null);
        }
    }

    /* renamed from: a */
    public void m19880a(Context context, long j, int i) {
        String remove = this.f5875c.remove(Long.valueOf(j));
        if (!TextUtils.isEmpty(remove)) {
            C1037c.m20344c("UserCtrlHelper", "onUserCtrlFailed rid:" + j + ",sdkType:" + remove + ",errorCode:" + i);
            if (TextUtils.isEmpty(C1099b.m19994a().m19980b(remove, ""))) {
                C1037c.m20344c("UserCtrlHelper", "onUserCtrlFailed but not found sdkversion by sdkType:" + remove);
                return;
            }
            return;
        }
        C1037c.m20344c("UserCtrlHelper", "onUserCtrlFailed but not found rid:" + j);
    }

    /* renamed from: b */
    public void m19876b(Context context, long j) {
        C1037c.m20344c("UserCtrlHelper", "onUserCtrlTimeout rid:" + j);
        this.f5875c.remove(Long.valueOf(j));
    }

    /* renamed from: b */
    public boolean m19877b(Context context) {
        if (context == null) {
            C1037c.m20336h("UserCtrlHelper", "get isNeedUserCtrl failed,context is null");
            return false;
        }
        HashMap<String, JDispatchAction> hashMap = C1099b.f5805a;
        if (hashMap != null && !hashMap.isEmpty()) {
            for (Map.Entry<String, JDispatchAction> entry : hashMap.entrySet()) {
                JDispatchAction value = entry.getValue();
                if (!(value == null || TextUtils.isEmpty(m19879a(context, entry.getKey(), value.getSdkVersion(entry.getKey()))))) {
                    return true;
                }
            }
        }
        return false;
    }
}
