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
    Menu mo42491A();

    /* renamed from: a */
    ViewGroup mo42490a();

    /* renamed from: a */
    ViewPropertyAnimatorCompat mo42488a(int i, long j);

    /* renamed from: a */
    void mo42489a(int i);

    /* renamed from: a */
    void mo42487a(Drawable drawable);

    /* renamed from: a */
    void mo42486a(SparseArray<Parcelable> sparseArray);

    /* renamed from: a */
    void mo42485a(Menu menu, MenuPresenter.AbstractC0163a aVar);

    /* renamed from: a */
    void mo42484a(View view);

    /* renamed from: a */
    void mo42483a(Window.Callback callback);

    /* renamed from: a */
    void mo42482a(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener);

    /* renamed from: a */
    void mo42481a(MenuPresenter.AbstractC0163a aVar, MenuBuilder.AbstractC0154a aVar2);

    /* renamed from: a */
    void mo42480a(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: a */
    void mo42479a(CharSequence charSequence);

    /* renamed from: a */
    void mo42478a(boolean z);

    /* renamed from: b */
    Context mo42477b();

    /* renamed from: b */
    void mo42476b(int i);

    /* renamed from: b */
    void mo42475b(Drawable drawable);

    /* renamed from: b */
    void mo42474b(SparseArray<Parcelable> sparseArray);

    /* renamed from: b */
    void mo42473b(CharSequence charSequence);

    /* renamed from: b */
    void mo42472b(boolean z);

    /* renamed from: c */
    void mo42470c(int i);

    /* renamed from: c */
    void mo42469c(Drawable drawable);

    /* renamed from: c */
    void mo42468c(CharSequence charSequence);

    /* renamed from: c */
    boolean mo42471c();

    /* renamed from: d */
    void mo42467d();

    /* renamed from: d */
    void mo42466d(int i);

    /* renamed from: d */
    void mo42465d(Drawable drawable);

    /* renamed from: d */
    void mo42464d(CharSequence charSequence);

    /* renamed from: e */
    CharSequence mo42463e();

    /* renamed from: e */
    void mo42462e(int i);

    /* renamed from: e */
    void mo42461e(Drawable drawable);

    /* renamed from: f */
    CharSequence mo42460f();

    /* renamed from: f */
    void mo42459f(int i);

    /* renamed from: g */
    void mo42458g();

    /* renamed from: g */
    void mo42457g(int i);

    /* renamed from: h */
    void mo42456h();

    /* renamed from: h */
    void mo42455h(int i);

    /* renamed from: i */
    void mo42453i(int i);

    /* renamed from: i */
    boolean mo42454i();

    /* renamed from: j */
    void mo42451j(int i);

    /* renamed from: j */
    boolean mo42452j();

    /* renamed from: k */
    boolean mo42450k();

    /* renamed from: l */
    boolean mo42449l();

    /* renamed from: m */
    boolean mo42448m();

    /* renamed from: n */
    boolean mo42447n();

    /* renamed from: o */
    boolean mo42446o();

    /* renamed from: p */
    void mo42445p();

    /* renamed from: q */
    void mo42444q();

    /* renamed from: r */
    int mo42443r();

    /* renamed from: s */
    boolean mo42442s();

    /* renamed from: t */
    boolean mo42441t();

    /* renamed from: u */
    int mo42440u();

    /* renamed from: v */
    int mo42439v();

    /* renamed from: w */
    int mo42438w();

    /* renamed from: x */
    View mo42437x();

    /* renamed from: y */
    int mo42436y();

    /* renamed from: z */
    int mo42435z();
}
