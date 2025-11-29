package com.umeng.socialize.media;

import android.text.TextUtils;
import com.alipay.share.sdk.openapi.APImageObject;
import com.alipay.share.sdk.openapi.APMediaMessage;
import com.alipay.share.sdk.openapi.APTextObject;
import com.alipay.share.sdk.openapi.APWebPageObject;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;

/* renamed from: com.umeng.socialize.media.a */
/* loaded from: classes5.dex */
public class C16376a extends C16379d {
    public C16376a(ShareContent shareContent) {
        super(shareContent);
    }

    /* renamed from: a */
    public APMediaMessage m23088a() {
        APMediaMessage aPMediaMessage = new APMediaMessage();
        if (m23048m() == 16 && m23047n() != null) {
            C16385j n = m23047n();
            aPMediaMessage.mediaObject = m23084d();
            aPMediaMessage.title = m23069a(n);
            aPMediaMessage.description = m23064b(n);
            return m23087a(aPMediaMessage, n);
        } else if (m23048m() == 2 && m23044q() != null) {
            aPMediaMessage.mediaObject = m23085c();
            if (m23044q().mo23018c() == null) {
                return aPMediaMessage;
            }
            aPMediaMessage.thumbData = m23059c((AbstractC16378c) m23044q());
            return aPMediaMessage;
        } else if (m23048m() == 3 && m23044q() != null) {
            aPMediaMessage.mediaObject = m23085c();
            if (m23044q().mo23018c() == null) {
                return aPMediaMessage;
            }
            aPMediaMessage.thumbData = m23059c((AbstractC16378c) m23044q());
            return aPMediaMessage;
        } else if (m23048m() == 4 && m23043r() != null) {
            aPMediaMessage.mediaObject = m23083e();
            aPMediaMessage.title = m23069a((AbstractC16378c) m23043r());
            aPMediaMessage.description = m23064b((AbstractC16378c) m23043r());
            return m23087a(aPMediaMessage, m23043r());
        } else if (m23048m() == 8 && m23042s() != null) {
            aPMediaMessage.mediaObject = m23082f();
            aPMediaMessage.title = m23069a((AbstractC16378c) m23042s());
            aPMediaMessage.description = m23064b(m23042s());
            return m23087a(aPMediaMessage, m23042s());
        } else if (m23048m() != 1 || TextUtils.isEmpty(m23045p())) {
            C16504c.m22575c(C16508g.f51787t);
            return aPMediaMessage;
        } else {
            aPMediaMessage.mediaObject = m23086b();
            return aPMediaMessage;
        }
    }

    /* renamed from: b */
    public APTextObject m23086b() {
        APTextObject aPTextObject = new APTextObject();
        aPTextObject.text = m23045p();
        return aPTextObject;
    }

    /* renamed from: c */
    public APImageObject m23085c() {
        APImageObject aPImageObject = new APImageObject();
        if (m23044q().m23100i() == UMImage.f51167l) {
            aPImageObject.imageUrl = m23044q().m23098k();
        } else if (m23055f(m23044q())) {
            aPImageObject.imagePath = m23044q().m23099j().toString();
        } else {
            aPImageObject.imageData = m23057d(m23044q());
        }
        return aPImageObject;
    }

    /* renamed from: d */
    public APWebPageObject m23084d() {
        APWebPageObject aPWebPageObject = new APWebPageObject();
        if (TextUtils.isEmpty(m23047n().mo23075b())) {
            aPWebPageObject.webpageUrl = "https://open.alipay.com";
        } else {
            aPWebPageObject.webpageUrl = m23047n().mo23075b();
        }
        return aPWebPageObject;
    }

    /* renamed from: e */
    public APWebPageObject m23083e() {
        APWebPageObject aPWebPageObject = new APWebPageObject();
        if (TextUtils.isEmpty(m23043r().mo23075b())) {
            aPWebPageObject.webpageUrl = "https://open.alipay.com";
        } else {
            aPWebPageObject.webpageUrl = m23043r().mo23075b();
        }
        return aPWebPageObject;
    }

    /* renamed from: f */
    public APWebPageObject m23082f() {
        APWebPageObject aPWebPageObject = new APWebPageObject();
        if (TextUtils.isEmpty(m23042s().mo23075b())) {
            aPWebPageObject.webpageUrl = "https://open.alipay.com";
        } else {
            aPWebPageObject.webpageUrl = m23042s().mo23075b();
        }
        return aPWebPageObject;
    }

    /* renamed from: a */
    private APMediaMessage m23087a(APMediaMessage aPMediaMessage, AbstractC16378c cVar) {
        if (!(cVar == null || cVar.mo23018c() == null)) {
            if (cVar.mo23018c().mo23073d()) {
                aPMediaMessage.thumbUrl = cVar.mo23018c().m23098k();
            } else {
                aPMediaMessage.thumbData = m23059c(cVar);
            }
        }
        return aPMediaMessage;
    }
}
