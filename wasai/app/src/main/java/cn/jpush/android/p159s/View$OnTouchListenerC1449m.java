package cn.jpush.android.p159s;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p160t.C1467b;

/* renamed from: cn.jpush.android.s.m */
/* loaded from: classes.dex */
public class View$OnTouchListenerC1449m implements View.OnTouchListener {

    /* renamed from: a */
    private int f7037a;

    /* renamed from: b */
    private int f7038b;

    /* renamed from: c */
    private int f7039c;

    /* renamed from: e */
    private View f7041e;

    /* renamed from: f */
    private AbstractC1455a f7042f;

    /* renamed from: i */
    private float f7045i;

    /* renamed from: j */
    private float f7046j;

    /* renamed from: k */
    private boolean f7047k;

    /* renamed from: l */
    private int f7048l;

    /* renamed from: m */
    private Object f7049m;

    /* renamed from: n */
    private VelocityTracker f7050n;

    /* renamed from: o */
    private float f7051o;

    /* renamed from: p */
    private float f7052p;

    /* renamed from: q */
    private boolean f7053q;

    /* renamed from: r */
    private boolean f7054r;

    /* renamed from: g */
    private int f7043g = 1;

    /* renamed from: h */
    private int f7044h = 1;

    /* renamed from: d */
    private long f7040d = 1000;

    /* renamed from: cn.jpush.android.s.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC1455a {
        /* renamed from: a */
        void mo17857a(View view, Object obj);

        /* renamed from: a */
        boolean mo17856a(Object obj);
    }

    public View$OnTouchListenerC1449m(C1467b bVar, Object obj, AbstractC1455a aVar) {
        boolean z = false;
        this.f7053q = false;
        this.f7054r = true;
        View c = bVar.m17852c();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(c.getContext());
        this.f7037a = viewConfiguration.getScaledTouchSlop();
        this.f7038b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.f7039c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f7041e = c;
        this.f7049m = obj;
        this.f7042f = aVar;
        this.f7053q = false;
        this.f7054r = bVar.m17850d().m17976c() == 80 ? true : z;
        StringBuilder sb = new StringBuilder();
        sb.append("[InAppSwipeDismissTouchListener] in-app show at top: ");
        sb.append(!this.f7054r);
        sb.append(", dismiss top_bottom: ");
        sb.append(!this.f7053q);
        Logger.m18398d("InAppSwipeDismissTouchListener", sb.toString());
    }

    /* renamed from: a */
    private void m17916a(float f, float f2, AnimatorListenerAdapter animatorListenerAdapter) {
        try {
            final float a = this.f7053q ? m17918a() : m17913b();
            final float f3 = f - a;
            final float alpha = this.f7041e.getAlpha();
            final float f4 = f2 - alpha;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            if (ofFloat != null) {
                ofFloat.setDuration(this.f7040d);
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn.jpush.android.s.m.3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float animatedFraction = a + (valueAnimator.getAnimatedFraction() * f3);
                        float animatedFraction2 = alpha + (valueAnimator.getAnimatedFraction() * f4);
                        if (View$OnTouchListenerC1449m.this.f7053q) {
                            View$OnTouchListenerC1449m.this.m17917a(animatedFraction);
                        } else {
                            View$OnTouchListenerC1449m.this.m17912b(animatedFraction);
                        }
                        View$OnTouchListenerC1449m.this.m17908c(animatedFraction2);
                    }
                });
                if (animatorListenerAdapter != null) {
                    ofFloat.addListener(animatorListenerAdapter);
                }
                ofFloat.start();
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppSwipeDismissTouchListener", "[animateTo] failed" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m17906d() {
        try {
            if (this.f7041e != null) {
                final ViewGroup.LayoutParams layoutParams = this.f7041e.getLayoutParams();
                final int height = this.f7041e.getHeight();
                final int width = this.f7041e.getWidth();
                int[] iArr = new int[2];
                iArr[0] = this.f7053q ? height : width;
                iArr[1] = 1;
                ValueAnimator duration = ValueAnimator.ofInt(iArr).setDuration(this.f7040d);
                duration.addListener(new AnimatorListenerAdapter() { // from class: cn.jpush.android.s.m.4
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        Logger.m18398d("InAppSwipeDismissTouchListener", "[onAnimationEnd] ...");
                        if (View$OnTouchListenerC1449m.this.f7042f != null) {
                            View$OnTouchListenerC1449m.this.f7042f.mo17857a(View$OnTouchListenerC1449m.this.f7041e, View$OnTouchListenerC1449m.this.f7049m);
                        }
                        View$OnTouchListenerC1449m.this.f7041e.setAlpha(1.0f);
                        if (View$OnTouchListenerC1449m.this.f7053q) {
                            View$OnTouchListenerC1449m.this.f7041e.setTranslationX(0.0f);
                            layoutParams.height = height;
                        } else {
                            View$OnTouchListenerC1449m.this.f7041e.setTranslationY(0.0f);
                            layoutParams.width = width;
                        }
                        View$OnTouchListenerC1449m.this.f7041e.setLayoutParams(layoutParams);
                    }
                });
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn.jpush.android.s.m.5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        if (View$OnTouchListenerC1449m.this.f7053q) {
                            layoutParams.height = intValue;
                        } else {
                            layoutParams.width = intValue;
                        }
                        View$OnTouchListenerC1449m.this.f7041e.setLayoutParams(layoutParams);
                    }
                });
                duration.start();
            }
        } catch (Throwable th) {
            Logger.m18388w("InAppSwipeDismissTouchListener", "[performDismiss] failed." + th.getMessage());
        }
    }

    /* renamed from: a */
    protected float m17918a() {
        return this.f7041e.getTranslationX();
    }

    /* renamed from: a */
    protected void m17917a(float f) {
        this.f7041e.setTranslationX(f);
    }

    /* renamed from: a */
    protected void m17914a(boolean z) {
        int i = z ? -this.f7044h : this.f7044h;
        Logger.m18398d("InAppSwipeDismissTouchListener", "[startDismissAnimationY] dismissTop: " + z);
        m17916a((float) i, 0.0f, new AnimatorListenerAdapter() { // from class: cn.jpush.android.s.m.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                View$OnTouchListenerC1449m.this.m17906d();
            }
        });
    }

    /* renamed from: b */
    protected float m17913b() {
        return this.f7041e.getTranslationY();
    }

    /* renamed from: b */
    protected void m17912b(float f) {
        this.f7041e.setTranslationY(f);
    }

    /* renamed from: b */
    protected void m17910b(boolean z) {
        m17916a(z ? this.f7043g : -this.f7043g, 0.0f, new AnimatorListenerAdapter() { // from class: cn.jpush.android.s.m.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                View$OnTouchListenerC1449m.this.m17906d();
            }
        });
    }

    /* renamed from: c */
    protected void m17909c() {
        m17916a(0.0f, 1.0f, null);
    }

    /* renamed from: c */
    protected void m17908c(float f) {
        this.f7041e.setAlpha(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x020b A[Catch: Throwable -> 0x0259, TryCatch #0 {Throwable -> 0x0259, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0010, B:8:0x0019, B:10:0x0022, B:11:0x002a, B:12:0x0030, B:14:0x0035, B:17:0x003b, B:18:0x004a, B:19:0x004e, B:22:0x0054, B:24:0x006d, B:26:0x0078, B:28:0x0085, B:30:0x008b, B:31:0x008e, B:32:0x0091, B:33:0x00b0, B:34:0x00b4, B:36:0x00bf, B:40:0x00d0, B:43:0x00d6, B:45:0x00da, B:48:0x00e6, B:50:0x00ea, B:51:0x00ed, B:52:0x00f0, B:53:0x0110, B:55:0x0114, B:57:0x011a, B:58:0x0138, B:59:0x013c, B:61:0x015c, B:64:0x0162, B:66:0x019b, B:68:0x01a7, B:76:0x01b5, B:78:0x01bc, B:82:0x01c7, B:95:0x01de, B:100:0x01ed, B:102:0x01f9, B:111:0x020b, B:113:0x020f, B:114:0x0213, B:115:0x0217, B:117:0x021b, B:118:0x021e, B:120:0x0222, B:121:0x0227, B:122:0x0233, B:124:0x0243, B:126:0x024d), top: B:131:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0217 A[Catch: Throwable -> 0x0259, TryCatch #0 {Throwable -> 0x0259, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0010, B:8:0x0019, B:10:0x0022, B:11:0x002a, B:12:0x0030, B:14:0x0035, B:17:0x003b, B:18:0x004a, B:19:0x004e, B:22:0x0054, B:24:0x006d, B:26:0x0078, B:28:0x0085, B:30:0x008b, B:31:0x008e, B:32:0x0091, B:33:0x00b0, B:34:0x00b4, B:36:0x00bf, B:40:0x00d0, B:43:0x00d6, B:45:0x00da, B:48:0x00e6, B:50:0x00ea, B:51:0x00ed, B:52:0x00f0, B:53:0x0110, B:55:0x0114, B:57:0x011a, B:58:0x0138, B:59:0x013c, B:61:0x015c, B:64:0x0162, B:66:0x019b, B:68:0x01a7, B:76:0x01b5, B:78:0x01bc, B:82:0x01c7, B:95:0x01de, B:100:0x01ed, B:102:0x01f9, B:111:0x020b, B:113:0x020f, B:114:0x0213, B:115:0x0217, B:117:0x021b, B:118:0x021e, B:120:0x0222, B:121:0x0227, B:122:0x0233, B:124:0x0243, B:126:0x024d), top: B:131:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0222 A[Catch: Throwable -> 0x0259, TryCatch #0 {Throwable -> 0x0259, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0010, B:8:0x0019, B:10:0x0022, B:11:0x002a, B:12:0x0030, B:14:0x0035, B:17:0x003b, B:18:0x004a, B:19:0x004e, B:22:0x0054, B:24:0x006d, B:26:0x0078, B:28:0x0085, B:30:0x008b, B:31:0x008e, B:32:0x0091, B:33:0x00b0, B:34:0x00b4, B:36:0x00bf, B:40:0x00d0, B:43:0x00d6, B:45:0x00da, B:48:0x00e6, B:50:0x00ea, B:51:0x00ed, B:52:0x00f0, B:53:0x0110, B:55:0x0114, B:57:0x011a, B:58:0x0138, B:59:0x013c, B:61:0x015c, B:64:0x0162, B:66:0x019b, B:68:0x01a7, B:76:0x01b5, B:78:0x01bc, B:82:0x01c7, B:95:0x01de, B:100:0x01ed, B:102:0x01f9, B:111:0x020b, B:113:0x020f, B:114:0x0213, B:115:0x0217, B:117:0x021b, B:118:0x021e, B:120:0x0222, B:121:0x0227, B:122:0x0233, B:124:0x0243, B:126:0x024d), top: B:131:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0114 A[Catch: Throwable -> 0x0259, TryCatch #0 {Throwable -> 0x0259, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x0010, B:8:0x0019, B:10:0x0022, B:11:0x002a, B:12:0x0030, B:14:0x0035, B:17:0x003b, B:18:0x004a, B:19:0x004e, B:22:0x0054, B:24:0x006d, B:26:0x0078, B:28:0x0085, B:30:0x008b, B:31:0x008e, B:32:0x0091, B:33:0x00b0, B:34:0x00b4, B:36:0x00bf, B:40:0x00d0, B:43:0x00d6, B:45:0x00da, B:48:0x00e6, B:50:0x00ea, B:51:0x00ed, B:52:0x00f0, B:53:0x0110, B:55:0x0114, B:57:0x011a, B:58:0x0138, B:59:0x013c, B:61:0x015c, B:64:0x0162, B:66:0x019b, B:68:0x01a7, B:76:0x01b5, B:78:0x01bc, B:82:0x01c7, B:95:0x01de, B:100:0x01ed, B:102:0x01f9, B:111:0x020b, B:113:0x020f, B:114:0x0213, B:115:0x0217, B:117:0x021b, B:118:0x021e, B:120:0x0222, B:121:0x0227, B:122:0x0233, B:124:0x0243, B:126:0x024d), top: B:131:0x0001 }] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jpush.android.p159s.View$OnTouchListenerC1449m.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
