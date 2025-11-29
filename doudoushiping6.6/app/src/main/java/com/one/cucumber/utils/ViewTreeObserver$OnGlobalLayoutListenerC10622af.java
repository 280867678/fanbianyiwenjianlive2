package com.one.cucumber.utils;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: com.one.cucumber.utils.af */
/* loaded from: classes4.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC10622af implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    private static final String f36099a = "ListenerHandler";

    /* renamed from: b */
    private View f36100b;

    /* renamed from: c */
    private int f36101c;

    /* renamed from: d */
    private int f36102d;

    /* renamed from: e */
    private AbstractC10623a f36103e;

    /* renamed from: com.one.cucumber.utils.af$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10623a {
        /* renamed from: a */
        void mo36664a(boolean z, int i);
    }

    public ViewTreeObserver$OnGlobalLayoutListenerC10622af(Activity activity) {
        if (activity == null) {
            C10624ag.m36660a(f36099a, "contextObj is null");
            return;
        }
        this.f36100b = m36667a(activity);
        if (this.f36100b != null) {
            m36665b();
        }
    }

    /* renamed from: a */
    private View m36667a(Activity activity) {
        return activity.findViewById(16908290);
    }

    /* renamed from: b */
    private void m36665b() {
        this.f36100b.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGlobalLayout() {
        /*
            r4 = this;
            android.view.View r0 = r4.f36100b
            int r0 = r0.getHeight()
            if (r0 != 0) goto L9
            return
        L9:
            int r1 = r4.f36102d
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L15
            r4.f36102d = r0
            r4.f36101c = r0
        L13:
            r1 = 0
            goto L1a
        L15:
            if (r1 == r0) goto L13
            r4.f36102d = r0
            r1 = 1
        L1a:
            if (r1 == 0) goto L2b
            int r1 = r4.f36101c
            if (r1 != r0) goto L22
            r2 = 0
            goto L24
        L22:
            int r3 = r1 - r0
        L24:
            com.one.cucumber.utils.af$a r0 = r4.f36103e
            if (r0 == 0) goto L2b
            r0.mo36664a(r2, r3)
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.utils.ViewTreeObserver$OnGlobalLayoutListenerC10622af.onGlobalLayout():void");
    }

    /* renamed from: a */
    public void m36666a(AbstractC10623a aVar) {
        this.f36103e = aVar;
    }

    /* renamed from: a */
    public void m36668a() {
        if (this.f36100b != null && Build.VERSION.SDK_INT >= 16) {
            this.f36100b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }
}
