package com.limit.cache.p337d;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.widget.MyAdMarqueeView;
import com.bumptech.glide.load.p281q.p282d.C3785r;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.p339f.C5446d;
import com.limit.shortvideo.p348dc.MarqueeDataItem;
import com.p486fq.p000x2d5a7ca1.R;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1427c;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.d.j */
/* loaded from: classes.dex */
public final class C5353j {

    /* renamed from: a */
    public static final C5353j f20743a = new C5353j();

    private C5353j() {
    }

    /* renamed from: d */
    public static final void m23852d(final MyAdMarqueeView myAdMarqueeView, final List<MarqueeDataItem> list) {
        final int i = 0;
        if (list != null && (list.isEmpty() ^ true)) {
            if (!(myAdMarqueeView != null && myAdMarqueeView.mo12515c())) {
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
                    C7234l.m30616d(inflate, "view");
                    myAdMarqueeView.mo12513a(inflate);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.d.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C5353j.m23853e(myAdMarqueeView, list, i, view);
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
            myAdMarqueeView.mo12516d();
        }
    }

    /* renamed from: e */
    public static final void m23853e(MyAdMarqueeView myAdMarqueeView, List list, int i, View view) {
        C5446d.f20950a.mo21079b((Activity) myAdMarqueeView.getContext(), ((MarqueeDataItem) list.get(i)).getId());
        C5352i.m23833k(myAdMarqueeView.getContext(), ((MarqueeDataItem) list.get(i)).getUrl(), ((MarqueeDataItem) list.get(i)).getMsg());
    }

    /* renamed from: f */
    public static final void m23854f(final XBanner xBanner, List<AdDataItem> list, final int i) {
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
            xBanner.setOnItemClickListener(new XBanner.AbstractC6287c() { // from class: com.limit.cache.d.a
                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6287c
                /* renamed from: a */
                public final void mo19343a(XBanner xBanner2, Object obj, View view, int i2) {
                    C5353j.m23856h(xBanner, xBanner2, obj, view, i2);
                }
            });
        }
        if (xBanner != null) {
            xBanner.mo23221u(new XBanner.AbstractC6288d() { // from class: com.limit.cache.d.c
                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6288d
                /* renamed from: a */
                public final void mo19346a(XBanner xBanner2, Object obj, View view, int i2) {
                    C5353j.m23857i(i, xBanner2, obj, view, i2);
                }
            });
        }
        if (xBanner == null) {
            return;
        }
        xBanner.mo23223y(R.layout.xbanner_item_image, list);
    }

    /* renamed from: g */
    public static /* synthetic */ void m23855g(XBanner xBanner, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        m23854f(xBanner, list, i);
    }

    /* renamed from: h */
    public static final void m23856h(XBanner xBanner, XBanner xBanner2, Object obj, View view, int i) {
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.AdDataItem");
        AdDataItem adDataItem = (AdDataItem) obj;
        C5446d.f20950a.mo21078a((Activity) xBanner.getContext(), adDataItem.getId());
        C5352i.m23834l(xBanner.getContext(), adDataItem.getUrl(), adDataItem.getTitle(), true);
    }

    /* renamed from: i */
    public static final void m23857i(int i, XBanner xBanner, Object obj, View view, int i2) {
        C7234l.m30617e(obj, "model");
        C7234l.m30617e(view, "view");
        ImageView imageView = (ImageView) view;
        if (i == 0) {
            C1427c.f6839a.mo6742f(imageView, ((AdDataItem) obj).getPic());
        } else {
            C1427c.f6839a.mo6740d(imageView, ((AdDataItem) obj).getPic(), new C3785r());
        }
    }
}
