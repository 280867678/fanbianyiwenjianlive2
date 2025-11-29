package android.support.p036v7.widget;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.bg */
/* loaded from: classes.dex */
public class ScrollbarHelper {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m22089a(RecyclerView.C0678u uVar, OrientationHelper azVar, View view, View view2, RecyclerView.AbstractC0658i iVar, boolean z, boolean z2) {
        int i;
        if (iVar.getChildCount() == 0 || uVar.m22652e() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(iVar.getPosition(view), iVar.getPosition(view2));
        int max = Math.max(iVar.getPosition(view), iVar.getPosition(view2));
        if (z2) {
            i = Math.max(0, (uVar.m22652e() - max) - 1);
        } else {
            i = Math.max(0, min);
        }
        if (!z) {
            return i;
        }
        return Math.round((i * (Math.abs(azVar.mo22147b(view2) - azVar.mo22148a(view)) / (Math.abs(iVar.getPosition(view) - iVar.getPosition(view2)) + 1))) + (azVar.mo22146c() - azVar.mo22148a(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m22090a(RecyclerView.C0678u uVar, OrientationHelper azVar, View view, View view2, RecyclerView.AbstractC0658i iVar, boolean z) {
        if (iVar.getChildCount() == 0 || uVar.m22652e() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(iVar.getPosition(view) - iVar.getPosition(view2)) + 1;
        }
        return Math.min(azVar.mo22140f(), azVar.mo22147b(view2) - azVar.mo22148a(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m22088b(RecyclerView.C0678u uVar, OrientationHelper azVar, View view, View view2, RecyclerView.AbstractC0658i iVar, boolean z) {
        if (iVar.getChildCount() == 0 || uVar.m22652e() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return uVar.m22652e();
        }
        return (int) (((azVar.mo22147b(view2) - azVar.mo22148a(view)) / (Math.abs(iVar.getPosition(view) - iVar.getPosition(view2)) + 1)) * uVar.m22652e());
    }
}
