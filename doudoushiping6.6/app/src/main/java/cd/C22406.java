package cd;

import android.content.Context;
import android.os.Build;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̙̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22406 implements Thread.UncaughtExceptionHandler {

    /* renamed from: ̖̖̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private static C22406 f68059;
    private Context mContext;

    /* renamed from: ̙̙̖̗̙̖̙  reason: not valid java name and contains not printable characters */
    private Thread.UncaughtExceptionHandler f68060;

    /* renamed from: ̗̙̗̖  reason: not valid java name and contains not printable characters */
    private void m72728(String str) {
    }

    private C22406() {
    }

    /* renamed from: ̗̗̗̙̙̖  reason: not valid java name and contains not printable characters */
    public static C22406 m72727() {
        if (f68059 == null) {
            synchronized (C22406.class) {
                if (f68059 == null) {
                    f68059 = new C22406();
                }
            }
        }
        return f68059;
    }

    public void init(Context context) {
        this.mContext = context;
        this.f68060 = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        if (!m69550(th) && (uncaughtExceptionHandler = this.f68060) != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* renamed from: ̖ */
    private boolean m69550(Throwable th) {
        if (th == null) {
            return false;
        }
        m72728(m69549(this.mContext, th));
        return true;
    }

    /* renamed from: ̗ */
    public static String m69549(Context context, Throwable th) {
        Field[] declaredFields;
        HashMap hashMap = new HashMap();
        try {
            if (context.getPackageManager().getPackageInfo(context.getPackageName(), 1) != null) {
                hashMap.put(CryptoBox.decrypt("BCF4163AD9AFED48"), C22366.m72655());
                hashMap.put(CryptoBox.decrypt("6977C9672D1480353F71FE36FA3D286F"), C22366.m72658());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (Field field : Build.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                hashMap.put(field.getName(), field.get(null).toString());
            } catch (Exception unused) {
            }
        }
        String str = "";
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            str = stringWriter.toString();
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : hashMap.entrySet()) {
            stringBuffer.append(((String) entry.getKey()) + CryptoBox.decrypt("BB5F4C31F8CE015C") + ((String) entry.getValue()) + "\n");
        }
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
