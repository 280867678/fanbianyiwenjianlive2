package com.umeng.weixin.handler;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.p387mm.opensdk.modelmsg.WXMediaMessage;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.media.AbstractC16378c;
import com.umeng.socialize.media.C16379d;
import com.umeng.socialize.media.C16382g;
import com.umeng.socialize.media.C16383h;
import com.umeng.socialize.media.C16384i;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.media.C16386k;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;

/* renamed from: com.umeng.weixin.handler.s */
/* loaded from: classes5.dex */
public class C16550s extends C16379d {
    public C16550s(ShareContent shareContent) {
        super(shareContent);
    }

    /* renamed from: b */
    private Bundle m22403b() {
        Bundle bundle = new Bundle();
        bundle.putInt("_wxobject_sdkVer", 0);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", 1);
        bundle.putString("_wxobject_description", m23058c(m23045p()));
        bundle.putByteArray("_wxobject_thumbdata", null);
        bundle.putInt("_wxapi_command_type", 2);
        bundle.putString("_wxobject_title", null);
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString("_wxtextobject_text", m23045p());
        bundle.putString(WXMediaMessage.Builder.KEY_IDENTIFIER, "com.tencent.mm.sdk.openapi.WXTextObject");
        if (TextUtils.isEmpty(m23045p())) {
            bundle.putString("error", C16508g.f51750R);
        }
        if (m23045p().length() > 10240) {
            bundle.putString("error", C16508g.f51751S);
        }
        return bundle;
    }

    /* renamed from: c */
    private Bundle m22402c() {
        C16382g h = m23053h();
        String file = (h == null || h.m23099j() == null) ? "" : h.m23099j().toString();
        if (h != null && h.mo23018c() == null) {
            C16504c.m22575c(C16508g.f51748P);
        }
        byte[] c = m23059c((AbstractC16378c) h);
        Bundle bundle = new Bundle();
        bundle.putInt("_wxobject_sdkVer", 0);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", 8);
        bundle.putString("_wxobject_description", m23045p());
        bundle.putByteArray("_wxobject_thumbdata", c);
        bundle.putString("_wxemojiobject_emojiPath", file);
        bundle.putInt("_wxapi_command_type", 2);
        bundle.putString("_wxobject_title", null);
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString(WXMediaMessage.Builder.KEY_IDENTIFIER, "com.tencent.mm.sdk.openapi.WXEmojiObject");
        if (!TextUtils.isEmpty("")) {
            bundle.putString("error", "");
        }
        return bundle;
    }

    /* renamed from: d */
    private Bundle m22401d() {
        C16386k r = m23043r();
        String b = TextUtils.isEmpty(r.m23009i()) ? r.mo23075b() : r.m23009i();
        String b2 = r.mo23075b();
        String n = !TextUtils.isEmpty(r.m23004n()) ? r.m23004n() : null;
        String k = !TextUtils.isEmpty(r.m23007k()) ? r.m23007k() : null;
        String a = m23069a((AbstractC16378c) r);
        String b3 = m23064b((AbstractC16378c) r);
        byte[] c = m23059c(r);
        String str = (c == null || c.length <= 0) ? C16508g.f51776i : "";
        Bundle bundle = new Bundle();
        bundle.putInt("_wxobject_sdkVer", 0);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", 3);
        bundle.putString("_wxobject_description", b3);
        bundle.putByteArray("_wxobject_thumbdata", c);
        bundle.putInt("_wxapi_command_type", 2);
        bundle.putString("_wxobject_title", a);
        bundle.putString("_wxmusicobject_musicUrl", b);
        bundle.putString("_wxmusicobject_musicLowBandUrl", k);
        bundle.putString("_wxmusicobject_musicDataUrl", b2);
        bundle.putString("_wxmusicobject_musicLowBandDataUrl", n);
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString("_wxtextobject_text", b3);
        bundle.putString(WXMediaMessage.Builder.KEY_IDENTIFIER, "com.tencent.mm.sdk.openapi.WXMusicObject");
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: e */
    private Bundle m22400e() {
        C16384i s = m23042s();
        String b = s.mo23075b();
        String j = !TextUtils.isEmpty(s.m23023j()) ? s.m23023j() : null;
        String a = m23069a((AbstractC16378c) s);
        String b2 = m23064b(s);
        byte[] c = m23059c(s);
        String str = (c == null || c.length <= 0) ? C16508g.f51776i : "";
        Bundle bundle = new Bundle();
        bundle.putInt("_wxobject_sdkVer", 0);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", 4);
        bundle.putString("_wxobject_description", b2);
        bundle.putByteArray("_wxobject_thumbdata", c);
        bundle.putInt("_wxapi_command_type", 2);
        bundle.putString("_wxobject_title", a);
        bundle.putString("_wxvideoobject_videoUrl", b);
        bundle.putString("_wxvideoobject_videoLowBandUrl", j);
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString("_wxtextobject_text", b2);
        bundle.putString(WXMediaMessage.Builder.KEY_IDENTIFIER, "com.tencent.mm.sdk.openapi.WXVideoObject");
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("error", str);
        }
        return bundle;
    }

    /* renamed from: f */
    private Bundle m22399f() {
        String str;
        UMImage q = m23044q();
        byte[] l = q.m23097l();
        if (m23055f(q)) {
            str = q.m23099j().toString();
        } else {
            l = m23057d(q);
            str = "";
        }
        byte[] b = m23065b(q);
        Bundle bundle = new Bundle();
        bundle.putInt("_wxobject_sdkVer", 0);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", 2);
        bundle.putString("_wxobject_description", m23045p());
        bundle.putByteArray("_wxobject_thumbdata", b);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("_wximageobject_imagePath", str);
            bundle.putByteArray("_wximageobject_imageData", null);
        } else {
            bundle.putByteArray("_wximageobject_imageData", l);
            bundle.putString("_wximageobject_imagePath", str);
        }
        bundle.putInt("_wxapi_command_type", 2);
        bundle.putString("_wxobject_title", null);
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString(WXMediaMessage.Builder.KEY_IDENTIFIER, "com.tencent.mm.sdk.openapi.WXImageObject");
        if (!TextUtils.isEmpty("")) {
            bundle.putString("error", "");
        }
        return bundle;
    }

    /* renamed from: t */
    private Bundle m22398t() {
        C16385j n = m23047n();
        String a = m23069a(n);
        byte[] c = m23059c(n);
        if (c == null || c.length <= 0) {
            C16504c.m22575c(C16508g.f51776i);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("_wxobject_sdkVer", 0);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", 5);
        bundle.putString("_wxobject_description", m23064b(n));
        bundle.putByteArray("_wxobject_thumbdata", c);
        bundle.putInt("_wxapi_command_type", 2);
        bundle.putString("_wxobject_title", a);
        bundle.putString("_wxwebpageobject_webpageUrl", n.mo23075b());
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString("_wxtextobject_text", m23064b(n));
        bundle.putString("_wxobject_description", m23064b(n));
        bundle.putString(WXMediaMessage.Builder.KEY_IDENTIFIER, "com.tencent.mm.sdk.openapi.WXWebpageObject");
        bundle.putString("_wxwebpageobject_extInfo", null);
        bundle.putString("_wxwebpageobject_canvaspagexml", null);
        if (TextUtils.isEmpty(n.mo23075b())) {
            bundle.putString("error", C16508g.f51739G);
        }
        if (n.mo23075b().length() > 10240) {
            bundle.putString("error", C16508g.f51752T);
        }
        if (!TextUtils.isEmpty("")) {
            bundle.putString("error", "");
        }
        return bundle;
    }

    /* renamed from: u */
    private Bundle m22397u() {
        StringBuilder sb;
        String str;
        C16383h o = m23046o();
        String a = m23069a(o);
        byte[] c = m23059c(o);
        if (c == null || c.length <= 0) {
            C16504c.m22575c(C16508g.f51776i);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("_wxobject_sdkVer", 0);
        bundle.putInt("_wxapi_sendmessagetowx_req_media_type", 36);
        String j = o.m23030j();
        if (!TextUtils.isEmpty(j)) {
            String[] split = j.split("\\?");
            if (split.length > 1) {
                sb = new StringBuilder();
                sb.append(split[0]);
                sb.append(".html?");
                str = split[1];
            } else {
                sb = new StringBuilder();
                sb.append(split[0]);
                str = ".html";
            }
            sb.append(str);
            bundle.putString("_wxminiprogram_path", sb.toString());
        }
        bundle.putString("_wxobject_description", m23064b(o));
        bundle.putByteArray("_wxobject_thumbdata", c);
        bundle.putInt("_wxapi_command_type", 2);
        bundle.putString("_wxminiprogram_username", o.m23031i() + "@app");
        bundle.putString("_wxobject_title", a);
        bundle.putString("_wxminiprogram_webpageurl", o.mo23075b());
        bundle.putString("_wxapi_basereq_openid", null);
        bundle.putString(WXMediaMessage.Builder.KEY_IDENTIFIER, "com.tencent.mm.sdk.openapi.WXMiniProgramObject");
        if (TextUtils.isEmpty(o.mo23075b())) {
            bundle.putString("error", C16508g.f51739G);
        }
        if (o.mo23075b().length() > 10240) {
            bundle.putString("error", C16508g.f51752T);
        }
        if (!TextUtils.isEmpty("")) {
            bundle.putString("error", "");
        }
        if (TextUtils.isEmpty(o.m23030j())) {
            bundle.putString("error", "UMMin path is null");
        }
        if (TextUtils.isEmpty(o.mo23075b())) {
            bundle.putString("error", "UMMin url is null");
        }
        return bundle;
    }

    /* renamed from: a */
    public Bundle m22404a() {
        Bundle f = (m23048m() == 2 || m23048m() == 3) ? m22399f() : m23048m() == 16 ? m22398t() : m23048m() == 4 ? m22401d() : m23048m() == 8 ? m22400e() : m23048m() == 64 ? m22402c() : m23048m() == 128 ? m22397u() : m22403b();
        f.putString("_wxobject_message_action", null);
        f.putString("_wxobject_message_ext", null);
        f.putString("_wxobject_mediatagname", null);
        return f;
    }
}
