package com.umeng.p412qq.p413a;

import android.content.Intent;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.qq.a.k */
/* loaded from: classes5.dex */
public class C16242k {

    /* renamed from: a */
    private static final String f50544a = "openSDK_LOG.UIListenerManager";

    /* renamed from: b */
    private static C16242k f50545b;

    /* renamed from: c */
    private Map<String, C16243a> f50546c;

    /* renamed from: b */
    private AbstractC16235d m23474b(int i, AbstractC16235d dVar) {
        return dVar;
    }

    /* renamed from: a */
    public static C16242k m23481a() {
        if (f50545b == null) {
            f50545b = new C16242k();
        }
        return f50545b;
    }

    private C16242k() {
        this.f50546c = Collections.synchronizedMap(new HashMap());
        if (this.f50546c == null) {
            this.f50546c = Collections.synchronizedMap(new HashMap());
        }
    }

    /* renamed from: a */
    public Object m23478a(int i, AbstractC16235d dVar) {
        C16243a put;
        String a = C16245m.m23473a(i);
        if (a == null) {
            return null;
        }
        synchronized (this.f50546c) {
            put = this.f50546c.put(a, new C16243a(i, dVar));
        }
        if (put == null) {
            return null;
        }
        return put.f50548b;
    }

    /* renamed from: a */
    public Object m23475a(String str, AbstractC16235d dVar) {
        C16243a put;
        int a = C16245m.m23469a(str);
        if (a == -1) {
            return null;
        }
        synchronized (this.f50546c) {
            put = this.f50546c.put(str, new C16243a(a, dVar));
        }
        if (put == null) {
            return null;
        }
        return put.f50548b;
    }

    /* renamed from: a */
    public AbstractC16235d m23480a(int i) {
        String a = C16245m.m23473a(i);
        if (a == null) {
            return null;
        }
        return m23476a(a);
    }

    /* renamed from: a */
    public AbstractC16235d m23476a(String str) {
        C16243a aVar;
        if (str == null) {
            return null;
        }
        synchronized (this.f50546c) {
            aVar = this.f50546c.get(str);
            this.f50546c.remove(str);
        }
        if (aVar == null) {
            return null;
        }
        return aVar.f50548b;
    }

    /* renamed from: a */
    public void m23477a(Intent intent, AbstractC16235d dVar) {
        if (intent == null) {
            dVar.mo23419a();
            return;
        }
        String stringExtra = intent.getStringExtra("key_action");
        if ("action_login".equals(stringExtra)) {
            int intExtra = intent.getIntExtra("key_error_code", 0);
            if (intExtra == 0) {
                String stringExtra2 = intent.getStringExtra("key_response");
                if (stringExtra2 != null) {
                    try {
                        dVar.mo23417a(C16237f.m23511b(stringExtra2));
                    } catch (JSONException unused) {
                        dVar.mo23418a(new C16244l(-4, "服务器返回数据格式有误!", stringExtra2));
                    }
                } else {
                    dVar.mo23417a(new JSONObject());
                }
            } else {
                dVar.mo23418a(new C16244l(intExtra, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
            }
        } else if ("action_share".equals(stringExtra)) {
            String stringExtra3 = intent.getStringExtra("result");
            String stringExtra4 = intent.getStringExtra("response");
            if (C16398a.f51289W.equals(stringExtra3)) {
                dVar.mo23419a();
            } else if ("error".equals(stringExtra3)) {
                dVar.mo23418a(new C16244l(-6, "unknown error", stringExtra4 + ""));
            } else if ("complete".equals(stringExtra3)) {
                try {
                    dVar.mo23417a(new JSONObject(stringExtra4 == null ? "{\"ret\": 0}" : stringExtra4));
                } catch (JSONException e) {
                    e.printStackTrace();
                    dVar.mo23418a(new C16244l(-4, "json error", stringExtra4 + ""));
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m23479a(int i, int i2, Intent intent, AbstractC16235d dVar) {
        AbstractC16235d a = m23480a(i);
        if (a == null) {
            if (dVar == null) {
                return false;
            }
            a = m23474b(i, dVar);
        }
        if (i2 != -1) {
            a.mo23419a();
        } else if (intent == null) {
            a.mo23418a(new C16244l(-6, "onActivityResult intent data is null.", "onActivityResult intent data is null."));
            return true;
        } else {
            String stringExtra = intent.getStringExtra("key_action");
            if ("action_login".equals(stringExtra)) {
                int intExtra = intent.getIntExtra("key_error_code", 0);
                if (intExtra == 0) {
                    String stringExtra2 = intent.getStringExtra("key_response");
                    if (stringExtra2 != null) {
                        try {
                            a.mo23417a(C16237f.m23511b(stringExtra2));
                        } catch (JSONException unused) {
                            a.mo23418a(new C16244l(-4, "服务器返回数据格式有误!", stringExtra2));
                        }
                    } else {
                        a.mo23417a(new JSONObject());
                    }
                } else {
                    a.mo23418a(new C16244l(intExtra, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                }
            } else if ("action_share".equals(stringExtra)) {
                String stringExtra3 = intent.getStringExtra("result");
                String stringExtra4 = intent.getStringExtra("response");
                if (C16398a.f51289W.equals(stringExtra3)) {
                    a.mo23419a();
                } else if ("error".equals(stringExtra3)) {
                    a.mo23418a(new C16244l(-6, "unknown error", stringExtra4 + ""));
                } else if ("complete".equals(stringExtra3)) {
                    try {
                        a.mo23417a(new JSONObject(stringExtra4 == null ? "{\"ret\": 0}" : stringExtra4));
                    } catch (JSONException e) {
                        e.printStackTrace();
                        a.mo23418a(new C16244l(-4, "json error", stringExtra4 + ""));
                    }
                }
            } else {
                int intExtra2 = intent.getIntExtra("key_error_code", 0);
                if (intExtra2 == 0) {
                    String stringExtra5 = intent.getStringExtra("key_response");
                    if (stringExtra5 != null) {
                        try {
                            a.mo23417a(C16237f.m23511b(stringExtra5));
                        } catch (JSONException unused2) {
                            a.mo23418a(new C16244l(-4, "服务器返回数据格式有误!", stringExtra5));
                        }
                    } else {
                        a.mo23417a(new JSONObject());
                    }
                } else {
                    a.mo23418a(new C16244l(intExtra2, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                }
            }
        }
        return true;
    }

    /* renamed from: com.umeng.qq.a.k$a */
    /* loaded from: classes5.dex */
    public class C16243a {

        /* renamed from: a */
        public int f50547a;

        /* renamed from: b */
        public AbstractC16235d f50548b;

        public C16243a(int i, AbstractC16235d dVar) {
            this.f50547a = i;
            this.f50548b = dVar;
        }
    }
}
