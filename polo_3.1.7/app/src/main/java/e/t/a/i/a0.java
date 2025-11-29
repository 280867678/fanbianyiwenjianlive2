package e.t.a.i;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Rect;
import android.os.IBinder;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;

/* compiled from: SoftKeyboardUtils.java */
/* loaded from: classes2.dex */
public class a0 {

    /* compiled from: SoftKeyboardUtils.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnTouchListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Activity f13825b;

        public a(Activity activity) {
            this.f13825b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a0.this.a(this.f13825b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnTouchListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Activity f13827b;

        public b(Activity activity) {
            this.f13827b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a0.this.a(this.f13827b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* loaded from: classes2.dex */
    public class c implements View.OnTouchListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Activity f13829b;

        public c(Activity activity) {
            this.f13829b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a0.this.a(this.f13829b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* loaded from: classes2.dex */
    public class d implements View.OnTouchListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Activity f13831b;

        public d(Activity activity) {
            this.f13831b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a0.this.a(this.f13831b, motionEvent);
            return false;
        }
    }

    /* compiled from: SoftKeyboardUtils.java */
    /* loaded from: classes2.dex */
    public class e implements View.OnTouchListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Activity f13833b;

        public e(Activity activity) {
            this.f13833b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            a0.this.a(this.f13833b, motionEvent);
            return false;
        }
    }

    public a0(Activity activity, ViewGroup viewGroup) {
        viewGroup = viewGroup == null ? (ViewGroup) activity.findViewById(16908290) : viewGroup;
        a(viewGroup, activity);
        viewGroup.setOnTouchListener(new a(activity));
    }

    public static void a(Activity activity) {
        View currentFocus;
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    public static void b(Activity activity) {
        new a0(activity, null);
    }

    public static void a(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    public static void a(Dialog dialog) {
        View currentFocus;
        if (dialog != null && (currentFocus = dialog.getCurrentFocus()) != null) {
            ((InputMethodManager) dialog.getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    public final void a(ViewGroup viewGroup, Activity activity) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof ScrollView) {
                    ((ScrollView) childAt).setOnTouchListener(new b(activity));
                } else if (childAt instanceof AbsListView) {
                    ((AbsListView) childAt).setOnTouchListener(new c(activity));
                } else if (childAt instanceof RecyclerView) {
                    ((RecyclerView) childAt).setOnTouchListener(new d(activity));
                } else if (childAt instanceof ViewGroup) {
                    a((ViewGroup) childAt, activity);
                }
                if (childAt.isClickable() && (childAt instanceof TextView) && !(childAt instanceof EditText)) {
                    childAt.setOnTouchListener(new e(activity));
                }
            }
        }
    }

    public boolean a(Activity activity, MotionEvent motionEvent) {
        View currentFocus;
        if (motionEvent.getAction() != 0 || (currentFocus = activity.getCurrentFocus()) == null || !a(currentFocus, motionEvent)) {
            return false;
        }
        a(activity, currentFocus.getWindowToken());
        return false;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        if (!(view instanceof EditText)) {
            return true;
        }
        Rect rect = new Rect();
        view.getHitRect(rect);
        return !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    public final void a(Activity activity, IBinder iBinder) {
        if (iBinder != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(iBinder, 2);
        }
    }
}
