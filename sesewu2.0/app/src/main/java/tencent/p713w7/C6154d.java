package tencent.p713w7;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import tencent.p489p0.AccessibilityViewCommand;

/* compiled from: AppBarLayout.java */
/* renamed from: tencent.w7.d */
/* loaded from: classes.dex */
public class C6154d implements AccessibilityViewCommand {

    /* renamed from: a */
    public final /* synthetic */ AppBarLayout f23582a;

    /* renamed from: b */
    public final /* synthetic */ boolean f23583b;

    public C6154d(AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout, boolean z) {
        this.f23582a = appBarLayout;
        this.f23583b = z;
    }

    @Override // tencent.p489p0.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.AbstractC4263a aVar) {
        this.f23582a.setExpanded(this.f23583b);
        return true;
    }
}
