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
    final MenuPopupHelper f1685a;

    /* renamed from: b */
    AbstractC0263b f1686b;

    /* renamed from: c */
    AbstractC0262a f1687c;

    /* renamed from: d */
    private final Context f1688d;

    /* renamed from: e */
    private final MenuBuilder f1689e;

    /* renamed from: f */
    private final View f1690f;

    /* renamed from: g */
    private View.OnTouchListener f1691g;

    /* compiled from: PopupMenu.java */
    /* renamed from: androidx.appcompat.widget.u$a */
    /* loaded from: classes.dex */
    public interface AbstractC0262a {
        /* renamed from: a */
        void m37470a(PopupMenu uVar);
    }

    /* compiled from: PopupMenu.java */
    /* renamed from: androidx.appcompat.widget.u$b */
    /* loaded from: classes.dex */
    public interface AbstractC0263b {
        /* renamed from: a */
        boolean m37469a(MenuItem menuItem);
    }

    public PopupMenu(@NonNull Context context, @NonNull View view) {
        this(context, view, 0);
    }

    public PopupMenu(@NonNull Context context, @NonNull View view, int i) {
        this(context, view, i, C0060R.attr.popupMenuStyle, 0);
    }

    public PopupMenu(@NonNull Context context, @NonNull View view, int i, @AttrRes int i2, @StyleRes int i3) {
        this.f1688d = context;
        this.f1690f = view;
        this.f1689e = new MenuBuilder(context);
        this.f1689e.mo38194a(new MenuBuilder.AbstractC0150a() { // from class: androidx.appcompat.widget.u.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
            /* renamed from: a */
            public void mo14617a(MenuBuilder fVar) {
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.AbstractC0150a
            /* renamed from: a */
            public boolean mo14616a(MenuBuilder fVar, MenuItem menuItem) {
                if (PopupMenu.this.f1686b != null) {
                    return PopupMenu.this.f1686b.m37469a(menuItem);
                }
                return false;
            }
        });
        this.f1685a = new MenuPopupHelper(context, this.f1689e, view, false, i2, i3);
        this.f1685a.m38219a(i);
        this.f1685a.m38215a(new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.widget.u.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (PopupMenu.this.f1687c != null) {
                    PopupMenu.this.f1687c.m37470a(PopupMenu.this);
                }
            }
        });
    }

    /* renamed from: a */
    public void m37483a(int i) {
        this.f1685a.m38219a(i);
    }

    /* renamed from: a */
    public int m37484a() {
        return this.f1685a.m38212b();
    }

    @NonNull
    /* renamed from: b */
    public View.OnTouchListener m37480b() {
        if (this.f1691g == null) {
            this.f1691g = new ForwardingListener(this.f1690f) { // from class: androidx.appcompat.widget.u.3
                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: b */
                protected boolean mo37472b() {
                    PopupMenu.this.m37476e();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: c */
                protected boolean mo37471c() {
                    PopupMenu.this.m37475f();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: a */
                public ShowableListMenu mo37473a() {
                    return PopupMenu.this.f1685a.m38209d();
                }
            };
        }
        return this.f1691g;
    }

    @NonNull
    /* renamed from: c */
    public Menu m37478c() {
        return this.f1689e;
    }

    @NonNull
    /* renamed from: d */
    public MenuInflater m37477d() {
        return new SupportMenuInflater(this.f1688d);
    }

    /* renamed from: b */
    public void m37479b(@MenuRes int i) {
        m37477d().inflate(i, this.f1689e);
    }

    /* renamed from: e */
    public void m37476e() {
        this.f1685a.m38210c();
    }

    /* renamed from: f */
    public void m37475f() {
        this.f1685a.mo38220a();
    }

    /* renamed from: a */
    public void m37481a(@Nullable AbstractC0263b bVar) {
        this.f1686b = bVar;
    }

    /* renamed from: a */
    public void m37482a(@Nullable AbstractC0262a aVar) {
        this.f1687c = aVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: g */
    ListView m37474g() {
        if (!this.f1685a.m38207g()) {
            return null;
        }
        return this.f1685a.m38206h();
    }
}
