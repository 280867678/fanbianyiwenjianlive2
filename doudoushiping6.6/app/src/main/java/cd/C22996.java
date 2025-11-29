package cd;

import android.app.Activity;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

/* renamed from: cd.̗̙̙̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22996 {

    /* renamed from: ̙̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private Object f69716;

    private C22996(Object obj) {
        this.f69716 = obj;
    }

    @AbstractC22926
    @RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: ̗ */
    public static C22996 m68716(Activity activity, DragEvent dragEvent) {
        DragAndDropPermissions requestDragAndDropPermissions;
        if (Build.VERSION.SDK_INT < 24 || (requestDragAndDropPermissions = activity.requestDragAndDropPermissions(dragEvent)) == null) {
            return null;
        }
        return new C22996(requestDragAndDropPermissions);
    }

    public void release() {
        if (Build.VERSION.SDK_INT >= 24) {
            ((DragAndDropPermissions) this.f69716).release();
        }
    }
}
