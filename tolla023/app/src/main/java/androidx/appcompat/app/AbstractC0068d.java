package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p006b.p020d.C0936b;

/* renamed from: androidx.appcompat.app.d */
/* loaded from: classes.dex */
public abstract class AbstractC0068d {

    /* renamed from: a */
    private static int f230a = -100;

    /* renamed from: b */
    private static final C0936b<WeakReference<AbstractC0068d>> f231b = new C0936b<>();

    /* renamed from: c */
    private static final Object f232c = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m27452c(AbstractC0068d abstractC0068d) {
        synchronized (f232c) {
            m27446y(abstractC0068d);
            f231b.add(new WeakReference<>(abstractC0068d));
        }
    }

    /* renamed from: g */
    public static AbstractC0068d m27450g(Activity activity, AbstractC0067c abstractC0067c) {
        return new LayoutInflater$Factory2C0069e(activity, abstractC0067c);
    }

    /* renamed from: h */
    public static AbstractC0068d m27449h(Dialog dialog, AbstractC0067c abstractC0067c) {
        return new LayoutInflater$Factory2C0069e(dialog, abstractC0067c);
    }

    /* renamed from: j */
    public static int m27448j() {
        return f230a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public static void m27447x(AbstractC0068d abstractC0068d) {
        synchronized (f232c) {
            m27446y(abstractC0068d);
        }
    }

    /* renamed from: y */
    private static void m27446y(AbstractC0068d abstractC0068d) {
        synchronized (f232c) {
            Iterator<WeakReference<AbstractC0068d>> it = f231b.iterator();
            while (it.hasNext()) {
                AbstractC0068d abstractC0068d2 = it.next().get();
                if (abstractC0068d2 == abstractC0068d || abstractC0068d2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: A */
    public abstract void mo27445A(int i);

    /* renamed from: B */
    public abstract void mo27443B(View view);

    /* renamed from: C */
    public abstract void mo27441C(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: D */
    public abstract void mo27439D(Toolbar toolbar);

    /* renamed from: E */
    public void mo27437E(int i) {
    }

    /* renamed from: F */
    public abstract void mo27435F(CharSequence charSequence);

    /* renamed from: d */
    public abstract void mo27402d(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    /* renamed from: e */
    public void m27451e(Context context) {
    }

    /* renamed from: f */
    public Context mo27399f(Context context) {
        m27451e(context);
        return context;
    }

    /* renamed from: i */
    public abstract <T extends View> T mo27395i(int i);

    /* renamed from: k */
    public int mo27392k() {
        return -100;
    }

    /* renamed from: l */
    public abstract MenuInflater mo27390l();

    /* renamed from: m */
    public abstract AbstractC0061a mo27388m();

    /* renamed from: n */
    public abstract void mo27386n();

    /* renamed from: o */
    public abstract void mo27384o();

    /* renamed from: p */
    public abstract void mo27382p(Configuration configuration);

    /* renamed from: q */
    public abstract void mo27380q(Bundle bundle);

    /* renamed from: r */
    public abstract void mo27378r();

    /* renamed from: s */
    public abstract void mo27376s(Bundle bundle);

    /* renamed from: t */
    public abstract void mo27374t();

    /* renamed from: u */
    public abstract void mo27372u(Bundle bundle);

    /* renamed from: v */
    public abstract void mo27370v();

    /* renamed from: w */
    public abstract void mo27368w();

    /* renamed from: z */
    public abstract boolean mo27364z(int i);
}
