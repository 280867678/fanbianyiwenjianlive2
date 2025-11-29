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
import androidx.core.p029h.Preconditions;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.p053a.LoaderManager;
import androidx.p013b.SimpleArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.fragment.app.d */
/* loaded from: classes.dex */
public class FragmentController {

    /* renamed from: a */
    private final FragmentHostCallback<?> f5014a;

    @Deprecated
    /* renamed from: a */
    public void m34077a(@SuppressLint({"UnknownNullness"}) SimpleArrayMap<String, LoaderManager> iVar) {
    }

    @Deprecated
    /* renamed from: a */
    public void m34073a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @Deprecated
    /* renamed from: c */
    public void m34065c(boolean z) {
    }

    @Deprecated
    /* renamed from: n */
    public void m34054n() {
    }

    @Deprecated
    /* renamed from: s */
    public void m34049s() {
    }

    @Deprecated
    /* renamed from: t */
    public void m34048t() {
    }

    @Deprecated
    /* renamed from: u */
    public void m34047u() {
    }

    @Deprecated
    /* renamed from: v */
    public void m34046v() {
    }

    @Nullable
    @Deprecated
    /* renamed from: w */
    public SimpleArrayMap<String, LoaderManager> m34045w() {
        return null;
    }

    @NonNull
    /* renamed from: a */
    public static FragmentController m34075a(@NonNull FragmentHostCallback<?> fVar) {
        return new FragmentController((FragmentHostCallback) Preconditions.m35563a(fVar, "callbacks == null"));
    }

    private FragmentController(FragmentHostCallback<?> fVar) {
        this.f5014a = fVar;
    }

    @NonNull
    /* renamed from: a */
    public FragmentManager m34086a() {
        return this.f5014a.f5017b;
    }

    @SuppressLint({"UnknownNullness"})
    @Deprecated
    /* renamed from: b */
    public LoaderManager m34070b() {
        throw new UnsupportedOperationException("Loaders are managed separately from FragmentController, use LoaderManager.getInstance() to obtain a LoaderManager.");
    }

    @Nullable
    /* renamed from: a */
    public Fragment m34074a(@NonNull String str) {
        return this.f5014a.f5017b.m33945b(str);
    }

    /* renamed from: c */
    public int m34066c() {
        return this.f5014a.f5017b.m33903n();
    }

    @NonNull
    /* renamed from: a */
    public List<Fragment> m34072a(@SuppressLint({"UnknownNullness"}) List<Fragment> list) {
        return this.f5014a.f5017b.m33905m();
    }

    /* renamed from: a */
    public void m34076a(@Nullable Fragment fragment) {
        FragmentManagerImpl hVar = this.f5014a.f5017b;
        FragmentHostCallback<?> fVar = this.f5014a;
        hVar.m33972a(fVar, fVar, fragment);
    }

    @Nullable
    /* renamed from: a */
    public View m34078a(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f5014a.f5017b.onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: d */
    public void m34064d() {
        this.f5014a.f5017b.m33887v();
    }

    @Nullable
    /* renamed from: e */
    public Parcelable m34063e() {
        return this.f5014a.f5017b.m33889u();
    }

    @Deprecated
    /* renamed from: a */
    public void m34082a(@Nullable Parcelable parcelable, @Nullable List<Fragment> list) {
        this.f5014a.f5017b.m33988a(parcelable, new FragmentManagerNonConfig(list, null, null));
    }

    @Deprecated
    /* renamed from: a */
    public void m34083a(@Nullable Parcelable parcelable, @Nullable FragmentManagerNonConfig iVar) {
        this.f5014a.f5017b.m33988a(parcelable, iVar);
    }

    /* renamed from: a */
    public void m34084a(@Nullable Parcelable parcelable) {
        FragmentHostCallback<?> fVar = this.f5014a;
        if (fVar instanceof ViewModelStoreOwner) {
            fVar.f5017b.m33989a(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    @Nullable
    @Deprecated
    /* renamed from: f */
    public List<Fragment> m34062f() {
        FragmentManagerNonConfig t = this.f5014a.f5017b.m33891t();
        if (t == null || t.m33871a() == null) {
            return null;
        }
        return new ArrayList(t.m33871a());
    }

    @Nullable
    @Deprecated
    /* renamed from: g */
    public FragmentManagerNonConfig m34061g() {
        return this.f5014a.f5017b.m33891t();
    }

    /* renamed from: h */
    public void m34060h() {
        this.f5014a.f5017b.m33885w();
    }

    /* renamed from: i */
    public void m34059i() {
        this.f5014a.f5017b.m33883x();
    }

    /* renamed from: j */
    public void m34058j() {
        this.f5014a.f5017b.m33881y();
    }

    /* renamed from: k */
    public void m34057k() {
        this.f5014a.f5017b.m33880z();
    }

    /* renamed from: l */
    public void m34056l() {
        this.f5014a.f5017b.m34013A();
    }

    /* renamed from: m */
    public void m34055m() {
        this.f5014a.f5017b.m34012B();
    }

    /* renamed from: o */
    public void m34053o() {
        this.f5014a.f5017b.m34011C();
    }

    /* renamed from: p */
    public void m34052p() {
        this.f5014a.f5017b.m34010D();
    }

    /* renamed from: a */
    public void m34071a(boolean z) {
        this.f5014a.f5017b.m33941b(z);
    }

    /* renamed from: b */
    public void m34067b(boolean z) {
        this.f5014a.f5017b.m33934c(z);
    }

    /* renamed from: a */
    public void m34085a(@NonNull Configuration configuration) {
        this.f5014a.f5017b.m33992a(configuration);
    }

    /* renamed from: q */
    public void m34051q() {
        this.f5014a.f5017b.m34009E();
    }

    /* renamed from: a */
    public boolean m34080a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        return this.f5014a.f5017b.m33986a(menu, menuInflater);
    }

    /* renamed from: a */
    public boolean m34081a(@NonNull Menu menu) {
        return this.f5014a.f5017b.m33987a(menu);
    }

    /* renamed from: a */
    public boolean m34079a(@NonNull MenuItem menuItem) {
        return this.f5014a.f5017b.m33985a(menuItem);
    }

    /* renamed from: b */
    public boolean m34068b(@NonNull MenuItem menuItem) {
        return this.f5014a.f5017b.m33954b(menuItem);
    }

    /* renamed from: b */
    public void m34069b(@NonNull Menu menu) {
        this.f5014a.f5017b.m33955b(menu);
    }

    /* renamed from: r */
    public boolean m34050r() {
        return this.f5014a.f5017b.m33897q();
    }
}
