package com.google.android.exoplayer2.util;

import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;

/* renamed from: com.google.android.exoplayer2.util.ep */
/* loaded from: classes6.dex */
public class C1367ep {
    public TabLayout OooO00o;
    public boolean OooO0O0;
    public boolean OooO0OO;
    public float OooO0Oo = 14.0f;
    public float OooO0o0 = 14.0f;

    /* renamed from: com.google.android.exoplayer2.util.ep$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o implements Runnable {

        /* renamed from: com.google.android.exoplayer2.util.ep$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C3018OooO00o implements TabLayout.OnTabSelectedListener {
            public C3018OooO00o() {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                TextView textView = null;
                View customView = tab != null ? tab.getCustomView() : null;
                if (customView instanceof TextView) {
                    textView = customView;
                }
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setTextSize(C1367ep.this.OooO0o());
                    TextPaint paint = textView2.getPaint();
                    if (paint != null) {
                        paint.setFakeBoldText(C1367ep.this.OooO0o0());
                    }
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                TextView textView = null;
                View customView = tab != null ? tab.getCustomView() : null;
                if (customView instanceof TextView) {
                    textView = customView;
                }
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setTextSize(C1367ep.this.OooO0o());
                    TextPaint paint = textView2.getPaint();
                    if (paint != null) {
                        paint.setFakeBoldText(C1367ep.this.OooO0o0());
                    }
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                TextView textView = null;
                View customView = tab != null ? tab.getCustomView() : null;
                if (customView instanceof TextView) {
                    textView = customView;
                }
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setTextSize(C1367ep.this.OooO0Oo());
                    TextPaint paint = textView2.getPaint();
                    if (paint != null) {
                        paint.setFakeBoldText(C1367ep.this.OooO0OO());
                    }
                }
            }
        }

        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TabLayout OooO0oO = C1367ep.this.OooO0oO();
            if (OooO0oO != null) {
                int i = 0;
                int tabCount = OooO0oO.getTabCount();
                while (i < tabCount) {
                    TabLayout.Tab tabAt = OooO0oO.getTabAt(i);
                    if (tabAt != null) {
                        C1907tw.OooO0O0(tabAt, "it");
                        TextView textView = new TextView(OooO0oO.getContext());
                        textView.setText(tabAt.getText());
                        textView.setTextSize(OooO0oO.getSelectedTabPosition() == i ? C1367ep.this.OooO0o() : C1367ep.this.OooO0Oo());
                        if (OooO0oO.getSelectedTabPosition() == i) {
                            TextPaint paint = textView.getPaint();
                            if (paint != null) {
                                paint.setFakeBoldText(C1367ep.this.OooO0o0());
                            }
                        } else {
                            TextPaint paint2 = textView.getPaint();
                            if (paint2 != null) {
                                paint2.setFakeBoldText(C1367ep.this.OooO0OO());
                            }
                        }
                        textView.setGravity(17);
                        textView.setTextColor(OooO0oO.getTabTextColors());
                        tabAt.setCustomView(textView);
                    }
                    i++;
                }
                OooO0oO.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new C3018OooO00o());
            }
        }
    }

    public final C1367ep OooO(float f) {
        this.OooO0Oo = f;
        return this;
    }

    public final void OooO00o() {
        TabLayout tabLayout = this.OooO00o;
        if (tabLayout != null) {
            tabLayout.post(new OooO00o());
        }
    }

    public final void OooO0O0(TabLayout tabLayout) {
        C1907tw.OooO0o(tabLayout, "tabLayout");
        this.OooO00o = tabLayout;
        tabLayout.getContext();
    }

    public final boolean OooO0OO() {
        return this.OooO0O0;
    }

    public final float OooO0Oo() {
        return this.OooO0Oo;
    }

    public final float OooO0o() {
        return this.OooO0o0;
    }

    public final boolean OooO0o0() {
        return this.OooO0OO;
    }

    public final TabLayout OooO0oO() {
        return this.OooO00o;
    }

    public final C1367ep OooO0oo(boolean z) {
        this.OooO0O0 = z;
        return this;
    }

    public final C1367ep OooOO0(boolean z) {
        this.OooO0OO = z;
        return this;
    }

    public final C1367ep OooOO0O(float f) {
        this.OooO0o0 = f;
        return this;
    }
}
