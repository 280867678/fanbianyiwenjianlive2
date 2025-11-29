package android.support.p016h.p017a;

import android.app.Activity;
import android.os.Build;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.RestrictTo;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

/* renamed from: android.support.h.a.a */
/* loaded from: classes2.dex */
public final class C0500a {

    /* renamed from: a */
    private Object f2276a;

    private C0500a(Object obj) {
        this.f2276a = obj;
    }

    @AbstractC0209ag
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static C0500a m70940a(Activity activity, DragEvent dragEvent) {
        DragAndDropPermissions requestDragAndDropPermissions;
        if (Build.VERSION.SDK_INT < 24 || (requestDragAndDropPermissions = activity.requestDragAndDropPermissions(dragEvent)) == null) {
            return null;
        }
        return new C0500a(requestDragAndDropPermissions);
    }

    /* renamed from: a */
    public void m70941a() {
        if (Build.VERSION.SDK_INT >= 24) {
            ((DragAndDropPermissions) this.f2276a).release();
        }
    }
}
