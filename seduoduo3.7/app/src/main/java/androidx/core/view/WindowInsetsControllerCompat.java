package androidx.core.view;

import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public final class WindowInsetsControllerCompat {

    /* loaded from: classes.dex */
    private static class Impl {
    }

    /* loaded from: classes.dex */
    private static class Impl20 extends Impl {

        /* renamed from: androidx.core.view.WindowInsetsControllerCompat$Impl20$1 */
        /* loaded from: classes.dex */
        public class RunnableC02941 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ View f3695a;

            @Override // java.lang.Runnable
            public void run() {
                ((InputMethodManager) this.f3695a.getContext().getSystemService("input_method")).showSoftInput(this.f3695a, 0);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class Impl23 extends Impl20 {
    }

    /* loaded from: classes.dex */
    private static class Impl26 extends Impl23 {
    }

    /* loaded from: classes.dex */
    private static class Impl30 extends Impl {

        /* renamed from: androidx.core.view.WindowInsetsControllerCompat$Impl30$1 */
        /* loaded from: classes.dex */
        public class WindowInsetsAnimationControlListenerC02951 implements WindowInsetsAnimationControlListener {
        }

        /* renamed from: androidx.core.view.WindowInsetsControllerCompat$Impl30$2 */
        /* loaded from: classes.dex */
        public class WindowInsetsController$OnControllableInsetsChangedListenerC02962 implements WindowInsetsController.OnControllableInsetsChangedListener {
        }
    }

    /* loaded from: classes.dex */
    public interface OnControllableInsetsChangedListener {
    }
}
