package butterknife.internal;

import android.view.View;
import p010b.p011a.RunnableC0740a;

/* loaded from: classes.dex */
public abstract class DebouncingOnClickListener implements View.OnClickListener {

    /* renamed from: a */
    public static boolean f6528a = true;

    /* renamed from: b */
    public static final Runnable f6529b = RunnableC0740a.f6513a;

    /* renamed from: a */
    public abstract void m36110a(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (f6528a) {
            f6528a = false;
            view.post(f6529b);
            m36110a(view);
        }
    }
}
