package p067e.slzhibo.library.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: e.t.a.i.z */
/* loaded from: classes2.dex */
public class SoftKeyBoardListener {

    /* renamed from: a */
    public View f20334a;

    /* renamed from: b */
    public int f20335b;

    /* renamed from: c */
    public AbstractC6067b f20336c;

    /* compiled from: SoftKeyBoardListener.java */
    /* renamed from: e.t.a.i.z$a */
    /* loaded from: classes2.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC6066a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserver$OnGlobalLayoutListenerC6066a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            SoftKeyBoardListener.this.f20334a.getWindowVisibleDisplayFrame(rect);
            int height = rect.height();
            SoftKeyBoardListener zVar = SoftKeyBoardListener.this;
            int i = zVar.f20335b;
            if (i == 0) {
                zVar.f20335b = height;
            } else if (i != height) {
                if (i - height > 200) {
                    if (zVar.f20336c != null) {
                        SoftKeyBoardListener.this.f20336c.mo1086b(SoftKeyBoardListener.this.f20335b - height);
                    }
                    SoftKeyBoardListener.this.f20335b = height;
                } else if (height - i > 200) {
                    if (zVar.f20336c != null) {
                        SoftKeyBoardListener.this.f20336c.mo1087a(height - SoftKeyBoardListener.this.f20335b);
                    }
                    SoftKeyBoardListener.this.f20335b = height;
                }
            }
        }
    }

    /* compiled from: SoftKeyBoardListener.java */
    /* renamed from: e.t.a.i.z$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6067b {
        /* renamed from: a */
        void mo1087a(int i);

        /* renamed from: b */
        void mo1086b(int i);
    }

    public SoftKeyBoardListener(Activity activity) {
        this.f20334a = activity.getWindow().getDecorView();
        this.f20334a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6066a());
    }

    private void setOnSoftKeyBoardChangeListener(AbstractC6067b bVar) {
        this.f20336c = bVar;
    }

    /* renamed from: a */
    public static void m1090a(Activity activity, AbstractC6067b bVar) {
        new SoftKeyBoardListener(activity).setOnSoftKeyBoardChangeListener(bVar);
    }
}
