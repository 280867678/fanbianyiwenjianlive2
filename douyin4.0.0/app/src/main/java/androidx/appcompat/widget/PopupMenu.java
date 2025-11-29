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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.ShowableListMenu;

/* renamed from: androidx.appcompat.widget.u */
/* loaded from: classes.dex */
public class PopupMenu {

    /* renamed from: a */
    final MenuPopupHelper f1678a;

    /* renamed from: b */
    AbstractC0268b f1679b;

    /* renamed from: c */
    AbstractC0267a f1680c;

    /* renamed from: d */
    private final Context f1681d;

    /* renamed from: e */
    private final MenuBuilder f1682e;

    /* renamed from: f */
    private final View f1683f;

    /* renamed from: g */
    private View.OnTouchListener f1684g;

    /* compiled from: PopupMenu.java */
    /* renamed from: androidx.appcompat.widget.u$a */
    /* loaded from: classes.dex */
    public interface AbstractC0267a {
        /* renamed from: a */
        void m42390a(PopupMenu uVar);
    }

    /* compiled from: PopupMenu.java */
    /* renamed from: androidx.appcompat.widget.u$b */
    /* loaded from: classes.dex */
    public interface AbstractC0268b {
        /* renamed from: a */
        boolean m42389a(MenuItem menuItem);
    }

    public PopupMenu(@NonNull Context context, @NonNull View view) {
        this(context, view, 0);
    }

    public PopupMenu(@NonNull Context context, @NonNull View view, int i) {
        this(context, view, i, C0060R.attr.popupMenuStyle, 0);
    }

    public PopupMenu(@NonNull Context context, @NonNull View view, int i, @AttrRes int i2, @StyleRes int i3) {
        this.f1681d = context;
        this.f1683f = view;
        this.f1682e = new MenuBuilder(context);
        this.f1682e.mo43118a(new MenuBuilder.AbstractC0154a() { // from class: androidx.appcompat.widget.u.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
            /* renamed from: a */
            public void mo17202a(@NonNull MenuBuilder fVar) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0154a
            /* renamed from: a */
            public boolean mo17201a(@NonNull MenuBuilder fVar, @NonNull MenuItem menuItem) {
                if (PopupMenu.this.f1679b != null) {
                    return PopupMenu.this.f1679b.m42389a(menuItem);
                }
                return false;
            }
        });
        this.f1678a = new MenuPopupHelper(context, this.f1682e, view, false, i2, i3);
        this.f1678a.m43143a(i);
        this.f1678a.m43139a(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.u.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (PopupMenu.this.f1680c != null) {
                    PopupMenu.this.f1680c.m42390a(PopupMenu.this);
                }
            }
        });
    }

    /* renamed from: a */
    public void m42403a(int i) {
        this.f1678a.m43143a(i);
    }

    /* renamed from: a */
    public int m42404a() {
        return this.f1678a.m43136b();
    }

    @NonNull
    /* renamed from: b */
    public View.OnTouchListener m42400b() {
        if (this.f1684g == null) {
            this.f1684g = new ForwardingListener(this.f1683f) { // from class: androidx.appcompat.widget.u.3
                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: b */
                protected boolean mo42392b() {
                    PopupMenu.this.m42396e();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: c */
                protected boolean mo42391c() {
                    PopupMenu.this.m42395f();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: a */
                public ShowableListMenu mo42393a() {
                    return PopupMenu.this.f1678a.m43133d();
                }
            };
        }
        return this.f1684g;
    }

    @NonNull
    /* renamed from: c */
    public Menu m42398c() {
        return this.f1682e;
    }

    @NonNull
    /* renamed from: d */
    public MenuInflater m42397d() {
        return new SupportMenuInflater(this.f1681d);
    }

    /* renamed from: b */
    public void m42399b(@MenuRes int i) {
        m42397d().inflate(i, this.f1682e);
    }

    /* renamed from: e */
    public void m42396e() {
        this.f1678a.m43134c();
    }

    /* renamed from: f */
    public void m42395f() {
        this.f1678a.mo43144a();
    }

    /* renamed from: a */
    public void m42401a(@Nullable AbstractC0268b bVar) {
        this.f1679b = bVar;
    }

    /* renamed from: a */
    public void m42402a(@Nullable AbstractC0267a aVar) {
        this.f1680c = aVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: g */
    ListView m42394g() {
        if (!this.f1678a.m43131g()) {
            return null;
        }
        return this.f1678a.m43130h();
    }
}
