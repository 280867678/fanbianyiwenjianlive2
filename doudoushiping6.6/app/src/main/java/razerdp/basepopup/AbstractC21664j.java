package razerdp.basepopup;

import android.view.KeyEvent;
import android.view.MotionEvent;

/* renamed from: razerdp.basepopup.j */
/* loaded from: classes.dex */
interface AbstractC21664j {
    boolean callDismissAtOnce();

    boolean onBackPressed();

    boolean onBeforeDismiss();

    boolean onDispatchKeyEvent(KeyEvent keyEvent);

    boolean onInterceptTouchEvent(MotionEvent motionEvent);

    boolean onOutSideTouch();

    boolean onTouchEvent(MotionEvent motionEvent);
}
