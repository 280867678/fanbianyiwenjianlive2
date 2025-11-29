package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.i.i;
import androidx.lifecycle.v;
import androidx.loader.a.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FragmentController.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final f<?> f1275a;

    private d(f<?> fVar) {
        this.f1275a = fVar;
    }

    @NonNull
    public static d a(@NonNull f<?> fVar) {
        return new d((f) i.a(fVar, "callbacks == null"));
    }

    @Deprecated
    public void a(@SuppressLint({"UnknownNullness"}) b.b.i<String, a> iVar) {
    }

    @Deprecated
    public void a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    public void b() {
        this.f1275a.s0.n();
    }

    public void c() {
        this.f1275a.s0.o();
    }

    @Deprecated
    public void c(boolean z) {
    }

    public void d() {
        this.f1275a.s0.p();
    }

    public void e() {
        this.f1275a.s0.q();
    }

    public void f() {
        this.f1275a.s0.r();
    }

    @Deprecated
    public void g() {
    }

    public void h() {
        this.f1275a.s0.t();
    }

    public void i() {
        this.f1275a.s0.u();
    }

    public void j() {
        this.f1275a.s0.v();
    }

    @Deprecated
    public void k() {
    }

    @Deprecated
    public void l() {
    }

    @Deprecated
    public void m() {
    }

    public boolean n() {
        return this.f1275a.s0.x();
    }

    public int o() {
        return this.f1275a.s0.y();
    }

    @NonNull
    public g p() {
        return this.f1275a.s0;
    }

    @SuppressLint({"UnknownNullness"})
    @Deprecated
    public a q() {
        throw new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
    }

    public void r() {
        this.f1275a.s0.C();
    }

    @Deprecated
    public void s() {
    }

    @Nullable
    @Deprecated
    public b.b.i<String, a> t() {
        return null;
    }

    @Nullable
    @Deprecated
    public i u() {
        return this.f1275a.s0.E();
    }

    @Nullable
    @Deprecated
    public List<Fragment> v() {
        i E = this.f1275a.s0.E();
        if (E == null || E.b() == null) {
            return null;
        }
        return new ArrayList(E.b());
    }

    @Nullable
    public Parcelable w() {
        return this.f1275a.s0.F();
    }

    @Nullable
    public Fragment a(@NonNull String str) {
        return this.f1275a.s0.b(str);
    }

    public void b(boolean z) {
        this.f1275a.s0.c(z);
    }

    @NonNull
    public List<Fragment> a(@SuppressLint({"UnknownNullness"}) List<Fragment> list) {
        return this.f1275a.s0.z();
    }

    public boolean b(@NonNull Menu menu) {
        return this.f1275a.s0.b(menu);
    }

    public void a(@Nullable Fragment fragment) {
        f<?> fVar = this.f1275a;
        fVar.s0.a(fVar, fVar, fragment);
    }

    public boolean b(@NonNull MenuItem menuItem) {
        return this.f1275a.s0.b(menuItem);
    }

    @Nullable
    public View a(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f1275a.s0.onCreateView(view, str, context, attributeSet);
    }

    @Deprecated
    public void a(@Nullable Parcelable parcelable, @Nullable List<Fragment> list) {
        this.f1275a.s0.a(parcelable, new i(list, null, null));
    }

    @Deprecated
    public void a(@Nullable Parcelable parcelable, @Nullable i iVar) {
        this.f1275a.s0.a(parcelable, iVar);
    }

    public void a(@Nullable Parcelable parcelable) {
        f<?> fVar = this.f1275a;
        if (fVar instanceof v) {
            fVar.s0.a(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    public void a() {
        this.f1275a.s0.m();
    }

    public void a(boolean z) {
        this.f1275a.s0.b(z);
    }

    public void a(@NonNull Configuration configuration) {
        this.f1275a.s0.a(configuration);
    }

    public boolean a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        return this.f1275a.s0.a(menu, menuInflater);
    }

    public boolean a(@NonNull MenuItem menuItem) {
        return this.f1275a.s0.a(menuItem);
    }

    public void a(@NonNull Menu menu) {
        this.f1275a.s0.a(menu);
    }
}
