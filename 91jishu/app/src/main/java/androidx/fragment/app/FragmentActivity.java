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
import androidx.activity.AbstractC0047c;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.C0433a;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0647v;
import androidx.lifecycle.C0624i;
import androidx.lifecycle.C0646u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p020d.C0940h;
import p006b.p053n.p054a.AbstractC1229a;

/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements C0433a.AbstractC0436c, C0433a.AbstractC0438e {

    /* renamed from: j */
    boolean f3009j;

    /* renamed from: k */
    boolean f3010k;

    /* renamed from: m */
    boolean f3012m;

    /* renamed from: n */
    boolean f3013n;

    /* renamed from: o */
    boolean f3014o;

    /* renamed from: p */
    int f3015p;

    /* renamed from: q */
    C0940h<String> f3016q;

    /* renamed from: h */
    final C0551e f3007h = C0551e.m24290b(new C0534a());

    /* renamed from: i */
    final C0624i f3008i = new C0624i(this);

    /* renamed from: l */
    boolean f3011l = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.FragmentActivity$a */
    /* loaded from: classes.dex */
    public class C0534a extends AbstractC0553g<FragmentActivity> implements AbstractC0647v, AbstractC0047c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0534a() {
            super(r1);
            FragmentActivity.this = r1;
        }

        @Override // androidx.fragment.app.AbstractC0553g, androidx.fragment.app.AbstractC0550d
        /* renamed from: b */
        public View mo24263b(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // androidx.fragment.app.AbstractC0553g, androidx.fragment.app.AbstractC0550d
        /* renamed from: c */
        public boolean mo24262c() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.AbstractC0047c
        /* renamed from: d */
        public OnBackPressedDispatcher mo24325d() {
            return FragmentActivity.this.mo24325d();
        }

        @Override // androidx.lifecycle.AbstractC0623h
        public AbstractC0618e getLifecycle() {
            return FragmentActivity.this.f3008i;
        }

        @Override // androidx.lifecycle.AbstractC0647v
        public C0646u getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: h */
        public void mo24258h(Fragment fragment) {
            FragmentActivity.this.m24332f0(fragment);
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: i */
        public void mo24257i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: k */
        public LayoutInflater mo24255k() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: l */
        public void mo24254l(Fragment fragment, String[] strArr, int i) {
            FragmentActivity.this.m24329i0(fragment, strArr, i);
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: m */
        public boolean mo24253m(Fragment fragment) {
            return !FragmentActivity.this.isFinishing();
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: n */
        public boolean mo24252n(String str) {
            return C0433a.m24728o(FragmentActivity.this, str);
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: o */
        public void mo24251o(Fragment fragment, Intent intent, int i, Bundle bundle) {
            FragmentActivity.this.m24328j0(fragment, intent, i, bundle);
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: p */
        public void mo24250p(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
            FragmentActivity.this.m24327k0(fragment, intentSender, i, intent, i2, i3, i4, bundle);
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: q */
        public void mo24249q() {
            FragmentActivity.this.mo24326l0();
        }

        @Override // androidx.fragment.app.AbstractC0553g
        /* renamed from: r */
        public FragmentActivity mo24256j() {
            return FragmentActivity.this;
        }
    }

    /* renamed from: Z */
    private int m24339Z(Fragment fragment) {
        if (this.f3016q.m22515m() < 65534) {
            while (this.f3016q.m22520g(this.f3015p) >= 0) {
                this.f3015p = (this.f3015p + 1) % 65534;
            }
            int i = this.f3015p;
            this.f3016q.m22517j(i, fragment.mWho);
            this.f3015p = (this.f3015p + 1) % 65534;
            return i;
        }
        throw new IllegalStateException("Too many pending Fragment activity results.");
    }

    /* renamed from: a0 */
    static void m24338a0(int i) {
        if ((i & (-65536)) == 0) {
            return;
        }
        throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
    }

    /* renamed from: d0 */
    private void m24334d0() {
        do {
        } while (m24333e0(m24335c0(), AbstractC0618e.EnumC0620b.CREATED));
    }

    /* renamed from: e0 */
    private static boolean m24333e0(AbstractC0557j abstractC0557j, AbstractC0618e.EnumC0620b enumC0620b) {
        boolean z = false;
        for (Fragment fragment : abstractC0557j.m24164h0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    z |= m24333e0(fragment.getChildFragmentManager(), enumC0620b);
                }
                if (fragment.getLifecycle().mo23961b().isAtLeast(AbstractC0618e.EnumC0620b.STARTED)) {
                    fragment.mLifecycleRegistry.m23947p(enumC0620b);
                    z = true;
                }
            }
        }
        return z;
    }

    /* renamed from: b0 */
    final View m24337b0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f3007h.m24269w(view, str, context, attributeSet);
    }

    @Override // androidx.core.app.C0433a.AbstractC0438e
    /* renamed from: c */
    public final void mo24336c(int i) {
        if (this.f3012m || i == -1) {
            return;
        }
        m24338a0(i);
    }

    /* renamed from: c0 */
    public AbstractC0557j m24335c0() {
        return this.f3007h.m24271u();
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
        printWriter.print(this.f3009j);
        printWriter.print(" mResumed=");
        printWriter.print(this.f3010k);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3011l);
        if (getApplication() != null) {
            AbstractC1229a.m21219b(this).mo21218a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f3007h.m24271u().m24210M(str, fileDescriptor, printWriter, strArr);
    }

    /* renamed from: f0 */
    public void m24332f0(Fragment fragment) {
    }

    @Deprecated
    /* renamed from: g0 */
    protected boolean m24331g0(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    /* renamed from: h0 */
    protected void m24330h0() {
        this.f3008i.m23954i(AbstractC0618e.EnumC0619a.ON_RESUME);
        this.f3007h.m24276p();
    }

    /* renamed from: i0 */
    void m24329i0(Fragment fragment, String[] strArr, int i) {
        if (i == -1) {
            C0433a.m24729n(this, strArr, i);
            return;
        }
        m24338a0(i);
        try {
            this.f3012m = true;
            C0433a.m24729n(this, strArr, ((m24339Z(fragment) + 1) << 16) + (i & 65535));
        } finally {
            this.f3012m = false;
        }
    }

    /* renamed from: j0 */
    public void m24328j0(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        this.f3014o = true;
        try {
            if (i == -1) {
                C0433a.m24727p(this, intent, -1, bundle);
                return;
            }
            m24338a0(i);
            C0433a.m24727p(this, intent, ((m24339Z(fragment) + 1) << 16) + (i & 65535), bundle);
        } finally {
            this.f3014o = false;
        }
    }

    /* renamed from: k0 */
    public void m24327k0(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        this.f3013n = true;
        try {
            if (i == -1) {
                C0433a.m24726q(this, intentSender, i, intent, i2, i3, i4, bundle);
                return;
            }
            m24338a0(i);
            C0433a.m24726q(this, intentSender, ((m24339Z(fragment) + 1) << 16) + (i & 65535), intent, i2, i3, i4, bundle);
        } finally {
            this.f3013n = false;
        }
    }

    @Deprecated
    /* renamed from: l0 */
    public void mo24326l0() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f3007h.m24270v();
        int i3 = i >> 16;
        if (i3 == 0) {
            C0433a.AbstractC0437d m24731l = C0433a.m24731l();
            if (m24731l != null && m24731l.m24725a(this, i, i2, intent)) {
                return;
            }
            super.onActivityResult(i, i2, intent);
            return;
        }
        int i4 = i3 - 1;
        String m22522e = this.f3016q.m22522e(i4);
        this.f3016q.m22516k(i4);
        if (m22522e == null) {
            Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            return;
        }
        Fragment m24272t = this.f3007h.m24272t(m22522e);
        if (m24272t != null) {
            m24272t.onActivityResult(i & 65535, i2, intent);
            return;
        }
        Log.w("FragmentActivity", "Activity result no fragment exists for who: " + m22522e);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f3007h.m24270v();
        this.f3007h.m24288d(configuration);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f3007h.m24291a(null);
        if (bundle != null) {
            this.f3007h.m24268x(bundle.getParcelable("android:support:fragments"));
            if (bundle.containsKey("android:support:next_request_index")) {
                this.f3015p = bundle.getInt("android:support:next_request_index");
                int[] intArray = bundle.getIntArray("android:support:request_indicies");
                String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                    Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                } else {
                    this.f3016q = new C0940h<>(intArray.length);
                    for (int i = 0; i < intArray.length; i++) {
                        this.f3016q.m22517j(intArray[i], stringArray[i]);
                    }
                }
            }
        }
        if (this.f3016q == null) {
            this.f3016q = new C0940h<>();
            this.f3015p = 0;
        }
        super.onCreate(bundle);
        this.f3008i.m23954i(AbstractC0618e.EnumC0619a.ON_CREATE);
        this.f3007h.m24286f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return i == 0 ? super.onCreatePanelMenu(i, menu) | this.f3007h.m24285g(menu, getMenuInflater()) : super.onCreatePanelMenu(i, menu);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View m24337b0 = m24337b0(view, str, context, attributeSet);
        return m24337b0 == null ? super.onCreateView(view, str, context, attributeSet) : m24337b0;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View m24337b0 = m24337b0(null, str, context, attributeSet);
        return m24337b0 == null ? super.onCreateView(str, context, attributeSet) : m24337b0;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f3007h.m24284h();
        this.f3008i.m23954i(AbstractC0618e.EnumC0619a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f3007h.m24283i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f3007h.m24281k(menuItem);
        }
        if (i == 6) {
            return this.f3007h.m24287e(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.f3007h.m24282j(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.f3007h.m24270v();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.f3007h.m24280l(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f3010k = false;
        this.f3007h.m24279m();
        this.f3008i.m23954i(AbstractC0618e.EnumC0619a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.f3007h.m24278n(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m24330h0();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return i == 0 ? m24331g0(view, menu) | this.f3007h.m24277o(menu) : super.onPreparePanel(i, view, menu);
    }

    @Override // android.app.Activity, androidx.core.app.C0433a.AbstractC0436c
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f3007h.m24270v();
        int i2 = (i >> 16) & 65535;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String m22522e = this.f3016q.m22522e(i3);
            this.f3016q.m22516k(i3);
            if (m22522e == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment m24272t = this.f3007h.m24272t(m22522e);
            if (m24272t != null) {
                m24272t.onRequestPermissionsResult(i & 65535, strArr, iArr);
                return;
            }
            Log.w("FragmentActivity", "Activity result no fragment exists for who: " + m22522e);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f3010k = true;
        this.f3007h.m24270v();
        this.f3007h.m24273s();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        m24334d0();
        this.f3008i.m23954i(AbstractC0618e.EnumC0619a.ON_STOP);
        Parcelable m24267y = this.f3007h.m24267y();
        if (m24267y != null) {
            bundle.putParcelable("android:support:fragments", m24267y);
        }
        if (this.f3016q.m22515m() > 0) {
            bundle.putInt("android:support:next_request_index", this.f3015p);
            int[] iArr = new int[this.f3016q.m22515m()];
            String[] strArr = new String[this.f3016q.m22515m()];
            for (int i = 0; i < this.f3016q.m22515m(); i++) {
                iArr[i] = this.f3016q.m22518i(i);
                strArr[i] = this.f3016q.m22514n(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f3011l = false;
        if (!this.f3009j) {
            this.f3009j = true;
            this.f3007h.m24289c();
        }
        this.f3007h.m24270v();
        this.f3007h.m24273s();
        this.f3008i.m23954i(AbstractC0618e.EnumC0619a.ON_START);
        this.f3007h.m24275q();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f3007h.m24270v();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f3011l = true;
        m24334d0();
        this.f3007h.m24274r();
        this.f3008i.m23954i(AbstractC0618e.EnumC0619a.ON_STOP);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        if (!this.f3014o && i != -1) {
            m24338a0(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (!this.f3014o && i != -1) {
            m24338a0(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        if (!this.f3013n && i != -1) {
            m24338a0(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (!this.f3013n && i != -1) {
            m24338a0(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
