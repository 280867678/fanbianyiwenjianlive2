package razerdp.p605b;

import android.animation.Animator;
import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import java.util.HashMap;
import java.util.Map;
import razerdp.basepopup.BasePopupWindow;
import razerdp.basepopup.C21668n;
import razerdp.basepopup.C21670o;

/* renamed from: razerdp.b.b */
/* loaded from: classes.dex */
public class C21625b extends BasePopupWindow {

    /* renamed from: a */
    private C21670o f67117a;

    /* renamed from: b */
    private C21668n.AbstractC21669a f67118b;

    private C21625b(Context context) {
        super(context);
    }

    private C21625b(Context context, boolean z) {
        super(context, z);
    }

    private C21625b(Context context, int i, int i2) {
        super(context, i, i2);
    }

    private C21625b(Context context, int i, int i2, boolean z) {
        super(context, i, i2, z);
    }

    public C21625b(Context context, C21670o oVar, C21668n.AbstractC21669a aVar, int i, int i2) {
        super(context, i, i2, true);
        this.f67117a = oVar;
        this.f67118b = aVar;
        if (this.f67117a != null) {
            delayInit();
            m833a(this.f67117a);
            return;
        }
        throw new NullPointerException("QuickPopupConfig must be not null!");
    }

    /* renamed from: a */
    protected <C extends C21670o> void m833a(C c) {
        boolean z = false;
        if (c.m583f() != null) {
            setBlurOption(c.m583f());
        } else {
            setBlurBackgroundEnable((c.f67286A & 2048) != 0, c.m571j());
        }
        setPopupFadeEnable((c.f67286A & 64) != 0);
        m832b();
        setOffsetX(c.m580g());
        setOffsetY(c.m577h());
        setClipChildren((c.f67286A & 16) != 0);
        setClipToScreen((c.f67286A & 32) != 0);
        setOutSideDismiss((c.f67286A & 1) != 0);
        setOutSideTouchable((c.f67286A & 2) != 0);
        setPopupGravity(c.m563n());
        setAlignBackground((c.f67286A & 1024) != 0);
        setAlignBackgroundGravity(c.m568k());
        setAutoLocatePopup((c.f67286A & 128) != 0);
        setPopupWindowFullScreen((c.f67286A & 8) != 0);
        setOnDismissListener(c.m566l());
        setBackground(c.m564m());
        linkTo(c.m561p());
        setMinWidth(c.m560q());
        setMaxWidth(c.m559r());
        setMinHeight(c.m558s());
        setMaxHeight(c.m557t());
        if ((c.f67286A & 2048) != 0) {
            z = true;
        }
        setKeepSize(z);
        C21668n.AbstractC21669a aVar = this.f67118b;
        if (aVar != null) {
            aVar.m611a(this, c);
        }
    }

    /* renamed from: b */
    private void m832b() {
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> i = this.f67117a.m574i();
        if (!(i == null || i.isEmpty())) {
            for (Map.Entry<Integer, Pair<View.OnClickListener, Boolean>> entry : i.entrySet()) {
                int intValue = entry.getKey().intValue();
                final Pair<View.OnClickListener, Boolean> value = entry.getValue();
                View findViewById = findViewById(intValue);
                if (findViewById != null) {
                    if (((Boolean) value.second).booleanValue()) {
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: razerdp.b.b.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                if (value.first != null) {
                                    if (value.first instanceof AbstractView$OnClickListenerC21624a) {
                                        ((AbstractView$OnClickListenerC21624a) value.first).f67116a = C21625b.this;
                                    }
                                    ((View.OnClickListener) value.first).onClick(view);
                                }
                                C21625b.this.dismiss();
                            }
                        });
                    } else {
                        findViewById.setOnClickListener((View.OnClickListener) value.first);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public C21670o m834a() {
        return this.f67117a;
    }

    @Override // razerdp.basepopup.BasePopupWindow
    protected Animation onCreateShowAnimation() {
        return this.f67117a.m597b();
    }

    @Override // razerdp.basepopup.BasePopupWindow
    protected Animation onCreateDismissAnimation() {
        return this.f67117a.m592c();
    }

    @Override // razerdp.basepopup.BasePopupWindow
    protected Animator onCreateDismissAnimator() {
        return this.f67117a.m586e();
    }

    @Override // razerdp.basepopup.BasePopupWindow
    protected Animator onCreateShowAnimator() {
        return this.f67117a.m589d();
    }

    @Override // razerdp.basepopup.AbstractC21646a
    public View onCreateContentView() {
        return createPopupById(this.f67117a.m562o());
    }
}
