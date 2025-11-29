package com.limit.cache.p341d;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.widget.MyAdMarqueeView;
import com.bumptech.glide.load.p285q.p286d.C3876r;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.p343f.C5584d;
import com.limit.shortvideo.p352dc.MarqueeDataItem;
import com.p490wr.p491xf0493707.R;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1457d;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.d.k */
/* loaded from: classes.dex */
public final class C5478k {

    /* renamed from: a */
    public static final C5478k f23176a = new C5478k();

    private C5478k() {
    }

    /* renamed from: d */
    public static final void m8283d(final MyAdMarqueeView myAdMarqueeView, final List<MarqueeDataItem> list) {
        final int i = 0;
        if (list != null && (list.isEmpty() ^ true)) {
            if (!(myAdMarqueeView != null && myAdMarqueeView.m15505c())) {
                return;
            }
            int i2 = 1;
            do {
                i2++;
                list.addAll(list);
            } while (i2 <= 5);
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i3 = i + 1;
                    View inflate = View.inflate(myAdMarqueeView.getContext(), R.layout.item_horscrollview, null);
                    View findViewById = inflate.findViewById(R.id.tv_name);
                    Objects.requireNonNull(findViewById, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) findViewById;
                    textView.setText(list.get(i).getMsg());
                    C7603l.m1981d(inflate, "view");
                    myAdMarqueeView.m15507a(inflate);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.d.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C5478k.m8282e(myAdMarqueeView, list, i, view);
                        }
                    });
                    if (i3 > size) {
                        break;
                    }
                    i = i3;
                }
            }
            myAdMarqueeView.setScrollSpeed(8);
            myAdMarqueeView.setScrollDirection(2);
            myAdMarqueeView.setViewMargin(15);
            myAdMarqueeView.m15504d();
        }
    }

    /* renamed from: e */
    public static final void m8282e(MyAdMarqueeView myAdMarqueeView, List list, int i, View view) {
        C5584d.f23406a.m7849b((Activity) myAdMarqueeView.getContext(), ((MarqueeDataItem) list.get(i)).getId());
        C5477j.m8298o(myAdMarqueeView.getContext(), ((MarqueeDataItem) list.get(i)).getUrl(), ((MarqueeDataItem) list.get(i)).getMsg());
    }

    /* renamed from: f */
    public static final void m8281f(final XBanner xBanner, List<AdDataItem> list, final int i) {
        boolean z = true;
        if (list == null || !(!list.isEmpty())) {
            z = false;
        }
        if (!z) {
            if (xBanner == null) {
                return;
            }
            xBanner.setVisibility(8);
            return;
        }
        if (xBanner != null) {
            xBanner.setVisibility(0);
        }
        if (xBanner != null) {
            xBanner.setOnItemClickListener(new XBanner.AbstractC6656c() { // from class: com.limit.cache.d.b
                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6656c
                /* renamed from: a */
                public final void mo4977a(XBanner xBanner2, Object obj, View view, int i2) {
                    C5478k.m8279h(xBanner, xBanner2, obj, view, i2);
                }
            });
        }
        if (xBanner != null) {
            xBanner.m4983u(new XBanner.AbstractC6657d() { // from class: com.limit.cache.d.c
                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6657d
                /* renamed from: a */
                public final void mo4976a(XBanner xBanner2, Object obj, View view, int i2) {
                    C5478k.m8278i(i, xBanner2, obj, view, i2);
                }
            });
        }
        if (xBanner == null) {
            return;
        }
        xBanner.m4979y(R.layout.xbanner_item_image, list);
    }

    /* renamed from: g */
    public static /* synthetic */ void m8280g(XBanner xBanner, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        m8281f(xBanner, list, i);
    }

    /* renamed from: h */
    public static final void m8279h(XBanner xBanner, XBanner xBanner2, Object obj, View view, int i) {
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.AdDataItem");
        AdDataItem adDataItem = (AdDataItem) obj;
        C5584d.f23406a.m7850a((Activity) xBanner.getContext(), adDataItem.getId());
        C5477j.m8297p(xBanner.getContext(), adDataItem.getUrl(), adDataItem.getTitle(), true);
    }

    /* renamed from: i */
    public static final void m8278i(int i, XBanner xBanner, Object obj, View view, int i2) {
        C7603l.m1980e(obj, "model");
        C7603l.m1980e(view, "view");
        ImageView imageView = (ImageView) view;
        if (i == 0) {
            C1457d.f6844a.m21745f(imageView, ((AdDataItem) obj).getPic());
        } else {
            C1457d.f6844a.m21747d(imageView, ((AdDataItem) obj).getPic(), new C3876r());
        }
    }
}
