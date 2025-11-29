package cd;

import android.content.res.Resources;
import java.lang.Thread;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̖̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
final class C22906 implements Thread.UncaughtExceptionHandler {

    /* renamed from: ̙̗̖̗̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ Thread.UncaughtExceptionHandler f69557;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22906(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f69557 = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (m68795(th)) {
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + CryptoBox.decrypt("10AA664306F77F610EFF40FF0769474DEB8D69F74265C3D3E7801985C3637F4BE2AF10D89C4BF3D1275EF32786D4C1B976F00C8145A1FA5C5C4913569DBF5F9F8E077BC0FD9AA152E8F836E8E834F8FAD960575C5A6BB238B14C01DA15B41DC66B462B4344D467E68333741A5DA02DBABD72B8F93BA3C71364957D63BADCB21B121A4DE21C43A9A9E22DCCCD7BC1D61BC4FE45D2E56B9F75AF70F5E114BC7F6EA8450EAF3131DD8F36BA6EDF158FACAF772F14BBAD62C12D477B1B8045CB5C40"));
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.f69557.uncaughtException(thread, notFoundException);
            return;
        }
        this.f69557.uncaughtException(thread, th);
    }

    /* renamed from: ̗ */
    private boolean m68795(Throwable th) {
        String message;
        if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
            return false;
        }
        return message.contains(CryptoBox.decrypt("E51FE2F45839D91A64B0D33F33957725")) || message.contains(CryptoBox.decrypt("E85F941F852633C43C9324280F01D5C0"));
    }
}
