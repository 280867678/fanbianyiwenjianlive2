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
import p006b.p020d.C0928b;

/* renamed from: androidx.appcompat.app.d */
/* loaded from: classes.dex */
public abstract class AbstractC0068d {

    /* renamed from: a */
    private static int f230a = -100;

    /* renamed from: b */
    private static final C0928b<WeakReference<AbstractC0068d>> f231b = new C0928b<>();

    /* renamed from: c */
    private static final Object f232c = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m26417c(AbstractC0068d abstractC0068d) {
        synchronized (f232c) {
            m26411y(abstractC0068d);
            f231b.add(new WeakReference<>(abstractC0068d));
        }
    }

    /* renamed from: g */
    public static AbstractC0068d m26415g(Activity activity, AbstractC0067c abstractC0067c) {
        return new LayoutInflater$Factory2C0069e(activity, abstractC0067c);
    }

    /* renamed from: h */
    public static AbstractC0068d m26414h(Dialog dialog, AbstractC0067c abstractC0067c) {
        return new LayoutInflater$Factory2C0069e(dialog, abstractC0067c);
    }

    /* renamed from: j */
    public static int m26413j() {
        return f230a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public static void m26412x(AbstractC0068d abstractC0068d) {
        synchronized (f232c) {
            m26411y(abstractC0068d);
        }
    }

    /* renamed from: y */
    private static void m26411y(AbstractC0068d abstractC0068d) {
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
    public abstract void mo26410A(int i);

    /* renamed from: B */
    public abstract void mo26408B(View view);

    /* renamed from: C */
    public abstract void mo26406C(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: D */
    public abstract void mo26404D(Toolbar toolbar);

    /* renamed from: E */
    public void mo26402E(int i) {
    }

    /* renamed from: F */
    public abstract void mo26400F(CharSequence charSequence);

    /* renamed from: d */
    public abstract void mo26367d(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    /* renamed from: e */
    public void m26416e(Context context) {
    }

    /* renamed from: f */
    public Context mo26364f(Context context) {
        m26416e(context);
        return context;
    }

    /* renamed from: i */
    public abstract <T extends View> T mo26360i(int i);

    /* renamed from: k */
    public int mo26357k() {
        return -100;
    }

    /* renamed from: l */
    public abstract MenuInflater mo26355l();

    /* renamed from: m */
    public abstract AbstractC0061a mo26353m();

    /* renamed from: n */
    public abstract void mo26351n();

    /* renamed from: o */
    public abstract void mo26349o();

    /* renamed from: p */
    public abstract void mo26347p(Configuration configuration);

    /* renamed from: q */
    public abstract void mo26345q(Bundle bundle);

    /* renamed from: r */
    public abstract void mo26343r();

    /* renamed from: s */
    public abstract void mo26341s(Bundle bundle);

    /* renamed from: t */
    public abstract void mo26339t();

    /* renamed from: u */
    public abstract void mo26337u(Bundle bundle);

    /* renamed from: v */
    public abstract void mo26335v();

    /* renamed from: w */
    public abstract void mo26333w();

    /* renamed from: z */
    public abstract boolean mo26329z(int i);
}
