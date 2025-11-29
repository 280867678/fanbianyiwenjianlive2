package b.b.a.a.g;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* loaded from: classes.dex */
public class b extends FloatingActionButton.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2102a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f2103b;

    /* loaded from: classes.dex */
    public class a extends FloatingActionButton.a {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public void b(FloatingActionButton floatingActionButton) {
            BottomAppBar.v(b.this.f2103b);
        }
    }

    public b(BottomAppBar bottomAppBar, int i) {
        this.f2103b = bottomAppBar;
        this.f2102a = i;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public void a(FloatingActionButton floatingActionButton) {
        BottomAppBar bottomAppBar = this.f2103b;
        int i = this.f2102a;
        int i2 = BottomAppBar.b0;
        floatingActionButton.setTranslationX(bottomAppBar.A(i));
        floatingActionButton.m(new a(), true);
    }
}
