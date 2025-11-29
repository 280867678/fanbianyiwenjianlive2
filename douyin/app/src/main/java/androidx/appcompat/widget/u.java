package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.c.g;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.p;

/* compiled from: PopupMenu.java */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final Context f291a;

    /* renamed from: b  reason: collision with root package name */
    private final f f292b;

    /* renamed from: c  reason: collision with root package name */
    private final View f293c;

    /* renamed from: d  reason: collision with root package name */
    final l f294d;
    e e;
    d f;
    private View.OnTouchListener g;

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    class a implements f.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public void a(@NonNull f fVar) {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
            e eVar = u.this.e;
            if (eVar != null) {
                return eVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            u uVar = u.this;
            d dVar = uVar.f;
            if (dVar != null) {
                dVar.a(uVar);
            }
        }
    }

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    class c extends s {
        c(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.s
        public p a() {
            return u.this.f294d.c();
        }

        @Override // androidx.appcompat.widget.s
        protected boolean b() {
            u.this.g();
            return true;
        }

        @Override // androidx.appcompat.widget.s
        protected boolean c() {
            u.this.a();
            return true;
        }
    }

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    public interface d {
        void a(u uVar);
    }

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public u(@NonNull Context context, @NonNull View view) {
        this(context, view, 0);
    }

    public void a(@MenuRes int i) {
        e().inflate(i, this.f292b);
    }

    public void b(int i) {
        this.f294d.a(i);
    }

    public int c() {
        return this.f294d.a();
    }

    @NonNull
    public Menu d() {
        return this.f292b;
    }

    @NonNull
    public MenuInflater e() {
        return new g(this.f291a);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    ListView f() {
        if (!this.f294d.d()) {
            return null;
        }
        return this.f294d.b();
    }

    public void g() {
        this.f294d.f();
    }

    public u(@NonNull Context context, @NonNull View view, int i) {
        this(context, view, i, R.attr.popupMenuStyle, 0);
    }

    public void a() {
        this.f294d.dismiss();
    }

    @NonNull
    public View.OnTouchListener b() {
        if (this.g == null) {
            this.g = new c(this.f293c);
        }
        return this.g;
    }

    public u(@NonNull Context context, @NonNull View view, int i, @AttrRes int i2, @StyleRes int i3) {
        this.f291a = context;
        this.f293c = view;
        this.f292b = new f(context);
        this.f292b.a(new a());
        this.f294d = new l(context, this.f292b, view, false, i2, i3);
        this.f294d.a(i);
        this.f294d.a(new b());
    }

    public void a(@Nullable e eVar) {
        this.e = eVar;
    }

    public void a(@Nullable d dVar) {
        this.f = dVar;
    }
}
