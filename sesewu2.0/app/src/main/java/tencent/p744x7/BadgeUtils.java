package tencent.p744x7;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* renamed from: tencent.x7.b */
/* loaded from: classes.dex */
public class BadgeUtils {
    /* renamed from: a */
    public static void m1263a(BadgeDrawable aVar, View view, FrameLayout frameLayout) {
        m1261c(aVar, view, null);
        if (aVar.m1273d() != null) {
            aVar.m1273d().setForeground(aVar);
        } else {
            view.getOverlay().add(aVar);
        }
    }

    /* renamed from: b */
    public static void m1262b(BadgeDrawable aVar, View view) {
        if (aVar != null) {
            if (aVar.m1273d() != null) {
                aVar.m1273d().setForeground(null);
            } else {
                view.getOverlay().remove(aVar);
            }
        }
    }

    /* renamed from: c */
    public static void m1261c(BadgeDrawable aVar, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.m1265l(view, frameLayout);
    }
}
