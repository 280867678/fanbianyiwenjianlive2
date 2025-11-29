package e.t.a.i;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: SoftKeyBoardListener.java */
/* loaded from: classes2.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    public View f14083a;

    /* renamed from: b  reason: collision with root package name */
    public int f14084b;

    /* renamed from: c  reason: collision with root package name */
    public b f14085c;

    /* compiled from: SoftKeyBoardListener.java */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            z.this.f14083a.getWindowVisibleDisplayFrame(rect);
            int height = rect.height();
            z zVar = z.this;
            int i2 = zVar.f14084b;
            if (i2 == 0) {
                zVar.f14084b = height;
            } else if (i2 != height) {
                if (i2 - height > 200) {
                    if (zVar.f14085c != null) {
                        z.this.f14085c.b(z.this.f14084b - height);
                    }
                    z.this.f14084b = height;
                } else if (height - i2 > 200) {
                    if (zVar.f14085c != null) {
                        z.this.f14085c.a(height - z.this.f14084b);
                    }
                    z.this.f14084b = height;
                }
            }
        }
    }

    /* compiled from: SoftKeyBoardListener.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(int i2);

        void b(int i2);
    }

    public z(Activity activity) {
        this.f14083a = activity.getWindow().getDecorView();
        this.f14083a.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    private void setOnSoftKeyBoardChangeListener(b bVar) {
        this.f14085c = bVar;
    }

    public static void a(Activity activity, b bVar) {
        new z(activity).setOnSoftKeyBoardChangeListener(bVar);
    }
}
