package org.greenrobot.eventbus.p475r;

import android.util.Log;
import java.util.logging.Level;
import org.greenrobot.eventbus.AbstractC7793g;

/* renamed from: org.greenrobot.eventbus.r.a */
/* loaded from: classes2.dex */
public class C7808a implements AbstractC7793g {

    /* renamed from: a */
    private static final boolean f30812a;

    /* renamed from: b */
    private final String f30813b;

    static {
        boolean z;
        try {
            Class.forName("android.util.Log");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        f30812a = z;
    }

    public C7808a(String str) {
        this.f30813b = str;
    }

    /* renamed from: c */
    public static boolean m131c() {
        return f30812a;
    }

    /* renamed from: d */
    private int m130d(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            return intValue < 500 ? 2 : 3;
        } else if (intValue < 900) {
            return 4;
        } else {
            return intValue < 1000 ? 5 : 6;
        }
    }

    @Override // org.greenrobot.eventbus.AbstractC7793g
    /* renamed from: a */
    public void mo133a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(m130d(level), this.f30813b, str);
        }
    }

    @Override // org.greenrobot.eventbus.AbstractC7793g
    /* renamed from: b */
    public void mo132b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int m130d = m130d(level);
            String str2 = this.f30813b;
            Log.println(m130d, str2, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
