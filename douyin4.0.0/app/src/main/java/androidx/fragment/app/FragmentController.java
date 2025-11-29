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
import androidx.core.p032h.Preconditions;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.p055a.LoaderManager;
import androidx.p013b.SimpleArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.fragment.app.d */
/* loaded from: classes.dex */
public class FragmentController {

    /* renamed from: a */
    private final FragmentHostCallback<?> f6461a;

    @Deprecated
    /* renamed from: a */
    public void m37755a(@SuppressLint({"UnknownNullness"}) SimpleArrayMap<String, LoaderManager> iVar) {
    }

    @Deprecated
    /* renamed from: a */
    public void m37751a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @Deprecated
    /* renamed from: c */
    public void m37743c(boolean z) {
    }

    @Deprecated
    /* renamed from: n */
    public void m37732n() {
    }

    @Deprecated
    /* renamed from: s */
    public void m37727s() {
    }

    @Deprecated
    /* renamed from: t */
    public void m37726t() {
    }

    @Deprecated
    /* renamed from: u */
    public void m37725u() {
    }

    @Deprecated
    /* renamed from: v */
    public void m37724v() {
    }

    @Nullable
    @Deprecated
    /* renamed from: w */
    public SimpleArrayMap<String, LoaderManager> m37723w() {
        return null;
    }

    @NonNull
    /* renamed from: a */
    public static FragmentController m37753a(@NonNull FragmentHostCallback<?> fVar) {
        return new FragmentController((FragmentHostCallback) Preconditions.m39338a(fVar, "callbacks == null"));
    }

    private FragmentController(FragmentHostCallback<?> fVar) {
        this.f6461a = fVar;
    }

    @NonNull
    /* renamed from: a */
    public FragmentManager m37764a() {
        return this.f6461a.f6464b;
    }

    @SuppressLint({"UnknownNullness"})
    @Deprecated
    /* renamed from: b */
    public LoaderManager m37748b() {
        throw new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
    }

    @Nullable
    /* renamed from: a */
    public Fragment m37752a(@NonNull String str) {
        return this.f6461a.f6464b.m37623b(str);
    }

    /* renamed from: c */
    public int m37744c() {
        return this.f6461a.f6464b.m37581n();
    }

    @NonNull
    /* renamed from: a */
    public List<Fragment> m37750a(@SuppressLint({"UnknownNullness"}) List<Fragment> list) {
        return this.f6461a.f6464b.m37583m();
    }

    /* renamed from: a */
    public void m37754a(@Nullable Fragment fragment) {
        FragmentManagerImpl hVar = this.f6461a.f6464b;
        FragmentHostCallback<?> fVar = this.f6461a;
        hVar.m37650a(fVar, fVar, fragment);
    }

    @Nullable
    /* renamed from: a */
    public View m37756a(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f6461a.f6464b.onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: d */
    public void m37742d() {
        this.f6461a.f6464b.m37565v();
    }

    @Nullable
    /* renamed from: e */
    public Parcelable m37741e() {
        return this.f6461a.f6464b.m37567u();
    }

    @Deprecated
    /* renamed from: a */
    public void m37760a(@Nullable Parcelable parcelable, @Nullable List<Fragment> list) {
        this.f6461a.f6464b.m37666a(parcelable, new FragmentManagerNonConfig(list, null, null));
    }

    @Deprecated
    /* renamed from: a */
    public void m37761a(@Nullable Parcelable parcelable, @Nullable FragmentManagerNonConfig iVar) {
        this.f6461a.f6464b.m37666a(parcelable, iVar);
    }

    /* renamed from: a */
    public void m37762a(@Nullable Parcelable parcelable) {
        FragmentHostCallback<?> fVar = this.f6461a;
        if (fVar instanceof ViewModelStoreOwner) {
            fVar.f6464b.m37667a(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    @Nullable
    @Deprecated
    /* renamed from: f */
    public List<Fragment> m37740f() {
        FragmentManagerNonConfig t = this.f6461a.f6464b.m37569t();
        if (t == null || t.m37549a() == null) {
            return null;
        }
        return new ArrayList(t.m37549a());
    }

    @Nullable
    @Deprecated
    /* renamed from: g */
    public FragmentManagerNonConfig m37739g() {
        return this.f6461a.f6464b.m37569t();
    }

    /* renamed from: h */
    public void m37738h() {
        this.f6461a.f6464b.m37563w();
    }

    /* renamed from: i */
    public void m37737i() {
        this.f6461a.f6464b.m37561x();
    }

    /* renamed from: j */
    public void m37736j() {
        this.f6461a.f6464b.m37559y();
    }

    /* renamed from: k */
    public void m37735k() {
        this.f6461a.f6464b.m37558z();
    }

    /* renamed from: l */
    public void m37734l() {
        this.f6461a.f6464b.m37691A();
    }

    /* renamed from: m */
    public void m37733m() {
        this.f6461a.f6464b.m37690B();
    }

    /* renamed from: o */
    public void m37731o() {
        this.f6461a.f6464b.m37689C();
    }

    /* renamed from: p */
    public void m37730p() {
        this.f6461a.f6464b.m37688D();
    }

    /* renamed from: a */
    public void m37749a(boolean z) {
        this.f6461a.f6464b.m37619b(z);
    }

    /* renamed from: b */
    public void m37745b(boolean z) {
        this.f6461a.f6464b.m37612c(z);
    }

    /* renamed from: a */
    public void m37763a(@NonNull Configuration configuration) {
        this.f6461a.f6464b.m37670a(configuration);
    }

    /* renamed from: q */
    public void m37729q() {
        this.f6461a.f6464b.m37687E();
    }

    /* renamed from: a */
    public boolean m37758a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        return this.f6461a.f6464b.m37664a(menu, menuInflater);
    }

    /* renamed from: a */
    public boolean m37759a(@NonNull Menu menu) {
        return this.f6461a.f6464b.m37665a(menu);
    }

    /* renamed from: a */
    public boolean m37757a(@NonNull MenuItem menuItem) {
        return this.f6461a.f6464b.m37663a(menuItem);
    }

    /* renamed from: b */
    public boolean m37746b(@NonNull MenuItem menuItem) {
        return this.f6461a.f6464b.m37632b(menuItem);
    }

    /* renamed from: b */
    public void m37747b(@NonNull Menu menu) {
        this.f6461a.f6464b.m37633b(menu);
    }

    /* renamed from: r */
    public boolean m37728r() {
        return this.f6461a.f6464b.m37575q();
    }
}
