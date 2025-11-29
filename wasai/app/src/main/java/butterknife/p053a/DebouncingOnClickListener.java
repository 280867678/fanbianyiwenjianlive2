package butterknife.p053a;

import android.view.View;

/* renamed from: butterknife.a.a */
/* loaded from: classes.dex */
public abstract class DebouncingOnClickListener implements View.OnClickListener {

    /* renamed from: a */
    static boolean f4410a = true;

    /* renamed from: b */
    private static final Runnable f4411b = new Runnable() { // from class: butterknife.a.a.1
        @Override // java.lang.Runnable
        public void run() {
            DebouncingOnClickListener.f4410a = true;
        }
    };

    /* renamed from: a */
    public abstract void mo4073a(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (f4410a) {
            f4410a = false;
            view.post(f4411b);
            mo4073a(view);
        }
    }
}
