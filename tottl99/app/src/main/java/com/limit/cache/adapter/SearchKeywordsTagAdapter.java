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
import p006b.p020d.C0910b;

/* renamed from: androidx.appcompat.app.d */
/* loaded from: classes.dex */
public abstract class AbstractC0058d {

    /* renamed from: a */
    private static int f230a = -100;

    /* renamed from: b */
    private static final C0910b<WeakReference<AbstractC0058d>> f231b = new C0910b<>();

    /* renamed from: c */
    private static final Object f232c = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m201c(AbstractC0058d abstractC0058d) {
        synchronized (f232c) {
            m206y(abstractC0058d);
            f231b.add(new WeakReference<>(abstractC0058d));
        }
    }

    /* renamed from: g */
    public static AbstractC0058d m202g(Activity activity, AbstractC0057c abstractC0057c) {
        return new LayoutInflater$Factory2C0059e(activity, abstractC0057c);
    }

    /* renamed from: h */
    public static AbstractC0058d m203h(Dialog dialog, AbstractC0057c abstractC0057c) {
        return new LayoutInflater$Factory2C0059e(dialog, abstractC0057c);
    }

    /* renamed from: j */
    public static int m204j() {
        return f230a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public static void m205x(AbstractC0058d abstractC0058d) {
        synchronized (f232c) {
            m206y(abstractC0058d);
        }
    }

    /* renamed from: y */
    private static void m206y(AbstractC0058d abstractC0058d) {
        synchronized (f232c) {
            Iterator<WeakReference<AbstractC0058d>> it = f231b.iterator();
            while (it.hasNext()) {
                AbstractC0058d abstractC0058d2 = it.next().get();
                if (abstractC0058d2 == abstractC0058d || abstractC0058d2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: A */
    public abstract void mo273A(int i);

    /* renamed from: B */
    public abstract void mo274B(View view);

    /* renamed from: C */
    public abstract void mo275C(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: D */
    public abstract void mo276D(Toolbar toolbar);

    /* renamed from: E */
    public void mo277E(int i) {
    }

    /* renamed from: F */
    public abstract void mo278F(CharSequence charSequence);

    /* renamed from: d */
    public abstract void mo279d(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    /* renamed from: e */
    public void mo280e(Context context) {
    }

    /* renamed from: f */
    public Context mo281f(Context context) {
        mo280e(context);
        return context;
    }

    /* renamed from: i */
    public abstract <T extends View> T mo282i(int i);

    /* renamed from: k */
    public int mo283k() {
        return -100;
    }

    /* renamed from: l */
    public abstract MenuInflater mo284l();

    /* renamed from: m */
    public abstract AbstractC0051a mo285m();

    /* renamed from: n */
    public abstract void mo286n();

    /* renamed from: o */
    public abstract void mo287o();

    /* renamed from: p */
    public abstract void mo288p(Configuration configuration);

    /* renamed from: q */
    public abstract void mo289q(Bundle bundle);

    /* renamed from: r */
    public abstract void mo290r();

    /* renamed from: s */
    public abstract void mo291s(Bundle bundle);

    /* renamed from: t */
    public abstract void mo292t();

    /* renamed from: u */
    public abstract void mo293u(Bundle bundle);

    /* renamed from: v */
    public abstract void mo294v();

    /* renamed from: w */
    public abstract void mo295w();

    /* renamed from: z */
    public abstract boolean mo296z(int i);
}
