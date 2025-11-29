package cn.jiguang.internal;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p112c.C1152b;
import cn.jiguang.p114dy.C1173b;

/* loaded from: classes.dex */
public class JCoreInternalHelper {
    private static final String TAG = "JCoreInternalHelper";
    private static JCoreHelperAction jCoreHelperAction;
    private static final Object locker = new Object();
    private static volatile JCoreInternalHelper mJCoreBridge;

    private JCoreInternalHelper() {
    }

    public static JCoreInternalHelper getInstance() {
        if (mJCoreBridge == null) {
            synchronized (locker) {
                if (mJCoreBridge == null) {
                    mJCoreBridge = new JCoreInternalHelper();
                }
            }
        }
        return mJCoreBridge;
    }

    public Object commonMethod(final Context context, final String str, final Object obj) {
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return jCoreHelperAction2.onCommonMethod(context, str, obj);
        }
        C1146d.m19769a("ONCE_TASK", new AbstractRunnableC1142b("JCoreInternalHelper#commonMethod") { // from class: cn.jiguang.internal.JCoreInternalHelper.3
            @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
            /* renamed from: a */
            public void mo19294a() {
                try {
                    JCoreInternalHelper.this.initLoad(context);
                    JCoreInternalHelper.jCoreHelperAction.onCommonMethod(context, str, obj);
                } catch (Throwable th) {
                    C1037c.m20337g(JCoreInternalHelper.TAG, "commonMethod e:" + th);
                }
            }
        });
        return null;
    }

    public Bundle directHandle(final Context context, final String str, final String str2, final Bundle bundle) {
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return jCoreHelperAction2.directHandle(context, str, str2, bundle);
        }
        C1146d.m19769a("ONCE_TASK", new AbstractRunnableC1142b("JCoreInternalHelper#directHandle") { // from class: cn.jiguang.internal.JCoreInternalHelper.2
            @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
            /* renamed from: a */
            public void mo19294a() {
                try {
                    JCoreInternalHelper.this.initLoad(context);
                    JCoreInternalHelper.jCoreHelperAction.directHandle(context, str, str2, bundle);
                } catch (Throwable th) {
                    C1037c.m20337g(JCoreInternalHelper.TAG, "directHandle e:" + th);
                }
            }
        });
        return new Bundle();
    }

    public synchronized void initLoad(Context context) {
        if (jCoreHelperAction == null) {
            if (context != null) {
                if (C0909a.m20889a()) {
                    C1173b.m19574a().m19573a(context, 1);
                }
                if (jCoreHelperAction == null) {
                    C1037c.m20344c(TAG, "load action by local");
                    jCoreHelperAction = new C1152b();
                }
            }
        }
    }

    public Object onEvent(final Context context, final String str, final int i, boolean z, final String str2, final Bundle bundle, final Object... objArr) {
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return jCoreHelperAction2.onEvent(context, str, i, str2, bundle, objArr);
        }
        if (!z) {
            return new C1152b().onEvent(context, str, i, str2, bundle, objArr);
        }
        C1146d.m19769a("ONCE_TASK", new AbstractRunnableC1142b("JCoreInternalHelper#onEvent") { // from class: cn.jiguang.internal.JCoreInternalHelper.1
            @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
            /* renamed from: a */
            public void mo19294a() {
                try {
                    JCoreInternalHelper.this.initLoad(context);
                    JCoreInternalHelper.jCoreHelperAction.onEvent(context, str, i, str2, bundle, objArr);
                } catch (Throwable th) {
                    C1037c.m20337g(JCoreInternalHelper.TAG, "onEvent e:" + th);
                }
            }
        });
        return null;
    }
}
