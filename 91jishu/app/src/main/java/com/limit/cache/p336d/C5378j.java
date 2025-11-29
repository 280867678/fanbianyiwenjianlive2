package com.limit.cache.p336d;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.basics.frame.widget.MyAdMarqueeView;
import com.bumptech.glide.load.p280q.p281d.C3803r;
import com.limit.cache.bean.AdDataItem;
import com.limit.cache.p338f.C5472d;
import com.limit.shortvideo.p347dc.MarqueeDataItem;
import com.p481cw.p482x173d658.R;
import com.stx.xhb.xbanner.XBanner;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p091j.C1445c;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.d.j */
/* loaded from: classes.dex */
public final class C5378j {

    /* renamed from: a */
    public static final C5378j f22896a = new C5378j();

    private C5378j() {
    }

    /* renamed from: d */
    public static final void m7484d(final MyAdMarqueeView myAdMarqueeView, final List<MarqueeDataItem> list) {
        final int i = 0;
        if (list != null && (list.isEmpty() ^ true)) {
            if (!(myAdMarqueeView != null && myAdMarqueeView.m14582c())) {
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
                    C7261l.m1864d(inflate, "view");
                    myAdMarqueeView.m14584a(inflate);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.d.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C5378j.m7483e(myAdMarqueeView, list, i, view);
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
            myAdMarqueeView.m14581d();
        }
    }

    /* renamed from: e */
    public static final void m7483e(MyAdMarqueeView myAdMarqueeView, List list, int i, View view) {
        C5472d.f23102a.m7111b((Activity) myAdMarqueeView.getContext(), ((MarqueeDataItem) list.get(i)).getId());
        C5377i.m7503k(myAdMarqueeView.getContext(), ((MarqueeDataItem) list.get(i)).getUrl(), ((MarqueeDataItem) list.get(i)).getMsg());
    }

    /* renamed from: f */
    public static final void m7482f(final XBanner xBanner, List<AdDataItem> list, final int i) {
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
            xBanner.setOnItemClickListener(new XBanner.AbstractC6314c() { // from class: com.limit.cache.d.a
                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6314c
                /* renamed from: a */
                public final void mo4850a(XBanner xBanner2, Object obj, View view, int i2) {
                    C5378j.m7480h(xBanner, xBanner2, obj, view, i2);
                }
            });
        }
        if (xBanner != null) {
            xBanner.m4856u(new XBanner.AbstractC6315d() { // from class: com.limit.cache.d.c
                @Override // com.stx.xhb.xbanner.XBanner.AbstractC6315d
                /* renamed from: a */
                public final void mo4849a(XBanner xBanner2, Object obj, View view, int i2) {
                    C5378j.m7479i(i, xBanner2, obj, view, i2);
                }
            });
        }
        if (xBanner == null) {
            return;
        }
        xBanner.m4852y(R.layout.xbanner_item_image, list);
    }

    /* renamed from: g */
    public static /* synthetic */ void m7481g(XBanner xBanner, List list, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        m7482f(xBanner, list, i);
    }

    /* renamed from: h */
    public static final void m7480h(XBanner xBanner, XBanner xBanner2, Object obj, View view, int i) {
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.AdDataItem");
        AdDataItem adDataItem = (AdDataItem) obj;
        C5472d.f23102a.m7112a((Activity) xBanner.getContext(), adDataItem.getId());
        C5377i.m7502l(xBanner.getContext(), adDataItem.getUrl(), adDataItem.getTitle(), true);
    }

    /* renamed from: i */
    public static final void m7479i(int i, XBanner xBanner, Object obj, View view, int i2) {
        C7261l.m1863e(obj, "model");
        C7261l.m1863e(view, "view");
        ImageView imageView = (ImageView) view;
        if (i == 0) {
            C1445c.f6845a.m20702f(imageView, ((AdDataItem) obj).getPic());
        } else {
            C1445c.f6845a.m20704d(imageView, ((AdDataItem) obj).getPic(), new C3803r());
        }
    }
}
