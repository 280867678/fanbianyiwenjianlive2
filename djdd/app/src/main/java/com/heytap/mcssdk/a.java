package com.heytap.mcssdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.heytap.mcssdk.c.b;
import com.heytap.mcssdk.c.d;
import com.heytap.mcssdk.c.e;
import com.heytap.mcssdk.e.c;
import com.heytap.mcssdk.n.h;
import com.heytap.mcssdk.o.g;
import com.heytap.mcssdk.o.i;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class a implements f {
    private static final int A = 24;
    private static final int B = 1000;
    private static String D = null;
    private static boolean E = false;
    public static final String EVENT_ID_APP_BLACK_LIST = "app_black_list";
    public static final String EVENT_ID_PUSH_ADD_MESSAGE_NO_DISTURBING = "add_message_no_disturbing";
    public static final String EVENT_ID_PUSH_ADD_MESSAGE_TOP = "add_message_top";
    public static final String EVENT_ID_PUSH_CLICK = "push_click";
    public static final String EVENT_ID_PUSH_DELETE = "push_delete";
    public static final String EVENT_ID_PUSH_EXCEPTION = "push_exception";
    public static final String EVENT_ID_PUSH_MESSAGE_REPEAT = "message_repeat";
    public static final String EVENT_ID_PUSH_NO_IMSI = "imsi_not_exist";
    public static final String EVENT_ID_PUSH_NO_SHOW = "push_no_show";
    public static final String EVENT_ID_PUSH_REGISTER = "push_register";
    public static final String EVENT_ID_PUSH_REVOKE = "push_revoke";
    public static final String EVENT_ID_PUSH_REVOKE_DELETE = "push_revoke_delete";
    public static final String EVENT_ID_PUSH_SHOW = "push_show";
    public static final String EVENT_ID_PUSH_TRANSMIT = "push_transmit";
    public static final String EVENT_ID_READ_MESSAGE = "push_read_message";

    /* renamed from: k  reason: collision with root package name */
    private static final String f5308k = "com.mcs.action.RECEIVE_SDK_MESSAGE";
    private static final String l = "type";
    private static final int m = 1012;
    private static final String n = "eventID";
    private static final String o = "taskID";
    private static final String p = "appPackage";
    private static final String q = "extra";
    private static final String r = "messageType";
    private static final String s = "messageID";
    private static final String t = "globalID";
    private static final String u = "supportOpenPush";
    private static final String v = "versionName";
    private static final String w = "versionCode";
    private static final String x = "pushSdkVersion";
    private static final int y = 23;
    private static final int z = 59;

    /* renamed from: a  reason: collision with root package name */
    private final Object f5309a;

    /* renamed from: b  reason: collision with root package name */
    private Context f5310b;

    /* renamed from: c  reason: collision with root package name */
    private List<c> f5311c;

    /* renamed from: d  reason: collision with root package name */
    private List<d> f5312d;

    /* renamed from: e  reason: collision with root package name */
    private String f5313e;

    /* renamed from: f  reason: collision with root package name */
    private String f5314f;

    /* renamed from: g  reason: collision with root package name */
    private String f5315g;

    /* renamed from: h  reason: collision with root package name */
    private com.heytap.mcssdk.h.c f5316h;

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f5306i = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115};

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f5307j = {99, 111, 109, 46, 99, 111, 108, 111, 114, 111, 115, 46, 109, 99, 115, 115, 100, 107, 46, 97, 99, 116, 105, 111, 110, 46, 82, 69, 67, 69, 73, 86, 69, 95, 83, 68, 75, 95, 77, 69, 83, 83, 65, 71, 69};
    private static int C = 0;

    private a() {
        this.f5309a = new Object();
        this.f5311c = new ArrayList();
        this.f5312d = new ArrayList();
        this.f5315g = null;
        synchronized (a.class) {
            if (C <= 0) {
                C++;
            } else {
                throw new RuntimeException(m4329("煡抱⪖ﾗ煼报⪋ﾞ煖抡⪗\uffdf煒报⪋\uffd8煅拤⪆ﾍ煔报⪑ﾚ焑报⪂ﾞ煘抪⫄").intern());
            }
        }
        a(new com.heytap.mcssdk.c.a());
        a(new e());
        a(new b());
        a(new com.heytap.mcssdk.e.a());
        a(new com.heytap.mcssdk.e.d());
        a(new com.heytap.mcssdk.e.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ a(i iVar) {
        this();
    }

    private Intent a(int i2, String str, JSONObject jSONObject) {
        String intern = m4329("煔押⪑ﾍ煐").intern();
        Intent intent = new Intent();
        intent.setAction(c(this.f5310b));
        intent.setPackage(a(this.f5310b));
        intent.putExtra(m4329("煅抽⪕ﾚ").intern(), i2);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt(m4329("煇抡⪗ﾌ煘披⪋ﾱ煐抩⪀").intern(), i.b(this.f5310b, this.f5310b.getPackageName()));
            jSONObject2.putOpt(m4329("煇抡⪗ﾌ煘披⪋ﾼ煞抠⪀").intern(), Integer.valueOf(i.a(this.f5310b, this.f5310b.getPackageName())));
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.putOpt(next, jSONObject.get(next));
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            intent.putExtra(intern, jSONObject2.toString());
            throw th;
        }
        intent.putExtra(intern, jSONObject2.toString());
        intent.putExtra(m4329("煁报⪗ﾞ煜抷").intern(), str);
        intent.putExtra(m4329("煐抴⪕ﾯ煐抧⪎ﾞ煖抡").intern(), this.f5310b.getPackageName());
        intent.putExtra(m4329("煐抴⪕ﾴ煔抽").intern(), this.f5313e);
        intent.putExtra(m4329("煐抴⪕ﾬ煔抧⪗ﾚ煅").intern(), this.f5314f);
        intent.putExtra(m4329("煃抡⪂ﾖ煂抰⪀ﾍ煸技").intern(), this.f5315g);
        intent.putExtra(m4329("煂抠⪎ﾩ煔抶⪖ﾖ煞抪").intern(), x());
        return intent;
    }

    public static String a(Context context) {
        boolean z2;
        if (D == null) {
            String b2 = b(context);
            if (b2 == null) {
                D = i.a(f5306i);
                z2 = false;
            } else {
                D = b2;
                z2 = true;
            }
            E = z2;
        }
        return D;
    }

    public static void a(Context context, com.heytap.mcssdk.n.a aVar, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction(c(context));
            intent.setPackage(a(context));
            intent.putExtra(m4329("煅抽⪕ﾚ").intern(), com.heytap.mcssdk.n.b.COMMAND_STATISTIC);
            intent.putExtra(m4329("煅报⪖ﾔ煸技").intern(), aVar.c());
            intent.putExtra(m4329("煐抴⪕ﾯ煐抧⪎ﾞ煖抡").intern(), aVar.a());
            intent.putExtra(m4329("煜抡⪖ﾌ煐抣⪀ﾶ煵").intern(), String.valueOf(aVar.b()));
            intent.putExtra(m4329("煖抨⪊ﾝ煐抨⪬ﾻ").intern(), String.valueOf(aVar.b()));
            intent.putExtra(m4329("煜抡⪖ﾌ煐抣⪀ﾫ煈抴⪀").intern(), aVar.d());
            intent.putExtra(m4329("煔抲⪀ﾑ煅抍⪡").intern(), str);
            context.startService(intent);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.b(m4329("煂抰⪄ﾋ煘抷⪑ﾖ煒抉⪀ﾌ煂报⪂ﾚ焜择⪠ﾇ煒抡⪕ﾋ煘披⪋").intern() + e2.getMessage());
        }
    }

    public static void a(Context context, com.heytap.mcssdk.n.e eVar) {
        g.a(context, eVar);
    }

    public static void a(Context context, h hVar, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction(c(context));
            intent.setPackage(a(context));
            intent.putExtra(m4329("煅抽⪕ﾚ").intern(), com.heytap.mcssdk.n.b.COMMAND_STATISTIC);
            intent.putExtra(m4329("煅报⪖ﾔ煸技").intern(), hVar.c());
            intent.putExtra(m4329("煐抴⪕ﾯ煐抧⪎ﾞ煖抡").intern(), hVar.a());
            intent.putExtra(m4329("煜抡⪖ﾌ煐抣⪀ﾶ煵").intern(), hVar.b());
            intent.putExtra(m4329("煖抨⪊ﾝ煐抨⪬ﾻ").intern(), hVar.h());
            intent.putExtra(m4329("煜抡⪖ﾌ煐抣⪀ﾫ煈抴⪀").intern(), hVar.d());
            intent.putExtra(m4329("煔抲⪀ﾑ煅抍⪡").intern(), str);
            context.startService(intent);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.b(m4329("煂抰⪄ﾋ煘抷⪑ﾖ煒抉⪀ﾌ煂报⪂ﾚ焜择⪠ﾇ煒抡⪕ﾋ煘披⪋").intern() + e2.getMessage());
        }
    }

    public static void a(Context context, List<com.heytap.mcssdk.n.e> list) {
        g.a(context, list);
    }

    private synchronized void a(d dVar) {
        if (dVar != null) {
            this.f5312d.add(dVar);
        }
    }

    private synchronized void a(c cVar) {
        if (cVar != null) {
            this.f5311c.add(cVar);
        }
    }

    private static String b(Context context) {
        boolean z2;
        boolean z3;
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(new Intent(m4329("煒披⪈\uffd1煜抧⪖\uffd1煐抧⪑ﾖ煞抪⫋ﾭ煴抇⪠ﾶ照抁⪺ﾬ煵抏⪺ﾲ煴抗⪶ﾾ煶抁").intern()), d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE);
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        for (ResolveInfo resolveInfo : queryIntentServices) {
            String str = resolveInfo.serviceInfo.packageName;
            try {
                z2 = false;
                z3 = (context.getPackageManager().getApplicationInfo(str, 0).flags & 1) == 1;
                if (context.getPackageManager().getPackageUid(str, 0) == context.getPackageManager().getPackageUid(m4329("煐抪⪁ﾍ煞抭⪁").intern(), 0)) {
                    z2 = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (z3 || z2) {
                return str;
            }
        }
        return null;
    }

    private void b(int i2, String str, JSONObject jSONObject) {
        synchronized (this.f5309a) {
            this.f5310b.startService(a(i2, str, jSONObject));
        }
    }

    private void b(int i2, JSONObject jSONObject) {
        b(i2, "", jSONObject);
    }

    public static String c(Context context) {
        if (D == null) {
            b(context);
        }
        return E ? m4329("煒披⪈\uffd1煜抧⪖\uffd1煐抧⪑ﾖ煞抪⫋ﾭ煴抇⪠ﾶ照抁⪺ﾬ煵抏⪺ﾲ煴抗⪶ﾾ煶抁").intern() : i.a(f5307j);
    }

    public static boolean d(Context context) {
        String a2 = a(context);
        return i.c(context, a2) && i.a(context, a2) >= m && i.a(context, a2, m4329("煂抱⪕ﾏ煞抶⪑ﾰ煁抡⪋ﾯ煄抷⪍").intern());
    }

    @Deprecated
    private static void e(Context context) {
        a(context, new com.heytap.mcssdk.n.e(context.getPackageName(), m4329("煐抴⪕ﾠ煂抰⪄ﾍ煅").intern(), null));
    }

    private void t() {
        u();
        v();
    }

    private void u() {
        if (this.f5310b == null) {
            throw new IllegalArgumentException(m4329("煁抨⪀ﾞ煂抡⫅ﾜ煐抨⪉\uffdf煅抬⪀\uffdf煃抡⪂ﾖ煂抰⪀ﾍ焑抢⪌ﾍ煂抰⫄").intern());
        }
    }

    private void v() {
        if (this.f5315g == null) {
            throw new IllegalArgumentException(m4329("煁抨⪀ﾞ煂抡⫅ﾜ煐抨⪉\uffdf煅抬⪀\uffdf煃抡⪂ﾖ煂抰⪀ﾍ焑抱⪋ﾋ煘抨⫅ﾘ煔抰⫅ﾋ煙抡⫅ﾍ煔抣⪌ﾌ煅抡⪗ﾶ煵拥").intern());
        }
    }

    public static a w() {
        return j.a();
    }

    public static String x() {
        return m4329("焃拪⫕\uffd1焃").intern();
    }

    /* renamed from: ًًًٌٌٍٍٍُُُُُِِِِّّْْٕٕٟٟٖٝٗٙٞٚٓٗٛٙ٘ٔٝٗٔ  reason: not valid java name and contains not printable characters */
    private static String m4329(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28977));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25284));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10981));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌََُُُِِِِِّّّْْْٟٕٟٖٕٟٜٕٟٕٛٝٝٙٞٗٙٙٝٛ  reason: not valid java name and contains not printable characters */
    private static int m4330(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-646679396);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.heytap.mcssdk.f
    public void a() {
        h(null);
    }

    @Override // com.heytap.mcssdk.f
    public void a(int i2) {
        a(i2, (JSONObject) null);
    }

    @Override // com.heytap.mcssdk.g
    public void a(int i2, JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_SET_NOTIFICATION_TYPE, String.valueOf(i2), jSONObject);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4329("煜抧⪖ﾌ煕抯⫈ￒ焜").intern(), e2);
        }
    }

    @Override // com.heytap.mcssdk.f
    public void a(Context context, String str, String str2, com.heytap.mcssdk.h.c cVar) {
        a(context, str, str2, (JSONObject) null, cVar);
    }

    @Override // com.heytap.mcssdk.g
    public void a(Context context, String str, String str2, JSONObject jSONObject, com.heytap.mcssdk.h.c cVar) {
        try {
            if (context != null) {
                a(context, new com.heytap.mcssdk.n.e(context.getPackageName(), m4329("煁抱⪖ﾗ煮抶⪀ﾘ煘抷⪑ﾚ煃").intern(), null));
                if (d(context)) {
                    this.f5313e = str;
                    this.f5314f = str2;
                    this.f5310b = StubApp.getOrigApplicationContext(context.getApplicationContext());
                    this.f5316h = cVar;
                    b(com.heytap.mcssdk.n.b.COMMAND_REGISTER, jSONObject);
                    return;
                }
                throw new IllegalArgumentException(m4329("煅抬⪀\uffdf煁抬⪊ﾑ煔拤⪌ﾌ焑抪⪊ﾋ焑抷⪐ﾏ煁披⪗ﾋ焑抴⪐ﾌ煙拥").intern());
            }
            throw new IllegalArgumentException(m4329("煒披⪋ﾋ煔押⪑\uffdf煘抷⫅ﾑ煄抨⪉\uffdf焐").intern());
        } catch (Exception unused) {
            if (p() != null) {
                p().b(-2, (String) null);
            }
        }
    }

    public void a(com.heytap.mcssdk.h.c cVar) {
        this.f5316h = cVar;
    }

    @Override // com.heytap.mcssdk.f
    public void a(String str) {
        b(str, (JSONObject) null);
    }

    public void a(String str, String str2) {
        this.f5313e = str;
        this.f5314f = str2;
    }

    @Override // com.heytap.mcssdk.g
    public void a(String str, JSONObject jSONObject) {
        try {
            t();
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            e(arrayList, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().c(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public void a(List<String> list) {
        b(list, (JSONObject) null);
    }

    @Override // com.heytap.mcssdk.f
    public void a(List<Integer> list, int i2, int i3, int i4, int i5) {
        a(list, i2, i3, i4, i5, null);
    }

    @Override // com.heytap.mcssdk.g
    public void a(List<Integer> list, int i2, int i3, int i4, int i5, JSONObject jSONObject) {
        try {
            t();
            if (list == null || list.size() <= 0 || i2 < 0 || i2 > 23 || i3 < 0 || i3 > 59 || i4 < i2 || i4 > 23 || i5 < i3 || i5 > 59) {
                throw new IllegalArgumentException(m4329("煁报⪗ﾞ煜抷⫅ﾞ煃抡⫅ﾑ煞抰⫅ﾞ煝抨⫅ﾍ煘抣⪍ﾋ焝抴⪉ﾚ煐抷⪀\uffdf煒抬⪀ﾜ煚拤⪕ﾞ煃报⪈ﾌ").intern());
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m4329("煆抡⪀ﾔ煵报⪜ﾌ").intern(), com.heytap.mcssdk.n.b.a(list));
                jSONObject2.put(m4329("煂抰⪄ﾍ煅抌⪊ﾊ煃").intern(), i2);
                jSONObject2.put(m4329("煂抰⪄ﾍ煅抉⪌ﾑ").intern(), i3);
                jSONObject2.put(m4329("煔抪⪁ﾷ煞抱⪗").intern(), i4);
                jSONObject2.put(m4329("煔抪⪁ﾲ煘抪").intern(), i5);
                b(com.heytap.mcssdk.n.b.COMMAND_SET_PUSH_TIME, jSONObject2.toString(), jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            if (p() != null) {
                p().a(-2, e3.getMessage());
            }
        }
    }

    @Override // com.heytap.mcssdk.g
    public void a(List<String> list, JSONObject jSONObject) {
        try {
            t();
            if (!(list == null || list.size() == 0)) {
                b(com.heytap.mcssdk.n.b.COMMAND_SET_ALIAS, com.heytap.mcssdk.n.b.a(list), jSONObject);
            }
        } catch (Exception unused) {
            if (p() != null) {
                p().b(-2, (List<com.heytap.mcssdk.n.i>) null);
            }
        }
    }

    @Override // com.heytap.mcssdk.g
    public void a(JSONObject jSONObject) {
        try {
            u();
            b(com.heytap.mcssdk.n.b.COMMAND_CLEAR_PKG_NOTIFICATION, jSONObject);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4329("煜抧⪖ﾌ煕抯⫈ￒ焜").intern(), e2);
        }
    }

    @Override // com.heytap.mcssdk.f
    public void b() {
        c((JSONObject) null);
    }

    public void b(int i2) {
        Intent a2 = a(i2, "", (JSONObject) null);
        this.f5310b.bindService(a2, new i(this, a2), 1);
    }

    public void b(Context context, String str, String str2, JSONObject jSONObject, com.heytap.mcssdk.h.c cVar) {
        this.f5313e = str;
        this.f5314f = str2;
        this.f5310b = StubApp.getOrigApplicationContext(context.getApplicationContext());
        this.f5316h = cVar;
        j(jSONObject);
    }

    @Override // com.heytap.mcssdk.f
    public void b(String str) {
        a(str, (JSONObject) null);
    }

    @Override // com.heytap.mcssdk.g
    public void b(String str, JSONObject jSONObject) {
        try {
            t();
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            f(arrayList, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().e(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public void b(List<String> list) {
        a(list, (JSONObject) null);
    }

    @Override // com.heytap.mcssdk.g
    public void b(List<String> list, JSONObject jSONObject) {
        try {
            t();
            if (!(list == null || list.size() == 0)) {
                b(com.heytap.mcssdk.n.b.COMMAND_UNSET_ACCOUNTS, com.heytap.mcssdk.n.b.a(list), jSONObject);
            }
        } catch (Exception unused) {
            if (p() != null) {
                p().a(-2, (List<com.heytap.mcssdk.n.i>) null);
            }
        }
    }

    @Override // com.heytap.mcssdk.g
    public void b(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_CLEAR_NOTIFICATION_TYPE, jSONObject);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4329("煜抧⪖ﾌ煕抯⫈ￒ焜").intern(), e2);
        }
    }

    @Override // com.heytap.mcssdk.f
    public void c() {
        e((JSONObject) null);
    }

    @Override // com.heytap.mcssdk.f
    public void c(String str) {
        this.f5315g = str;
    }

    @Override // com.heytap.mcssdk.f
    public void c(List<String> list) {
        d(list, null);
    }

    @Override // com.heytap.mcssdk.g
    public void c(List<String> list, JSONObject jSONObject) {
        try {
            t();
            if (!(list == null || list.size() == 0)) {
                b(com.heytap.mcssdk.n.b.COMMAND_UNSET_TAGS, com.heytap.mcssdk.n.b.a(list), jSONObject);
            }
        } catch (Exception unused) {
            if (p() != null) {
                p().i(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.g
    public void c(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_GET_ALIAS, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().d(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public void d() {
        i(null);
    }

    @Override // com.heytap.mcssdk.f
    public void d(List<String> list) {
        c(list, null);
    }

    @Override // com.heytap.mcssdk.g
    public void d(List<String> list, JSONObject jSONObject) {
        try {
            t();
            if (!(list == null || list.size() == 0)) {
                b(com.heytap.mcssdk.n.b.COMMAND_SET_TAGS, com.heytap.mcssdk.n.b.a(list), jSONObject);
            }
        } catch (Exception unused) {
            if (p() != null) {
                p().h(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.g
    public void d(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_RESUME_PUSH, jSONObject);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4329("煜抧⪖ﾌ煕抯⫈ￒ焜").intern(), e2);
        }
    }

    @Override // com.heytap.mcssdk.f
    public void e() {
        f((JSONObject) null);
    }

    @Override // com.heytap.mcssdk.f
    public void e(List<String> list) {
        e(list, null);
    }

    @Override // com.heytap.mcssdk.g
    @Deprecated
    public void e(List<String> list, JSONObject jSONObject) {
        try {
            t();
            if (!(list == null || list.size() == 0)) {
                b(com.heytap.mcssdk.n.b.COMMAND_SET_ACCOUNTS, com.heytap.mcssdk.n.b.a(list), jSONObject);
            }
        } catch (Exception unused) {
            if (p() != null) {
                p().c(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.g
    public void e(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_GET_ACCOUNTS, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().g(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public void f() {
        g(null);
    }

    @Override // com.heytap.mcssdk.f
    public void f(List<String> list) {
        f(list, null);
    }

    @Override // com.heytap.mcssdk.g
    @Deprecated
    public void f(List<String> list, JSONObject jSONObject) {
        try {
            t();
            if (!(list == null || list.size() == 0)) {
                b(com.heytap.mcssdk.n.b.COMMAND_UNSET_ALIAS, com.heytap.mcssdk.n.b.a(list), jSONObject);
            }
        } catch (Exception unused) {
            if (p() != null) {
                p().e(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.g
    public void f(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_GET_NOTIFICATION_STATUS, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().a(-2, 0);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public String g() {
        return this.f5315g;
    }

    @Override // com.heytap.mcssdk.g
    public void g(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_SET_NOTIFICATION_SETTINGS, jSONObject);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4329("煜抧⪖ﾌ煕抯⫈ￒ焜").intern(), e2);
        }
    }

    @Override // com.heytap.mcssdk.f
    public void h() {
        j(null);
    }

    @Override // com.heytap.mcssdk.g
    public void h(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_PAUSE_PUSH, jSONObject);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4329("煜抧⪖ﾌ煕抯⫈ￒ焜").intern(), e2);
        }
    }

    @Override // com.heytap.mcssdk.f
    public void i() {
        try {
            u();
            b(com.heytap.mcssdk.n.b.COMMANAD_NOTIFICATION_ALLOWANCE);
        } catch (Exception e2) {
            com.heytap.mcssdk.o.e.a(m4329("煜抧⪖ﾌ煕抯⫈ￒ焜").intern(), e2);
        }
    }

    @Override // com.heytap.mcssdk.g
    public void i(JSONObject jSONObject) {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_GET_TAGS, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().f(-2, null);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public void j() {
        a((JSONObject) null);
    }

    @Override // com.heytap.mcssdk.g
    public void j(JSONObject jSONObject) {
        try {
            u();
            b(com.heytap.mcssdk.n.b.COMMAND_UNREGISTER, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().a(-2);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public void k() {
        b((JSONObject) null);
    }

    @Override // com.heytap.mcssdk.g
    public void k(JSONObject jSONObject) {
        try {
            u();
            b(com.heytap.mcssdk.n.b.COMMAND_REGISTER, jSONObject);
        } catch (Exception unused) {
            if (p() != null) {
                p().b(-2, (String) null);
            }
        }
    }

    @Override // com.heytap.mcssdk.f
    public void l() {
        k(null);
    }

    @Override // com.heytap.mcssdk.f
    public void m() {
        d((JSONObject) null);
    }

    public List<d> n() {
        return this.f5312d;
    }

    public List<c> o() {
        return this.f5311c;
    }

    public com.heytap.mcssdk.h.c p() {
        return this.f5316h;
    }

    public void q() {
        try {
            t();
            b(com.heytap.mcssdk.n.b.COMMAND_GET_PUSH_STATUS, (JSONObject) null);
        } catch (Exception unused) {
            if (p() != null) {
                p().b(-2, 0);
            }
        }
    }

    public int r() {
        u();
        Context context = this.f5310b;
        return i.a(context, a(context));
    }

    public String s() {
        u();
        Context context = this.f5310b;
        return i.b(context, a(context));
    }
}
