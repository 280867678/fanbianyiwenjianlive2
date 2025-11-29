package p067e.p304t.p305a.p316h.p328f.p337d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.p018ui.view.gift.GiftFrameLayout;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: e.t.a.h.f.d.c */
/* loaded from: classes2.dex */
public class GiftAnimManage implements GiftFrameLayout.AbstractC2803h {

    /* renamed from: a */
    public Context f18889a;

    /* renamed from: b */
    public ICustomAnim f18890b;

    /* renamed from: c */
    public boolean f18891c;

    /* renamed from: d */
    public int f18892d = 1;

    /* renamed from: e */
    public final ArrayList<GiftAnimModel> f18893e = new ArrayList<>();

    /* renamed from: f */
    public LinearLayout f18894f;

    /* renamed from: g */
    public int f18895g;

    /* renamed from: h */
    public AbstractC5760b f18896h;

    /* compiled from: GiftAnimManage.java */
    /* renamed from: e.t.a.h.f.d.c$a */
    /* loaded from: classes2.dex */
    public class C5759a extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ GiftFrameLayout f18897b;

        public C5759a(GiftFrameLayout giftFrameLayout) {
            this.f18897b = giftFrameLayout;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18897b.m14601a(true);
            this.f18897b.setGiftViewEndVisibility(GiftAnimManage.this.m3299c());
            GiftAnimManage.this.f18894f.removeView(this.f18897b);
            if (!GiftAnimManage.this.m3299c()) {
                GiftAnimManage.this.m3296d(null);
            }
        }
    }

    /* compiled from: GiftAnimManage.java */
    /* renamed from: e.t.a.h.f.d.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5760b {
        /* renamed from: a */
        void mo3295a(GiftAnimModel dVar);

        /* renamed from: b */
        void mo3294b(GiftAnimModel dVar);
    }

    public GiftAnimManage(Context context) {
        this.f18889a = context;
    }

    /* renamed from: c */
    public void m3298c(GiftAnimModel dVar) {
        m3297c(dVar, true);
    }

    /* renamed from: d */
    public final synchronized void m3296d(GiftAnimModel dVar) {
        boolean z;
        if (this.f18894f != null) {
            int i = 0;
            if (this.f18894f.getChildCount() < this.f18895g) {
                GiftFrameLayout giftFrameLayout = new GiftFrameLayout(this.f18889a);
                giftFrameLayout.setIndex(0);
                giftFrameLayout.setGiftAnimationListener(this);
                giftFrameLayout.setHideMode(this.f18891c);
                if (this.f18892d == 0) {
                    ((RelativeLayout.LayoutParams) this.f18894f.getLayoutParams()).addRule(12);
                    this.f18894f.addView(giftFrameLayout);
                } else if (this.f18892d == 1) {
                    ((RelativeLayout.LayoutParams) this.f18894f.getLayoutParams()).addRule(12, 0);
                    this.f18894f.addView(giftFrameLayout, 0);
                } else {
                    ((RelativeLayout.LayoutParams) this.f18894f.getLayoutParams()).addRule(12);
                    this.f18894f.addView(giftFrameLayout);
                }
                if (dVar != null) {
                    z = giftFrameLayout.m14604a(dVar);
                } else {
                    z = giftFrameLayout.m14604a(m3303b());
                }
                if (z) {
                    giftFrameLayout.m14598b(this.f18890b);
                }
            } else {
                GiftAnimModel b = m3303b();
                if (b != null) {
                    if (TextUtils.equals(b.m3256n(), UserInfoManager.getInstance().getUserId())) {
                        GiftFrameLayout giftFrameLayout2 = (GiftFrameLayout) this.f18894f.getChildAt(0);
                        giftFrameLayout2.setDelete(true);
                        GiftAnimModel gift = giftFrameLayout2.getGift();
                        if (this.f18896h instanceof AbstractC5760b) {
                            this.f18896h.mo3294b(gift);
                        }
                        giftFrameLayout2.m14582j();
                        this.f18894f.removeViewAt(0);
                        m3296d(b);
                    } else if (TextUtils.equals(b.m3287b(), "2")) {
                        while (true) {
                            if (i >= this.f18894f.getChildCount()) {
                                break;
                            }
                            GiftAnimModel gift2 = ((GiftFrameLayout) this.f18894f.getChildAt(i)).getGift();
                            if (TextUtils.equals(gift2.m3256n(), UserInfoManager.getInstance().getUserId()) || !TextUtils.equals(gift2.m3287b(), "1")) {
                                i++;
                            } else {
                                ((GiftFrameLayout) this.f18894f.getChildAt(i)).setDelete(true);
                                ((GiftFrameLayout) this.f18894f.getChildAt(i)).m14582j();
                                if (this.f18896h instanceof AbstractC5760b) {
                                    this.f18896h.mo3294b(gift2);
                                }
                                this.f18894f.removeViewAt(i);
                                m3296d(b);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void m3301b(GiftAnimModel dVar) {
        m3300b(dVar, true);
    }

    /* renamed from: c */
    public final void m3297c(GiftAnimModel dVar, boolean z) {
        if (this.f18893e != null) {
            if (z) {
                if (this.f18894f != null) {
                    for (int i = 0; i < this.f18894f.getChildCount(); i++) {
                        GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.f18894f.getChildAt(i);
                        if (giftFrameLayout.m14585h() && TextUtils.equals(giftFrameLayout.getCurrentGiftId(), dVar.m3280d()) && TextUtils.equals(giftFrameLayout.getCurrentSendUserId(), dVar.m3256n())) {
                            giftFrameLayout.setGiftCount(dVar.m3283c());
                            giftFrameLayout.setJumpCombo(0);
                            giftFrameLayout.setSendGiftTime(dVar.m3266i().longValue());
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            m3306a(dVar, z);
        }
    }

    /* renamed from: a */
    public GiftAnimManage m3305a(ICustomAnim fVar) {
        this.f18890b = fVar;
        return this;
    }

    /* renamed from: b */
    public final void m3300b(GiftAnimModel dVar, boolean z) {
        if (this.f18893e != null) {
            if (z) {
                if (this.f18894f != null) {
                    for (int i = 0; i < this.f18894f.getChildCount(); i++) {
                        GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.f18894f.getChildAt(i);
                        if (giftFrameLayout.m14585h() && TextUtils.equals(giftFrameLayout.getCurrentGiftId(), dVar.m3280d()) && TextUtils.equals(giftFrameLayout.getCurrentSendUserId(), dVar.m3256n())) {
                            if (dVar.m3268h() > 0) {
                                giftFrameLayout.setGiftAddCount(dVar.m3268h());
                            } else {
                                giftFrameLayout.setGiftCount(dVar.m3283c());
                                giftFrameLayout.setJumpCombo(0);
                            }
                            giftFrameLayout.setSendGiftTime(dVar.m3266i().longValue());
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            m3306a(dVar, z);
        }
    }

    /* renamed from: a */
    public GiftAnimManage m3304a(boolean z) {
        this.f18891c = z;
        return this;
    }

    /* renamed from: a */
    public final void m3306a(GiftAnimModel dVar, boolean z) {
        ArrayList<GiftAnimModel> arrayList;
        ArrayList<GiftAnimModel> arrayList2 = this.f18893e;
        if (arrayList2 != null && arrayList2.size() == 0) {
            this.f18893e.add(dVar);
            m3296d(null);
        } else if (z) {
            boolean z2 = false;
            Iterator<GiftAnimModel> it = this.f18893e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                GiftAnimModel next = it.next();
                if (TextUtils.equals(next.m3280d(), dVar.m3280d()) && TextUtils.equals(next.m3256n(), dVar.m3256n())) {
                    next.m3292a(next.m3283c() + dVar.m3283c());
                    z2 = true;
                    break;
                }
            }
            if (!z2 && (arrayList = this.f18893e) != null) {
                arrayList.add(dVar);
                m3296d(null);
            }
        } else {
            ArrayList<GiftAnimModel> arrayList3 = this.f18893e;
            if (arrayList3 != null) {
                arrayList3.add(dVar);
                m3296d(null);
            }
        }
    }

    /* renamed from: c */
    public final synchronized boolean m3299c() {
        boolean z;
        if (this.f18893e != null) {
            if (!this.f18893e.isEmpty()) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    /* renamed from: b */
    public final synchronized GiftAnimModel m3303b() {
        GiftAnimModel dVar;
        dVar = null;
        if (this.f18893e.size() != 0) {
            dVar = this.f18893e.get(0);
            this.f18893e.remove(0);
        }
        return dVar;
    }

    /* renamed from: a */
    public GiftAnimManage m3310a(AbstractC5760b bVar) {
        this.f18896h = bVar;
        return this;
    }

    @Override // com.slzhibo.library.p018ui.view.gift.GiftFrameLayout.AbstractC2803h
    /* renamed from: a */
    public void mo3312a(GiftFrameLayout giftFrameLayout) {
        m3311a(giftFrameLayout, giftFrameLayout.getIndex());
    }

    @Override // com.slzhibo.library.p018ui.view.gift.GiftFrameLayout.AbstractC2803h
    /* renamed from: a */
    public void mo3307a(GiftAnimModel dVar) {
        AbstractC5760b bVar = this.f18896h;
        if (bVar != null) {
            bVar.mo3295a(dVar);
        }
    }

    /* renamed from: a */
    public final void m3311a(GiftFrameLayout giftFrameLayout, int i) {
        giftFrameLayout.setCurrentShowStatus(false);
        AnimatorSet a = giftFrameLayout.m14603a(this.f18890b);
        if (a != null) {
            a.addListener(new C5759a(giftFrameLayout));
        }
    }

    /* renamed from: a */
    public GiftAnimManage m3313a(LinearLayout linearLayout, @NonNull int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("GiftFrameLayout数量必须大于0");
        } else if (linearLayout.getChildCount() > 0) {
            return this;
        } else {
            this.f18894f = linearLayout;
            this.f18895g = i;
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setAnimator(0, layoutTransition.getAnimator(0));
            layoutTransition.setAnimator(2, layoutTransition.getAnimator(2));
            layoutTransition.setAnimator(3, layoutTransition.getAnimator(0));
            layoutTransition.setAnimator(1, layoutTransition.getAnimator(3));
            this.f18894f.setLayoutTransition(layoutTransition);
            return this;
        }
    }

    /* renamed from: a */
    public synchronized void m3314a() {
        if (this.f18894f != null) {
            if (this.f18893e != null) {
                this.f18893e.clear();
            }
            for (int i = 0; i < this.f18894f.getChildCount(); i++) {
                GiftFrameLayout giftFrameLayout = (GiftFrameLayout) this.f18894f.getChildAt(i);
                if (giftFrameLayout != null) {
                    if (giftFrameLayout.getGift() != null) {
                        giftFrameLayout.getGift().m3291a((GiftFrameLayout.AbstractC2801f) null);
                    }
                    giftFrameLayout.m14600b();
                    giftFrameLayout.m14591e();
                }
            }
            this.f18894f.removeAllViews();
        }
    }
}
