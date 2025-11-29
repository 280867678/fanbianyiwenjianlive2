package com.umeng.p412qq.handler;

import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.media.AbstractC16378c;
import com.umeng.socialize.media.C16379d;
import com.umeng.socialize.media.C16384i;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.media.C16386k;
import com.umeng.socialize.utils.C16508g;
import java.util.ArrayList;

/* renamed from: com.umeng.qq.handler.UmengQZoneShareContent */
/* loaded from: classes5.dex */
public class UmengQZoneShareContent extends C16379d {

    /* renamed from: a */
    public ArrayList f50647a = new ArrayList();

    public UmengQZoneShareContent(ShareContent shareContent) {
        super(shareContent);
    }

    /* renamed from: a */
    public Bundle m23415a(String str) {
        Bundle bundle;
        if (m23048m() == 2 || m23048m() == 3) {
            bundle = m23411e();
            bundle.putString(QQConstant.f50569q, QQConstant.f50570r);
        } else if (m23048m() == 4) {
            bundle = m23412d();
            bundle.putString(QQConstant.f50569q, QQConstant.f50571s);
        } else if (m23048m() == 16) {
            bundle = m23413c();
            bundle.putString(QQConstant.f50569q, QQConstant.f50571s);
        } else if (m23048m() == 8) {
            bundle = m23414b();
            bundle.putString(QQConstant.f50569q, QQConstant.f50571s);
        } else {
            bundle = m23416a();
            bundle.putString(QQConstant.f50569q, QQConstant.f50570r);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString(QQConstant.f50561i, str);
        }
        return bundle;
    }

    /* renamed from: a */
    private Bundle m23416a() {
        Bundle bundle = new Bundle();
        bundle.putString(QQConstant.f50556d, m23045p());
        return bundle;
    }

    /* renamed from: b */
    private Bundle m23414b() {
        String str;
        C16384i s = m23042s();
        String str2 = null;
        if (s.mo23018c() == null) {
            str = null;
        } else if (s.mo23018c().m23099j() != null) {
            if (m23056e(s.mo23018c()) <= 0) {
                str2 = C16508g.f51777j;
            }
            str2 = s.mo23018c().m23099j().toString();
            str = str2;
        } else {
            str = C16508g.f51737E;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", m23061b(m23069a((AbstractC16378c) s), 200));
        bundle.putString(QQConstant.f50556d, m23061b(m23064b(s), 600));
        bundle.putString(QQConstant.f50554b, str2);
        if (!TextUtils.isEmpty(str2)) {
            this.f50647a.clear();
            this.f50647a.add(str2);
        }
        bundle.putStringArrayList("imageUrl", this.f50647a);
        bundle.putString(QQConstant.f50560h, s.mo23075b());
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: c */
    private Bundle m23413c() {
        String str;
        C16385j n = m23047n();
        String str2 = null;
        if (n.mo23018c() == null) {
            str = null;
        } else if (n.mo23018c().m23099j() != null) {
            if (m23056e(n.mo23018c()) <= 0) {
                str2 = C16508g.f51777j;
            }
            str2 = n.mo23018c().m23099j().toString();
            str = str2;
        } else {
            str = C16508g.f51737E;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", m23061b(m23069a(n), 200));
        bundle.putString(QQConstant.f50556d, m23061b(m23064b(n), 600));
        bundle.putString(QQConstant.f50554b, str2);
        if (!TextUtils.isEmpty(str2)) {
            this.f50647a.clear();
            this.f50647a.add(str2);
        }
        bundle.putStringArrayList("imageUrl", this.f50647a);
        bundle.putString(QQConstant.f50560h, n.mo23075b());
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: d */
    private Bundle m23412d() {
        String str;
        C16386k r = m23043r();
        String str2 = null;
        if (r.mo23018c() == null) {
            str = null;
        } else if (r.mo23018c().m23099j() != null) {
            if (m23056e(r.mo23018c()) <= 0) {
                str2 = C16508g.f51777j;
            }
            str2 = r.mo23018c().m23099j().toString();
            str = str2;
        } else {
            str = C16508g.f51737E;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", m23061b(m23069a((AbstractC16378c) r), 200));
        bundle.putString(QQConstant.f50556d, m23061b(m23064b((AbstractC16378c) r), 600));
        bundle.putString(QQConstant.f50554b, str2);
        if (!TextUtils.isEmpty(str2)) {
            this.f50647a.clear();
            this.f50647a.add(str2);
        }
        bundle.putStringArrayList("imageUrl", this.f50647a);
        bundle.putString(QQConstant.f50560h, r.m23009i());
        bundle.putString(QQConstant.f50562j, r.mo23075b());
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: e */
    private Bundle m23411e() {
        String str;
        Bundle bundle = new Bundle();
        String str2 = null;
        if (m23044q().m23099j() != null) {
            if (m23056e(m23044q()) <= 0) {
                str2 = C16508g.f51777j;
            }
            str = m23044q().m23099j().toString();
        } else {
            str2 = C16508g.f51737E;
            str = null;
        }
        bundle.putString(QQConstant.f50556d, m23045p());
        bundle.putString(QQConstant.f50554b, str);
        if (!TextUtils.isEmpty(str)) {
            this.f50647a.clear();
            this.f50647a.add(str);
        }
        bundle.putStringArrayList("imageUrl", this.f50647a);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("error", str2);
        }
        return bundle;
    }
}
