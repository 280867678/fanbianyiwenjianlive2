package e.t.a.h.f.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: GiftAnimManage.java */
/* loaded from: classes2.dex */
public class c implements GiftFrameLayout.h {

    /* renamed from: a  reason: collision with root package name */
    public Context f13017a;

    /* renamed from: b  reason: collision with root package name */
    public f f13018b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13019c;

    /* renamed from: d  reason: collision with root package name */
    public int f13020d = 1;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList<d> f13021e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f13022f;

    /* renamed from: g  reason: collision with root package name */
    public int f13023g;

    /* renamed from: h  reason: collision with root package name */
    public b f13024h;

    /* compiled from: GiftAnimManage.java */
    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ GiftFrameLayout f13025b;

        public a(GiftFrameLayout giftFrameLayout) {
            this.f13025b = giftFrameLayout;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f13025b.a(true);
            this.f13025b.setGiftViewEndVisibility(c.this.c());
            c.this.f13022f.removeView(this.f13025b);
            if (!c.this.c()) {
                c.this.d(null);
            }
        }
    }

    /* compiled from: GiftAnimManage.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(d dVar);

        void b(d dVar);
    }

    public c(Context context) {
        this.f13017a = context;
    }

    public void c(d dVar) {
        c(dVar, true);
    }

    public final synchronized void d(d dVar) {
        boolean z;
        if (this.f13022f != null) {
            int i2 = 0;
            if (this.f13022f.getChildCount() < this.f13023g) {
                GiftFrameLayout giftFrameLayout = new GiftFrameLayout(this.f13017a);
                giftFrameLayout.setIndex(0);
                giftFrameLayout.setGiftAnimationListener(this);
                giftFrameLayout.setHideMode(this.f13019c);
                if (this.f13020d == 0) {
                    ((RelativeLayout.LayoutParams) this.f13022f.getLayoutParams()).addRule(12);
                    this.f13022f.addView(giftFrameLayout);
                } else if (this.f13020d == 1) {
                    ((RelativeLayout.LayoutParams) this.f13022f.getLayoutParams()).addRule(12, 0);
                    this.f13022f.addView(giftFrameLayout, 0);
                } else {
                    ((RelativeLayout.LayoutParams) this.f13022f.getLayoutParams()).addRule(12);
                    this.f13022f.addView(giftFrameLayout);
                }
                if (dVar != null) {
                    z = giftFrameLayout.a(dVar);
                } else {
                    z = giftFrameLayout.a(b());
                }
                if (z) {
                    giftFrameLayout.b(this.f13018b);
                }
            } else {
                d b2 = b();
                if (b2 != null) {
                    if (TextUtils.equals(b2.n(), UserInfoManager.getInstance().getUserId())) {
                        GiftFrameLayout giftFrameLayout2 = (GiftFrameLayout) this.f13022f.getChildAt(0);
                        giftFrameLayout2.setDelete(true);
                        d gift = giftFrameLayout2.getGift();
                        if (this.f13024h instanceof b) {
                            this.f13024h.b(gift);
                        }
                        giftFrameLayout2.j();
                        this.f13022f.removeViewAt(0);
                        d(b2);
                    } else if (TextUtils.equals(b2.b(), "2")) {
                        while (true) {
                            if (i2 >= this.f13022f.getChildCount()) {
                                break;
                            }
                            d gift2 = ((GiftFrameLayout) this.f13022f.getChildAt(i2)).getGift();
                            if (TextUtils.equals(gift2.n(), UserInfoManager.getInstance().getUserId()) || !TextUtils.equals(gift2.b(), "1")) {
                                i2++;
                            } else {
                                ((GiftFrameLayout) this.f13022f.getChildAt(i2)).setDelete(true);
                                ((GiftFrameLayout) this.f13022f.getChildAt(i2)).j();
                                if (this.f13024h instanceof b) {
                                    this.f13024h.b(gift2);
                                }
                                this.f13022f.removeViewAt(i2);
                                d(b2);
                            }
                        }
                    }
                }
            }
        }
    }

    public void b(d dVar) {
        b(dVar, true);
    }

    public final void c(d dVar, boolean z) {
        if (this.f13021e != null) {
            if (z) {
                if (this.f13022f != null) {
                    for (int i2 = 0; i2 < this.f13022f.getChildCount(); i2++) {
                        GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.f13022f.getChildAt(i2);
                        if (giftFrameLayout.h() && TextUtils.equals(giftFrameLayout.getCurrentGiftId(), dVar.d()) && TextUtils.equals(giftFrameLayout.getCurrentSendUserId(), dVar.n())) {
                            giftFrameLayout.setGiftCount(dVar.c());
                            giftFrameLayout.setJumpCombo(0);
                            giftFrameLayout.setSendGiftTime(dVar.i().longValue());
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            a(dVar, z);
        }
    }

    public c a(f fVar) {
        this.f13018b = fVar;
        return this;
    }

    public final void b(d dVar, boolean z) {
        if (this.f13021e != null) {
            if (z) {
                if (this.f13022f != null) {
                    for (int i2 = 0; i2 < this.f13022f.getChildCount(); i2++) {
                        GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.f13022f.getChildAt(i2);
                        if (giftFrameLayout.h() && TextUtils.equals(giftFrameLayout.getCurrentGiftId(), dVar.d()) && TextUtils.equals(giftFrameLayout.getCurrentSendUserId(), dVar.n())) {
                            if (dVar.h() > 0) {
                                giftFrameLayout.setGiftAddCount(dVar.h());
                            } else {
                                giftFrameLayout.setGiftCount(dVar.c());
                                giftFrameLayout.setJumpCombo(0);
                            }
                            giftFrameLayout.setSendGiftTime(dVar.i().longValue());
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            a(dVar, z);
        }
    }

    public c a(boolean z) {
        this.f13019c = z;
        return this;
    }

    public final void a(d dVar, boolean z) {
        ArrayList<d> arrayList;
        ArrayList<d> arrayList2 = this.f13021e;
        if (arrayList2 != null && arrayList2.size() == 0) {
            this.f13021e.add(dVar);
            d(null);
        } else if (z) {
            boolean z2 = false;
            Iterator<d> it = this.f13021e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d next = it.next();
                if (TextUtils.equals(next.d(), dVar.d()) && TextUtils.equals(next.n(), dVar.n())) {
                    next.a(next.c() + dVar.c());
                    z2 = true;
                    break;
                }
            }
            if (!z2 && (arrayList = this.f13021e) != null) {
                arrayList.add(dVar);
                d(null);
            }
        } else {
            ArrayList<d> arrayList3 = this.f13021e;
            if (arrayList3 != null) {
                arrayList3.add(dVar);
                d(null);
            }
        }
    }

    public final synchronized boolean c() {
        boolean z;
        if (this.f13021e != null) {
            if (!this.f13021e.isEmpty()) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    public final synchronized d b() {
        d dVar;
        dVar = null;
        if (this.f13021e.size() != 0) {
            dVar = this.f13021e.get(0);
            this.f13021e.remove(0);
        }
        return dVar;
    }

    public c a(b bVar) {
        this.f13024h = bVar;
        return this;
    }

    @Override // com.slzhibo.library.ui.view.gift.GiftFrameLayout.h
    public void a(GiftFrameLayout giftFrameLayout) {
        a(giftFrameLayout, giftFrameLayout.getIndex());
    }

    @Override // com.slzhibo.library.ui.view.gift.GiftFrameLayout.h
    public void a(d dVar) {
        b bVar = this.f13024h;
        if (bVar != null) {
            bVar.a(dVar);
        }
    }

    public final void a(GiftFrameLayout giftFrameLayout, int i2) {
        giftFrameLayout.setCurrentShowStatus(false);
        AnimatorSet a2 = giftFrameLayout.a(this.f13018b);
        if (a2 != null) {
            a2.addListener(new a(giftFrameLayout));
        }
    }

    public c a(LinearLayout linearLayout, @NonNull int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("GiftFrameLayout数量必须大于0");
        } else if (linearLayout.getChildCount() > 0) {
            return this;
        } else {
            this.f13022f = linearLayout;
            this.f13023g = i2;
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setAnimator(0, layoutTransition.getAnimator(0));
            layoutTransition.setAnimator(2, layoutTransition.getAnimator(2));
            layoutTransition.setAnimator(3, layoutTransition.getAnimator(0));
            layoutTransition.setAnimator(1, layoutTransition.getAnimator(3));
            this.f13022f.setLayoutTransition(layoutTransition);
            return this;
        }
    }

    public synchronized void a() {
        if (this.f13022f != null) {
            if (this.f13021e != null) {
                this.f13021e.clear();
            }
            for (int i2 = 0; i2 < this.f13022f.getChildCount(); i2++) {
                GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.f13022f.getChildAt(i2);
                if (giftFrameLayout != null) {
                    if (giftFrameLayout.getGift() != null) {
                        giftFrameLayout.getGift().a((GiftFrameLayout.f) null);
                    }
                    giftFrameLayout.b();
                    giftFrameLayout.e();
                }
            }
            this.f13022f.removeAllViews();
        }
    }
}
