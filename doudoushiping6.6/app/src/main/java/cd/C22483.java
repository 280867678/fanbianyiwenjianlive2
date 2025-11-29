package cd;

import com.cloudinject.feature.App;
import java.lang.Thread;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̗̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22483 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C22402.m69556(CryptoBox.decrypt("D76C9FF07E69E4737B5B57B824467EDFE3DAE7CEB2F04DDF"), C22406.m69549(App.getContext(), th));
    }
}
