package tencent.p740x3;

import android.app.Activity;
import android.view.ViewTreeObserver;
import java.util.Map;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6634w1;
import tencent.p740x3.C6666y3;

/* renamed from: tencent.x3.y1 */
/* loaded from: classes.dex */
public final class C6662y1 implements C6634w1.AbstractC6636b {

    /* renamed from: a */
    public final /* synthetic */ C6677z1 f24846a;

    /* renamed from: tencent.x3.y1$a */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnGlobalLayoutListenerC6663a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f24847a;

        public ViewTreeObserver$OnGlobalLayoutListenerC6663a(Activity activity) {
            this.f24847a = activity;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            C6596t1 t1Var;
            this.f24847a.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            C6677z1 z1Var = C6662y1.this.f24846a;
            if (z1Var.f24884d && (t1Var = z1Var.f24882b) != null) {
                long nanoTime = System.nanoTime();
                C6677z1 z1Var2 = C6662y1.this.f24846a;
                t1Var.f24657g = (long) ((nanoTime - z1Var2.f24885e) / 1000000.0d);
                C6596t1 t1Var2 = z1Var2.f24882b;
                String str = t1Var2.f24651a;
                if (!t1Var2.f24655e) {
                    C6325a l = C6325a.m1623l();
                    C6666y3.EnumC6667a aVar = C6666y3.EnumC6667a.PERFORMANCE;
                    String str2 = t1Var2.f24652b;
                    if (str2 != null) {
                        t1Var2.f24654d.put("fl.previous.screen", str2);
                    }
                    t1Var2.f24654d.put("fl.current.screen", t1Var2.f24651a);
                    t1Var2.f24654d.put("fl.resume.time", Long.toString(t1Var2.f24656f));
                    t1Var2.f24654d.put("fl.layout.time", Long.toString(t1Var2.f24657g));
                    Map<String, String> map = t1Var2.f24654d;
                    if (C5708a.m2881n(16)) {
                        l.m1624k("Flurry.ScreenTime: ", aVar, map, true, true);
                    }
                    t1Var2.f24655e = true;
                }
            }
        }
    }

    public C6662y1(C6677z1 z1Var) {
        this.f24846a = z1Var;
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: a */
    public final void mo1477a(Activity activity) {
        activity.toString();
        C6677z1 z1Var = this.f24846a;
        C6596t1 t1Var = z1Var.f24882b;
        z1Var.f24882b = new C6596t1(activity.getClass().getSimpleName(), t1Var == null ? null : t1Var.f24651a);
        this.f24846a.f24883c.put(activity.toString(), this.f24846a.f24882b);
        C6677z1 z1Var2 = this.f24846a;
        int i = z1Var2.f24887g + 1;
        z1Var2.f24887g = i;
        if (i == 1 && !z1Var2.f24888h) {
            activity.toString();
            long nanoTime = System.nanoTime();
            C6677z1 z1Var3 = this.f24846a;
            long j = (long) ((nanoTime - z1Var3.f24886f) / 1000000.0d);
            z1Var3.f24886f = nanoTime;
            z1Var3.f24885e = nanoTime;
            if (z1Var3.f24884d) {
                C6677z1.m1465b("fl.background.time", activity.getClass().getSimpleName(), j);
            }
        }
        activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6663a(activity));
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: b */
    public final void mo1476b(Activity activity) {
        C6596t1 remove = this.f24846a.f24883c.remove(activity.toString());
        this.f24846a.f24888h = activity.isChangingConfigurations();
        C6677z1 z1Var = this.f24846a;
        int i = z1Var.f24887g - 1;
        z1Var.f24887g = i;
        if (i == 0 && !z1Var.f24888h) {
            activity.toString();
            long nanoTime = System.nanoTime();
            C6677z1 z1Var2 = this.f24846a;
            long j = (long) ((nanoTime - z1Var2.f24886f) / 1000000.0d);
            z1Var2.f24886f = nanoTime;
            if (z1Var2.f24884d) {
                C6677z1.m1465b("fl.foreground.time", activity.getClass().getSimpleName(), j);
            }
        }
        if (this.f24846a.f24884d && remove != null && remove.f24655e) {
            C6325a l = C6325a.m1623l();
            C6666y3.EnumC6667a aVar = C6666y3.EnumC6667a.PERFORMANCE;
            remove.f24654d.put("fl.duration", Long.toString((long) ((System.nanoTime() - remove.f24653c) / 1000000.0d)));
            Map<String, String> map = remove.f24654d;
            if (C5708a.m2881n(16)) {
                l.m1624k("Flurry.ScreenTime: ", aVar, map, true, false);
            }
            remove.f24655e = false;
        }
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: c */
    public final void mo1475c(Activity activity) {
        C6596t1 t1Var;
        C6677z1 z1Var = this.f24846a;
        if (z1Var.f24884d && (t1Var = z1Var.f24882b) != null) {
            t1Var.f24656f = (long) ((System.nanoTime() - this.f24846a.f24885e) / 1000000.0d);
        }
    }

    @Override // tencent.p740x3.C6634w1.AbstractC6636b
    /* renamed from: a */
    public final void mo1478a() {
        this.f24846a.f24885e = System.nanoTime();
    }
}
