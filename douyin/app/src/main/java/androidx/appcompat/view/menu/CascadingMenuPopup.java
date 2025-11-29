package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.appcompat.widget.t;
import androidx.core.view.ViewCompat;
import androidx.core.view.h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class CascadingMenuPopup extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int P0 = R.layout.abc_cascading_menu_item_layout;
    static final int Q0 = 0;
    static final int R0 = 1;
    static final int S0 = 200;
    private View C0;
    View D0;
    private boolean F0;
    private boolean G0;
    private int H0;
    private int I0;
    private boolean K0;
    private m.a L0;
    ViewTreeObserver M0;
    private PopupWindow.OnDismissListener N0;
    boolean O0;
    private final Context p0;
    private final int q0;
    private final int r0;
    private final int s0;
    private final boolean t0;
    private final List<f> v0 = new ArrayList();
    final List<d> w0 = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener x0 = new a();
    private final View.OnAttachStateChangeListener y0 = new b();
    private final t z0 = new c();
    private int A0 = 0;
    private int B0 = 0;
    private boolean J0 = false;
    private int E0 = j();
    final Handler u0 = new Handler();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface HorizPosition {
    }

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.e() && CascadingMenuPopup.this.w0.size() > 0 && !CascadingMenuPopup.this.w0.get(0).f164a.x()) {
                View view = CascadingMenuPopup.this.D0;
                if (view == null || !view.isShown()) {
                    CascadingMenuPopup.this.dismiss();
                    return;
                }
                for (d dVar : CascadingMenuPopup.this.w0) {
                    dVar.f164a.b();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.M0;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.M0 = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.M0.removeGlobalOnLayoutListener(cascadingMenuPopup.x0);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* loaded from: classes.dex */
    class c implements t {

        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ d o0;
            final /* synthetic */ MenuItem p0;
            final /* synthetic */ f q0;

            a(d dVar, MenuItem menuItem, f fVar) {
                this.o0 = dVar;
                this.p0 = menuItem;
                this.q0 = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.o0;
                if (dVar != null) {
                    CascadingMenuPopup.this.O0 = true;
                    dVar.f165b.a(false);
                    CascadingMenuPopup.this.O0 = false;
                }
                if (this.p0.isEnabled() && this.p0.hasSubMenu()) {
                    this.q0.a(this.p0, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.t
        public void a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            d dVar = null;
            CascadingMenuPopup.this.u0.removeCallbacksAndMessages(null);
            int size = CascadingMenuPopup.this.w0.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (fVar == CascadingMenuPopup.this.w0.get(i).f165b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                int i2 = i + 1;
                if (i2 < CascadingMenuPopup.this.w0.size()) {
                    dVar = CascadingMenuPopup.this.w0.get(i2);
                }
                CascadingMenuPopup.this.u0.postAtTime(new a(dVar, menuItem, fVar), fVar, SystemClock.uptimeMillis() + 200);
            }
        }

        @Override // androidx.appcompat.widget.t
        public void b(@NonNull f fVar, @NonNull MenuItem menuItem) {
            CascadingMenuPopup.this.u0.removeCallbacksAndMessages(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final MenuPopupWindow f164a;

        /* renamed from: b  reason: collision with root package name */
        public final f f165b;

        /* renamed from: c  reason: collision with root package name */
        public final int f166c;

        public d(@NonNull MenuPopupWindow menuPopupWindow, @NonNull f fVar, int i) {
            this.f164a = menuPopupWindow;
            this.f165b = fVar;
            this.f166c = i;
        }

        public ListView a() {
            return this.f164a.f();
        }
    }

    public CascadingMenuPopup(@NonNull Context context, @NonNull View view, @AttrRes int i, @StyleRes int i2, boolean z) {
        this.p0 = context;
        this.C0 = view;
        this.r0 = i;
        this.s0 = i2;
        this.t0 = z;
        Resources resources = context.getResources();
        this.q0 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
    }

    private int c(@NonNull f fVar) {
        int size = this.w0.size();
        for (int i = 0; i < size; i++) {
            if (fVar == this.w0.get(i).f165b) {
                return i;
            }
        }
        return -1;
    }

    private int d(int i) {
        List<d> list = this.w0;
        ListView a2 = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        a2.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.D0.getWindowVisibleDisplayFrame(rect);
        return this.E0 == 1 ? (iArr[0] + a2.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    private MenuPopupWindow i() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.p0, null, this.r0, this.s0);
        menuPopupWindow.a(this.z0);
        menuPopupWindow.a((AdapterView.OnItemClickListener) this);
        menuPopupWindow.a((PopupWindow.OnDismissListener) this);
        menuPopupWindow.b(this.C0);
        menuPopupWindow.g(this.B0);
        menuPopupWindow.c(true);
        menuPopupWindow.i(2);
        return menuPopupWindow;
    }

    private int j() {
        return ViewCompat.y(this.C0) == 1 ? 0 : 1;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(f fVar) {
        fVar.a(this, this.p0);
        if (e()) {
            d(fVar);
        } else {
            this.v0.add(fVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(boolean z) {
        this.J0 = z;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable c() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.w0.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.w0.toArray(new d[size]);
            for (int i = size - 1; i >= 0; i--) {
                d dVar = dVarArr[i];
                if (dVar.f164a.e()) {
                    dVar.f164a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean e() {
        return this.w0.size() > 0 && this.w0.get(0).f164a.e();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView f() {
        if (this.w0.isEmpty()) {
            return null;
        }
        List<d> list = this.w0;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean g() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.w0.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                dVar = null;
                break;
            }
            dVar = this.w0.get(i);
            if (!dVar.f164a.e()) {
                break;
            }
            i++;
        }
        if (dVar != null) {
            dVar.f165b.a(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public void b() {
        if (!e()) {
            for (f fVar : this.v0) {
                d(fVar);
            }
            this.v0.clear();
            this.D0 = this.C0;
            if (this.D0 != null) {
                boolean z = this.M0 == null;
                this.M0 = this.D0.getViewTreeObserver();
                if (z) {
                    this.M0.addOnGlobalLayoutListener(this.x0);
                }
                this.D0.addOnAttachStateChangeListener(this.y0);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void c(int i) {
        this.G0 = true;
        this.I0 = i;
    }

    private MenuItem a(@NonNull f fVar, @NonNull f fVar2) {
        int size = fVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = fVar.getItem(i);
            if (item.hasSubMenu() && fVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.k
    public void c(boolean z) {
        this.K0 = z;
    }

    @Nullable
    private View a(@NonNull d dVar, @NonNull f fVar) {
        int i;
        e eVar;
        int firstVisiblePosition;
        MenuItem a2 = a(dVar.f165b, fVar);
        if (a2 == null) {
            return null;
        }
        ListView a3 = dVar.a();
        ListAdapter adapter = a3.getAdapter();
        int i2 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i = headerViewListAdapter.getHeadersCount();
            eVar = (e) headerViewListAdapter.getWrappedAdapter();
        } else {
            eVar = (e) adapter;
            i = 0;
        }
        int count = eVar.getCount();
        while (true) {
            if (i2 >= count) {
                i2 = -1;
                break;
            } else if (a2 == eVar.getItem(i2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1 && (firstVisiblePosition = (i2 + i) - a3.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a3.getChildCount()) {
            return a3.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private void d(@NonNull f fVar) {
        View view;
        d dVar;
        int i;
        int i2;
        int i3;
        LayoutInflater from = LayoutInflater.from(this.p0);
        e eVar = new e(fVar, from, this.t0, P0);
        if (!e() && this.J0) {
            eVar.a(true);
        } else if (e()) {
            eVar.a(k.b(fVar));
        }
        int a2 = k.a(eVar, null, this.p0, this.q0);
        MenuPopupWindow i4 = i();
        i4.a((ListAdapter) eVar);
        i4.f(a2);
        i4.g(this.B0);
        if (this.w0.size() > 0) {
            List<d> list = this.w0;
            dVar = list.get(list.size() - 1);
            view = a(dVar, fVar);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            i4.e(false);
            i4.a((Object) null);
            int d2 = d(a2);
            boolean z = d2 == 1;
            this.E0 = d2;
            if (Build.VERSION.SDK_INT >= 26) {
                i4.b(view);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.C0.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.B0 & 7) == 5) {
                    iArr[0] = iArr[0] + this.C0.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.B0 & 5) == 5) {
                if (!z) {
                    a2 = view.getWidth();
                    i3 = i - a2;
                }
                i3 = i + a2;
            } else {
                if (z) {
                    a2 = view.getWidth();
                    i3 = i + a2;
                }
                i3 = i - a2;
            }
            i4.a(i3);
            i4.d(true);
            i4.b(i2);
        } else {
            if (this.F0) {
                i4.a(this.H0);
            }
            if (this.G0) {
                i4.b(this.I0);
            }
            i4.a(h());
        }
        this.w0.add(new d(i4, fVar, this.E0));
        i4.b();
        ListView f = i4.f();
        f.setOnKeyListener(this);
        if (dVar == null && this.K0 && fVar.i() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) f, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(fVar.i());
            f.addHeaderView(frameLayout, null, false);
            i4.b();
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(int i) {
        this.F0 = true;
        this.H0 = i;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        for (d dVar : this.w0) {
            k.a(dVar.a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
        this.L0 = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        for (d dVar : this.w0) {
            if (rVar == dVar.f165b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        a((f) rVar);
        m.a aVar = this.L0;
        if (aVar != null) {
            aVar.a(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(f fVar, boolean z) {
        int c2 = c(fVar);
        if (c2 >= 0) {
            int i = c2 + 1;
            if (i < this.w0.size()) {
                this.w0.get(i).f165b.a(false);
            }
            d remove = this.w0.remove(c2);
            remove.f165b.b(this);
            if (this.O0) {
                remove.f164a.b((Object) null);
                remove.f164a.e(0);
            }
            remove.f164a.dismiss();
            int size = this.w0.size();
            if (size > 0) {
                this.E0 = this.w0.get(size - 1).f166c;
            } else {
                this.E0 = j();
            }
            if (size == 0) {
                dismiss();
                m.a aVar = this.L0;
                if (aVar != null) {
                    aVar.a(fVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.M0;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.M0.removeGlobalOnLayoutListener(this.x0);
                    }
                    this.M0 = null;
                }
                this.D0.removeOnAttachStateChangeListener(this.y0);
                this.N0.onDismiss();
            } else if (z) {
                this.w0.get(0).f165b.a(false);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(int i) {
        if (this.A0 != i) {
            this.A0 = i;
            this.B0 = h.a(i, ViewCompat.y(this.C0));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(@NonNull View view) {
        if (this.C0 != view) {
            this.C0 = view;
            this.B0 = h.a(this.A0, ViewCompat.y(this.C0));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(PopupWindow.OnDismissListener onDismissListener) {
        this.N0 = onDismissListener;
    }
}
