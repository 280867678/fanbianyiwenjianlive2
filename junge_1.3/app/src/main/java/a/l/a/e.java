package a.l.a;

import a.a.c;
import a.e.i;
import a.h.b.b;
import a.h.b.g;
import a.n.d;
import a.n.h;
import a.n.s;
import a.n.t;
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
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class e extends ComponentActivity implements b.a, b.AbstractC0012b {

    /* renamed from: g  reason: collision with root package name */
    public final g f1011g;
    public boolean i;
    public boolean j;
    public boolean l;
    public int m;
    public i<String> n;
    public final h h = new h(this);
    public boolean k = true;

    /* loaded from: classes.dex */
    public class a extends i<e> implements t, c {
        public a() {
            super(e.this);
        }

        @Override // a.n.g
        public d a() {
            return e.this.h;
        }

        @Override // a.l.a.f
        public View b(int i) {
            return e.this.findViewById(i);
        }

        @Override // a.a.c
        public OnBackPressedDispatcher c() {
            return e.this.f1543f;
        }

        @Override // a.l.a.f
        public boolean e() {
            Window window = e.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // a.l.a.i
        public void f(Fragment fragment) {
            e.this.o();
        }

        @Override // a.l.a.i
        public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            e.this.dump(str, null, printWriter, strArr);
        }

        @Override // a.n.t
        public s h() {
            return e.this.h();
        }

        @Override // a.l.a.i
        public e i() {
            return e.this;
        }

        @Override // a.l.a.i
        public LayoutInflater j() {
            return e.this.getLayoutInflater().cloneInContext(e.this);
        }

        @Override // a.l.a.i
        public int k() {
            Window window = e.this.getWindow();
            if (window == null) {
                return 0;
            }
            return window.getAttributes().windowAnimations;
        }

        @Override // a.l.a.i
        public boolean l() {
            return e.this.getWindow() != null;
        }

        @Override // a.l.a.i
        public boolean m(Fragment fragment) {
            return !e.this.isFinishing();
        }

        @Override // a.l.a.i
        public void n(Fragment fragment, Intent intent, int i, Bundle bundle) {
            e eVar = e.this;
            eVar.l = true;
            try {
                if (i == -1) {
                    int i2 = b.f743b;
                    eVar.startActivityForResult(intent, -1, bundle);
                } else {
                    e.m(i);
                    int l = ((eVar.l(fragment) + 1) << 16) + (i & 65535);
                    int i3 = b.f743b;
                    eVar.startActivityForResult(intent, l, bundle);
                }
            } finally {
                eVar.l = false;
            }
        }

        @Override // a.l.a.i
        public void o() {
            e.this.p();
        }
    }

    public e() {
        a aVar = new a();
        g.f(aVar, "callbacks == null");
        this.f1011g = new g(aVar);
    }

    public static void m(int i) {
        if ((i & (-65536)) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    public static boolean n(j jVar, d.b bVar) {
        List<Fragment> list;
        k kVar = (k) jVar;
        if (kVar.f1025g.isEmpty()) {
            list = Collections.emptyList();
        } else {
            synchronized (kVar.f1025g) {
                list = (List) kVar.f1025g.clone();
            }
        }
        boolean z = false;
        for (Fragment fragment : list) {
            if (fragment != null) {
                if (fragment.Q.f1153b.compareTo(d.b.STARTED) >= 0) {
                    fragment.Q.f(bVar);
                    z = true;
                }
                i iVar = fragment.t;
                if ((iVar == null ? null : iVar.i()) != null) {
                    z |= n(fragment.i(), bVar);
                }
            }
        }
        return z;
    }

    @Override // a.h.b.b.AbstractC0012b
    public final void b(int i) {
        if (i != -1) {
            m(i);
        }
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
        printWriter.print(this.i);
        printWriter.print(" mResumed=");
        printWriter.print(this.j);
        printWriter.print(" mStopped=");
        printWriter.print(this.k);
        if (getApplication() != null) {
            a.o.a.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f1011g.f1013a.f1019f.P(str, fileDescriptor, printWriter, strArr);
    }

    public final int l(Fragment fragment) {
        if (this.n.i() < 65534) {
            while (true) {
                i<String> iVar = this.n;
                int i = this.m;
                if (iVar.f603b) {
                    iVar.c();
                }
                if (a.e.d.a(iVar.f604c, iVar.f606e, i) >= 0) {
                    this.m = (this.m + 1) % 65534;
                } else {
                    int i2 = this.m;
                    this.n.g(i2, fragment.f1757f);
                    this.m = (this.m + 1) % 65534;
                    return i2;
                }
            }
        } else {
            throw new IllegalStateException("Too many pending Fragment activity results.");
        }
    }

    public void o() {
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f1011g.a();
        int i3 = i >> 16;
        if (i3 != 0) {
            int i4 = i3 - 1;
            String d2 = this.n.d(i4);
            this.n.h(i4);
            if (d2 == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            } else if (this.f1011g.f1013a.f1019f.W(d2) == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + d2);
            }
        } else {
            int i5 = b.f743b;
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1011g.a();
        this.f1011g.f1013a.f1019f.n(configuration);
    }

    @Override // androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        i<?> iVar = this.f1011g.f1013a;
        iVar.f1019f.g(iVar, iVar, null);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("android:support:fragments");
            i<?> iVar2 = this.f1011g.f1013a;
            if (iVar2 instanceof t) {
                iVar2.f1019f.k0(parcelable);
                if (bundle.containsKey("android:support:next_request_index")) {
                    this.m = bundle.getInt("android:support:next_request_index");
                    int[] intArray = bundle.getIntArray("android:support:request_indicies");
                    String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                    if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                        Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                    } else {
                        this.n = new i<>(intArray.length);
                        for (int i = 0; i < intArray.length; i++) {
                            this.n.g(intArray[i], stringArray[i]);
                        }
                    }
                }
            } else {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
        }
        if (this.n == null) {
            this.n = new i<>(10);
            this.m = 0;
        }
        super.onCreate(bundle);
        this.h.d(d.a.ON_CREATE);
        this.f1011g.f1013a.f1019f.p();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean onCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        g gVar = this.f1011g;
        return onCreatePanelMenu | gVar.f1013a.f1019f.q(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.f1011g.f1013a.f1019f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f1011g.f1013a.f1019f.r();
        this.h.d(d.a.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f1011g.f1013a.f1019f.s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f1011g.f1013a.f1019f.I(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.f1011g.f1013a.f1019f.o(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        this.f1011g.f1013a.f1019f.t(z);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.f1011g.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.f1011g.f1013a.f1019f.J(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.j = false;
        this.f1011g.f1013a.f1019f.N(3);
        this.h.d(d.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        this.f1011g.f1013a.f1019f.L(z);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.h.d(d.a.ON_RESUME);
        k kVar = this.f1011g.f1013a.f1019f;
        kVar.v = false;
        kVar.w = false;
        kVar.N(4);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            return super.onPreparePanel(0, view, menu) | this.f1011g.f1013a.f1019f.M(menu);
        }
        return super.onPreparePanel(i, view, menu);
    }

    @Override // android.app.Activity, a.h.b.b.a
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f1011g.a();
        int i2 = (i >> 16) & 65535;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String d2 = this.n.d(i3);
            this.n.h(i3);
            if (d2 == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
            } else if (this.f1011g.f1013a.f1019f.W(d2) == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + d2);
            }
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.j = true;
        this.f1011g.a();
        this.f1011g.f1013a.f1019f.S();
    }

    @Override // androidx.activity.ComponentActivity, a.h.b.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        do {
        } while (n(this.f1011g.f1013a.f1019f, d.b.CREATED));
        this.h.d(d.a.ON_STOP);
        Parcelable l0 = this.f1011g.f1013a.f1019f.l0();
        if (l0 != null) {
            bundle.putParcelable("android:support:fragments", l0);
        }
        if (this.n.i() > 0) {
            bundle.putInt("android:support:next_request_index", this.m);
            int[] iArr = new int[this.n.i()];
            String[] strArr = new String[this.n.i()];
            for (int i = 0; i < this.n.i(); i++) {
                iArr[i] = this.n.f(i);
                strArr[i] = this.n.j(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.k = false;
        if (!this.i) {
            this.i = true;
            k kVar = this.f1011g.f1013a.f1019f;
            kVar.v = false;
            kVar.w = false;
            kVar.N(2);
        }
        this.f1011g.a();
        this.f1011g.f1013a.f1019f.S();
        this.h.d(d.a.ON_START);
        k kVar2 = this.f1011g.f1013a.f1019f;
        kVar2.v = false;
        kVar2.w = false;
        kVar2.N(3);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f1011g.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.k = true;
        do {
        } while (n(this.f1011g.f1013a.f1019f, d.b.CREATED));
        k kVar = this.f1011g.f1013a.f1019f;
        kVar.w = true;
        kVar.N(2);
        this.h.d(d.a.ON_STOP);
    }

    @Deprecated
    public void p() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        if (!this.l && i != -1) {
            m(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (!this.l && i != -1) {
            m(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        if (i != -1) {
            m(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i != -1) {
            m(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.f1011g.f1013a.f1019f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
