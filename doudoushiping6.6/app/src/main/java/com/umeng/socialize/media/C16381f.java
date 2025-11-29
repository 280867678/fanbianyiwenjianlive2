package com.umeng.socialize.media;

import android.text.TextUtils;
import com.sina.weibo.sdk.api.ImageObject;
import com.sina.weibo.sdk.api.MusicObject;
import com.sina.weibo.sdk.api.TextObject;
import com.sina.weibo.sdk.api.VideoObject;
import com.sina.weibo.sdk.api.WebpageObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.p421e.p426e.C16326a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;

/* renamed from: com.umeng.socialize.media.f */
/* loaded from: classes5.dex */
public class C16381f extends C16379d {
    public C16381f(ShareContent shareContent) {
        super(shareContent);
    }

    /* renamed from: a */
    private WeiboMultiMessage m23040a(WeiboMultiMessage weiboMultiMessage) {
        TextObject textObject;
        if (m23052i() == null || TextUtils.isEmpty(m23052i().m23078a())) {
            textObject = new TextObject();
            if (m23052i() != null && !TextUtils.isEmpty(m23052i().m23078a())) {
                textObject.text = m23066a(m23052i().m23078a(), 1024);
            }
        } else {
            if (!TextUtils.isEmpty(m23045p())) {
                textObject = m23039b();
            }
            return weiboMultiMessage;
        }
        weiboMultiMessage.textObject = textObject;
        return weiboMultiMessage;
    }

    /* renamed from: b */
    private TextObject m23039b() {
        TextObject textObject = new TextObject();
        textObject.text = m23066a(m23045p(), 1024);
        return textObject;
    }

    /* renamed from: b */
    private WeiboMultiMessage m23038b(WeiboMultiMessage weiboMultiMessage) {
        if (!(m23052i() == null || m23052i().mo23018c() == null)) {
            ImageObject imageObject = new ImageObject();
            if (m23055f(m23052i().mo23018c())) {
                imageObject.imagePath = m23052i().mo23018c().m23099j().toString();
            } else {
                imageObject.imageData = m23060c(m23052i().mo23018c());
            }
            weiboMultiMessage.imageObject = imageObject;
        }
        return weiboMultiMessage;
    }

    /* renamed from: c */
    private ImageObject m23037c() {
        ImageObject imageObject = new ImageObject();
        if (m23055f(m23044q())) {
            imageObject.imagePath = m23044q().m23099j().toString();
        } else {
            imageObject.imageData = m23060c(m23044q());
        }
        imageObject.thumbData = m23059c((AbstractC16378c) m23044q());
        imageObject.description = m23066a(m23045p(), 1024);
        return imageObject;
    }

    /* renamed from: d */
    private WebpageObject m23036d() {
        WebpageObject webpageObject = new WebpageObject();
        webpageObject.identify = C16326a.m23193a();
        webpageObject.title = m23069a(m23047n());
        webpageObject.description = m23064b(m23047n());
        if (m23047n().mo23018c() != null) {
            webpageObject.thumbData = m23059c(m23047n());
        } else {
            C16504c.m22575c(C16508g.f51741I);
        }
        webpageObject.actionUrl = m23047n().mo23075b();
        webpageObject.defaultText = m23066a(m23045p(), 1024);
        return webpageObject;
    }

    /* renamed from: e */
    private MusicObject m23035e() {
        MusicObject musicObject = new MusicObject();
        musicObject.identify = C16326a.m23193a();
        musicObject.title = m23069a((AbstractC16378c) m23043r());
        musicObject.description = m23064b((AbstractC16378c) m23043r());
        if (m23043r().mo23018c() != null) {
            musicObject.thumbData = m23059c(m23043r());
        } else {
            C16504c.m22575c(C16508g.f51741I);
        }
        musicObject.actionUrl = m23043r().mo23075b();
        if (!TextUtils.isEmpty(m23043r().m23004n())) {
            musicObject.dataUrl = m23043r().m23004n();
        }
        if (!TextUtils.isEmpty(m23043r().m23006l())) {
            musicObject.dataHdUrl = m23043r().m23006l();
        }
        if (!TextUtils.isEmpty(m23043r().m23005m())) {
            musicObject.h5Url = m23043r().m23005m();
        }
        musicObject.duration = m23043r().m23008j() > 0 ? m23043r().m23008j() : 10;
        musicObject.defaultText = m23066a(m23045p(), 1024);
        return musicObject;
    }

    /* renamed from: f */
    private VideoObject m23034f() {
        VideoObject videoObject = new VideoObject();
        videoObject.identify = C16326a.m23193a();
        videoObject.title = m23069a((AbstractC16378c) m23042s());
        videoObject.description = m23064b(m23042s());
        if (m23042s().mo23018c() != null) {
            videoObject.thumbData = m23059c(m23042s());
        } else {
            C16504c.m22575c(C16508g.f51741I);
        }
        videoObject.actionUrl = m23042s().mo23075b();
        if (!TextUtils.isEmpty(m23042s().m23022k())) {
            videoObject.dataUrl = m23042s().m23022k();
        }
        if (!TextUtils.isEmpty(m23042s().m23021l())) {
            videoObject.dataHdUrl = m23042s().m23021l();
        }
        if (!TextUtils.isEmpty(m23042s().m23020m())) {
            videoObject.h5Url = m23042s().m23020m();
        }
        videoObject.duration = m23042s().m23024i() > 0 ? m23042s().m23024i() : 10;
        if (!TextUtils.isEmpty(m23042s().m23078a())) {
            videoObject.description = m23042s().m23078a();
        }
        videoObject.defaultText = m23066a(m23045p(), 1024);
        return videoObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
        if (android.text.TextUtils.isEmpty(m23045p()) == false) goto L18;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.sina.weibo.sdk.api.WeiboMultiMessage m23041a() {
        /*
            r3 = this;
            com.sina.weibo.sdk.api.WeiboMultiMessage r0 = new com.sina.weibo.sdk.api.WeiboMultiMessage
            r0.<init>()
            int r1 = r3.m23048m()
            r2 = 2
            if (r1 == r2) goto L3f
            int r1 = r3.m23048m()
            r2 = 3
            if (r1 != r2) goto L14
            goto L3f
        L14:
            int r1 = r3.m23048m()
            r2 = 16
            if (r1 != r2) goto L26
            com.sina.weibo.sdk.api.WebpageObject r1 = r3.m23036d()
        L20:
            r0.mediaObject = r1
            r3.m23040a(r0)
            goto L55
        L26:
            int r1 = r3.m23048m()
            r2 = 4
            if (r1 != r2) goto L32
            com.sina.weibo.sdk.api.MusicObject r1 = r3.m23035e()
            goto L20
        L32:
            int r1 = r3.m23048m()
            r2 = 8
            if (r1 != r2) goto L4f
            com.sina.weibo.sdk.api.VideoObject r1 = r3.m23034f()
            goto L20
        L3f:
            com.sina.weibo.sdk.api.ImageObject r1 = r3.m23037c()
            r0.imageObject = r1
            java.lang.String r1 = r3.m23045p()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L55
        L4f:
            com.sina.weibo.sdk.api.TextObject r1 = r3.m23039b()
            r0.textObject = r1
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.media.C16381f.m23041a():com.sina.weibo.sdk.api.WeiboMultiMessage");
    }
}
