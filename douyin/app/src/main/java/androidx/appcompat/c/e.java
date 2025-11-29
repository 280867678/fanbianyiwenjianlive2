package androidx.appcompat.c;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.c.b;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: StandaloneActionMode.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class e extends b implements f.a {
    private Context q0;
    private ActionBarContextView r0;
    private b.a s0;
    private WeakReference<View> t0;
    private boolean u0;
    private boolean v0;
    private f w0;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z) {
        this.q0 = context;
        this.r0 = actionBarContextView;
        this.s0 = aVar;
        this.w0 = new f(actionBarContextView.getContext()).d(1);
        this.w0.a(this);
        this.v0 = z;
    }

    public void a(f fVar, boolean z) {
    }

    public void a(r rVar) {
    }

    @Override // androidx.appcompat.c.b
    public void a(CharSequence charSequence) {
        this.r0.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.c.b
    public void b(CharSequence charSequence) {
        this.r0.setTitle(charSequence);
    }

    @Override // androidx.appcompat.c.b
    public Menu c() {
        return this.w0;
    }

    @Override // androidx.appcompat.c.b
    public MenuInflater d() {
        return new g(this.r0.getContext());
    }

    @Override // androidx.appcompat.c.b
    public CharSequence e() {
        return this.r0.getSubtitle();
    }

    @Override // androidx.appcompat.c.b
    public CharSequence g() {
        return this.r0.getTitle();
    }

    @Override // androidx.appcompat.c.b
    public void i() {
        this.s0.b(this, this.w0);
    }

    @Override // androidx.appcompat.c.b
    public boolean j() {
        return this.r0.j();
    }

    @Override // androidx.appcompat.c.b
    public boolean k() {
        return this.v0;
    }

    @Override // androidx.appcompat.c.b
    public void a(int i) {
        a((CharSequence) this.q0.getString(i));
    }

    @Override // androidx.appcompat.c.b
    public void b(int i) {
        b(this.q0.getString(i));
    }

    @Override // androidx.appcompat.c.b
    public void a(boolean z) {
        super.a(z);
        this.r0.setTitleOptional(z);
    }

    @Override // androidx.appcompat.c.b
    public View b() {
        WeakReference<View> weakReference = this.t0;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean b(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return true;
        }
        new l(this.r0.getContext(), rVar).f();
        return true;
    }

    @Override // androidx.appcompat.c.b
    public void a(View view) {
        this.r0.setCustomView(view);
        this.t0 = view != null ? new WeakReference<>(view) : null;
    }

    @Override // androidx.appcompat.c.b
    public void a() {
        if (!this.u0) {
            this.u0 = true;
            this.r0.sendAccessibilityEvent(32);
            this.s0.a(this);
        }
    }

    @Override // androidx.appcompat.view.menu.f.a
    public boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
        return this.s0.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public void a(@NonNull f fVar) {
        i();
        this.r0.h();
    }
}
