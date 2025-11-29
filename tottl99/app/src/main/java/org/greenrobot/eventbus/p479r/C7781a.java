package org.greenrobot.eventbus.p479r;

import android.util.Log;
import java.util.logging.Level;
import org.greenrobot.eventbus.AbstractC7766g;

/* renamed from: org.greenrobot.eventbus.r.a */
/* loaded from: classes2.dex */
public class C7781a implements AbstractC7766g {

    /* renamed from: a */
    private static final boolean f27963a;

    /* renamed from: b */
    private final String f27964b;

    static {
        boolean z;
        try {
            Class.forName("android.util.Log");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        f27963a = z;
    }

    public C7781a(String str) {
        this.f27964b = str;
    }

    /* renamed from: c */
    public static boolean m32734c() {
        return f27963a;
    }

    /* renamed from: d */
    private int m32735d(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            return intValue < 500 ? 2 : 3;
        } else if (intValue < 900) {
            return 4;
        } else {
            return intValue < 1000 ? 5 : 6;
        }
    }

    @Override // org.greenrobot.eventbus.AbstractC7766g
    /* renamed from: a */
    public void mo26434a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(m32735d(level), this.f27964b, str);
        }
    }

    @Override // org.greenrobot.eventbus.AbstractC7766g
    /* renamed from: b */
    public void mo26435b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int m32735d = m32735d(level);
            String str2 = this.f27964b;
            Log.println(m32735d, str2, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
