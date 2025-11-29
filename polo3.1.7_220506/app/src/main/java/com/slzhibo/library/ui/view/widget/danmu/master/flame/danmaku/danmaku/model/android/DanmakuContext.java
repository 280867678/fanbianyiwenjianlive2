package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller.DanmakuFilters;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDanmakuSync;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AlphaValue;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.GlobalFlagValues;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.AndroidDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.BaseCacheStuffer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.CachingPolicy;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuFactory;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext */
/* loaded from: classes2.dex */
public class DanmakuContext implements Cloneable {

    /* renamed from: e */
    public AbsDanmakuSync f8456e;

    /* renamed from: f */
    public List<WeakReference<AbstractC2883a>> f8457f;

    /* renamed from: i */
    public BaseCacheStuffer f8460i;

    /* renamed from: j */
    public boolean f8461j;

    /* renamed from: k */
    public boolean f8462k;

    /* renamed from: b */
    public int f8453b = AlphaValue.f19310a;

    /* renamed from: c */
    public float f8454c = 1.0f;

    /* renamed from: d */
    public float f8455d = 1.0f;

    /* renamed from: g */
    public boolean f8458g = false;

    /* renamed from: h */
    public boolean f8459h = false;

    /* renamed from: l */
    public AbsDisplayer f8463l = new AndroidDisplayer();

    /* renamed from: m */
    public GlobalFlagValues f8464m = new GlobalFlagValues();

    /* renamed from: n */
    public DanmakuFilters f8465n = new DanmakuFilters();

    /* renamed from: o */
    public DanmakuFactory f8466o = DanmakuFactory.m2340c();

    /* renamed from: p */
    public CachingPolicy f8467p = CachingPolicy.f19449i;

    /* renamed from: q */
    public byte f8468q = 0;

    /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext$DanmakuConfigTag */
    /* loaded from: classes2.dex */
    public enum DanmakuConfigTag {
        FT_DANMAKU_VISIBILITY,
        FB_DANMAKU_VISIBILITY,
        L2R_DANMAKU_VISIBILITY,
        R2L_DANMAKU_VISIBILIY,
        SPECIAL_DANMAKU_VISIBILITY,
        TYPEFACE,
        TRANSPARENCY,
        SCALE_TEXTSIZE,
        MAXIMUM_NUMS_IN_SCREEN,
        DANMAKU_STYLE,
        DANMAKU_BOLD,
        COLOR_VALUE_WHITE_LIST,
        USER_ID_BLACK_LIST,
        USER_HASH_BLACK_LIST,
        SCROLL_SPEED_FACTOR,
        BLOCK_GUEST_DANMAKU,
        DUPLICATE_MERGING_ENABLED,
        MAXIMUN_LINES,
        OVERLAPPING_ENABLE,
        ALIGN_BOTTOM,
        DANMAKU_MARGIN,
        DANMAKU_SYNC;

        public boolean isVisibilityRelatedTag() {
            return equals(FT_DANMAKU_VISIBILITY) || equals(FB_DANMAKU_VISIBILITY) || equals(L2R_DANMAKU_VISIBILITY) || equals(R2L_DANMAKU_VISIBILIY) || equals(SPECIAL_DANMAKU_VISIBILITY) || equals(COLOR_VALUE_WHITE_LIST) || equals(USER_ID_BLACK_LIST);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2883a {
        /* renamed from: a */
        boolean mo2508a(DanmakuContext danmakuContext, DanmakuConfigTag danmakuConfigTag, Object... objArr);
    }

    public DanmakuContext() {
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    /* renamed from: h */
    public static DanmakuContext m14112h() {
        return new DanmakuContext();
    }

    /* renamed from: a */
    public AbsDisplayer m14131a() {
        return this.f8463l;
    }

    /* renamed from: b */
    public DanmakuContext m14121b(float f) {
        if (this.f8454c != f) {
            this.f8454c = f;
            this.f8463l.mo2379i();
            this.f8463l.mo2394b(f);
            this.f8464m.m2440e();
            this.f8464m.m2437h();
            m14129a(DanmakuConfigTag.SCALE_TEXTSIZE, Float.valueOf(f));
        }
        return this;
    }

    /* renamed from: c */
    public DanmakuContext m14117c(float f) {
        if (this.f8455d != f) {
            this.f8455d = f;
            this.f8466o.m2353a(f);
            this.f8464m.m2440e();
            this.f8464m.m2437h();
            m14129a(DanmakuConfigTag.SCROLL_SPEED_FACTOR, Float.valueOf(f));
        }
        return this;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /* renamed from: d */
    public boolean m14116d() {
        return this.f8461j;
    }

    /* renamed from: e */
    public boolean m14115e() {
        return this.f8462k;
    }

    /* renamed from: f */
    public DanmakuContext m14114f() {
        this.f8463l = new AndroidDisplayer();
        this.f8464m = new GlobalFlagValues();
        this.f8465n.m2616a();
        this.f8466o = DanmakuFactory.m2340c();
        return this;
    }

    /* renamed from: g */
    public void m14113g() {
        List<WeakReference<AbstractC2883a>> list = this.f8457f;
        if (list != null) {
            list.clear();
            this.f8457f = null;
        }
    }

    /* renamed from: a */
    public DanmakuContext m14130a(float f) {
        int i = (int) (AlphaValue.f19310a * f);
        if (i != this.f8453b) {
            this.f8453b = i;
            this.f8463l.mo2409a(i);
            m14129a(DanmakuConfigTag.TRANSPARENCY, Float.valueOf(f));
        }
        return this;
    }

    /* renamed from: a */
    public final <T> void m14125a(String str, T t, boolean z) {
        this.f8465n.m2613a(str, z).mo2586a(t);
    }

    /* renamed from: c */
    public boolean m14118c() {
        return this.f8458g;
    }

    /* renamed from: b */
    public DanmakuContext m14119b(boolean z) {
        if (this.f8458g != z) {
            this.f8458g = z;
            this.f8464m.m2442c();
            m14129a(DanmakuConfigTag.DUPLICATE_MERGING_ENABLED, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m14123a(boolean z) {
        this.f8463l.mo2390b(z);
        m14129a(DanmakuConfigTag.DANMAKU_BOLD, Boolean.valueOf(z));
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m14124a(Map<Integer, Boolean> map) {
        this.f8462k = map != null;
        if (map == null) {
            this.f8465n.m2608c("1019_Filter", false);
        } else {
            m14125a("1019_Filter", map, false);
        }
        this.f8464m.m2442c();
        m14129a(DanmakuConfigTag.OVERLAPPING_ENABLE, map);
        return this;
    }

    /* renamed from: b */
    public boolean m14122b() {
        return this.f8459h;
    }

    /* renamed from: b */
    public DanmakuContext m14120b(Map<Integer, Integer> map) {
        this.f8461j = map != null;
        if (map == null) {
            this.f8465n.m2608c("1018_Filter", false);
        } else {
            m14125a("1018_Filter", map, false);
        }
        this.f8464m.m2442c();
        m14129a(DanmakuConfigTag.MAXIMUN_LINES, map);
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m14126a(BaseCacheStuffer bVar, BaseCacheStuffer.AbstractC5868a aVar) {
        this.f8460i = bVar;
        BaseCacheStuffer bVar2 = this.f8460i;
        if (bVar2 != null) {
            bVar2.m2357a(aVar);
            this.f8463l.mo2398a(this.f8460i);
        }
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m14127a(AbsDanmakuSync aVar) {
        this.f8456e = aVar;
        return this;
    }

    /* renamed from: a */
    public void m14128a(AbstractC2883a aVar) {
        if (aVar == null || this.f8457f == null) {
            this.f8457f = Collections.synchronizedList(new ArrayList());
        }
        for (WeakReference<AbstractC2883a> weakReference : this.f8457f) {
            if (aVar.equals(weakReference.get())) {
                return;
            }
        }
        this.f8457f.add(new WeakReference<>(aVar));
    }

    /* renamed from: a */
    public final void m14129a(DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        List<WeakReference<AbstractC2883a>> list = this.f8457f;
        if (list != null) {
            for (WeakReference<AbstractC2883a> weakReference : list) {
                AbstractC2883a aVar = weakReference.get();
                if (aVar != null) {
                    aVar.mo2508a(this, danmakuConfigTag, objArr);
                }
            }
        }
    }
}
