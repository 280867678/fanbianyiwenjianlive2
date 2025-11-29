package android.support.p036v7.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.p036v7.app.ActionBarDrawerToggle;
import android.support.p036v7.view.ActionMode;
import android.support.p036v7.widget.Toolbar;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.v7.app.e */
/* loaded from: classes.dex */
public abstract class AppCompatDelegate {

    /* renamed from: a */
    private static int f2779a = -1;

    /* renamed from: a */
    public abstract ActionBar mo23329a();

    /* renamed from: a */
    public abstract ActionMode mo23318a(ActionMode.AbstractC0592a aVar);

    /* renamed from: a */
    public abstract <T extends View> T mo23328a(int i);

    /* renamed from: a */
    public abstract void mo23324a(Configuration configuration);

    /* renamed from: a */
    public abstract void mo23323a(Bundle bundle);

    /* renamed from: a */
    public abstract void mo23316a(Toolbar toolbar);

    /* renamed from: a */
    public abstract void mo23313a(View view);

    /* renamed from: a */
    public abstract void mo23312a(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: a */
    public abstract void mo23308a(CharSequence charSequence);

    /* renamed from: b */
    public abstract MenuInflater mo23307b();

    /* renamed from: b */
    public abstract void mo23306b(int i);

    /* renamed from: b */
    public abstract void mo23304b(Bundle bundle);

    /* renamed from: b */
    public abstract void mo23299b(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: c */
    public abstract void mo23298c();

    /* renamed from: c */
    public abstract void mo23295c(Bundle bundle);

    /* renamed from: c */
    public abstract boolean mo23297c(int i);

    /* renamed from: d */
    public abstract void mo23293d();

    /* renamed from: e */
    public abstract void mo23290e();

    /* renamed from: f */
    public abstract void mo23287f();

    /* renamed from: g */
    public abstract void mo23285g();

    /* renamed from: h */
    public abstract ActionBarDrawerToggle.AbstractC0540a mo23283h();

    /* renamed from: i */
    public abstract void mo23281i();

    /* renamed from: j */
    public abstract boolean mo23279j();

    /* renamed from: a */
    public static AppCompatDelegate m23334a(Activity activity, AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(activity, activity.getWindow(), dVar);
    }

    /* renamed from: a */
    public static AppCompatDelegate m23333a(Dialog dialog, AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(dialog.getContext(), dialog.getWindow(), dVar);
    }

    /* renamed from: k */
    public static int m23332k() {
        return f2779a;
    }
}
