package com.success.wtsecret.wtsecret;

import android.content.Context;
import android.text.TextUtils;
import com.success.wtsecret.p338e.C12005a;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: com.success.wtsecret.wtsecret.m */
/* loaded from: classes2.dex */
public class C12047m {

    /* renamed from: n */
    private static C12047m f40940n = new C12047m();

    /* renamed from: c */
    private String f40943c;

    /* renamed from: d */
    private int f40944d;

    /* renamed from: e */
    private String f40945e;

    /* renamed from: f */
    private String f40946f;

    /* renamed from: i */
    private AbstractC12051o f40949i;

    /* renamed from: j */
    private boolean f40950j;

    /* renamed from: k */
    private ArrayList<String> f40951k;

    /* renamed from: l */
    private ArrayList<String> f40952l;

    /* renamed from: m */
    private ArrayList<String> f40953m;

    /* renamed from: a */
    private Map<Integer, ArrayList<String>> f40941a = new HashMap();

    /* renamed from: b */
    private Map<Integer, Integer> f40942b = new HashMap();

    /* renamed from: g */
    private boolean f40947g = false;

    /* renamed from: h */
    private int f40948h = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m31551a(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
    }

    private C12047m() {
    }

    /* renamed from: a */
    public static C12047m m31553a() {
        return f40940n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31550a(Context context, int i, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z2) {
        this.f40945e = str7;
        this.f40946f = str8;
        C12034g.m31585a().m31584a(context, i, z, str, str2, str3, str4, str5, str6, str9, z2);
        C12039j.m31560c("初始化所需密钥");
        this.f40951k = new ArrayList<>();
        this.f40952l = new ArrayList<>();
        this.f40953m = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31544a(String str) {
        this.f40943c = str;
        C12039j.m31560c("初始化请求接口：", "requestInterface = " + str);
        this.f40944d = 1;
    }

    /* renamed from: a */
    public String m31552a(int i) {
        ArrayList<String> b = m31539b(i);
        return b.size() <= 0 ? "http://www.baidu.com/" : b.get(this.f40942b.get(Integer.valueOf(i)).intValue() % b.size());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ArrayList<String> m31540b() {
        return m31539b(1001);
    }

    /* renamed from: b */
    ArrayList<String> m31539b(int i) {
        if (!this.f40941a.containsKey(Integer.valueOf(i))) {
            m31524f(i);
        }
        ArrayList<String> arrayList = this.f40941a.get(Integer.valueOf(i));
        if (arrayList == null) {
            return new ArrayList<>();
        }
        return arrayList.size() <= 0 ? new ArrayList<>() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ArrayList<Integer> m31535c(int i) {
        int i2 = i == 2 ? 1024 : 1013;
        int i3 = i == 2 ? 1022 : 1004;
        ArrayList<String> b = m31539b(i2);
        if (m31539b(i3).size() <= 0 || b.size() <= 0) {
            return new ArrayList<>();
        }
        try {
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i4 = 0; i4 < b.size(); i4++) {
                arrayList.add(Integer.valueOf(b.get(i4).trim()));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList<>();
        }
    }

    /* renamed from: d */
    public ArrayList<String> m31531d(int i) {
        if (2 == i) {
            return m31539b(1022);
        }
        return m31539b(1004);
    }

    /* renamed from: e */
    public void m31527e(int i) {
        if (this.f40944d == 1) {
            Integer valueOf = Integer.valueOf(this.f40942b.get(Integer.valueOf(i)).intValue() + 1);
            if (valueOf.intValue() >= m31539b(i).size()) {
                valueOf = 0;
            }
            this.f40942b.put(Integer.valueOf(i), valueOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m31536c() {
        ArrayList<String> b = m31539b(1004);
        if (b.size() == 0) {
            return 2;
        }
        return b.size() * 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31545a(AbstractC12051o oVar) {
        this.f40948h = 1;
        if (oVar == null) {
            oVar = $$Lambda$m$VGj7EBhZdYw1ahS2hF6XDOy5k.INSTANCE;
        }
        this.f40949i = oVar;
        ArrayList<String> arrayList = new ArrayList<>();
        if (!this.f40941a.containsKey(1001)) {
            m31524f(1001);
        }
        if (!this.f40941a.containsKey(1017)) {
            m31524f(1017);
        }
        if (!this.f40941a.containsKey(1018)) {
            m31524f(1018);
        }
        if (!this.f40941a.containsKey(1019)) {
            m31524f(1019);
        }
        arrayList.addAll(this.f40941a.get(1001));
        arrayList.addAll(this.f40941a.get(1017));
        arrayList.addAll(this.f40941a.get(1018));
        arrayList.addAll(this.f40941a.get(1019));
        ArrayList<String> arrayList2 = this.f40941a.get(1019);
        int i = Integer.MAX_VALUE;
        if (arrayList2 != null) {
            i = arrayList.size() - arrayList2.size();
        }
        m31541a(arrayList, i);
    }

    /* renamed from: f */
    private void m31524f(int i) {
        if (!this.f40950j) {
            String a = C12005a.m31820a();
            if (!TextUtils.isEmpty(a)) {
                C12039j.m31560c("本地已备数据，加载所有域名");
                m31537b(a);
                this.f40950j = true;
                return;
            }
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(C12027a.m31607a(C12034g.m31585a().m31579f()));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (jSONObject == null) {
            this.f40941a.remove(Integer.valueOf(i));
            this.f40942b.put(Integer.valueOf(i), 0);
            this.f40941a.put(Integer.valueOf(i), new ArrayList<>());
        } else if (jSONObject.optJSONObject("data") == null) {
            this.f40941a.remove(Integer.valueOf(i));
            this.f40942b.put(Integer.valueOf(i), 0);
            this.f40941a.put(Integer.valueOf(i), new ArrayList<>());
        } else {
            String optString = jSONObject.optJSONObject("data").optString(C12034g.f40859B.get(Integer.valueOf(i)));
            if (TextUtils.isEmpty(optString)) {
                this.f40941a.remove(Integer.valueOf(i));
                this.f40942b.put(Integer.valueOf(i), 0);
                this.f40941a.put(Integer.valueOf(i), new ArrayList<>());
                return;
            }
            ArrayList<String> c = m31533c(optString);
            if (c.size() <= 0) {
                this.f40941a.remove(Integer.valueOf(i));
                this.f40942b.put(Integer.valueOf(i), 0);
                this.f40941a.put(Integer.valueOf(i), new ArrayList<>());
                return;
            }
            C12039j.m31560c("当前解密的域名类型为：" + C12034g.f40859B.get(Integer.valueOf(i)) + "，解密后：" + c);
            this.f40941a.remove(Integer.valueOf(i));
            this.f40942b.put(Integer.valueOf(i), 0);
            this.f40941a.put(Integer.valueOf(i), c);
        }
    }

    /* renamed from: b */
    private boolean m31537b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optJSONObject("data") == null) {
                return false;
            }
            for (Integer num : C12034g.f40859B.keySet()) {
                int intValue = num.intValue();
                String optString = jSONObject.optJSONObject("data").optString(C12034g.f40859B.get(Integer.valueOf(intValue)));
                this.f40942b.put(Integer.valueOf(intValue), 0);
                this.f40941a.put(Integer.valueOf(intValue), m31533c(optString));
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private ArrayList<String> m31533c(String str) {
        String d;
        ArrayList<String> arrayList = new ArrayList<>();
        if (!(TextUtils.isEmpty(str) || (d = C12038i.m31565d(str, C12034g.m31585a().m31583b())) == null || d.length() == 0)) {
            for (String str2 : d.split(C16737c.f52602r)) {
                String b = C12038i.m31570b(str2);
                if (!TextUtils.isEmpty(b)) {
                    arrayList.add(b);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m31528e() {
        final String str = m31525f() + this.f40943c;
        C12039j.m31560c("保底域名开始请求，URL = " + str);
        C12041l.m31554b(str, this.f40945e, this.f40946f, new AbstractC12040k() { // from class: com.success.wtsecret.wtsecret.m.1
            @Override // com.success.wtsecret.wtsecret.AbstractC12040k
            /* renamed from: a */
            public void mo31520a(String str2) {
                if (!C12047m.this.f40947g) {
                    C12047m.this.m31542a(str, str2, -1);
                }
            }

            @Override // com.success.wtsecret.wtsecret.AbstractC12040k
            /* renamed from: a */
            public void mo31521a(Exception exc) {
                C12039j.m31560c("保底域名拉取数据失败，结束域名拉取！！！");
                C12047m.this.f40948h = 3;
                if (exc instanceof SocketTimeoutException) {
                    C12047m.this.f40951k.add(str);
                } else {
                    C12047m.this.f40952l.add(str);
                    C12047m.this.f40953m.add(exc.getMessage());
                }
                if (C12047m.this.f40949i != null) {
                    C12047m.this.f40949i.serverConnected(C12047m.this.f40948h, C12047m.this.f40951k, C12047m.this.f40952l, C12047m.this.f40953m);
                }
                C12047m.this.f40948h = 0;
            }
        });
    }

    /* renamed from: d */
    public int m31532d() {
        return this.f40948h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m31529d(String str) {
        String d;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int indexOf = str.indexOf("Winter//:");
        int indexOf2 = str.indexOf("://Winter");
        if (!(indexOf == -1 || indexOf2 == -1 || (d = C12038i.m31565d(str.substring(indexOf + 9, indexOf2).replace("<wbr>", ""), C12034g.m31585a().m31583b())) == null || d.length() == 0)) {
            String[] split = d.split(C16737c.f52602r);
            ArrayList<String> arrayList = new ArrayList<>();
            int length = split.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                }
                String b = C12038i.m31570b(split[i]);
                if (TextUtils.isEmpty(b)) {
                    z = false;
                    break;
                }
                C12039j.m31560c("获取博客域名成功，url:" + b);
                arrayList.add(b);
                this.f40942b.put(1001, 0);
                this.f40941a.put(1001, arrayList);
                i++;
            }
            if (!z || this.f40947g) {
                return false;
            }
            m31541a(arrayList, Integer.MAX_VALUE);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m31542a(String str, String str2, int i) {
        if (C12039j.f40924a) {
            m31543a(str, str2);
        }
        if (i <= 0) {
            C12039j.m31560c("将保底域名请求的结果加载进内存：" + str2);
        } else {
            C12039j.m31560c("第" + i + "个接口请求的结果：\n" + str2);
        }
        this.f40947g = m31537b(str2);
        if (this.f40947g) {
            C12039j.m31560c("域名载入完毕！");
            C12005a.m31818a(str2);
            C12039j.m31560c("保存最新域名！");
            this.f40944d = 1;
            this.f40948h = 2;
            AbstractC12051o oVar = this.f40949i;
            if (oVar != null) {
                oVar.serverConnected(this.f40948h, this.f40951k, this.f40952l, this.f40953m);
            }
            this.f40948h = 0;
            this.f40949i = null;
        }
        return this.f40947g;
    }

    /* renamed from: f */
    private String m31525f() {
        C12039j.m31560c("开始生成保底域名");
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String c = C12038i.m31567c(C12038i.m31571a(simpleDateFormat.format(calendar.getTime()).substring(0, 10).replace(C16737c.f52603s, "") + C12034g.m31585a().m31583b() + C12034g.m31585a().m31577h(), C12034g.m31585a().m31580e()), C12034g.m31585a().m31583b());
        if (TextUtils.isEmpty(c)) {
            c = "";
        }
        String str = "http://www.rsa" + C12038i.m31568c(c.replace("/", "").replace(Marker.ANY_NON_NULL_MARKER, "").replace("=", "")).toLowerCase().substring(10, 30) + ".com/";
        C12039j.m31560c("生成保底域名：" + str);
        return str;
    }

    /* renamed from: a */
    private void m31543a(String str, String str2) {
        try {
            StringBuilder sb = new StringBuilder("请求结果：\n发出请求的URL = " + str + "\n获取解密后的域名：\n");
            JSONObject jSONObject = new JSONObject(str2);
            for (Integer num : C12034g.f40859B.keySet()) {
                String str3 = C12034g.f40859B.get(Integer.valueOf(num.intValue()));
                ArrayList<String> c = m31533c(jSONObject.optJSONObject("data").optString(str3));
                sb.append(str3);
                sb.append(": ");
                sb.append(c);
                sb.append("\n");
            }
            C12039j.m31560c(sb.toString());
        } catch (Exception e) {
            C12039j.m31558e("域名处理异常：" + e.getMessage() + "\nURL：" + str + "\njson：" + str2 + "\n");
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m31541a(final ArrayList<String> arrayList, final int i) {
        String str;
        C12047m mVar = this;
        ArrayList<String> arrayList2 = arrayList;
        int i2 = 1;
        char c = 0;
        final int[] iArr = {0};
        boolean[] zArr = {false};
        final int i3 = 0;
        while (i3 < arrayList.size() && !zArr[c]) {
            final byte[] bArr = new byte[i2];
            bArr[c] = -1;
            if (i3 >= i) {
                str = arrayList2.get(i3);
            } else {
                str = arrayList2.get(i3) + mVar.f40943c;
            }
            Object[] objArr = new Object[i2];
            StringBuilder sb = new StringBuilder();
            sb.append("第 ");
            int i4 = i3 + 1;
            sb.append(i4);
            sb.append("/");
            sb.append(arrayList.size());
            sb.append(" 个请求开始,开始请求域名，URL = ");
            sb.append(str);
            objArr[c] = sb.toString();
            C12039j.m31560c(objArr);
            final boolean[] zArr2 = zArr;
            final String str2 = str;
            zArr = zArr;
            C12041l.m31555a(str, mVar.f40945e, mVar.f40946f, new AbstractC12040k() { // from class: com.success.wtsecret.wtsecret.m.2
                @Override // com.success.wtsecret.wtsecret.AbstractC12040k
                /* renamed from: a */
                public void mo31520a(String str3) {
                    if (!C12047m.this.f40947g) {
                        int i5 = i3;
                        if (i5 >= i) {
                            zArr2[0] = C12047m.this.m31529d(str3);
                        } else {
                            zArr2[0] = C12047m.this.m31542a(str2, str3, i5 + 1);
                        }
                    }
                }

                @Override // com.success.wtsecret.wtsecret.AbstractC12040k
                /* renamed from: a */
                public void mo31521a(Exception exc) {
                    C12039j.m31558e("第 " + (i3 + 1) + "/" + arrayList.size() + " 个请求失败", exc);
                    bArr[0] = 1;
                    int[] iArr2 = iArr;
                    iArr2[0] = iArr2[0] + 1;
                    C12039j.m31558e("第" + iArr[0] + "次请求失败", exc);
                    if (exc instanceof SocketTimeoutException) {
                        C12047m.this.f40951k.add(str2);
                    } else {
                        C12047m.this.f40952l.add(str2);
                        C12047m.this.f40953m.add(exc.getMessage());
                    }
                    if (iArr[0] >= arrayList.size()) {
                        C12047m.this.m31528e();
                    }
                }
            });
            int i5 = 0;
            while (true) {
                if (i5 >= 300) {
                    break;
                } else if (bArr[0] != -1) {
                    C12039j.m31559d("检测第 " + i4 + "/" + arrayList.size() + " 个请求在3秒之内域名请求失败，跳过等待，开始下一个请求");
                    break;
                } else {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    i5++;
                }
            }
            mVar = this;
            i3 = i4;
            i2 = 1;
            c = 0;
            arrayList2 = arrayList;
        }
    }
}
