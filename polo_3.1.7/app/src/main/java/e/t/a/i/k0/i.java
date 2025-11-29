package e.t.a.i.k0;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.ui.view.custom.GuardOpenDanmuView;
import com.slzhibo.library.ui.view.custom.LeftAnimView;
import com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
import com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.h.d.b;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: LeftAnimManager.java */
/* loaded from: classes2.dex */
public class i implements b {

    /* renamed from: a  reason: collision with root package name */
    public LinearLayout f13968a;

    /* renamed from: d  reason: collision with root package name */
    public Context f13971d;

    /* renamed from: b  reason: collision with root package name */
    public int f13969b = 2;

    /* renamed from: c  reason: collision with root package name */
    public ConcurrentLinkedQueue<LeftAnimEntity> f13970c = new ConcurrentLinkedQueue<>();

    /* renamed from: e  reason: collision with root package name */
    public Handler f13972e = new Handler(Looper.getMainLooper());

    public i(Context context) {
        this.f13971d = context;
    }

    public void a(LeftAnimEntity leftAnimEntity) {
        synchronized (i.class) {
            if (this.f13970c == null) {
                this.f13970c = new ConcurrentLinkedQueue<>();
            }
            if (this.f13970c.size() == 9999) {
                this.f13970c.poll();
            }
            this.f13970c.offer(leftAnimEntity);
        }
        a(new Runnable() { // from class: e.t.a.i.k0.a
            @Override // java.lang.Runnable
            public final void run() {
                i.this.d();
            }
        });
    }

    /* renamed from: b */
    public final void d() {
        if (c()) {
            LeftAnimEntity poll = this.f13970c.poll();
            int childCount = this.f13968a.getChildCount();
            LeftAnimView leftAnimView = null;
            if (childCount == 0) {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        leftAnimView = new NobilityOpenDanmuView(this.f13971d);
                        break;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        leftAnimView = new GuardOpenDanmuView(this.f13971d);
                        break;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        leftAnimView = new NobilityEnterDanmuView(this.f13971d);
                        break;
                }
                leftAnimView.setOnAnimPlayListener(this);
                this.f13968a.addView(leftAnimView);
                leftAnimView.a(poll);
                return;
            }
            int i2 = 0;
            if (childCount < this.f13969b) {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        leftAnimView = new NobilityOpenDanmuView(this.f13971d);
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f13968a.addView(leftAnimView);
                        leftAnimView.a(poll);
                        return;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        leftAnimView = new GuardOpenDanmuView(this.f13971d);
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f13968a.addView(leftAnimView);
                        leftAnimView.a(poll);
                        return;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        while (i2 < childCount) {
                            LeftAnimView leftAnimView2 = (LeftAnimView) this.f13968a.getChildAt(i2);
                            if (leftAnimView2.f3773c != 2310) {
                                i2++;
                            } else if (poll.isLocalAnim()) {
                                this.f13968a.removeView(leftAnimView2);
                                NobilityEnterDanmuView nobilityEnterDanmuView = new NobilityEnterDanmuView(this.f13971d);
                                nobilityEnterDanmuView.setOnAnimPlayListener(this);
                                this.f13968a.addView(nobilityEnterDanmuView);
                                nobilityEnterDanmuView.a(poll);
                                return;
                            } else {
                                this.f13970c.offer(poll);
                                return;
                            }
                        }
                        leftAnimView = new NobilityEnterDanmuView(this.f13971d);
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f13968a.addView(leftAnimView);
                        leftAnimView.a(poll);
                        return;
                    default:
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f13968a.addView(leftAnimView);
                        leftAnimView.a(poll);
                        return;
                }
            } else if (poll.isLocalAnim()) {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        leftAnimView = new NobilityOpenDanmuView(this.f13971d);
                        break;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        leftAnimView = new GuardOpenDanmuView(this.f13971d);
                        break;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        for (int i3 = 0; i3 < childCount; i3++) {
                            LeftAnimView leftAnimView3 = (LeftAnimView) this.f13968a.getChildAt(i3);
                            if (leftAnimView3.f3773c == 2310) {
                                this.f13968a.removeView(leftAnimView3);
                                NobilityEnterDanmuView nobilityEnterDanmuView2 = new NobilityEnterDanmuView(this.f13971d);
                                nobilityEnterDanmuView2.setOnAnimPlayListener(this);
                                this.f13968a.addView(nobilityEnterDanmuView2);
                                nobilityEnterDanmuView2.a(poll);
                                return;
                            }
                        }
                        leftAnimView = new NobilityEnterDanmuView(this.f13971d);
                        break;
                }
                this.f13968a.removeViewAt(0);
                leftAnimView.setOnAnimPlayListener(this);
                this.f13968a.addView(leftAnimView);
                leftAnimView.a(poll);
            } else {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        while (i2 < childCount) {
                            LeftAnimView leftAnimView4 = (LeftAnimView) this.f13968a.getChildAt(i2);
                            if (!leftAnimView4.f3775e.isLocalAnim()) {
                                if (leftAnimView4.f3773c != 2308) {
                                    NobilityOpenDanmuView nobilityOpenDanmuView = new NobilityOpenDanmuView(this.f13971d);
                                    this.f13968a.removeView(leftAnimView4);
                                    nobilityOpenDanmuView.setOnAnimPlayListener(this);
                                    this.f13968a.addView(nobilityOpenDanmuView);
                                    nobilityOpenDanmuView.a(poll);
                                    return;
                                } else if (poll.nobilityType > leftAnimView4.f3775e.nobilityType) {
                                    NobilityOpenDanmuView nobilityOpenDanmuView2 = new NobilityOpenDanmuView(this.f13971d);
                                    this.f13968a.removeView(leftAnimView4);
                                    nobilityOpenDanmuView2.setOnAnimPlayListener(this);
                                    this.f13968a.addView(nobilityOpenDanmuView2);
                                    nobilityOpenDanmuView2.a(poll);
                                    return;
                                }
                            }
                            i2++;
                        }
                        return;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        while (i2 < childCount) {
                            LeftAnimView leftAnimView5 = (LeftAnimView) this.f13968a.getChildAt(i2);
                            if (!leftAnimView5.f3775e.isLocalAnim()) {
                                int i4 = leftAnimView5.f3773c;
                                if (i4 == 2310) {
                                    GuardOpenDanmuView guardOpenDanmuView = new GuardOpenDanmuView(this.f13971d);
                                    this.f13968a.removeView(leftAnimView5);
                                    guardOpenDanmuView.setOnAnimPlayListener(this);
                                    this.f13968a.addView(guardOpenDanmuView);
                                    guardOpenDanmuView.a(poll);
                                    return;
                                } else if (i4 == 2309 && NumberUtils.string2int(poll.guardType) > NumberUtils.string2int(leftAnimView5.f3775e.guardType)) {
                                    GuardOpenDanmuView guardOpenDanmuView2 = new GuardOpenDanmuView(this.f13971d);
                                    this.f13968a.removeView(leftAnimView5);
                                    guardOpenDanmuView2.setOnAnimPlayListener(this);
                                    this.f13968a.addView(guardOpenDanmuView2);
                                    guardOpenDanmuView2.a(poll);
                                    return;
                                }
                            }
                            i2++;
                        }
                        return;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        while (i2 < childCount) {
                            LeftAnimView leftAnimView6 = (LeftAnimView) this.f13968a.getChildAt(i2);
                            if (leftAnimView6.f3773c != 2310 || leftAnimView6.f3775e.isLocalAnim() || leftAnimView6.f3775e.nobilityType >= poll.nobilityType) {
                                i2++;
                            } else {
                                this.f13968a.removeView(leftAnimView6);
                                NobilityEnterDanmuView nobilityEnterDanmuView3 = new NobilityEnterDanmuView(this.f13971d);
                                nobilityEnterDanmuView3.setOnAnimPlayListener(this);
                                this.f13968a.addView(nobilityEnterDanmuView3);
                                nobilityEnterDanmuView3.a(poll);
                                return;
                            }
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    public final synchronized boolean c() {
        boolean z;
        if (this.f13970c != null) {
            if (!this.f13970c.isEmpty()) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    @Override // e.t.a.h.d.b
    public void onStart() {
    }

    public i a(LinearLayout linearLayout) {
        this.f13968a = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setAnimator(0, layoutTransition.getAnimator(0));
        layoutTransition.setAnimator(2, layoutTransition.getAnimator(2));
        layoutTransition.setAnimator(3, layoutTransition.getAnimator(0));
        layoutTransition.setAnimator(1, layoutTransition.getAnimator(3));
        this.f13968a.setLayoutTransition(layoutTransition);
        return this;
    }

    @Override // e.t.a.h.d.b
    public void a(final LeftAnimView leftAnimView) {
        a(new Runnable() { // from class: e.t.a.i.k0.b
            @Override // java.lang.Runnable
            public final void run() {
                i.this.b(leftAnimView);
            }
        });
    }

    public synchronized void a() {
        if (this.f13968a != null) {
            if (this.f13970c != null) {
                this.f13970c.clear();
            }
            for (int i2 = 0; i2 < this.f13968a.getChildCount(); i2++) {
                View childAt = this.f13968a.getChildAt(i2);
                if (childAt instanceof LeftAnimView) {
                    ((LeftAnimView) childAt).b();
                }
            }
            this.f13968a.removeAllViews();
            if (this.f13972e != null) {
                this.f13972e.removeCallbacksAndMessages(null);
            }
        }
    }

    public final void a(Runnable runnable) {
        Handler handler = this.f13972e;
        if (handler != null && runnable != null) {
            handler.post(runnable);
        }
    }

    public /* synthetic */ void b(LeftAnimView leftAnimView) {
        this.f13968a.removeView(leftAnimView);
        d();
    }
}
