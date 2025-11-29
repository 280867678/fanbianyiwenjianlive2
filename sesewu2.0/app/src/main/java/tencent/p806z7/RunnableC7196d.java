package tencent.p806z7;

import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* compiled from: BottomAppBar.java */
/* renamed from: tencent.z7.d */
/* loaded from: classes.dex */
public class RunnableC7196d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ActionMenuView f27388a;

    /* renamed from: b */
    public final /* synthetic */ int f27389b;

    /* renamed from: c */
    public final /* synthetic */ boolean f27390c;
    public final /* synthetic */ BottomAppBar this$0;

    public RunnableC7196d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i, boolean z) {
        this.this$0 = bottomAppBar;
        this.f27388a = actionMenuView;
        this.f27389b = i;
        this.f27390c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        ActionMenuView actionMenuView = this.f27388a;
        actionMenuView.setTranslationX(this.this$0.m11861F(actionMenuView, this.f27389b, this.f27390c));
    }
}
