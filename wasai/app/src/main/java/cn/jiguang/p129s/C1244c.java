package cn.jiguang.p129s;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.wasai.apk.socket.ConnectManager;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.s.c */
/* loaded from: classes.dex */
public class C1244c {

    /* renamed from: a */
    public static String f6316a = "";
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1244c f6317c;

    /* renamed from: b */
    private Context f6318b;

    /* renamed from: d */
    private int f6319d = 0;

    /* renamed from: e */
    private String f6320e = "";

    /* renamed from: f */
    private String f6321f = "I8iQemLpVcDAL0AS";

    /* renamed from: g */
    private String f6322g = "RTDdJXgDDVXH8Tbv";

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.s.c$a */
    /* loaded from: classes.dex */
    public class CallableC1246a implements Callable<Integer> {

        /* renamed from: b */
        private Context f6327b;

        public CallableC1246a(Context context) {
            this.f6327b = context;
        }

        /* renamed from: a */
        public Integer call() {
            C1244c.this.m19028a(this.f6327b);
            return 0;
        }
    }

    /* renamed from: a */
    private int m19025a(String str) {
        String str2;
        String str3;
        if (!TextUtils.isEmpty(str)) {
            try {
                String str4 = new String(C1150d.m19734a(str, this.f6321f, this.f6322g), "UTF-8");
                m19024a("JDataConfigManager", "serverConfig:" + str4);
                JSONObject jSONObject = new JSONObject(str4);
                int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
                String optString = jSONObject.optString(ConnectManager.MESSAGE);
                if (optInt == 2000) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("data");
                    if (optJSONObject != null) {
                        C1199a.m19304a().m19299b();
                        int optInt2 = optJSONObject.optInt("status");
                        this.f6320e = optJSONObject.optString("sign");
                        if (optInt2 == 0) {
                            JSONArray optJSONArray = optJSONObject.optJSONArray("rt");
                            if (optJSONArray != null) {
                                for (int i = 0; i < optJSONArray.length(); i++) {
                                    String optString2 = optJSONArray.optString(i);
                                    if (!TextUtils.isEmpty(optString2)) {
                                        String[] split = optString2.split("-");
                                        C1199a.m19304a().f6156a.add(new String[]{split[0], split[1]});
                                    }
                                }
                            }
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("pl");
                            if (optJSONArray2 != null) {
                                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i2);
                                    if (optJSONObject2 != null) {
                                        C1242a aVar = new C1242a();
                                        aVar.m19039a(true);
                                        aVar.m19040a(optJSONObject2.optInt("ci"));
                                        aVar.m19037b(optJSONObject2.optInt("sc"));
                                        aVar.m19033d(optJSONObject2.optInt("bc"));
                                        aVar.m19035c(optJSONObject2.optInt("sr"));
                                        aVar.m19031e(optJSONObject2.optInt("br"));
                                        C1199a.m19304a().m19302a(aVar);
                                    }
                                }
                            }
                        } else {
                            str2 = "JDataConfigManager";
                            str3 = "parse data config , config status is no";
                        }
                    }
                    return optInt;
                }
                str2 = "JDataConfigManager";
                str3 = "[refreshConfig] data config code:" + optInt + " msg:" + optString;
                C0972a.m20678b(str2, str3);
                return optInt;
            } catch (Throwable unused) {
                C0972a.m20675e("JDataConfigManager", "[refreshConfig] refreshConfig failed");
            }
        } else {
            C0972a.m20678b("JDataConfigManager", "[refreshConfig] data config is null");
        }
        return 0;
    }

    /* renamed from: a */
    public static C1244c m19029a() {
        if (f6317c == null) {
            synchronized (C1244c.class) {
                if (f6317c == null) {
                    f6317c = new C1244c();
                }
            }
        }
        return f6317c;
    }

    /* renamed from: a */
    public static void m19024a(String str, String str2) {
        int length = 4000 - str.length();
        while (str2.length() > length) {
            C0972a.m20678b(str, str2.substring(0, length));
            str2 = str2.substring(length);
        }
        C0972a.m20678b(str, str2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:43:0x0190
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    private java.lang.String m19022b(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p129s.C1244c.m19022b(java.lang.String):java.lang.String");
    }

    /* renamed from: b */
    private void m19023b(Context context) {
        if (TextUtils.isEmpty(this.f6320e)) {
            String c = C1295c.m18807c(context, "bac.catch");
            if (!TextUtils.isEmpty(c)) {
                m19025a(c);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m19028a(Context context) {
        if (this.f6319d >= 3) {
            C0972a.m20678b("JDataConfigManager", "try more than 3 times,won't try again");
            C1229b.m19175e(context, "JDataConfigManager");
            this.f6319d = 0;
            return;
        }
        if (C1229b.m19198a(context, "JDataConfigManager")) {
            m19023b(context);
            String b = m19022b(this.f6320e);
            if (!TextUtils.isEmpty(b)) {
                if (m19025a(b) == 2000) {
                    C1295c.m18814a(context, "bac.catch", b);
                }
                C1229b.m19175e(context, "JDataConfigManager");
                this.f6319d = 0;
            } else {
                this.f6319d++;
            }
        } else {
            m19023b(context);
        }
    }

    /* renamed from: a */
    public void m19027a(Context context, int i) {
        try {
            FutureTask futureTask = new FutureTask(new CallableC1246a(context));
            C1232d.m19117a(futureTask);
            futureTask.get(i, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            C0972a.m20678b("JDataConfigManager", "requestConfigSync timeout");
        }
    }

    /* renamed from: a */
    public void m19026a(final Context context, final AbstractC1243b bVar) {
        C1232d.m19117a(new AbstractRunnableC1233e() { // from class: cn.jiguang.s.c.1
            @Override // cn.jiguang.p125o.AbstractRunnableC1233e
            /* renamed from: a */
            public void mo18816a() {
                try {
                    C1244c.this.m19028a(context);
                } catch (Throwable th) {
                    C0972a.m20678b("JDataConfigManager", "request config error:" + th);
                }
                AbstractC1243b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo18817a();
                }
            }
        });
    }
}
