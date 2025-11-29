package h.a.a.q;

import android.util.Log;
import com.tencent.qcloud.core.util.IOUtils;
import h.a.a.f;
import java.util.logging.Level;

/* compiled from: AndroidLogger.java */
/* loaded from: classes2.dex */
public class a implements f {

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f14705b;

    /* renamed from: a  reason: collision with root package name */
    public final String f14706a;

    static {
        boolean z = false;
        try {
            if (Class.forName("android.util.Log") != null) {
                z = true;
            }
        } catch (ClassNotFoundException unused) {
        }
        f14705b = z;
    }

    public a(String str) {
        this.f14706a = str;
    }

    public static boolean a() {
        return f14705b;
    }

    @Override // h.a.a.f
    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(a(level), this.f14706a, str);
        }
    }

    @Override // h.a.a.f
    public void a(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int a2 = a(level);
            String str2 = this.f14706a;
            Log.println(a2, str2, str + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th));
        }
    }

    public final int a(Level level) {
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
