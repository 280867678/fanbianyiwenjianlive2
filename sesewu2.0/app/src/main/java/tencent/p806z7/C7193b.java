package tencent.p806z7;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* compiled from: BottomAppBar.java */
/* renamed from: tencent.z7.b */
/* loaded from: classes.dex */
public class C7193b extends FloatingActionButton.AbstractC0395a {

    /* renamed from: a */
    public final /* synthetic */ int f27383a;
    public final /* synthetic */ BottomAppBar this$0;

    /* compiled from: BottomAppBar.java */
    /* renamed from: tencent.z7.b$a */
    /* loaded from: classes.dex */
    public class C7194a extends FloatingActionButton.AbstractC0395a {
        public C7194a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC0395a
        /* renamed from: b */
        public void mo117b(FloatingActionButton floatingActionButton) {
            BottomAppBar.m11854w(C7193b.this.this$0);
        }
    }

    public C7193b(BottomAppBar bottomAppBar, int i) {
        this.this$0 = bottomAppBar;
        this.f27383a = i;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC0395a
    /* renamed from: a */
    public void mo118a(FloatingActionButton floatingActionButton) {
        BottomAppBar bottomAppBar = this.this$0;
        int i = this.f27383a;
        int i2 = BottomAppBar.f2014w0;
        floatingActionButton.setTranslationX(bottomAppBar.m11860G(i));
        floatingActionButton.m11763o(new C7194a(), true);
    }
}
