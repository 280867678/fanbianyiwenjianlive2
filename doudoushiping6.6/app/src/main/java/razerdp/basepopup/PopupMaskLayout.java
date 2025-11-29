package razerdp.basepopup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import razerdp.blur.BlurImageView;
import razerdp.library.C21686R;
import razerdp.util.C21697c;
import razerdp.util.log.PopupLog;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PopupMaskLayout extends FrameLayout {

    /* renamed from: a */
    private BlurImageView f67227a;

    /* renamed from: b */
    private C21645a f67228b;

    private PopupMaskLayout(Context context) {
        this(context, null);
    }

    private PopupMaskLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private PopupMaskLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: a */
    public static PopupMaskLayout m689a(Context context, BasePopupHelper basePopupHelper) {
        PopupMaskLayout popupMaskLayout = new PopupMaskLayout(context);
        popupMaskLayout.m686b(context, basePopupHelper);
        return popupMaskLayout;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean dispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        PopupLog.m446a((Object) ("dispatch  >> " + dispatchKeyEvent));
        return dispatchKeyEvent;
    }

    /* renamed from: b */
    private void m686b(Context context, BasePopupHelper basePopupHelper) {
        setLayoutAnimation(null);
        if (basePopupHelper == null) {
            setBackgroundColor(0);
            return;
        }
        if (basePopupHelper.m822J()) {
            this.f67227a = new BlurImageView(context);
            this.f67227a.m538a(basePopupHelper.m828D());
            addViewInLayout(this.f67227a, -1, generateDefaultLayoutParams());
        }
        if (basePopupHelper.m815Q() != null) {
            this.f67228b = new C21645a(basePopupHelper.m815Q(), basePopupHelper);
        } else if (!C21697c.m471a(basePopupHelper.m825G())) {
            this.f67228b = new C21645a(PopupBackgroundView.m719a(context, basePopupHelper), basePopupHelper);
        }
        C21645a aVar = this.f67228b;
        if (aVar != null) {
            aVar.m685a();
        }
        basePopupHelper.m788a(new AbstractC21665k() { // from class: razerdp.basepopup.PopupMaskLayout.1
            @Override // razerdp.basepopup.AbstractC21665k
            /* renamed from: Z */
            public boolean mo635Z() {
                return false;
            }

            @Override // razerdp.basepopup.AbstractC21665k
            /* renamed from: h */
            public void mo634h(boolean z) {
            }

            @Override // razerdp.basepopup.AbstractC21665k
            /* renamed from: i */
            public void mo633i(boolean z) {
                PopupMaskLayout.this.m687b(z ? -2L : 0L);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r4 != 8388613) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m691a(int r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            int r0 = r6.getLeft()
            int r1 = r6.getTop()
            int r2 = r6.getRight()
            int r3 = r6.getBottom()
            r4 = r7 & 7
            r5 = 3
            if (r4 == r5) goto L25
            r5 = 5
            if (r4 == r5) goto L23
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r4 == r5) goto L25
            r8 = 8388613(0x800005, float:1.175495E-38)
            if (r4 == r8) goto L23
            goto L26
        L23:
            r2 = r10
            goto L26
        L25:
            r0 = r8
        L26:
            r7 = r7 & 112(0x70, float:1.57E-43)
            r8 = 48
            if (r7 == r8) goto L33
            r8 = 80
            if (r7 == r8) goto L31
            goto L34
        L31:
            r3 = r11
            goto L34
        L33:
            r1 = r9
        L34:
            razerdp.basepopup.PopupMaskLayout$a r7 = r6.f67228b
            if (r7 == 0) goto L3b
            r7.m684a(r0, r1, r2, r3)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: razerdp.basepopup.PopupMaskLayout.m691a(int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    /* renamed from: a */
    public void m692a() {
        BlurImageView blurImageView = this.f67227a;
        if (blurImageView != null) {
            blurImageView.m545a();
        }
        C21645a aVar = this.f67228b;
        if (aVar != null) {
            aVar.m683b();
        }
    }

    /* renamed from: a */
    public void m690a(long j) {
        BlurImageView blurImageView = this.f67227a;
        if (blurImageView != null) {
            blurImageView.m544a(j);
        }
    }

    /* renamed from: b */
    public void m687b(long j) {
        BlurImageView blurImageView = this.f67227a;
        if (blurImageView != null) {
            blurImageView.m535b(j);
        }
        C21645a aVar = this.f67228b;
        if (aVar != null) {
            aVar.m682c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
        C21645a aVar = this.f67228b;
        if (aVar != null) {
            aVar.m681d();
            this.f67228b = null;
        }
        BlurImageView blurImageView = this.f67227a;
        if (blurImageView != null) {
            blurImageView.m536b();
            this.f67227a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: razerdp.basepopup.PopupMaskLayout$a */
    /* loaded from: classes.dex */
    public final class C21645a {

        /* renamed from: a */
        View f67230a;

        /* renamed from: b */
        BasePopupHelper f67231b;

        C21645a(View view, BasePopupHelper basePopupHelper) {
            Animation loadAnimation;
            this.f67230a = view;
            this.f67231b = basePopupHelper;
            if (!(this.f67230a instanceof PopupBackgroundView) && this.f67231b.m752j() && (loadAnimation = AnimationUtils.loadAnimation(PopupMaskLayout.this.getContext(), C21686R.C21687anim.basepopup_fade_in)) != null) {
                loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), this.f67231b.m827E() - 200));
                loadAnimation.setFillAfter(true);
                this.f67230a.startAnimation(loadAnimation);
            }
        }

        /* renamed from: a */
        void m685a() {
            View view = this.f67230a;
            if (view != null) {
                PopupMaskLayout popupMaskLayout = PopupMaskLayout.this;
                popupMaskLayout.addViewInLayout(view, -1, popupMaskLayout.generateDefaultLayoutParams());
            }
        }

        /* renamed from: a */
        void m684a(int i, int i2, int i3, int i4) {
            View view = this.f67230a;
            if (view != null) {
                view.layout(i, i2, i3, i4);
            }
        }

        /* renamed from: b */
        void m683b() {
            View view = this.f67230a;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).m716c();
            }
        }

        /* renamed from: c */
        void m682c() {
            BasePopupHelper basePopupHelper;
            Animation loadAnimation;
            View view = this.f67230a;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).m718b();
            } else if (view != null && (basePopupHelper = this.f67231b) != null && basePopupHelper.m752j() && (loadAnimation = AnimationUtils.loadAnimation(PopupMaskLayout.this.getContext(), C21686R.C21687anim.basepopup_fade_out)) != null) {
                loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), this.f67231b.m826F() - 200));
                loadAnimation.setFillAfter(true);
                this.f67230a.startAnimation(loadAnimation);
            }
        }

        /* renamed from: d */
        void m681d() {
            View view = this.f67230a;
            if (view instanceof PopupBackgroundView) {
                ((PopupBackgroundView) view).m720a();
                this.f67230a = null;
                return;
            }
            this.f67230a = null;
        }
    }
}
