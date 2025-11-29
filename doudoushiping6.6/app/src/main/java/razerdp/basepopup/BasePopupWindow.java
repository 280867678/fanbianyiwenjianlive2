package razerdp.basepopup;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import razerdp.blur.C21685c;
import razerdp.p604a.AbstractC21622a;
import razerdp.util.C21692a;
import razerdp.util.C21696b;
import razerdp.util.C21697c;
import razerdp.util.C21698d;
import razerdp.util.log.PopupLog;

/* loaded from: classes.dex */
public abstract class BasePopupWindow implements PopupWindow.OnDismissListener, AbstractC21646a, AbstractC21664j, AbstractC21666l {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int MATCH_PARENT = -1;
    private static final int MAX_RETRY_SHOW_TIME = 3;
    private static final String TAG = "BasePopupWindow";
    public static final int WRAP_CONTENT = -2;
    private volatile boolean isExitAnimatePlaying;
    Object lifeCycleObserver;
    private EditText mAutoShowInputEdittext;
    private View mContentView;
    private WeakReference<Context> mContext;
    private C21632a mDelayInitCached;
    private View mDisplayAnimateView;
    private AbstractC21622a mEventInterceptor;
    private ViewTreeObserver$OnGlobalLayoutListenerC21633b mGlobalLayoutListenerWrapper;
    private BasePopupHelper mHelper;
    private ViewTreeObserver$OnPreDrawListenerC21634c mLinkedViewLayoutChangeListenerWrapper;
    private WeakReference<View> mLinkedViewRef;
    private C21667m mPopupWindow;
    private int retryCounter;
    public static int DEFAULT_BACKGROUND_COLOR = Color.parseColor("#8f000000");
    public static boolean DEBUG = false;

    /* loaded from: classes.dex */
    public enum GravityMode {
        RELATIVE_TO_ANCHOR,
        ALIGN_TO_ANCHOR_SIDE
    }

    /* renamed from: razerdp.basepopup.BasePopupWindow$d */
    /* loaded from: classes.dex */
    public interface AbstractC21635d {
        /* renamed from: a */
        boolean m723a(View view, View view2, boolean z);
    }

    /* renamed from: razerdp.basepopup.BasePopupWindow$e */
    /* loaded from: classes.dex */
    public interface AbstractC21636e {
        /* renamed from: a */
        void m722a(C21685c cVar);
    }

    /* renamed from: razerdp.basepopup.BasePopupWindow$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21637f implements PopupWindow.OnDismissListener {
        public boolean onBeforeDismiss() {
            return true;
        }

        public void onDismissAnimationStart() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: razerdp.basepopup.BasePopupWindow$g */
    /* loaded from: classes.dex */
    public interface AbstractC21638g {
        /* renamed from: a */
        void mo721a(int i, int i2, boolean z, boolean z2);
    }

    @Override // razerdp.basepopup.AbstractC21666l
    public void onAnchorBottom() {
    }

    @Deprecated
    public void onAnchorBottom(View view, View view2) {
    }

    @Override // razerdp.basepopup.AbstractC21666l
    public void onAnchorTop() {
    }

    @Deprecated
    public void onAnchorTop(View view, View view2) {
    }

    protected View onCreateAnimateView() {
        return null;
    }

    protected Animation onCreateDismissAnimation() {
        return null;
    }

    protected Animator onCreateDismissAnimator() {
        return null;
    }

    protected Animation onCreateShowAnimation() {
        return null;
    }

    protected Animator onCreateShowAnimator() {
        return null;
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onDispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    protected View onFindDecorView(Activity activity) {
        return null;
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    static /* synthetic */ int access$408(BasePopupWindow basePopupWindow) {
        int i = basePopupWindow.retryCounter;
        basePopupWindow.retryCounter = i + 1;
        return i;
    }

    public BasePopupWindow(Context context) {
        this(context, false);
    }

    public BasePopupWindow(Context context, boolean z) {
        this(context, -2, -2, z);
    }

    public BasePopupWindow(Context context, int i, int i2) {
        this(context, i, i2, false);
    }

    public BasePopupWindow(Context context, int i, int i2, boolean z) {
        this.isExitAnimatePlaying = false;
        this.mContext = new WeakReference<>(context);
        if (!z) {
            initView(i, i2);
            return;
        }
        this.mDelayInitCached = new C21632a();
        C21632a aVar = this.mDelayInitCached;
        aVar.f67175a = i;
        aVar.f67176b = i2;
    }

    public void delayInit() {
        C21632a aVar = this.mDelayInitCached;
        if (aVar != null) {
            initView(aVar.f67175a, this.mDelayInitCached.f67176b);
            this.mDelayInitCached = null;
        }
    }

    private void initView(int i, int i2) {
        attachLifeCycle(getContext());
        this.mHelper = new BasePopupHelper(this);
        registerListener(this.mHelper);
        this.mContentView = onCreateContentView();
        this.mHelper.m780b(this.mContentView);
        if (this.mHelper.m820L() == null) {
            Log.e(TAG, "为了更准确的适配您的布局，BasePopupWindow建议您使用createPopupById()进行inflate");
        }
        this.mDisplayAnimateView = onCreateAnimateView();
        if (this.mDisplayAnimateView == null) {
            this.mDisplayAnimateView = this.mContentView;
        }
        setWidth(i);
        setHeight(i2);
        if (this.mHelper.m820L() != null) {
            i = this.mHelper.m820L().width;
            i2 = this.mHelper.m820L().height;
        }
        this.mPopupWindow = new C21667m(this.mContentView, i, i2, this.mHelper);
        this.mPopupWindow.setOnDismissListener(this);
        this.mPopupWindow.m664a(this.mHelper);
        setOutSideDismiss(true);
        setPopupAnimationStyle(0);
        this.mHelper.m805a(i);
        this.mHelper.m783b(i2);
        hookContentViewDismissClick(i, i2);
        preMeasurePopupView(i, i2);
        this.mHelper.m796a(onCreateShowAnimation()).m802a(onCreateShowAnimator()).m779b(onCreateDismissAnimation()).m781b(onCreateDismissAnimator());
    }

    private void registerListener(BasePopupHelper basePopupHelper) {
        basePopupHelper.m787a(this);
    }

    private void hookContentViewDismissClick(int i, int i2) {
        View view;
        if (i == -1 && i2 == -1 && (view = this.mContentView) != null && !(view instanceof AdapterView) && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            final ArrayList arrayList = new ArrayList(childCount);
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    arrayList.add(new WeakReference(childAt));
                }
            }
            this.mContentView.setOnTouchListener(new View.OnTouchListener() { // from class: razerdp.basepopup.BasePopupWindow.1

                /* renamed from: a */
                RectF f67165a = new RectF();

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        return BasePopupWindow.this.isAllowDismissWhenTouchOutside();
                    }
                    boolean z = true;
                    if (action == 1) {
                        this.f67165a.setEmpty();
                        if (BasePopupWindow.this.isAllowDismissWhenTouchOutside()) {
                            view2.performClick();
                            int x = (int) motionEvent.getX();
                            int y = (int) motionEvent.getY();
                            Iterator it2 = arrayList.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z = false;
                                    break;
                                }
                                WeakReference weakReference = (WeakReference) it2.next();
                                if (!(weakReference == null || weakReference.get() == null || !((View) weakReference.get()).isShown())) {
                                    View view3 = (View) weakReference.get();
                                    this.f67165a.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                                    if (this.f67165a.contains(x, y)) {
                                        break;
                                    }
                                }
                            }
                            if (!z) {
                                BasePopupWindow.this.dismiss();
                            }
                        }
                    }
                    return false;
                }
            });
        }
    }

    private void preMeasurePopupView(int i, int i2) {
        View view = this.mContentView;
        if (view != null) {
            AbstractC21622a aVar = this.mEventInterceptor;
            if (!(aVar != null && aVar.mo839a(this, view, i, i2))) {
                int i3 = 1073741824;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, i == -2 ? 0 : 1073741824);
                if (i2 == -2) {
                    i3 = 0;
                }
                this.mContentView.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i2, i3));
            }
            this.mHelper.m775c(this.mContentView.getMeasuredWidth()).m769d(this.mContentView.getMeasuredHeight());
            this.mContentView.setFocusableInTouchMode(true);
        }
    }

    public BasePopupWindow setPopupFadeEnable(boolean z) {
        this.mHelper.m795a(this.mPopupWindow, z);
        return this;
    }

    public boolean isPopupFadeEnable() {
        return this.mHelper.m752j();
    }

    public BasePopupWindow setPopupAnimationStyle(int i) {
        this.mPopupWindow.setAnimationStyle(i);
        return this;
    }

    public void showPopupWindow() {
        if (checkPerformShow(null)) {
            this.mHelper.m785a(false);
            tryToShowPopup(null, false, false);
        }
    }

    public void showPopupWindow(int i) {
        Activity context = getContext();
        if (context instanceof Activity) {
            showPopupWindow(context.findViewById(i));
        } else {
            Log.e(TAG, "can not get token from context,make sure that context is instance of activity");
        }
    }

    public void showPopupWindow(View view) {
        if (checkPerformShow(view)) {
            if (view != null) {
                this.mHelper.m785a(true);
            }
            tryToShowPopup(view, false, false);
        }
    }

    public void showPopupWindow(int i, int i2) {
        if (checkPerformShow(null)) {
            this.mHelper.m804a(i, i2);
            this.mHelper.m785a(true);
            tryToShowPopup(null, true, false);
        }
    }

    public void update() {
        tryToUpdate(null, false);
    }

    public void update(View view) {
        if (isShowing() && getContentView() != null) {
            tryToUpdate(view, false);
        }
    }

    public void update(int i, int i2) {
        if (isShowing() && getContentView() != null) {
            this.mHelper.m804a(i, i2);
            this.mHelper.m785a(true);
            tryToUpdate(null, true);
        }
    }

    public void update(float f, float f2) {
        if (isShowing() && getContentView() != null) {
            setWidth((int) f).setHeight((int) f2).update();
        }
    }

    public void update(int i, int i2, float f, float f2) {
        if (isShowing() && getContentView() != null) {
            this.mHelper.m804a(i, i2);
            this.mHelper.m785a(true);
            setWidth((int) f).setHeight((int) f2).tryToUpdate(null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:8:0x0032, B:12:0x003b, B:14:0x0043, B:15:0x004d, B:16:0x0057, B:18:0x0060, B:19:0x0066, B:20:0x006f, B:22:0x0079, B:27:0x0085, B:30:0x008e, B:32:0x0096, B:33:0x00ab, B:35:0x00b3, B:36:0x00bc, B:38:0x00c4, B:40:0x00c8, B:41:0x00d4), top: B:45:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab A[Catch: Exception -> 0x00d7, TryCatch #0 {Exception -> 0x00d7, blocks: (B:8:0x0032, B:12:0x003b, B:14:0x0043, B:15:0x004d, B:16:0x0057, B:18:0x0060, B:19:0x0066, B:20:0x006f, B:22:0x0079, B:27:0x0085, B:30:0x008e, B:32:0x0096, B:33:0x00ab, B:35:0x00b3, B:36:0x00bc, B:38:0x00c4, B:40:0x00c8, B:41:0x00d4), top: B:45:0x0032 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void tryToShowPopup(android.view.View r10, boolean r11, boolean r12) {
        /*
            r9 = this;
            java.lang.String r0 = "BasePopupWindow"
            r9.addListener()
            razerdp.basepopup.BasePopupHelper r1 = r9.mHelper
            r1.m808X()
            razerdp.basepopup.BasePopupHelper r1 = r9.mHelper
            r1.m798a(r10, r11)
            razerdp.a.a r2 = r9.mEventInterceptor
            if (r2 == 0) goto L30
            razerdp.basepopup.m r4 = r9.mPopupWindow
            razerdp.basepopup.BasePopupHelper r1 = r9.mHelper
            int r6 = r1.m746m()
            razerdp.basepopup.BasePopupHelper r1 = r9.mHelper
            int r7 = r1.m745n()
            razerdp.basepopup.BasePopupHelper r1 = r9.mHelper
            int r8 = r1.m744o()
            r3 = r9
            r5 = r10
            boolean r1 = r2.mo837a(r3, r4, r5, r6, r7, r8)
            if (r1 == 0) goto L30
            return
        L30:
            r1 = 1
            r2 = 0
            boolean r3 = r9.isShowing()     // Catch: java.lang.Exception -> Ld7
            if (r3 == 0) goto L39
            return
        L39:
            if (r10 == 0) goto L57
            razerdp.basepopup.BasePopupHelper r3 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            boolean r3 = r3.m750k()     // Catch: java.lang.Exception -> Ld7
            if (r3 == 0) goto L4d
            razerdp.basepopup.m r3 = r9.mPopupWindow     // Catch: java.lang.Exception -> Ld7
            int r4 = r9.getPopupGravity()     // Catch: java.lang.Exception -> Ld7
            r3.m628c(r10, r2, r2, r4)     // Catch: java.lang.Exception -> Ld7
            goto L6f
        L4d:
            razerdp.basepopup.m r3 = r9.mPopupWindow     // Catch: java.lang.Exception -> Ld7
            int r4 = r9.getPopupGravity()     // Catch: java.lang.Exception -> Ld7
            r3.m627d(r10, r4, r2, r2)     // Catch: java.lang.Exception -> Ld7
            goto L6f
        L57:
            r9.getContext()     // Catch: java.lang.Exception -> Ld7
            android.app.Activity r3 = r9.getContext()     // Catch: java.lang.Exception -> Ld7
            if (r3 != 0) goto L66
            java.lang.String r3 = "can not get token from context,make sure that context is instance of activity"
            android.util.Log.e(r0, r3)     // Catch: java.lang.Exception -> Ld7
            goto L6f
        L66:
            razerdp.basepopup.m r4 = r9.mPopupWindow     // Catch: java.lang.Exception -> Ld7
            android.view.View r3 = r9.findDecorView(r3)     // Catch: java.lang.Exception -> Ld7
            r4.m627d(r3, r2, r2, r2)     // Catch: java.lang.Exception -> Ld7
        L6f:
            razerdp.basepopup.BasePopupHelper r3 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            razerdp.basepopup.BasePopupHelper r4 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            android.view.animation.Animation r4 = r4.m806a()     // Catch: java.lang.Exception -> Ld7
            if (r4 != 0) goto L84
            razerdp.basepopup.BasePopupHelper r4 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            android.animation.Animator r4 = r4.m784b()     // Catch: java.lang.Exception -> Ld7
            if (r4 == 0) goto L82
            goto L84
        L82:
            r4 = 0
            goto L85
        L84:
            r4 = 1
        L85:
            r3.mo634h(r4)     // Catch: java.lang.Exception -> Ld7
            android.view.View r3 = r9.mDisplayAnimateView     // Catch: java.lang.Exception -> Ld7
            if (r3 == 0) goto Lbc
            if (r12 != 0) goto Lbc
            razerdp.basepopup.BasePopupHelper r3 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            android.view.animation.Animation r3 = r3.m806a()     // Catch: java.lang.Exception -> Ld7
            if (r3 == 0) goto Lab
            razerdp.basepopup.BasePopupHelper r3 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            android.view.animation.Animation r3 = r3.m806a()     // Catch: java.lang.Exception -> Ld7
            r3.cancel()     // Catch: java.lang.Exception -> Ld7
            android.view.View r3 = r9.mDisplayAnimateView     // Catch: java.lang.Exception -> Ld7
            razerdp.basepopup.BasePopupHelper r4 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            android.view.animation.Animation r4 = r4.m806a()     // Catch: java.lang.Exception -> Ld7
            r3.startAnimation(r4)     // Catch: java.lang.Exception -> Ld7
            goto Lbc
        Lab:
            razerdp.basepopup.BasePopupHelper r3 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            android.animation.Animator r3 = r3.m784b()     // Catch: java.lang.Exception -> Ld7
            if (r3 == 0) goto Lbc
            razerdp.basepopup.BasePopupHelper r3 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            android.animation.Animator r3 = r3.m784b()     // Catch: java.lang.Exception -> Ld7
            r3.start()     // Catch: java.lang.Exception -> Ld7
        Lbc:
            razerdp.basepopup.BasePopupHelper r3 = r9.mHelper     // Catch: java.lang.Exception -> Ld7
            boolean r3 = r3.m743p()     // Catch: java.lang.Exception -> Ld7
            if (r3 == 0) goto Ld4
            android.widget.EditText r3 = r9.mAutoShowInputEdittext     // Catch: java.lang.Exception -> Ld7
            if (r3 == 0) goto Ld4
            android.widget.EditText r3 = r9.mAutoShowInputEdittext     // Catch: java.lang.Exception -> Ld7
            r3.requestFocus()     // Catch: java.lang.Exception -> Ld7
            android.widget.EditText r3 = r9.mAutoShowInputEdittext     // Catch: java.lang.Exception -> Ld7
            r4 = 350(0x15e, double:1.73E-321)
            razerdp.util.C21692a.m489a(r3, r4)     // Catch: java.lang.Exception -> Ld7
        Ld4:
            r9.retryCounter = r2     // Catch: java.lang.Exception -> Ld7
            goto Le5
        Ld7:
            r3 = move-exception
            r9.retryToShowPopup(r10, r11, r12)
            java.lang.Object[] r10 = new java.lang.Object[r1]
            r10[r2] = r3
            razerdp.util.log.PopupLog.m434c(r0, r10)
            r3.printStackTrace()
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: razerdp.basepopup.BasePopupWindow.tryToShowPopup(android.view.View, boolean, boolean):void");
    }

    private View findDecorView(Activity activity) {
        View onFindDecorView = onFindDecorView(activity);
        if (onFindDecorView == null) {
            onFindDecorView = C21649d.m671c().f67254a.mo669a(this, activity);
        }
        return onFindDecorView == null ? activity.findViewById(16908290) : onFindDecorView;
    }

    private void tryToUpdate(View view, boolean z) {
        if (isShowing() && getContentView() != null) {
            this.mHelper.m798a(view, z);
            this.mPopupWindow.update();
        }
    }

    private void addListener() {
        addGlobalListener();
        addLinkedLayoutListener();
    }

    private void addGlobalListener() {
        Activity context;
        ViewTreeObserver$OnGlobalLayoutListenerC21633b bVar = this.mGlobalLayoutListenerWrapper;
        if ((bVar == null || !bVar.m732a()) && (context = getContext()) != null) {
            boolean z = false;
            View childAt = ((ViewGroup) context.getWindow().getDecorView()).getChildAt(0);
            if ((context.getWindow().getAttributes().flags & 1024) != 0) {
                z = true;
            }
            this.mGlobalLayoutListenerWrapper = new ViewTreeObserver$OnGlobalLayoutListenerC21633b(childAt, z, new AbstractC21638g() { // from class: razerdp.basepopup.BasePopupWindow.2
                @Override // razerdp.basepopup.BasePopupWindow.AbstractC21638g
                /* renamed from: a */
                public void mo721a(int i, int i2, boolean z2, boolean z3) {
                    BasePopupWindow.this.mHelper.mo641a(i, i2, z2, z3);
                }
            });
            this.mGlobalLayoutListenerWrapper.m731b();
        }
    }

    private void addLinkedLayoutListener() {
        ViewTreeObserver$OnPreDrawListenerC21634c cVar = this.mLinkedViewLayoutChangeListenerWrapper;
        if (cVar == null || !cVar.f67188d) {
            this.mLinkedViewLayoutChangeListenerWrapper = new ViewTreeObserver$OnPreDrawListenerC21634c();
            this.mLinkedViewLayoutChangeListenerWrapper.m728a();
        }
    }

    private void removeGlobalListener() {
        ViewTreeObserver$OnGlobalLayoutListenerC21633b bVar = this.mGlobalLayoutListenerWrapper;
        if (bVar != null) {
            bVar.m730c();
        }
        this.mHelper.m807Y();
    }

    private void removeLinkedLayoutListener() {
        ViewTreeObserver$OnPreDrawListenerC21634c cVar = this.mLinkedViewLayoutChangeListenerWrapper;
        if (cVar != null) {
            cVar.m725b();
        }
    }

    private void retryToShowPopup(final View view, final boolean z, final boolean z2) {
        if (this.retryCounter <= 3) {
            boolean z3 = false;
            PopupLog.m434c("catch an exception on showing popupwindow ...now retrying to show ... retry count  >>  " + this.retryCounter, new Object[0]);
            if (this.mPopupWindow.mo632a()) {
                this.mPopupWindow.m663b();
            }
            Activity context = getContext();
            if (context != null) {
                if (Build.VERSION.SDK_INT < 17) {
                    z3 = !context.isFinishing();
                } else if (!context.isFinishing() && !context.isDestroyed()) {
                    z3 = true;
                }
                if (z3) {
                    context.getWindow().getDecorView().postDelayed(new Runnable() { // from class: razerdp.basepopup.BasePopupWindow.3
                        @Override // java.lang.Runnable
                        public void run() {
                            BasePopupWindow.access$408(BasePopupWindow.this);
                            BasePopupWindow.this.tryToShowPopup(view, z, z2);
                            PopupLog.m434c(BasePopupWindow.TAG, "retry to show >> " + BasePopupWindow.this.retryCounter);
                        }
                    }, 350L);
                }
            }
        }
    }

    public BasePopupWindow setAdjustInputMethod(boolean z) {
        setAdjustInputMethod(z, 16);
        return this;
    }

    public BasePopupWindow setAdjustInputMethod(boolean z, int i) {
        if (z) {
            this.mPopupWindow.setSoftInputMode(i);
            setSoftInputMode(i);
        } else {
            this.mPopupWindow.setSoftInputMode(48);
            setSoftInputMode(48);
        }
        return this;
    }

    public BasePopupWindow setAutoShowInputMethod(EditText editText, boolean z) {
        this.mHelper.m778b(this.mPopupWindow, z);
        this.mAutoShowInputEdittext = editText;
        return this;
    }

    public BasePopupWindow setSoftInputMode(int i) {
        this.mHelper.m758g(i);
        return this;
    }

    public BasePopupWindow setBackPressEnable(boolean z) {
        this.mHelper.m764e(this.mPopupWindow, z);
        return this;
    }

    public View createPopupById(int i) {
        return this.mHelper.m801a(getContext(), i);
    }

    public <T extends View> T findViewById(int i) {
        View view = this.mContentView;
        if (view == null || i == 0) {
            return null;
        }
        return (T) view.findViewById(i);
    }

    public BasePopupWindow setPopupWindowFullScreen(boolean z) {
        this.mHelper.m763e(z);
        return this;
    }

    public BasePopupWindow setBackgroundColor(int i) {
        this.mHelper.m800a(new ColorDrawable(i));
        return this;
    }

    public BasePopupWindow setBackground(int i) {
        if (i == 0) {
            return setBackground((Drawable) null);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            return setBackground(getContext().getDrawable(i));
        }
        return setBackground(getContext().getResources().getDrawable(i));
    }

    public BasePopupWindow setBackground(Drawable drawable) {
        this.mHelper.m800a(drawable);
        return this;
    }

    public BasePopupWindow setBackgroundView(View view) {
        this.mHelper.m773c(view);
        return this;
    }

    public Drawable getPopupBackground() {
        return this.mHelper.m825G();
    }

    public BasePopupWindow setBlurBackgroundEnable(boolean z) {
        return setBlurBackgroundEnable(z, null);
    }

    public BasePopupWindow setBlurBackgroundEnable(boolean z, AbstractC21636e eVar) {
        Activity context = getContext();
        if (context == null) {
            PopupLog.m434c(TAG, "无法配置默认模糊脚本，因为context不是activity");
            return this;
        }
        C21685c cVar = null;
        if (z) {
            cVar = new C21685c();
            cVar.m499b(true).m505a(-1L).m500b(-1L);
            if (eVar != null) {
                eVar.m722a(cVar);
            }
            View findDecorView = findDecorView(context);
            if (!(findDecorView instanceof ViewGroup) || findDecorView.getId() != 16908290) {
                cVar.m504a(findDecorView);
            } else {
                cVar.m504a(((ViewGroup) context.getWindow().getDecorView()).getChildAt(0));
                cVar.m499b(true);
            }
        }
        return setBlurOption(cVar);
    }

    public BasePopupWindow setBlurOption(C21685c cVar) {
        this.mHelper.m786a(cVar);
        return this;
    }

    protected void setViewClickListener(View.OnClickListener onClickListener, View... viewArr) {
        for (View view : viewArr) {
            if (!(view == null || onClickListener == null)) {
                view.setOnClickListener(onClickListener);
            }
        }
    }

    public boolean isShowing() {
        return this.mPopupWindow.isShowing();
    }

    public AbstractC21637f getOnDismissListener() {
        return this.mHelper.m741r();
    }

    public BasePopupWindow setOnDismissListener(AbstractC21637f fVar) {
        this.mHelper.m790a(fVar);
        return this;
    }

    public AbstractC21635d getOnBeforeShowCallback() {
        return this.mHelper.m740s();
    }

    public BasePopupWindow setOnBeforeShowCallback(AbstractC21635d dVar) {
        this.mHelper.m791a(dVar);
        return this;
    }

    public BasePopupWindow setShowAnimation(Animation animation) {
        this.mHelper.m796a(animation);
        return this;
    }

    public Animation getShowAnimation() {
        return this.mHelper.m806a();
    }

    public BasePopupWindow setShowAnimator(Animator animator) {
        this.mHelper.m802a(animator);
        return this;
    }

    public Animator getShowAnimator() {
        return this.mHelper.m784b();
    }

    public BasePopupWindow setDismissAnimation(Animation animation) {
        this.mHelper.m779b(animation);
        return this;
    }

    public Animation getDismissAnimation() {
        return this.mHelper.m776c();
    }

    public BasePopupWindow setDismissAnimator(Animator animator) {
        this.mHelper.m781b(animator);
        return this;
    }

    public Animator getDismissAnimator() {
        return this.mHelper.m770d();
    }

    public Activity getContext() {
        WeakReference<Context> weakReference = this.mContext;
        if (weakReference == null) {
            return null;
        }
        return C21697c.m472a(weakReference.get(), 15);
    }

    public View getContentView() {
        return this.mContentView;
    }

    public View getDisplayAnimateView() {
        return this.mDisplayAnimateView;
    }

    public PopupWindow getPopupWindow() {
        return this.mPopupWindow;
    }

    public int getOffsetX() {
        return this.mHelper.m745n();
    }

    public BasePopupWindow setOffsetX(int i) {
        this.mHelper.m765e(i);
        return this;
    }

    public int getOffsetY() {
        return this.mHelper.m744o();
    }

    public BasePopupWindow setOffsetY(int i) {
        this.mHelper.m761f(i);
        return this;
    }

    public int getPopupGravity() {
        return this.mHelper.m746m();
    }

    public BasePopupWindow setPopupGravity(int i) {
        return setPopupGravity(GravityMode.RELATIVE_TO_ANCHOR, i);
    }

    public BasePopupWindow setPopupGravity(GravityMode gravityMode, int i) {
        this.mHelper.m792a(gravityMode, i);
        return this;
    }

    public boolean isAutoLocatePopup() {
        return this.mHelper.m742q();
    }

    public BasePopupWindow setAutoLocatePopup(boolean z) {
        this.mHelper.m771c(z);
        return this;
    }

    public int getHeight() {
        View view = this.mContentView;
        if (view != null && view.getHeight() > 0) {
            return this.mContentView.getHeight();
        }
        return this.mHelper.m754i();
    }

    public int getWidth() {
        View view = this.mContentView;
        if (view != null && view.getWidth() > 0) {
            return this.mContentView.getWidth();
        }
        return this.mHelper.m756h();
    }

    @Deprecated
    public BasePopupWindow setAllowDismissWhenTouchOutside(boolean z) {
        setOutSideDismiss(z);
        return this;
    }

    public BasePopupWindow setOutSideDismiss(boolean z) {
        this.mHelper.m772c(this.mPopupWindow, z);
        return this;
    }

    @Deprecated
    public BasePopupWindow setAllowInterceptTouchEvent(boolean z) {
        setOutSideTouchable(!z);
        return this;
    }

    public BasePopupWindow setOutSideTouchable(boolean z) {
        this.mHelper.m768d(this.mPopupWindow, z);
        return this;
    }

    public BasePopupWindow setClipChildren(boolean z) {
        this.mHelper.m777b(z);
        return this;
    }

    public BasePopupWindow setClipToScreen(boolean z) {
        this.mHelper.m767d(z);
        return this;
    }

    public boolean isAllowDismissWhenTouchOutside() {
        return this.mHelper.m739t();
    }

    @Deprecated
    public boolean isAllowInterceptTouchEvent() {
        return !this.mHelper.m738u();
    }

    public boolean isOutSideTouchable() {
        return this.mHelper.m738u();
    }

    public BasePopupWindow setAlignBackground(boolean z) {
        this.mHelper.m760f(z);
        return this;
    }

    public BasePopupWindow setAlignBackgroundGravity(int i) {
        this.mHelper.m755h(i);
        return this;
    }

    public BasePopupWindow linkTo(View view) {
        if (view == null) {
            ViewTreeObserver$OnPreDrawListenerC21634c cVar = this.mLinkedViewLayoutChangeListenerWrapper;
            if (cVar != null) {
                cVar.m725b();
                this.mLinkedViewLayoutChangeListenerWrapper = null;
            }
            WeakReference<View> weakReference = this.mLinkedViewRef;
            if (weakReference != null) {
                weakReference.clear();
                this.mLinkedViewRef = null;
                return this;
            }
        }
        this.mLinkedViewRef = new WeakReference<>(view);
        return this;
    }

    public BasePopupWindow setWidth(int i) {
        this.mHelper.m805a(i);
        return this;
    }

    public BasePopupWindow setHeight(int i) {
        this.mHelper.m783b(i);
        return this;
    }

    public BasePopupWindow setMaxWidth(int i) {
        this.mHelper.m753i(i);
        return this;
    }

    public BasePopupWindow setMaxHeight(int i) {
        this.mHelper.m751j(i);
        return this;
    }

    public BasePopupWindow setMinWidth(int i) {
        this.mHelper.m749k(i);
        return this;
    }

    public BasePopupWindow setMinHeight(int i) {
        this.mHelper.m747l(i);
        return this;
    }

    public BasePopupWindow setKeepSize(boolean z) {
        this.mHelper.m757g(z);
        return this;
    }

    public BasePopupWindow attachLifeCycle(Object obj) {
        return C21649d.m671c().f67254a.mo668a(this, obj);
    }

    public BasePopupWindow removeLifeCycle(Object obj) {
        return C21649d.m671c().f67254a.mo667b(this, obj);
    }

    public <P extends BasePopupWindow> BasePopupWindow setEventInterceptor(AbstractC21622a<P> aVar) {
        this.mEventInterceptor = aVar;
        this.mHelper.m794a(aVar);
        return this;
    }

    public void dismiss() {
        dismiss(true);
    }

    public void dismiss(boolean z) {
        if (z) {
            try {
                try {
                    if (this.mAutoShowInputEdittext != null && this.mHelper.m743p()) {
                        C21692a.close(this.mAutoShowInputEdittext);
                    }
                } catch (Exception e) {
                    PopupLog.m434c(TAG, e);
                    e.printStackTrace();
                }
            } finally {
                this.mPopupWindow.dismiss();
            }
        } else {
            dismissWithOutAnimate();
        }
        removeListener();
    }

    void removeListener() {
        removeGlobalListener();
        removeLinkedLayoutListener();
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onBeforeDismiss() {
        return checkPerformDismiss();
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean callDismissAtOnce() {
        long j;
        if (this.mHelper.m776c() == null || this.mDisplayAnimateView == null) {
            if (this.mHelper.m770d() != null && !this.isExitAnimatePlaying) {
                j = this.mHelper.m770d().getDuration();
                this.mHelper.m770d().start();
                callDismissAnimationStart();
                this.isExitAnimatePlaying = true;
            }
            j = -1;
        } else {
            if (!this.isExitAnimatePlaying) {
                j = this.mHelper.m776c().getDuration();
                this.mHelper.m776c().cancel();
                this.mDisplayAnimateView.startAnimation(this.mHelper.m776c());
                callDismissAnimationStart();
                this.isExitAnimatePlaying = true;
            }
            j = -1;
        }
        this.mContentView.postDelayed(new Runnable() { // from class: razerdp.basepopup.BasePopupWindow.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupWindow.this.isExitAnimatePlaying = false;
                BasePopupWindow.this.mPopupWindow.m663b();
            }
        }, Math.max(this.mHelper.m826F(), j));
        this.mHelper.mo633i(j > -1);
        return j <= 0;
    }

    private void callDismissAnimationStart() {
        if (getOnDismissListener() != null) {
            getOnDismissListener().onDismissAnimationStart();
        }
    }

    public void dismissWithOutAnimate() {
        if (checkPerformDismiss()) {
            if (!(this.mHelper.m776c() == null || this.mDisplayAnimateView == null)) {
                this.mHelper.m776c().cancel();
            }
            if (this.mHelper.m770d() != null) {
                this.mHelper.m770d().cancel();
            }
            if (this.mAutoShowInputEdittext != null && this.mHelper.m743p()) {
                C21692a.close(this.mAutoShowInputEdittext);
            }
            this.mPopupWindow.m663b();
            this.mHelper.mo633i(false);
            removeListener();
        }
    }

    void forceDismiss() {
        if (!(this.mHelper.m776c() == null || this.mDisplayAnimateView == null)) {
            this.mHelper.m776c().cancel();
        }
        if (this.mHelper.m770d() != null) {
            this.mHelper.m770d().cancel();
        }
        if (this.mAutoShowInputEdittext != null && this.mHelper.m743p()) {
            C21692a.close(this.mAutoShowInputEdittext);
        }
        this.mPopupWindow.m663b();
        this.mHelper.mo633i(false);
        removeListener();
    }

    private boolean checkPerformDismiss() {
        return (this.mHelper.m741r() != null ? this.mHelper.m741r().onBeforeDismiss() : true) && !this.isExitAnimatePlaying;
    }

    private boolean checkPerformShow(View view) {
        boolean z = true;
        if (this.mHelper.m740s() == null) {
            return true;
        }
        AbstractC21635d s = this.mHelper.m740s();
        View view2 = this.mContentView;
        if (this.mHelper.m806a() == null && this.mHelper.m784b() == null) {
            z = false;
        }
        return s.m723a(view2, view, z);
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onBackPressed() {
        if (!this.mHelper.m831A()) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onOutSideTouch() {
        if (!this.mHelper.m739t()) {
            return !this.mHelper.m738u();
        }
        dismiss();
        return true;
    }

    protected Animation getTranslateVerticalAnimation(int i, int i2, int i3) {
        return C21698d.m466a(i, i2, i3);
    }

    protected Animation getTranslateVerticalAnimation(float f, float f2, int i) {
        return C21698d.m467a(f, f2, i);
    }

    protected Animation getScaleAnimation(float f, float f2, float f3, float f4, int i, float f5, int i2, float f6) {
        return C21698d.m468a(f, f2, f3, f4, i, f5, i2, f6);
    }

    protected Animation getDefaultScaleAnimation() {
        return getDefaultScaleAnimation(true);
    }

    protected Animation getDefaultScaleAnimation(boolean z) {
        return C21698d.m464a(z);
    }

    protected Animation getDefaultAlphaAnimation() {
        return getDefaultAlphaAnimation(true);
    }

    protected Animation getDefaultAlphaAnimation(boolean z) {
        return C21698d.m463b(z);
    }

    protected AnimatorSet getDefaultSlideFromBottomAnimationSet() {
        return C21698d.m465a(this.mDisplayAnimateView);
    }

    public int getScreenHeight() {
        return C21696b.m484c(getContext());
    }

    public int getScreenWidth() {
        return C21696b.m483d(getContext());
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        if (this.mHelper.m741r() != null) {
            this.mHelper.m741r().onDismiss();
        }
        this.isExitAnimatePlaying = false;
    }

    protected float dipToPx(float f) {
        return getContext() == null ? f : (f * getContext().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static void setDebugMode(boolean z) {
        DEBUG = z;
        PopupLog.m441a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: razerdp.basepopup.BasePopupWindow$b */
    /* loaded from: classes.dex */
    public static class ViewTreeObserver$OnGlobalLayoutListenerC21633b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: d */
        private WeakReference<View> f67181d;

        /* renamed from: e */
        private AbstractC21638g f67182e;

        /* renamed from: g */
        private boolean f67184g;

        /* renamed from: a */
        int f67178a = -1;

        /* renamed from: b */
        Rect f67179b = new Rect();

        /* renamed from: c */
        boolean f67180c = false;

        /* renamed from: f */
        private volatile boolean f67183f = false;

        ViewTreeObserver$OnGlobalLayoutListenerC21633b(View view, boolean z, AbstractC21638g gVar) {
            this.f67181d = new WeakReference<>(view);
            this.f67184g = z;
            this.f67182e = gVar;
        }

        /* renamed from: a */
        boolean m732a() {
            return this.f67183f;
        }

        /* renamed from: b */
        void m731b() {
            if (m729d() != null && !this.f67183f) {
                m729d().getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.f67183f = true;
            }
        }

        /* renamed from: c */
        void m730c() {
            if (m729d() != null && this.f67183f) {
                m729d().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                this.f67183f = false;
            }
        }

        /* renamed from: d */
        View m729d() {
            WeakReference<View> weakReference = this.f67181d;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View d = m729d();
            if (d != null) {
                this.f67179b.setEmpty();
                d.getWindowVisibleDisplayFrame(this.f67179b);
                boolean z = false;
                if (!this.f67184g) {
                    this.f67179b.offset(0, -C21696b.m481f(d.getContext()));
                }
                int height = this.f67179b.height();
                int height2 = d.getHeight();
                int i = height2 - height;
                if (i > height2 * 0.25f) {
                    z = true;
                }
                int i2 = z ? this.f67179b.bottom : -1;
                if (z != this.f67180c || this.f67178a != i) {
                    AbstractC21638g gVar = this.f67182e;
                    if (gVar != null) {
                        gVar.mo721a(i2, i, z, this.f67184g);
                    }
                    this.f67180c = z;
                    this.f67178a = i;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: razerdp.basepopup.BasePopupWindow$c */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC21634c implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        Rect f67185a;

        /* renamed from: b */
        Rect f67186b;

        /* renamed from: d */
        private boolean f67188d;

        /* renamed from: e */
        private float f67189e;

        /* renamed from: f */
        private float f67190f;

        /* renamed from: g */
        private int f67191g;

        /* renamed from: h */
        private int f67192h;

        /* renamed from: i */
        private int f67193i;

        /* renamed from: j */
        private boolean f67194j;

        /* renamed from: k */
        private boolean f67195k;

        private ViewTreeObserver$OnPreDrawListenerC21634c() {
            this.f67185a = new Rect();
            this.f67186b = new Rect();
        }

        /* renamed from: a */
        void m728a() {
            if (BasePopupWindow.this.mLinkedViewRef != null && BasePopupWindow.this.mLinkedViewRef.get() != null && !this.f67188d) {
                View view = (View) BasePopupWindow.this.mLinkedViewRef.get();
                view.getGlobalVisibleRect(this.f67185a);
                m724c();
                view.getViewTreeObserver().addOnPreDrawListener(this);
                this.f67188d = true;
            }
        }

        /* renamed from: b */
        void m725b() {
            if (BasePopupWindow.this.mLinkedViewRef != null && BasePopupWindow.this.mLinkedViewRef.get() != null && this.f67188d) {
                ((View) BasePopupWindow.this.mLinkedViewRef.get()).getViewTreeObserver().removeOnPreDrawListener(this);
                this.f67188d = false;
            }
        }

        /* renamed from: c */
        void m724c() {
            if (BasePopupWindow.this.mLinkedViewRef != null && BasePopupWindow.this.mLinkedViewRef.get() != null) {
                View view = (View) BasePopupWindow.this.mLinkedViewRef.get();
                float x = view.getX();
                float y = view.getY();
                int width = view.getWidth();
                int height = view.getHeight();
                int visibility = view.getVisibility();
                boolean isShown = view.isShown();
                this.f67195k = !(x == this.f67189e && y == this.f67190f && width == this.f67191g && height == this.f67192h && visibility == this.f67193i) && this.f67188d;
                if (!this.f67195k) {
                    view.getGlobalVisibleRect(this.f67186b);
                    if (!this.f67186b.equals(this.f67185a)) {
                        this.f67185a.set(this.f67186b);
                        if (!m727a(view, this.f67194j, isShown)) {
                            this.f67195k = true;
                        }
                    }
                }
                this.f67189e = x;
                this.f67190f = y;
                this.f67191g = width;
                this.f67192h = height;
                this.f67193i = visibility;
                this.f67194j = isShown;
            }
        }

        /* renamed from: a */
        private boolean m727a(View view, boolean z, boolean z2) {
            if (!z || z2) {
                if (!z && z2 && !BasePopupWindow.this.isShowing()) {
                    BasePopupWindow.this.tryToShowPopup(view, false, true);
                    return true;
                }
            } else if (BasePopupWindow.this.isShowing()) {
                BasePopupWindow.this.dismiss(false);
                return true;
            }
            return false;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!(BasePopupWindow.this.mLinkedViewRef == null || BasePopupWindow.this.mLinkedViewRef.get() == null)) {
                m724c();
                if (this.f67195k) {
                    BasePopupWindow basePopupWindow = BasePopupWindow.this;
                    basePopupWindow.update((View) basePopupWindow.mLinkedViewRef.get());
                }
            }
            return true;
        }
    }

    /* renamed from: razerdp.basepopup.BasePopupWindow$a */
    /* loaded from: classes.dex */
    private class C21632a {

        /* renamed from: a */
        int f67175a;

        /* renamed from: b */
        int f67176b;

        private C21632a() {
        }
    }
}
