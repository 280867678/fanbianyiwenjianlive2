package d.l.c;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
final class k9 extends j9 {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ Runnable f10551d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(Context context, File file, Runnable runnable) {
        super(context, file, null);
        this.f10551d = runnable;
    }

    @Override // d.l.c.j9
    protected void a(Context context) {
        Runnable runnable = this.f10551d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
