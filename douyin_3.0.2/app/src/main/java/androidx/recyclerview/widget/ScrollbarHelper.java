package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.z */
/* loaded from: classes.dex */
class ScrollbarHelper {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m31954a(RecyclerView.C0829r rVar, OrientationHelper wVar, View view, View view2, RecyclerView.AbstractC0811g gVar, boolean z, boolean z2) {
        int i;
        if (gVar.m32825G() == 0 || rVar.m32613i() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(gVar.m32746e(view), gVar.m32746e(view2));
        int max = Math.max(gVar.m32746e(view), gVar.m32746e(view2));
        if (z2) {
            i = Math.max(0, (rVar.m32613i() - max) - 1);
        } else {
            i = Math.max(0, min);
        }
        if (!z) {
            return i;
        }
        return Math.round((i * (Math.abs(wVar.mo31975b(view2) - wVar.mo31977a(view)) / (Math.abs(gVar.m32746e(view) - gVar.m32746e(view2)) + 1))) + (wVar.mo31973d() - wVar.mo31977a(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m31955a(RecyclerView.C0829r rVar, OrientationHelper wVar, View view, View view2, RecyclerView.AbstractC0811g gVar, boolean z) {
        if (gVar.m32825G() == 0 || rVar.m32613i() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(gVar.m32746e(view) - gVar.m32746e(view2)) + 1;
        }
        return Math.min(wVar.mo31967g(), wVar.mo31975b(view2) - wVar.mo31977a(view));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m31953b(RecyclerView.C0829r rVar, OrientationHelper wVar, View view, View view2, RecyclerView.AbstractC0811g gVar, boolean z) {
        if (gVar.m32825G() == 0 || rVar.m32613i() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return rVar.m32613i();
        }
        return (int) (((wVar.mo31975b(view2) - wVar.mo31977a(view)) / (Math.abs(gVar.m32746e(view) - gVar.m32746e(view2)) + 1)) * rVar.m32613i());
    }

    private ScrollbarHelper() {
    }
}
