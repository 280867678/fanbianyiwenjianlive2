package tencent.p713w7;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import tencent.p489p0.AccessibilityViewCommand;

/* compiled from: AppBarLayout.java */
/* renamed from: tencent.w7.c */
/* loaded from: classes.dex */
public class C6153c implements AccessibilityViewCommand {

    /* renamed from: a */
    public final /* synthetic */ CoordinatorLayout f23578a;

    /* renamed from: b */
    public final /* synthetic */ AppBarLayout f23579b;

    /* renamed from: c */
    public final /* synthetic */ View f23580c;

    /* renamed from: d */
    public final /* synthetic */ int f23581d;
    public final /* synthetic */ AppBarLayout.BaseBehavior this$0;

    public C6153c(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        this.this$0 = baseBehavior;
        this.f23578a = coordinatorLayout;
        this.f23579b = appBarLayout;
        this.f23580c = view;
        this.f23581d = i;
    }

    @Override // tencent.p489p0.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.AbstractC4263a aVar) {
        this.this$0.m11888K(this.f23578a, this.f23579b, this.f23580c, this.f23581d, new int[]{0, 0});
        return true;
    }
}
