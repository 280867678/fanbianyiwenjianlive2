package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import com.google.android.material.tabs.TabLayout;

/* renamed from: com.google.android.exoplayer2.util.dp */
/* loaded from: classes6.dex */
public class C1330dp extends AbstractC1294cp {
    public int OooO0o;

    /* renamed from: com.google.android.exoplayer2.util.dp$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o implements Runnable {

        /* renamed from: com.google.android.exoplayer2.util.dp$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C3015OooO00o implements TabLayout.OnTabSelectedListener {
            public C3015OooO00o() {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab != null) {
                    TabLayout OooO0o0 = C1330dp.this.OooO0o0();
                    Drawable tabSelectedIndicator = OooO0o0 != null ? OooO0o0.getTabSelectedIndicator() : null;
                    if (tabSelectedIndicator != null) {
                        TabLayout.TabView tabView = tab.view;
                        C1907tw.OooO0O0(tabView, "tab.view");
                        ((LayerDrawable) tabSelectedIndicator).setLayerWidth(0, tabView.getWidth());
                        return;
                    }
                    throw new C2012ws("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }
        }

        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            if (C1330dp.this.OooO0Oo() == AbstractC1294cp.OooO0o0.OooO00o()) {
                C1330dp dpVar = C1330dp.this;
                TabLayout OooO0o0 = dpVar.OooO0o0();
                Integer valueOf = OooO0o0 != null ? Integer.valueOf(OooO0o0.getHeight()) : null;
                if (valueOf != null) {
                    dpVar.OooO0oo(valueOf.intValue());
                } else {
                    C1907tw.OooOOO();
                    throw null;
                }
            }
            if (C1330dp.this.OooOO0() <= 0.0f) {
                C1330dp dpVar2 = C1330dp.this;
                dpVar2.OooOO0O(dpVar2.OooO0Oo() == 0 ? 100 : C1330dp.this.OooO0Oo() / 2);
            }
            float OooOO0 = C1330dp.this.OooOO0();
            shapeDrawable.setShape(new RoundRectShape(new float[]{OooOO0, OooOO0, OooOO0, OooOO0, OooOO0, OooOO0, OooOO0, OooOO0}, null, null));
            Paint paint = shapeDrawable.getPaint();
            C1907tw.OooO0O0(paint, "drawable.paint");
            paint.setStyle(Paint.Style.FILL);
            LayerDrawable layerDrawable = new LayerDrawable(new ShapeDrawable[]{shapeDrawable});
            layerDrawable.setLayerHeight(0, C1330dp.this.OooO0Oo());
            layerDrawable.setLayerWidth(0, C1330dp.this.OooO0o());
            layerDrawable.setLayerGravity(0, 17);
            if (C1330dp.this.OooO0o() == 0 && C1330dp.this.OooO0Oo() == 0) {
                TabLayout OooO0o02 = C1330dp.this.OooO0o0();
                if (OooO0o02 != null) {
                    OooO0o02.setSelectedTabIndicator(shapeDrawable);
                }
            } else {
                TabLayout OooO0o03 = C1330dp.this.OooO0o0();
                if (OooO0o03 != null) {
                    OooO0o03.setSelectedTabIndicator(layerDrawable);
                }
            }
            if (C1330dp.this.OooO0o() <= 0) {
                TabLayout OooO0o04 = C1330dp.this.OooO0o0();
                if ((OooO0o04 != null ? OooO0o04.getTabSelectedIndicator() : null) instanceof LayerDrawable) {
                    TabLayout OooO0o05 = C1330dp.this.OooO0o0();
                    Drawable tabSelectedIndicator = OooO0o05 != null ? OooO0o05.getTabSelectedIndicator() : null;
                    if (tabSelectedIndicator != null) {
                        LayerDrawable layerDrawable2 = (LayerDrawable) tabSelectedIndicator;
                        TabLayout OooO0o06 = C1330dp.this.OooO0o0();
                        TabLayout.Tab tabAt = OooO0o06 != null ? OooO0o06.getTabAt(0) : null;
                        if (tabAt != null) {
                            TabLayout.TabView tabView = tabAt.view;
                            C1907tw.OooO0O0(tabView, "tabLayout?.getTabAt(0)!!.view");
                            layerDrawable2.setLayerWidth(0, tabView.getWidth());
                            TabLayout OooO0o07 = C1330dp.this.OooO0o0();
                            if (OooO0o07 != null) {
                                OooO0o07.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new C3015OooO00o());
                                return;
                            }
                            return;
                        }
                        C1907tw.OooOOO();
                        throw null;
                    }
                    throw new C2012ws("null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1294cp
    @SuppressLint({"NewApi"})
    public void OooO0O0() {
        TabLayout OooO0o0 = OooO0o0();
        if (OooO0o0 != null) {
            OooO0o0.post(new OooO00o());
        }
    }

    public final int OooOO0() {
        return this.OooO0o;
    }

    public final void OooOO0O(int i) {
        this.OooO0o = i;
    }
}
