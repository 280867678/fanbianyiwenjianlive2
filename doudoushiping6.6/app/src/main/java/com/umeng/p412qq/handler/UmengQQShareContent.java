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

/* renamed from: com.umeng.qq.handler.UmengQQShareContent */
/* loaded from: classes5.dex */
public class UmengQQShareContent extends C16379d {
    public UmengQQShareContent(ShareContent shareContent) {
        super(shareContent);
    }

    /* renamed from: a */
    public Bundle m23425a(boolean z, String str) {
        Bundle bundle;
        if (m23048m() == 2 || m23048m() == 3) {
            bundle = m23421e();
        } else if (m23048m() == 4) {
            bundle = m23422d();
        } else if (m23048m() == 16) {
            bundle = m23423c();
        } else if (m23048m() == 8) {
            bundle = m23424b();
        } else {
            bundle = m23426a();
            bundle.putString("error", C16508g.m22507a(false, "text"));
        }
        if (z) {
            bundle.putInt(QQConstant.f50566n, 2);
        } else {
            bundle.putInt(QQConstant.f50566n, 1);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString(QQConstant.f50561i, str);
        }
        return bundle;
    }

    /* renamed from: a */
    private Bundle m23426a() {
        Bundle bundle = new Bundle();
        bundle.putString(QQConstant.f50556d, m23045p());
        bundle.putInt(QQConstant.f50563k, 1);
        return bundle;
    }

    /* renamed from: b */
    private Bundle m23424b() {
        String str;
        C16384i s = m23042s();
        String str2 = null;
        if (s.mo23018c() == null) {
            str = null;
        } else if (s.mo23018c().m23099j() != null) {
            if (m23056e(s.mo23018c()) <= 0) {
                str2 = C16508g.f51776i;
            }
            str2 = s.mo23018c().m23099j().toString();
            str = str2;
        } else {
            str = C16508g.f51737E;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", m23061b(m23069a((AbstractC16378c) s), 45));
        bundle.putString(QQConstant.f50556d, m23061b(m23064b(s), 60));
        bundle.putString("imageUrl", "");
        bundle.putString(QQConstant.f50554b, str2);
        bundle.putInt(QQConstant.f50563k, 1);
        bundle.putString(QQConstant.f50560h, s.mo23075b());
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: c */
    private Bundle m23423c() {
        String str;
        C16385j n = m23047n();
        String str2 = null;
        if (n.mo23018c() == null) {
            str = null;
        } else if (n.mo23018c().m23099j() != null) {
            if (m23056e(n.mo23018c()) <= 0) {
                str2 = C16508g.f51776i;
            }
            str2 = n.mo23018c().m23099j().toString();
            str = str2;
        } else {
            str = C16508g.f51737E;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", m23061b(m23069a(n), 45));
        bundle.putString(QQConstant.f50556d, m23061b(m23064b(n), 60));
        bundle.putString("imageUrl", "");
        bundle.putString(QQConstant.f50554b, str2);
        bundle.putInt(QQConstant.f50563k, 1);
        bundle.putString(QQConstant.f50560h, n.mo23075b());
        if (TextUtils.isEmpty(m23047n().mo23075b())) {
            bundle.putString("error", C16508g.f51739G);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: d */
    private Bundle m23422d() {
        String str;
        C16386k r = m23043r();
        String str2 = null;
        if (r.mo23018c() == null) {
            str = null;
        } else if (r.mo23018c().m23099j() != null) {
            if (m23056e(r.mo23018c()) <= 0) {
                str2 = C16508g.f51776i;
            }
            str2 = r.mo23018c().m23099j().toString();
            str = str2;
        } else {
            str = C16508g.f51737E;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", m23061b(m23069a((AbstractC16378c) r), 45));
        bundle.putString(QQConstant.f50556d, m23061b(m23064b((AbstractC16378c) r), 60));
        bundle.putString("imageUrl", "");
        bundle.putString(QQConstant.f50554b, str2);
        bundle.putInt(QQConstant.f50563k, 2);
        bundle.putString(QQConstant.f50560h, r.m23009i());
        bundle.putString(QQConstant.f50562j, r.mo23075b());
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: e */
    private Bundle m23421e() {
        String str;
        Bundle bundle = new Bundle();
        String str2 = null;
        if (m23044q() == null || m23044q().m23099j() == null) {
            str2 = C16508g.f51737E;
            str = null;
        } else {
            if (m23056e(m23044q()) <= 0) {
                str2 = C16508g.f51777j;
            }
            str = m23044q().m23099j().toString();
        }
        bundle.putString(QQConstant.f50556d, m23045p());
        bundle.putString(QQConstant.f50554b, str);
        bundle.putInt(QQConstant.f50563k, 5);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("error", str2);
        }
        return bundle;
    }
}
