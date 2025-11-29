package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewPropertyAnimatorCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.o */
/* loaded from: classes.dex */
public interface DecorToolbar {
    /* renamed from: A */
    Menu mo37571A();

    /* renamed from: a */
    ViewGroup mo37570a();

    /* renamed from: a */
    ViewPropertyAnimatorCompat mo37568a(int i, long j);

    /* renamed from: a */
    void mo37569a(int i);

    /* renamed from: a */
    void mo37567a(Drawable drawable);

    /* renamed from: a */
    void mo37566a(SparseArray<Parcelable> sparseArray);

    /* renamed from: a */
    void mo37565a(Menu menu, MenuPresenter.AbstractC0159a aVar);

    /* renamed from: a */
    void mo37564a(View view);

    /* renamed from: a */
    void mo37563a(Window.Callback callback);

    /* renamed from: a */
    void mo37562a(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener);

    /* renamed from: a */
    void mo37561a(MenuPresenter.AbstractC0159a aVar, MenuBuilder.AbstractC0150a aVar2);

    /* renamed from: a */
    void mo37560a(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: a */
    void mo37559a(CharSequence charSequence);

    /* renamed from: a */
    void mo37558a(boolean z);

    /* renamed from: b */
    Context mo37557b();

    /* renamed from: b */
    void mo37556b(int i);

    /* renamed from: b */
    void mo37555b(Drawable drawable);

    /* renamed from: b */
    void mo37554b(SparseArray<Parcelable> sparseArray);

    /* renamed from: b */
    void mo37553b(CharSequence charSequence);

    /* renamed from: b */
    void mo37552b(boolean z);

    /* renamed from: c */
    void mo37550c(int i);

    /* renamed from: c */
    void mo37549c(Drawable drawable);

    /* renamed from: c */
    void mo37548c(CharSequence charSequence);

    /* renamed from: c */
    boolean mo37551c();

    /* renamed from: d */
    void mo37547d();

    /* renamed from: d */
    void mo37546d(int i);

    /* renamed from: d */
    void mo37545d(Drawable drawable);

    /* renamed from: d */
    void mo37544d(CharSequence charSequence);

    /* renamed from: e */
    CharSequence mo37543e();

    /* renamed from: e */
    void mo37542e(int i);

    /* renamed from: e */
    void mo37541e(Drawable drawable);

    /* renamed from: f */
    CharSequence mo37540f();

    /* renamed from: f */
    void mo37539f(int i);

    /* renamed from: g */
    void mo37538g();

    /* renamed from: g */
    void mo37537g(int i);

    /* renamed from: h */
    void mo37536h();

    /* renamed from: h */
    void mo37535h(int i);

    /* renamed from: i */
    void mo37533i(int i);

    /* renamed from: i */
    boolean mo37534i();

    /* renamed from: j */
    void mo37531j(int i);

    /* renamed from: j */
    boolean mo37532j();

    /* renamed from: k */
    boolean mo37530k();

    /* renamed from: l */
    boolean mo37529l();

    /* renamed from: m */
    boolean mo37528m();

    /* renamed from: n */
    boolean mo37527n();

    /* renamed from: o */
    boolean mo37526o();

    /* renamed from: p */
    void mo37525p();

    /* renamed from: q */
    void mo37524q();

    /* renamed from: r */
    int mo37523r();

    /* renamed from: s */
    boolean mo37522s();

    /* renamed from: t */
    boolean mo37521t();

    /* renamed from: u */
    int mo37520u();

    /* renamed from: v */
    int mo37519v();

    /* renamed from: w */
    int mo37518w();

    /* renamed from: x */
    View mo37517x();

    /* renamed from: y */
    int mo37516y();

    /* renamed from: z */
    int mo37515z();
}
