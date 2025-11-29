package p067e.slzhibo.library.ui.view.custom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$layout;
import p067e.slzhibo.library.ui.view.widget.guideview.Component;

/* renamed from: e.t.a.h.f.a.t1 */
/* loaded from: classes2.dex */
public class GuideRatingComponent implements Component {
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p385q.Component
    /* renamed from: a */
    public int mo2147a() {
        return 4;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p385q.Component
    /* renamed from: a */
    public View mo2146a(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(R$layout.fq_view_guide_rate, (ViewGroup) null);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p385q.Component
    /* renamed from: b */
    public int mo2145b() {
        return -10;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p385q.Component
    /* renamed from: c */
    public int mo2144c() {
        return 20;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p385q.Component
    /* renamed from: d */
    public int mo2143d() {
        return 48;
    }
}
