package com.limit.shortvideo.common;

import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p352dc.MyShortVideoData;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p244l.p245a.C3176a;
import p063c.p244l.p245a.C3177b;
import p063c.p244l.p245a.C3178c;
import p063c.p244l.p245a.C3179d;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MyShortVideoAdapter extends BaseQuickAdapter<MyShortVideoData, BaseViewHolder> {

    /* renamed from: a */
    private final int f25376a;

    /* renamed from: b */
    private final int f25377b = 1;

    /* renamed from: c */
    private final int f25378c = 2;

    /* renamed from: d */
    private final int f25379d = 3;

    public MyShortVideoAdapter() {
        super(C3178c.f13214b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyShortVideoData myShortVideoData) {
        boolean m2274A;
        String str;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(myShortVideoData, "item");
        baseViewHolder.setText(C3177b.f13201f, myShortVideoData.getName());
        baseViewHolder.setText(C3177b.f13202g, myShortVideoData.getCreate_time());
        baseViewHolder.setGone(C3177b.f13207l, myShortVideoData.is_top() == 1);
        if (TextUtils.isEmpty(myShortVideoData.getAddress())) {
            baseViewHolder.setVisible(C3177b.f13206k, false);
        } else {
            int i = C3177b.f13206k;
            baseViewHolder.setVisible(i, true);
            baseViewHolder.setText(i, myShortVideoData.getAddress());
        }
        int status = myShortVideoData.getStatus();
        if (status == this.f25376a) {
            baseViewHolder.setGone(C3177b.f13197b, true);
            baseViewHolder.setGone(C3177b.f13205j, false);
            baseViewHolder.setGone(C3177b.f13200e, false);
            baseViewHolder.setText(C3177b.f13208m, this.mContext.getString(C3179d.f13218c));
        } else if (status == this.f25377b) {
            baseViewHolder.setGone(C3177b.f13197b, false);
            int i2 = C3177b.f13205j;
            baseViewHolder.setGone(i2, false);
            baseViewHolder.setGone(i2, true);
            int i3 = C3177b.f13200e;
            baseViewHolder.setGone(i3, true);
            baseViewHolder.setText(i2, String.valueOf(myShortVideoData.getLike()));
            baseViewHolder.setText(i3, String.valueOf(myShortVideoData.getComment()));
        } else {
            if (status == this.f25378c || status == this.f25379d) {
                baseViewHolder.setGone(C3177b.f13197b, true);
                baseViewHolder.setText(C3177b.f13208m, C3179d.f13219d);
                baseViewHolder.setGone(C3177b.f13205j, false);
                baseViewHolder.setGone(C3177b.f13200e, false);
            }
        }
        int i4 = C3177b.f13199d;
        baseViewHolder.addOnClickListener(i4);
        ImageView imageView = (ImageView) baseViewHolder.getView(i4);
        if (!TextUtils.isEmpty(myShortVideoData.getVideo_img())) {
            C1457d.f6844a.m21748c(imageView, myShortVideoData.getVideo_img(), C3176a.f13193a, new C3852i());
        } else {
            String valueOf = String.valueOf(C1495y.f6883a.m21627a(C7603l.m1974k(myShortVideoData.getName(), myShortVideoData.getVideo_time()), ""));
            if (!TextUtils.isEmpty(valueOf)) {
                C1457d.C1458a c1458a = C1457d.f6844a;
                C7603l.m1981d(imageView, "publishImage");
                c1458a.m21738m(valueOf, imageView);
            } else {
                try {
                    String url_path = myShortVideoData.getUrl_path();
                    Boolean bool = null;
                    if (url_path != null) {
                        m2274A = C7464p.m2274A(url_path, "http", false, 2, null);
                        bool = Boolean.valueOf(m2274A);
                    }
                    C7603l.m1982c(bool);
                    if (bool.booleanValue()) {
                        str = myShortVideoData.getUrl_path();
                    } else {
                        str = C3182c.m15946e() + '/' + ((Object) myShortVideoData.getUrl_path());
                    }
                    C1457d.C1458a c1458a2 = C1457d.f6844a;
                    C7603l.m1981d(imageView, "publishImage");
                    c1458a2.m21738m(str, imageView);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        baseViewHolder.addOnClickListener(C3177b.f13196a);
    }
}
