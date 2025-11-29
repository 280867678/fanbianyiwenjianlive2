package razerdp.basepopup;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import razerdp.library.C21686R;
import razerdp.util.C21697c;

/* loaded from: classes.dex */
class PopupBackgroundView extends View {

    /* renamed from: a */
    BasePopupHelper f67196a;

    private PopupBackgroundView(Context context) {
        this(context, null);
    }

    private PopupBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private PopupBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: a */
    public static PopupBackgroundView m719a(Context context, BasePopupHelper basePopupHelper) {
        PopupBackgroundView popupBackgroundView = new PopupBackgroundView(context);
        popupBackgroundView.m717b(context, basePopupHelper);
        return popupBackgroundView;
    }

    /* renamed from: b */
    private void m717b(Context context, BasePopupHelper basePopupHelper) {
        Animation loadAnimation;
        if (C21697c.m471a(basePopupHelper.m825G())) {
            setVisibility(8);
            return;
        }
        this.f67196a = basePopupHelper;
        setVisibility(0);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(basePopupHelper.m825G());
        } else {
            setBackgroundDrawable(basePopupHelper.m825G());
        }
        if (basePopupHelper.m752j() && (loadAnimation = AnimationUtils.loadAnimation(getContext(), C21686R.C21687anim.basepopup_fade_in)) != null) {
            loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), basePopupHelper.m827E() - 200));
            loadAnimation.setFillAfter(true);
            startAnimation(loadAnimation);
        }
    }

    /* renamed from: a */
    public void m720a() {
        this.f67196a = null;
    }

    /* renamed from: b */
    public void m718b() {
        Animation loadAnimation;
        BasePopupHelper basePopupHelper = this.f67196a;
        if (basePopupHelper != null && basePopupHelper.m752j() && (loadAnimation = AnimationUtils.loadAnimation(getContext(), C21686R.C21687anim.basepopup_fade_out)) != null) {
            loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), this.f67196a.m826F() - 200));
            loadAnimation.setFillAfter(true);
            startAnimation(loadAnimation);
        }
    }

    /* renamed from: c */
    public void m716c() {
        if (this.f67196a == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(this.f67196a.m825G());
        } else {
            setBackgroundDrawable(this.f67196a.m825G());
        }
    }
}
