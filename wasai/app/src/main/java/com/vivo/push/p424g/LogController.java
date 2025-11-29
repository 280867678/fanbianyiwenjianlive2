package com.vivo.push.p424g;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.vivo.push.p418a.CommandBridge;
import com.vivo.push.p419b.OnLogReceiveCommand;
import com.vivo.push.p422e.TestManager;
import java.util.Iterator;

/* renamed from: com.vivo.push.g.q */
/* loaded from: classes2.dex */
public final class LogController implements LogProxy {

    /* renamed from: a */
    private static final String f19260a = "(" + Process.myPid() + ")";

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: a */
    public final int mo5146a(String str, String str2) {
        String concat = "VivoPush.".concat(String.valueOf(str));
        return Log.e(concat, f19260a + str2);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: a */
    public final int mo5144a(String str, Throwable th) {
        return Log.e("VivoPush.".concat(String.valueOf(str)), Log.getStackTraceString(th));
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: a */
    public final int mo5145a(String str, String str2, Throwable th) {
        String concat = "VivoPush.".concat(String.valueOf(str));
        return Log.e(concat, f19260a + str2, th);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: b */
    public final int mo5141b(String str, String str2) {
        String concat = "VivoPush.".concat(String.valueOf(str));
        return Log.w(concat, f19260a + str2);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: c */
    public final int mo5138c(String str, String str2) {
        String concat = "VivoPush.".concat(String.valueOf(str));
        return Log.d(concat, f19260a + str2);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: d */
    public final int mo5137d(String str, String str2) {
        if (!C4598s.m5135a()) {
            return -1;
        }
        String concat = "VivoPush.".concat(String.valueOf(str));
        return Log.i(concat, f19260a + str2);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: b */
    public final int mo5140b(String str, String str2, Throwable th) {
        if (!C4598s.m5135a()) {
            return -1;
        }
        String concat = "VivoPush.".concat(String.valueOf(str));
        return Log.i(concat, f19260a + str2, th);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: e */
    public final int mo5136e(String str, String str2) {
        if (!C4598s.m5135a()) {
            return -1;
        }
        String concat = "VivoPush.".concat(String.valueOf(str));
        return Log.v(concat, f19260a + str2);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: a */
    public final String mo5143a(Throwable th) {
        return Log.getStackTraceString(th);
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: a */
    public final void mo5147a(Context context, String str) {
        if (m5149a()) {
            m5148a(context, str, 0);
        }
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: b */
    public final void mo5142b(Context context, String str) {
        if (m5149a()) {
            m5148a(context, str, 1);
        }
    }

    @Override // com.vivo.push.p424g.LogProxy
    /* renamed from: c */
    public final void mo5139c(Context context, String str) {
        if (m5149a()) {
            m5148a(context, str, 2);
        }
    }

    /* renamed from: a */
    private void m5148a(Context context, String str, int i) {
        OnLogReceiveCommand jVar = new OnLogReceiveCommand();
        jVar.m5385a(str);
        jVar.m5386a(i);
        if (i > 0) {
            mo5137d("LogController", str);
        }
        if (context.getPackageName().equals("com.vivo.pushservice")) {
            jVar.m5384a(true);
            Iterator<String> it2 = TestManager.m5280a().m5279b().iterator();
            while (it2.hasNext()) {
                CommandBridge.m5398a(context, jVar, it2.next());
            }
            return;
        }
        jVar.m5384a(false);
        CommandBridge.m5398a(context, jVar, context.getPackageName());
    }

    /* renamed from: a */
    private static boolean m5149a() {
        C4598s.m5135a();
        return TestManager.m5280a().m5278c();
    }
}
