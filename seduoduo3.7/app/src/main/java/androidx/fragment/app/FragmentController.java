package androidx.fragment.app;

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
import androidx.core.util.Preconditions;
import androidx.lifecycle.ViewModelStoreOwner;

/* loaded from: classes.dex */
public class FragmentController {

    /* renamed from: a */
    public final FragmentHostCallback<?> f4298a;

    public FragmentController(FragmentHostCallback<?> fragmentHostCallback) {
        this.f4298a = fragmentHostCallback;
    }

    @NonNull
    /* renamed from: a */
    public static FragmentController m38654a(@NonNull FragmentHostCallback<?> fragmentHostCallback) {
        Preconditions.m39783a(fragmentHostCallback, "callbacks == null");
        return new FragmentController(fragmentHostCallback);
    }

    /* renamed from: b */
    public void m38652b() {
        this.f4298a.f4304e.m38515i();
    }

    /* renamed from: c */
    public void m38648c() {
        this.f4298a.f4304e.m38513j();
    }

    /* renamed from: d */
    public void m38647d() {
        this.f4298a.f4304e.m38509l();
    }

    /* renamed from: e */
    public void m38646e() {
        this.f4298a.f4304e.m38507m();
    }

    /* renamed from: f */
    public void m38645f() {
        this.f4298a.f4304e.m38503o();
    }

    /* renamed from: g */
    public void m38644g() {
        this.f4298a.f4304e.m38501p();
    }

    /* renamed from: h */
    public void m38643h() {
        this.f4298a.f4304e.m38499q();
    }

    /* renamed from: i */
    public boolean m38642i() {
        return this.f4298a.f4304e.m38525d(true);
    }

    @NonNull
    /* renamed from: j */
    public FragmentManager m38641j() {
        return this.f4298a.f4304e;
    }

    /* renamed from: k */
    public void m38640k() {
        this.f4298a.f4304e.m38597K();
    }

    @Nullable
    /* renamed from: l */
    public Parcelable m38639l() {
        return this.f4298a.f4304e.m38593O();
    }

    /* renamed from: a */
    public void m38655a(@Nullable Fragment fragment) {
        FragmentHostCallback<?> fragmentHostCallback = this.f4298a;
        fragmentHostCallback.f4304e.m38566a(fragmentHostCallback, fragmentHostCallback, fragment);
    }

    /* renamed from: b */
    public void m38649b(boolean z) {
        this.f4298a.f4304e.m38537b(z);
    }

    @Nullable
    /* renamed from: a */
    public View m38656a(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f4298a.f4304e.m38605C().onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: b */
    public boolean m38651b(@NonNull Menu menu) {
        return this.f4298a.f4304e.m38547b(menu);
    }

    /* renamed from: b */
    public boolean m38650b(@NonNull MenuItem menuItem) {
        return this.f4298a.f4304e.m38546b(menuItem);
    }

    /* renamed from: a */
    public void m38660a(@Nullable Parcelable parcelable) {
        FragmentHostCallback<?> fragmentHostCallback = this.f4298a;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            fragmentHostCallback.f4304e.m38582a(parcelable);
            return;
        }
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    /* renamed from: a */
    public void m38662a() {
        this.f4298a.f4304e.m38519g();
    }

    /* renamed from: a */
    public void m38653a(boolean z) {
        this.f4298a.f4304e.m38550a(z);
    }

    /* renamed from: a */
    public void m38661a(@NonNull Configuration configuration) {
        this.f4298a.f4304e.m38585a(configuration);
    }

    /* renamed from: a */
    public boolean m38658a(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        return this.f4298a.f4304e.m38580a(menu, menuInflater);
    }

    /* renamed from: a */
    public boolean m38657a(@NonNull MenuItem menuItem) {
        return this.f4298a.f4304e.m38579a(menuItem);
    }

    /* renamed from: a */
    public void m38659a(@NonNull Menu menu) {
        this.f4298a.f4304e.m38581a(menu);
    }
}
