package razerdp.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;

/* renamed from: razerdp.util.a */
/* loaded from: classes.dex */
public class C21692a {

    /* renamed from: razerdp.util.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC21695a {
        /* renamed from: a */
        void m487a(int i, boolean z);
    }

    /* renamed from: a */
    public static void m490a(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 1);
        }
    }

    /* renamed from: a */
    public static void m491a(Context context) {
        ((InputMethodManager) context.getSystemService("input_method")).toggleSoftInput(0, 2);
    }

    /* renamed from: a */
    public static void m489a(final View view, long j) {
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: razerdp.util.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C21692a.m490a(view);
                }
            }, j);
        }
    }

    /* renamed from: a */
    public static void m492a(Activity activity) {
        if (activity != null) {
            View rootView = activity.getWindow().getDecorView().getRootView();
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) rootView.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(rootView.getWindowToken(), 2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void close(View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m488a(final View view, final AbstractC21695a aVar) {
        if (view != null && aVar != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: razerdp.util.a.2

                /* renamed from: a */
                int f67370a = -1;

                /* renamed from: b */
                Rect f67371b = new Rect();

                /* renamed from: c */
                boolean f67372c = false;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    this.f67371b.setEmpty();
                    view.getWindowVisibleDisplayFrame(this.f67371b);
                    int height = this.f67371b.height();
                    int height2 = view.getHeight();
                    int i = height2 - height;
                    if (this.f67370a != i) {
                        boolean z = ((((float) height) * 1.0f) / ((float) height2)) * 1.0f < 0.75f;
                        if (z != this.f67372c) {
                            aVar.m487a(i, z);
                            this.f67372c = z;
                        }
                    }
                    this.f67370a = i;
                }
            });
        }
    }
}
