package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.AbstractC0037c;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.C0422a;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0634v;
import androidx.lifecycle.C0611i;
import androidx.lifecycle.C0633u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p020d.C0922h;
import p006b.p053n.p054a.AbstractC1211a;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements C0422a.AbstractC0425c, C0422a.AbstractC0427e {

    /* renamed from: j */
    boolean f3008j;

    /* renamed from: k */
    boolean f3009k;

    /* renamed from: m */
    boolean f3011m;

    /* renamed from: n */
    boolean f3012n;

    /* renamed from: o */
    boolean f3013o;

    /* renamed from: p */
    int f3014p;

    /* renamed from: q */
    C0922h<String> f3015q;

    /* renamed from: h */
    final C0540e f3006h = C0540e.m2876b(new C0523a());

    /* renamed from: i */
    final C0611i f3007i = new C0611i(this);

    /* renamed from: l */
    boolean f3010l = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentActivity$a */
    /* loaded from: classes.dex */
    public class C0523a extends AbstractC0542g<FragmentActivity> implements AbstractC0634v, AbstractC0037c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0523a() {
            super(r1);
            FragmentActivity.this = r1;
        }

        @Override // androidx.fragment.app.AbstractC0542g, androidx.fragment.app.AbstractC0539d
        /* renamed from: b */
        public View mo3142b(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // androidx.fragment.app.AbstractC0542g, androidx.fragment.app.AbstractC0539d
        /* renamed from: c */
        public boolean mo3143c() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.AbstractC0037c
        /* renamed from: d */
        public OnBackPressedDispatcher mo132d() {
            return FragmentActivity.this.mo132d();
        }

        @Override // androidx.lifecycle.AbstractC0610h
        public AbstractC0605e getLifecycle() {
            return FragmentActivity.this.f3007i;
        }

        @Override // androidx.lifecycle.AbstractC0634v
        public C0633u getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: h */
        public void mo3179h(Fragment fragment) {
            FragmentActivity.this.mo3157f0(fragment);
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: i */
        public void mo3180i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: k */
        public LayoutInflater mo3182k() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: l */
        public void mo3183l(Fragment fragment, String[] strArr, int i) {
            FragmentActivity.this.mo3160i0(fragment, strArr, i);
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: m */
        public boolean mo3184m(Fragment fragment) {
            return !FragmentActivity.this.isFinishing();
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: n */
        public boolean mo3185n(String str) {
            return C0422a.m2382o(FragmentActivity.this, str);
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: o */
        public void mo3186o(Fragment fragment, Intent intent, int i, Bundle bundle) {
            FragmentActivity.this.mo3161j0(fragment, intent, i, bundle);
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: p */
        public void mo3187p(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
            FragmentActivity.this.mo3162k0(fragment, intentSender, i, intent, i2, i3, i4, bundle);
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: q */
        public void mo3188q() {
            FragmentActivity.this.mo193l0();
        }

        @Override // androidx.fragment.app.AbstractC0542g
        /* renamed from: r */
        public FragmentActivity mo3181j() {
            return FragmentActivity.this;
        }
    }

    /* renamed from: Z */
    private int m2803Z(Fragment fragment) {
        if (this.f3015q.mo5409m() < 65534) {
            while (this.f3015q.mo5404g(this.f3014p) >= 0) {
                this.f3014p = (this.f3014p + 1) % 65534;
            }
            int i = this.f3014p;
            this.f3015q.mo5407j(i, fragment.mWho);
            this.f3014p = (this.f3014p + 1) % 65534;
            return i;
        }
        throw new IllegalStateException("Too many pending Fragment activity results.");
    }

    /* renamed from: a0 */
    static void m2804a0(int i) {
        if ((i & (-65536)) == 0) {
            return;
        }
        throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
    }

    /* renamed from: d0 */
    private void m2805d0() {
        do {
        } while (m2806e0(mo3155c0(), AbstractC0605e.EnumC0607b.CREATED));
    }

    /* renamed from: e0 */
    private static boolean m2806e0(AbstractC0546j abstractC0546j, AbstractC0605e.EnumC0607b enumC0607b) {
        boolean z = false;
        for (Fragment fragment : abstractC0546j.mo3358h0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    z |= m2806e0(fragment.getChildFragmentManager(), enumC0607b);
                }
                if (fragment.getLifecycle().mo3579b().isAtLeast(AbstractC0605e.EnumC0607b.STARTED)) {
                    fragment.mLifecycleRegistry.mo3584p(enumC0607b);
                    z = true;
                }
            }
        }
        return z;
    }

    /* renamed from: b0 */
    final View mo3154b0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3006h.mo3287w(view, str, context, attributeSet);
    }

    @Override // androidx.core.app.C0422a.AbstractC0427e
    /* renamed from: c */
    public final void mo2622c(int i) {
        if (this.f3011m || i == -1) {
            return;
        }
        m2804a0(i);
    }

    /* renamed from: c0 */
    public AbstractC0546j mo3155c0() {
        return this.f3006h.mo3285u();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f3008j);
        printWriter.print(" mResumed=");
        printWriter.print(this.f3009k);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3010l);
        if (getApplication() != null) {
            AbstractC1211a.m6698b(this).mo6293a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f3006h.mo3285u().mo3329M(str, fileDescriptor, printWriter, strArr);
    }

    /* renamed from: f0 */
    public void mo3157f0(Fragment fragment) {
    }

    @Deprecated
    /* renamed from: g0 */
    protected boolean mo3158g0(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    /* renamed from: h0 */
    protected void mo3159h0() {
        this.f3007i.mo3582i(AbstractC0605e.EnumC0606a.ON_RESUME);
        this.f3006h.mo3280p();
    }

    /* renamed from: i0 */
    void mo3160i0(Fragment fragment, String[] strArr, int i) {
        if (i == -1) {
            C0422a.m2381n(this, strArr, i);
            return;
        }
        m2804a0(i);
        try {
            this.f3011m = true;
            C0422a.m2381n(this, strArr, ((m2803Z(fragment) + 1) << 16) + (i & 65535));
        } finally {
            this.f3011m = false;
        }
    }

    /* renamed from: j0 */
    public void mo3161j0(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        this.f3013o = true;
        try {
            if (i == -1) {
                C0422a.m2383p(this, intent, -1, bundle);
                return;
            }
            m2804a0(i);
            C0422a.m2383p(this, intent, ((m2803Z(fragment) + 1) << 16) + (i & 65535), bundle);
        } finally {
            this.f3013o = false;
        }
    }

    /* renamed from: k0 */
    public void mo3162k0(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        this.f3012n = true;
        try {
            if (i == -1) {
                C0422a.m2384q(this, intentSender, i, intent, i2, i3, i4, bundle);
                return;
            }
            m2804a0(i);
            C0422a.m2384q(this, intentSender, ((m2803Z(fragment) + 1) << 16) + (i & 65535), intent, i2, i3, i4, bundle);
        } finally {
            this.f3012n = false;
        }
    }

    @Deprecated
    /* renamed from: l0 */
    public void mo193l0() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f3006h.mo3286v();
        int i3 = i >> 16;
        if (i3 == 0) {
            C0422a.AbstractC0426d m2379l = C0422a.m2379l();
            if (m2379l != null && m2379l.mo2620a(this, i, i2, intent)) {
                return;
            }
            super.onActivityResult(i, i2, intent);
            return;
        }
        int i4 = i3 - 1;
        String mo5402e = this.f3015q.mo5402e(i4);
        this.f3015q.mo5408k(i4);
        if (mo5402e == null) {
            Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            return;
        }
        Fragment mo3284t = this.f3006h.mo3284t(mo5402e);
        if (mo3284t != null) {
            mo3284t.onActivityResult(i & 65535, i2, intent);
            return;
        }
        Log.w("FragmentActivity", "Activity result no fragment exists for who: " + mo5402e);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3006h.mo3286v();
        this.f3006h.mo3268d(configuration);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f3006h.mo3266a(null);
        if (bundle != null) {
            this.f3006h.mo3288x(bundle.getParcelable("android:support:fragments"));
            if (bundle.containsKey("android:support:next_request_index")) {
                this.f3014p = bundle.getInt("android:support:next_request_index");
                int[] intArray = bundle.getIntArray("android:support:request_indicies");
                String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.f3015q = new C0922h<>(intArray.length);
                    for (int i = 0; i < intArray.length; i++) {
                        this.f3015q.mo5407j(intArray[i], stringArray[i]);
                    }
                }
            }
        }
        if (this.f3015q == null) {
            this.f3015q = new C0922h<>();
            this.f3014p = 0;
        }
        super.onCreate(bundle);
        this.f3007i.mo3582i(AbstractC0605e.EnumC0606a.ON_CREATE);
        this.f3006h.mo3270f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return i == 0 ? super.onCreatePanelMenu(i, menu) | this.f3006h.mo3271g(menu, getMenuInflater()) : super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View mo3154b0 = mo3154b0(view, str, context, attributeSet);
        return mo3154b0 == null ? super.onCreateView(view, str, context, attributeSet) : mo3154b0;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View mo3154b0 = mo3154b0(null, str, context, attributeSet);
        return mo3154b0 == null ? super.onCreateView(str, context, attributeSet) : mo3154b0;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f3006h.mo3272h();
        this.f3007i.mo3582i(AbstractC0605e.EnumC0606a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f3006h.mo3273i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f3006h.mo3275k(menuItem);
        }
        if (i == 6) {
            return this.f3006h.mo3269e(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.f3006h.mo3274j(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.f3006h.mo3286v();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.f3006h.mo3276l(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f3009k = false;
        this.f3006h.mo3277m();
        this.f3007i.mo3582i(AbstractC0605e.EnumC0606a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.f3006h.mo3278n(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        mo3159h0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? mo3158g0(view, menu) | this.f3006h.mo3279o(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // android.app.Activity, androidx.core.app.C0422a.AbstractC0425c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f3006h.mo3286v();
        int i2 = (i >> 16) & 65535;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String mo5402e = this.f3015q.mo5402e(i3);
            this.f3015q.mo5408k(i3);
            if (mo5402e == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment mo3284t = this.f3006h.mo3284t(mo5402e);
            if (mo3284t != null) {
                mo3284t.onRequestPermissionsResult(i & 65535, strArr, iArr);
                return;
            }
            Log.w("FragmentActivity", "Activity result no fragment exists for who: " + mo5402e);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f3009k = true;
        this.f3006h.mo3286v();
        this.f3006h.mo3283s();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m2805d0();
        this.f3007i.mo3582i(AbstractC0605e.EnumC0606a.ON_STOP);
        Parcelable mo3289y = this.f3006h.mo3289y();
        if (mo3289y != null) {
            bundle.putParcelable("android:support:fragments", mo3289y);
        }
        if (this.f3015q.mo5409m() > 0) {
            bundle.putInt("android:support:next_request_index", this.f3014p);
            int[] iArr = new int[this.f3015q.mo5409m()];
            String[] strArr = new String[this.f3015q.mo5409m()];
            for (int i = 0; i < this.f3015q.mo5409m(); i++) {
                iArr[i] = this.f3015q.mo5406i(i);
                strArr[i] = this.f3015q.mo5410n(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f3010l = false;
        if (!this.f3008j) {
            this.f3008j = true;
            this.f3006h.mo3267c();
        }
        this.f3006h.mo3286v();
        this.f3006h.mo3283s();
        this.f3007i.mo3582i(AbstractC0605e.EnumC0606a.ON_START);
        this.f3006h.mo3281q();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f3006h.mo3286v();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f3010l = true;
        m2805d0();
        this.f3006h.mo3282r();
        this.f3007i.mo3582i(AbstractC0605e.EnumC0606a.ON_STOP);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        if (!this.f3013o && i != -1) {
            m2804a0(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (!this.f3013o && i != -1) {
            m2804a0(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        if (!this.f3012n && i != -1) {
            m2804a0(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (!this.f3012n && i != -1) {
            m2804a0(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
