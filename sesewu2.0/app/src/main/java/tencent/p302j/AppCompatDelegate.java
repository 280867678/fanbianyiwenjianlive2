package tencent.p302j;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import tencent.p643u.C5537c;

/* renamed from: tencent.j.h */
/* loaded from: classes.dex */
public abstract class AppCompatDelegate {

    /* renamed from: a */
    public static final C5537c<WeakReference<AppCompatDelegate>> f11008a = new C5537c<>(0);

    /* renamed from: b */
    public static final Object f11009b = new Object();

    /* renamed from: s */
    public static void m8052s(AppCompatDelegate hVar) {
        synchronized (f11009b) {
            Iterator<WeakReference<AppCompatDelegate>> it = f11008a.iterator();
            while (it.hasNext()) {
                AppCompatDelegate hVar2 = it.next().get();
                if (hVar2 == hVar || hVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: c */
    public abstract void mo8026c(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: d */
    public Context mo8025d(Context context) {
        return context;
    }

    /* renamed from: e */
    public abstract <T extends View> T mo8024e(int i);

    /* renamed from: f */
    public int mo8023f() {
        return -100;
    }

    /* renamed from: g */
    public abstract MenuInflater mo8022g();

    /* renamed from: h */
    public abstract ActionBar mo8021h();

    /* renamed from: i */
    public abstract void mo8020i();

    /* renamed from: j */
    public abstract void mo8019j();

    /* renamed from: k */
    public abstract void mo8018k(Configuration configuration);

    /* renamed from: l */
    public abstract void mo8017l(Bundle bundle);

    /* renamed from: m */
    public abstract void mo8016m();

    /* renamed from: n */
    public abstract void mo8015n(Bundle bundle);

    /* renamed from: o */
    public abstract void mo8014o();

    /* renamed from: p */
    public abstract void mo8013p(Bundle bundle);

    /* renamed from: q */
    public abstract void mo8012q();

    /* renamed from: r */
    public abstract void mo8011r();

    /* renamed from: t */
    public abstract boolean mo8010t(int i);

    /* renamed from: u */
    public abstract void mo8009u(int i);

    /* renamed from: v */
    public abstract void mo8008v(View view);

    /* renamed from: w */
    public abstract void mo8007w(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: x */
    public abstract void mo8006x(Toolbar toolbar);

    /* renamed from: y */
    public void mo8005y(int i) {
    }

    /* renamed from: z */
    public abstract void mo8004z(CharSequence charSequence);
}
