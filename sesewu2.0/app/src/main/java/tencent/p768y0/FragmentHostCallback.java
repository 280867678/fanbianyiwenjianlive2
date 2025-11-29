package tencent.p768y0;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import tencent.p147e0.AppOpsManagerCompat;

/* renamed from: tencent.y0.y */
/* loaded from: classes.dex */
public abstract class FragmentHostCallback<E> extends FragmentContainer {

    /* renamed from: a */
    public final Activity f26164a;

    /* renamed from: b */
    public final Context f26165b;

    /* renamed from: c */
    public final Handler f26166c;

    /* renamed from: d */
    public final FragmentManager f26167d = new FragmentManagerImpl();

    public FragmentHostCallback(ActivityC6903p pVar) {
        Handler handler = new Handler();
        this.f26164a = pVar;
        AppOpsManagerCompat.m9003e(pVar, "context == null");
        this.f26165b = pVar;
        AppOpsManagerCompat.m9003e(handler, "handler == null");
        this.f26166c = handler;
    }

    /* renamed from: d */
    public abstract void mo814d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: f */
    public abstract E mo813f();

    /* renamed from: j */
    public abstract LayoutInflater mo812j();

    /* renamed from: k */
    public abstract boolean mo811k(Fragment mVar);

    /* renamed from: l */
    public abstract void mo810l();
}
