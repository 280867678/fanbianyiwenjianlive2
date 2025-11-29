package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewGroupOverlayApi14.java */
/* loaded from: classes.dex */
public class z extends f0 implements b0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public z(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z a(ViewGroup viewGroup) {
        return (z) f0.c(viewGroup);
    }

    @Override // androidx.transition.b0
    public void b(@NonNull View view) {
        this.f2000a.b(view);
    }

    @Override // androidx.transition.b0
    public void a(@NonNull View view) {
        this.f2000a.a(view);
    }
}
