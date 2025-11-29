package org1.greenrobot.eventbus.p525q;

import android.util.Log;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.logging.Level;
import org1.greenrobot.eventbus.Logger;

/* renamed from: h.a.a.q.a */
/* loaded from: classes2.dex */
public class AndroidLogger implements Logger {

    /* renamed from: b */
    public static final boolean f21001b;

    /* renamed from: a */
    public final String f21002a;

    static {
        boolean z = false;
        try {
            if (Class.forName("android.util.Log") != null) {
                z = true;
            }
        } catch (ClassNotFoundException unused) {
        }
        f21001b = z;
    }

    public AndroidLogger(String str) {
        this.f21002a = str;
    }

    /* renamed from: a */
    public static boolean m281a() {
        return f21001b;
    }

    @Override // p522h.p523a.p524a.Logger
    /* renamed from: a */
    public void mo279a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(m280a(level), this.f21002a, str);
        }
    }

    @Override // p522h.p523a.p524a.Logger
    /* renamed from: a */
    public void mo278a(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int a = m280a(level);
            String str2 = this.f21002a;
            Log.println(a, str2, str + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th));
        }
    }

    /* renamed from: a */
    public final int m280a(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            return intValue < 500 ? 2 : 3;
        }
        if (intValue < 900) {
            return 4;
        }
        return intValue < 1000 ? 5 : 6;
    }
}
