package com.umeng.socialize.p414a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.socialize.Config;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.SocializeException;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareConfig;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.C16298a;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.bean.UmengErrorCode;
import com.umeng.socialize.handler.UMMoreHandler;
import com.umeng.socialize.handler.UMSSOHandler;
import com.umeng.socialize.media.C16384i;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.media.C16386k;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.dplus.C16402b;
import com.umeng.socialize.net.dplus.p431a.C16400b;
import com.umeng.socialize.net.p430a.C16390c;
import com.umeng.socialize.net.utils.C16442a;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import com.umeng.socialize.utils.C16509h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.umeng.socialize.a.a */
/* loaded from: classes5.dex */
public final class C16277a {

    /* renamed from: b */
    private static final String f50729b = "umeng_share_platform";

    /* renamed from: c */
    private static final String f50730c = "share_action";

    /* renamed from: a */
    private SHARE_MEDIA f50731a;

    /* renamed from: h */
    private Context f50736h;

    /* renamed from: d */
    private String f50732d = "6.7.1";

    /* renamed from: e */
    private final Map<SHARE_MEDIA, UMSSOHandler> f50733e = new HashMap();

    /* renamed from: f */
    private final List<Pair<SHARE_MEDIA, String>> f50734f = new ArrayList();

    /* renamed from: g */
    private C16286a f50735g = new C16286a(this.f50733e);

    /* renamed from: i */
    private SparseArray<UMAuthListener> f50737i = new SparseArray<>();

    /* renamed from: j */
    private SparseArray<UMShareListener> f50738j = new SparseArray<>();

    /* renamed from: k */
    private SparseArray<UMAuthListener> f50739k = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.socialize.a.a$a */
    /* loaded from: classes5.dex */
    public static class C16286a {

        /* renamed from: a */
        private Map<SHARE_MEDIA, UMSSOHandler> f50764a;

        public C16286a(Map<SHARE_MEDIA, UMSSOHandler> map) {
            this.f50764a = map;
        }

        /* renamed from: a */
        private boolean m23324a(Context context) {
            if (context != null) {
                return true;
            }
            C16504c.m22578b("Context is null");
            return false;
        }

        /* renamed from: a */
        private boolean m23318a(SHARE_MEDIA share_media) {
            PlatformConfig.configs.get(share_media);
            if (this.f50764a.get(share_media) != null) {
                return true;
            }
            C16504c.m22565f(C16508g.m22512a(share_media), C16509h.f51830y);
            return false;
        }

        /* renamed from: a */
        public boolean m23322a(Context context, SHARE_MEDIA share_media) {
            if (!m23324a(context) || !m23318a(share_media)) {
                return false;
            }
            if (this.f50764a.get(share_media).mo22440d()) {
                return true;
            }
            C16504c.m22563h(share_media.toString() + C16508g.f51753U);
            return false;
        }

        /* renamed from: a */
        public boolean m23319a(ShareAction shareAction) {
            SHARE_MEDIA platform = shareAction.getPlatform();
            if (platform == null) {
                return false;
            }
            if ((platform != SHARE_MEDIA.SINA && platform != SHARE_MEDIA.QQ && platform != SHARE_MEDIA.WEIXIN) || PlatformConfig.configs.get(platform).isConfigured()) {
                return m23318a(platform);
            }
            C16504c.m22575c(C16508g.m22510a(C16508g.m22506b(platform), C16509h.f51801H));
            return false;
        }
    }

    public C16277a(Context context) {
        List<Pair<SHARE_MEDIA, String>> list = this.f50734f;
        list.add(new Pair<>(SHARE_MEDIA.LAIWANG, "com.umeng.socialize.handler.UMLWHandler"));
        list.add(new Pair<>(SHARE_MEDIA.LAIWANG_DYNAMIC, "com.umeng.socialize.handler.UMLWHandler"));
        list.add(new Pair<>(SHARE_MEDIA.SINA, "com.umeng.socialize.handler.SinaSimplyHandler"));
        list.add(new Pair<>(SHARE_MEDIA.PINTEREST, "com.umeng.socialize.handler.UMPinterestHandler"));
        list.add(new Pair<>(SHARE_MEDIA.QZONE, "com.umeng.qq.handler.UmengQZoneHandler"));
        list.add(new Pair<>(SHARE_MEDIA.QQ, "com.umeng.qq.handler.UmengQQHandler"));
        list.add(new Pair<>(SHARE_MEDIA.RENREN, "com.umeng.socialize.handler.RenrenSsoHandler"));
        list.add(new Pair<>(SHARE_MEDIA.TENCENT, "com.umeng.socialize.handler.TencentWBSsoHandler"));
        list.add(new Pair<>(SHARE_MEDIA.WEIXIN, "com.umeng.weixin.handler.UmengWXHandler"));
        list.add(new Pair<>(SHARE_MEDIA.WEIXIN_CIRCLE, "com.umeng.weixin.handler.UmengWXHandler"));
        list.add(new Pair<>(SHARE_MEDIA.WEIXIN_FAVORITE, "com.umeng.weixin.handler.UmengWXHandler"));
        list.add(new Pair<>(SHARE_MEDIA.YIXIN, "com.umeng.socialize.handler.UMYXHandler"));
        list.add(new Pair<>(SHARE_MEDIA.YIXIN_CIRCLE, "com.umeng.socialize.handler.UMYXHandler"));
        list.add(new Pair<>(SHARE_MEDIA.EMAIL, "com.umeng.socialize.handler.EmailHandler"));
        list.add(new Pair<>(SHARE_MEDIA.EVERNOTE, "com.umeng.socialize.handler.UMEvernoteHandler"));
        list.add(new Pair<>(SHARE_MEDIA.FACEBOOK, "com.umeng.socialize.handler.UMFacebookHandler"));
        list.add(new Pair<>(SHARE_MEDIA.FACEBOOK_MESSAGER, "com.umeng.socialize.handler.UMFacebookHandler"));
        list.add(new Pair<>(SHARE_MEDIA.FLICKR, "com.umeng.socialize.handler.UMFlickrHandler"));
        list.add(new Pair<>(SHARE_MEDIA.FOURSQUARE, "com.umeng.socialize.handler.UMFourSquareHandler"));
        list.add(new Pair<>(SHARE_MEDIA.GOOGLEPLUS, "com.umeng.socialize.handler.UMGooglePlusHandler"));
        list.add(new Pair<>(SHARE_MEDIA.INSTAGRAM, "com.umeng.socialize.handler.UMInstagramHandler"));
        list.add(new Pair<>(SHARE_MEDIA.KAKAO, "com.umeng.socialize.handler.UMKakaoHandler"));
        list.add(new Pair<>(SHARE_MEDIA.LINE, "com.umeng.socialize.handler.UMLineHandler"));
        list.add(new Pair<>(SHARE_MEDIA.LINKEDIN, "com.umeng.socialize.handler.UMLinkedInHandler"));
        list.add(new Pair<>(SHARE_MEDIA.POCKET, "com.umeng.socialize.handler.UMPocketHandler"));
        list.add(new Pair<>(SHARE_MEDIA.WHATSAPP, "com.umeng.socialize.handler.UMWhatsAppHandler"));
        list.add(new Pair<>(SHARE_MEDIA.YNOTE, "com.umeng.socialize.handler.UMYNoteHandler"));
        list.add(new Pair<>(SHARE_MEDIA.SMS, "com.umeng.socialize.handler.SmsHandler"));
        list.add(new Pair<>(SHARE_MEDIA.DOUBAN, "com.umeng.socialize.handler.DoubanHandler"));
        list.add(new Pair<>(SHARE_MEDIA.TUMBLR, "com.umeng.socialize.handler.UMTumblrHandler"));
        list.add(new Pair<>(SHARE_MEDIA.TWITTER, "com.umeng.socialize.handler.TwitterHandler"));
        list.add(new Pair<>(SHARE_MEDIA.ALIPAY, "com.umeng.socialize.handler.AlipayHandler"));
        list.add(new Pair<>(SHARE_MEDIA.MORE, "com.umeng.socialize.handler.UMMoreHandler"));
        list.add(new Pair<>(SHARE_MEDIA.DINGTALK, "com.umeng.socialize.handler.UMDingSSoHandler"));
        list.add(new Pair<>(SHARE_MEDIA.VKONTAKTE, "com.umeng.socialize.handler.UMVKHandler"));
        list.add(new Pair<>(SHARE_MEDIA.DROPBOX, "com.umeng.socialize.handler.UMDropBoxHandler"));
        this.f50736h = null;
        this.f50736h = context;
        m23339b();
    }

    /* renamed from: a */
    private UMAuthListener m23356a(final int i, final String str, final boolean z) {
        return new UMAuthListener() { // from class: com.umeng.socialize.a.a.5
            @Override // com.umeng.socialize.UMAuthListener
            public void onCancel(SHARE_MEDIA share_media, int i2) {
                UMAuthListener c = C16277a.this.m23331c(i);
                if (c != null) {
                    c.onCancel(share_media, i2);
                }
                if (C16502a.m22599a() != null) {
                    C16390c.m22991a(C16502a.m22599a(), share_media, C16398a.f51289W, z, "", str, null);
                }
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onComplete(SHARE_MEDIA share_media, int i2, Map<String, String> map) {
                UMAuthListener c = C16277a.this.m23331c(i);
                if (c != null) {
                    c.onComplete(share_media, i2, map);
                }
                if (C16502a.m22599a() != null) {
                    C16390c.m22991a(C16502a.m22599a(), share_media, C16398a.f51290X, z, "", str, C16277a.this.m23341a(share_media, map));
                }
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onError(SHARE_MEDIA share_media, int i2, Throwable th) {
                String str2;
                UMAuthListener c = C16277a.this.m23331c(i);
                if (c != null) {
                    c.onError(share_media, i2, th);
                }
                if (th != null) {
                    str2 = "error:" + th.getMessage();
                } else {
                    str2 = "error:null";
                }
                C16504c.m22575c(str2);
                if (C16502a.m22599a() != null && th != null) {
                    C16390c.m22991a(C16502a.m22599a(), share_media, C16398a.f51288V, z, th.getMessage(), str, null);
                }
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onStart(SHARE_MEDIA share_media) {
                UMAuthListener c = C16277a.this.m23331c(i);
                if (c != null) {
                    c.onStart(share_media);
                }
            }
        };
    }

    /* renamed from: a */
    private UMSSOHandler m23360a(int i) {
        int i2 = 10103;
        if (!(i == 10103 || i == 11101)) {
            i2 = i;
        }
        if (i == 64207 || i == 64206 || i == 64208) {
            i2 = C16298a.f50805g;
        }
        if (i == 32973 || i == 765) {
            i2 = C16298a.f50800b;
        }
        if (i == 5650) {
            i2 = C16298a.f50800b;
        }
        for (UMSSOHandler uMSSOHandler : this.f50733e.values()) {
            if (uMSSOHandler != null && i2 == uMSSOHandler.mo23128e()) {
                return uMSSOHandler;
            }
        }
        return null;
    }

    /* renamed from: a */
    private UMSSOHandler m23340a(String str) {
        UMSSOHandler uMSSOHandler;
        String str2;
        try {
            uMSSOHandler = (UMSSOHandler) Class.forName(str).newInstance();
        } catch (Exception unused) {
            uMSSOHandler = null;
        }
        if (uMSSOHandler == null) {
            if (str.contains("SinaSimplyHandler")) {
                Config.isUmengSina = false;
                str2 = "com.umeng.socialize.handler.SinaSsoHandler";
            } else if (str.contains("UmengQQHandler")) {
                Config.isUmengQQ = false;
                str2 = "com.umeng.socialize.handler.UMQQSsoHandler";
            } else if (str.contains("UmengQZoneHandler")) {
                Config.isUmengQQ = false;
                str2 = "com.umeng.socialize.handler.QZoneSsoHandler";
            } else if (str.contains("UmengWXHandler")) {
                Config.isUmengWx = false;
                str2 = "com.umeng.socialize.handler.UMWXHandler";
            }
            return m23340a(str2);
        }
        return uMSSOHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Map<String, String> m23341a(SHARE_MEDIA share_media, Map<String, String> map) {
        String str;
        String str2 = "";
        if (PlatformConfig.getPlatform(share_media) != null) {
            str2 = PlatformConfig.getPlatform(share_media).getAppid();
            str = PlatformConfig.getPlatform(share_media).getAppSecret();
        } else {
            str = str2;
        }
        map.put("aid", str2);
        map.put(C16398a.f51326u, str);
        return map;
    }

    /* renamed from: a */
    private synchronized void m23358a(int i, UMAuthListener uMAuthListener) {
        this.f50737i.put(i, uMAuthListener);
    }

    /* renamed from: a */
    private synchronized void m23357a(int i, UMShareListener uMShareListener) {
        this.f50738j.put(i, uMShareListener);
    }

    /* renamed from: a */
    private void m23350a(Dialog dialog) {
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m23347a(ShareContent shareContent) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        String sb4;
        StringBuilder sb5;
        C16504c.m22572d("sharetext=" + shareContent.mText);
        if (shareContent.mMedia != null) {
            if (shareContent.mMedia instanceof UMImage) {
                UMImage uMImage = (UMImage) shareContent.mMedia;
                if (uMImage.mo23073d()) {
                    sb4 = "urlimage=" + uMImage.m23098k() + " compressStyle=" + uMImage.f51172g + " isLoadImgByCompress=" + uMImage.f51171f + "  compressFormat=" + uMImage.f51173h;
                } else {
                    byte[] l = uMImage.m23097l();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("localimage=");
                    sb6.append(l == null ? 0 : l.length);
                    sb6.append(" compressStyle=");
                    sb6.append(uMImage.f51172g);
                    sb6.append(" isLoadImgByCompress=");
                    sb6.append(uMImage.f51171f);
                    sb6.append("  compressFormat=");
                    sb6.append(uMImage.f51173h);
                    sb4 = sb6.toString();
                }
                C16504c.m22572d(sb4);
                if (uMImage.mo23018c() != null) {
                    UMImage c = uMImage.mo23018c();
                    if (c.mo23073d()) {
                        sb5 = new StringBuilder();
                        sb5.append("urlthumbimage=");
                        sb5.append(c.m23098k());
                    } else {
                        sb5 = new StringBuilder();
                        sb5.append("localthumbimage=");
                        sb5.append(c.m23097l().length);
                    }
                    C16504c.m22572d(sb5.toString());
                }
            }
            if (shareContent.mMedia instanceof C16384i) {
                C16384i iVar = (C16384i) shareContent.mMedia;
                C16504c.m22572d("video=" + iVar.mo23075b());
                C16504c.m22572d("video title=" + iVar.m23072e());
                C16504c.m22572d("video desc=" + iVar.m23078a());
                if (TextUtils.isEmpty(iVar.mo23075b())) {
                    C16504c.m22575c(C16508g.m22513a(0));
                }
                if (iVar.mo23018c() != null) {
                    if (iVar.mo23018c().mo23073d()) {
                        sb3 = new StringBuilder();
                        sb3.append("urlthumbimage=");
                        sb3.append(iVar.mo23018c().m23098k());
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append("localthumbimage=");
                        sb3.append(iVar.mo23018c().m23097l());
                    }
                    C16504c.m22572d(sb3.toString());
                }
            }
            if (shareContent.mMedia instanceof C16386k) {
                C16386k kVar = (C16386k) shareContent.mMedia;
                C16504c.m22572d("music=" + kVar.mo23075b());
                C16504c.m22572d("music title=" + kVar.m23072e());
                C16504c.m22572d("music desc=" + kVar.m23078a());
                C16504c.m22572d("music target=" + kVar.m23009i());
                if (TextUtils.isEmpty(kVar.mo23075b())) {
                    C16504c.m22575c(C16508g.m22513a(1));
                }
                if (kVar.mo23018c() != null) {
                    if (kVar.mo23018c().mo23073d()) {
                        sb2 = new StringBuilder();
                        sb2.append("urlthumbimage=");
                        sb2.append(kVar.mo23018c().m23098k());
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append("localthumbimage=");
                        sb2.append(kVar.mo23018c().m23097l());
                    }
                    C16504c.m22572d(sb2.toString());
                }
            }
            if (shareContent.mMedia instanceof C16385j) {
                C16385j jVar = (C16385j) shareContent.mMedia;
                C16504c.m22572d("web=" + jVar.mo23075b());
                C16504c.m22572d("web title=" + jVar.m23072e());
                C16504c.m22572d("web desc=" + jVar.m23078a());
                if (jVar.mo23018c() != null) {
                    if (jVar.mo23018c().mo23073d()) {
                        sb = new StringBuilder();
                        sb.append("urlthumbimage=");
                        sb.append(jVar.mo23018c().m23098k());
                    } else {
                        sb = new StringBuilder();
                        sb.append("localthumbimage=");
                        sb.append(jVar.mo23018c().m23097l());
                    }
                    C16504c.m22572d(sb.toString());
                }
                if (TextUtils.isEmpty(jVar.mo23075b())) {
                    C16504c.m22575c(C16508g.m22513a(2));
                }
            }
        }
        if (shareContent.file != null) {
            C16504c.m22572d("file=" + shareContent.file.getName());
        }
    }

    /* renamed from: a */
    private void m23342a(SHARE_MEDIA share_media, UMAuthListener uMAuthListener, UMSSOHandler uMSSOHandler, String str) {
        if (!uMSSOHandler.mo23130b()) {
            int ordinal = share_media.ordinal();
            m23358a(ordinal, uMAuthListener);
            uMSSOHandler.mo22460a(m23356a(ordinal, str, uMSSOHandler.mo22444c()));
        }
    }

    /* renamed from: b */
    private SHARE_MEDIA m23338b(int i) {
        return (i == 10103 || i == 11101) ? SHARE_MEDIA.QQ : (i == 32973 || i == 765) ? SHARE_MEDIA.SINA : SHARE_MEDIA.QQ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m23339b() {
        UMSSOHandler uMSSOHandler;
        SHARE_MEDIA share_media;
        Map<SHARE_MEDIA, UMSSOHandler> map;
        String str;
        for (Pair<SHARE_MEDIA, String> pair : this.f50734f) {
            if (pair.first == SHARE_MEDIA.WEIXIN_CIRCLE || pair.first == SHARE_MEDIA.WEIXIN_FAVORITE) {
                map = this.f50733e;
                share_media = SHARE_MEDIA.WEIXIN;
            } else if (pair.first == SHARE_MEDIA.FACEBOOK_MESSAGER) {
                map = this.f50733e;
                share_media = SHARE_MEDIA.FACEBOOK;
            } else if (pair.first == SHARE_MEDIA.YIXIN_CIRCLE) {
                map = this.f50733e;
                share_media = SHARE_MEDIA.YIXIN;
            } else if (pair.first == SHARE_MEDIA.LAIWANG_DYNAMIC) {
                map = this.f50733e;
                share_media = SHARE_MEDIA.LAIWANG;
            } else {
                if (pair.first != SHARE_MEDIA.TENCENT) {
                    if (pair.first == SHARE_MEDIA.MORE) {
                        uMSSOHandler = new UMMoreHandler();
                        this.f50733e.put(pair.first, uMSSOHandler);
                    } else {
                        if (pair.first == SHARE_MEDIA.SINA) {
                            if (!Config.isUmengSina.booleanValue()) {
                                str = "com.umeng.socialize.handler.SinaSsoHandler";
                                uMSSOHandler = m23340a(str);
                            }
                        } else if (pair.first == SHARE_MEDIA.WEIXIN) {
                            if (!Config.isUmengWx.booleanValue()) {
                                str = "com.umeng.socialize.handler.UMWXHandler";
                                uMSSOHandler = m23340a(str);
                            }
                        } else if (pair.first == SHARE_MEDIA.QQ) {
                            if (!Config.isUmengQQ.booleanValue()) {
                                str = "com.umeng.socialize.handler.UMQQSsoHandler";
                                uMSSOHandler = m23340a(str);
                            }
                        } else if (pair.first == SHARE_MEDIA.QZONE && !Config.isUmengQQ.booleanValue()) {
                            str = "com.umeng.socialize.handler.QZoneSsoHandler";
                            uMSSOHandler = m23340a(str);
                        }
                        this.f50733e.put(pair.first, uMSSOHandler);
                    }
                }
                str = (String) pair.second;
                uMSSOHandler = m23340a(str);
                this.f50733e.put(pair.first, uMSSOHandler);
            }
            uMSSOHandler = map.get(share_media);
            this.f50733e.put(pair.first, uMSSOHandler);
        }
    }

    /* renamed from: b */
    private synchronized void m23337b(int i, UMAuthListener uMAuthListener) {
        this.f50739k.put(i, uMAuthListener);
    }

    /* renamed from: b */
    private void m23334b(Context context) {
        String a = C16506e.m22542a(context);
        if (TextUtils.isEmpty(a)) {
            throw new SocializeException(C16508g.m22510a(C16508g.f51763ad, C16509h.f51799F));
        } else if (C16442a.m22816a(a)) {
            throw new SocializeException(C16508g.m22510a(C16508g.f51763ad, C16509h.f51800G));
        } else if (C16442a.m22815b(a)) {
            throw new SocializeException(C16508g.m22510a(C16508g.f51763ad, C16509h.f51800G));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized UMAuthListener m23331c(int i) {
        UMAuthListener uMAuthListener;
        this.f50731a = null;
        uMAuthListener = this.f50737i.get(i, null);
        if (uMAuthListener != null) {
            this.f50737i.remove(i);
        }
        return uMAuthListener;
    }

    /* renamed from: c */
    private synchronized void m23332c() {
        this.f50737i.clear();
        this.f50738j.clear();
        this.f50739k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized UMAuthListener m23327d(int i) {
        UMAuthListener uMAuthListener;
        uMAuthListener = this.f50739k.get(i, null);
        if (uMAuthListener != null) {
            this.f50739k.remove(i);
        }
        return uMAuthListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public synchronized UMShareListener m23325e(int i) {
        UMShareListener uMShareListener;
        uMShareListener = this.f50738j.get(i, null);
        if (uMShareListener != null) {
            this.f50738j.remove(i);
        }
        return uMShareListener;
    }

    /* renamed from: a */
    public UMSSOHandler m23343a(SHARE_MEDIA share_media) {
        UMSSOHandler uMSSOHandler = this.f50733e.get(share_media);
        if (uMSSOHandler != null) {
            uMSSOHandler.mo22464a(this.f50736h, PlatformConfig.getPlatform(share_media));
        }
        return uMSSOHandler;
    }

    /* renamed from: a */
    public void m23361a() {
        m23332c();
        UMSSOHandler uMSSOHandler = this.f50733e.get(SHARE_MEDIA.SINA);
        if (uMSSOHandler != null) {
            uMSSOHandler.mo22434f();
        }
        UMSSOHandler uMSSOHandler2 = this.f50733e.get(SHARE_MEDIA.MORE);
        if (uMSSOHandler2 != null) {
            uMSSOHandler2.mo22434f();
        }
        UMSSOHandler uMSSOHandler3 = this.f50733e.get(SHARE_MEDIA.DINGTALK);
        if (uMSSOHandler3 != null) {
            uMSSOHandler3.mo22434f();
        }
        UMSSOHandler uMSSOHandler4 = this.f50733e.get(SHARE_MEDIA.WEIXIN);
        if (uMSSOHandler4 != null) {
            uMSSOHandler4.mo22434f();
        }
        UMSSOHandler uMSSOHandler5 = this.f50733e.get(SHARE_MEDIA.QQ);
        if (uMSSOHandler5 != null) {
            uMSSOHandler5.mo22434f();
        }
        this.f50731a = null;
        C16400b.m22945a(C16502a.m22599a()).m22946a();
    }

    /* renamed from: a */
    public void m23359a(int i, int i2, Intent intent) {
        UMSSOHandler a = m23360a(i);
        if (a != null) {
            a.mo23132a(i, i2, intent);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m23355a(Activity activity, int i, UMAuthListener uMAuthListener) {
        UMSSOHandler a = m23360a(i);
        if (a == null) {
            return;
        }
        if (i == 10103 || i == 11101) {
            a.mo22464a(activity, PlatformConfig.getPlatform(m23338b(i)));
            m23342a(SHARE_MEDIA.QQ, uMAuthListener, a, String.valueOf(System.currentTimeMillis()));
        }
    }

    /* renamed from: a */
    public void m23354a(Activity activity, Bundle bundle, UMAuthListener uMAuthListener) {
        SHARE_MEDIA convertToEmun;
        UMSSOHandler uMSSOHandler;
        if (bundle != null && uMAuthListener != null) {
            String string = bundle.getString(f50729b, null);
            if (bundle.getInt(f50730c, -1) == 0 && !TextUtils.isEmpty(string) && (convertToEmun = SHARE_MEDIA.convertToEmun(string)) != null) {
                if (convertToEmun == SHARE_MEDIA.QQ) {
                    uMSSOHandler = this.f50733e.get(convertToEmun);
                    uMSSOHandler.mo22464a(activity, PlatformConfig.getPlatform(convertToEmun));
                } else {
                    uMSSOHandler = m23343a(convertToEmun);
                }
                if (uMSSOHandler != null) {
                    m23342a(convertToEmun, uMAuthListener, uMSSOHandler, String.valueOf(System.currentTimeMillis()));
                }
            }
        }
    }

    /* renamed from: a */
    public void m23353a(Activity activity, final ShareAction shareAction, final UMShareListener uMShareListener) {
        Context context;
        String str;
        UMediaObject uMediaObject;
        String str2;
        m23334b(activity);
        WeakReference weakReference = new WeakReference(activity);
        if (this.f50735g.m23319a(shareAction)) {
            if (Config.DEBUG) {
                C16504c.m22572d("api version:" + this.f50732d);
                C16504c.m22572d("sharemedia=" + shareAction.getPlatform().toString());
                C16504c.m22572d(C16508g.f51758Z + shareAction.getShareContent().getShareType());
                m23347a(shareAction.getShareContent());
            }
            SHARE_MEDIA platform = shareAction.getPlatform();
            UMSSOHandler uMSSOHandler = this.f50733e.get(platform);
            uMSSOHandler.mo22464a((Context) weakReference.get(), PlatformConfig.getPlatform(platform));
            if (!platform.toString().equals("TENCENT") && !platform.toString().equals("RENREN") && !platform.toString().equals("DOUBAN")) {
                if (platform.toString().equals("WEIXIN")) {
                    context = (Context) weakReference.get();
                    str = shareAction.getShareContent().mText;
                    uMediaObject = shareAction.getShareContent().mMedia;
                    str2 = "wxsession";
                } else if (platform.toString().equals("WEIXIN_CIRCLE")) {
                    context = (Context) weakReference.get();
                    str = shareAction.getShareContent().mText;
                    uMediaObject = shareAction.getShareContent().mMedia;
                    str2 = "wxtimeline";
                } else if (platform.toString().equals("WEIXIN_FAVORITE")) {
                    context = (Context) weakReference.get();
                    str = shareAction.getShareContent().mText;
                    uMediaObject = shareAction.getShareContent().mMedia;
                    str2 = "wxfavorite";
                } else {
                    C16390c.m22990a((Context) weakReference.get(), platform.toString().toLowerCase(), shareAction.getShareContent().mText, shareAction.getShareContent().mMedia);
                }
                C16390c.m22990a(context, str2, str, uMediaObject);
            }
            final String valueOf = String.valueOf(System.currentTimeMillis());
            if (C16502a.m22599a() != null) {
                C16402b.m22929a(C16502a.m22599a(), shareAction.getShareContent(), uMSSOHandler.mo22444c(), platform, valueOf, shareAction.getShareContent().mMedia instanceof UMImage ? ((UMImage) shareAction.getShareContent().mMedia).m23095n() : false);
            }
            final int ordinal = platform.ordinal();
            m23357a(ordinal, uMShareListener);
            final UMShareListener uMShareListener2 = new UMShareListener() { // from class: com.umeng.socialize.a.a.6
                @Override // com.umeng.socialize.UMShareListener
                public void onCancel(SHARE_MEDIA share_media) {
                    if (C16502a.m22599a() != null) {
                        C16390c.m22994a(C16502a.m22599a(), share_media, C16398a.f51289W, "", valueOf);
                    }
                    UMShareListener e = C16277a.this.m23325e(ordinal);
                    if (e != null) {
                        e.onCancel(share_media);
                    }
                }

                @Override // com.umeng.socialize.UMShareListener
                public void onError(SHARE_MEDIA share_media, Throwable th) {
                    String str3;
                    if (!(C16502a.m22599a() == null || th == null)) {
                        C16390c.m22994a(C16502a.m22599a(), share_media, C16398a.f51288V, th.getMessage(), valueOf);
                    }
                    UMShareListener e = C16277a.this.m23325e(ordinal);
                    if (e != null) {
                        e.onError(share_media, th);
                    }
                    if (th != null) {
                        C16504c.m22575c("error:" + th.getMessage());
                        str3 = C16508g.f51757Y + C16509h.f51803J;
                    } else {
                        str3 = "error:null";
                    }
                    C16504c.m22575c(str3);
                }

                @Override // com.umeng.socialize.UMShareListener
                public void onResult(SHARE_MEDIA share_media) {
                    if (C16502a.m22599a() != null) {
                        C16390c.m22994a(C16502a.m22599a(), share_media, C16398a.f51290X, "", valueOf);
                    }
                    UMShareListener e = C16277a.this.m23325e(ordinal);
                    if (e != null) {
                        e.onResult(share_media);
                    }
                }

                @Override // com.umeng.socialize.UMShareListener
                public void onStart(SHARE_MEDIA share_media) {
                    UMShareListener e = C16277a.this.m23325e(ordinal);
                    if (e != null) {
                        e.onStart(share_media);
                    }
                }
            };
            if (!shareAction.getUrlValid()) {
                C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.a.a.7
                    @Override // java.lang.Runnable
                    public void run() {
                        UMShareListener uMShareListener3 = uMShareListener2;
                        SHARE_MEDIA platform2 = shareAction.getPlatform();
                        uMShareListener3.onError(platform2, new Throwable(UmengErrorCode.NotInstall.getMessage() + C16508g.f51760aa));
                    }
                });
                return;
            }
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.a.a.8
                @Override // java.lang.Runnable
                public void run() {
                    UMShareListener uMShareListener3 = uMShareListener;
                    if (uMShareListener3 != null) {
                        uMShareListener3.onStart(shareAction.getPlatform());
                    }
                }
            });
            uMSSOHandler.mo22461a(shareAction.getShareContent(), uMShareListener2);
        }
    }

    /* renamed from: a */
    public void m23351a(Activity activity, SHARE_MEDIA share_media, UMAuthListener uMAuthListener) {
        if (this.f50735g.m23322a(activity, share_media)) {
            if (uMAuthListener == null) {
                uMAuthListener = new UMAuthListener() { // from class: com.umeng.socialize.a.a.1
                    @Override // com.umeng.socialize.UMAuthListener
                    public void onCancel(SHARE_MEDIA share_media2, int i) {
                    }

                    @Override // com.umeng.socialize.UMAuthListener
                    public void onComplete(SHARE_MEDIA share_media2, int i, Map<String, String> map) {
                    }

                    @Override // com.umeng.socialize.UMAuthListener
                    public void onError(SHARE_MEDIA share_media2, int i, Throwable th) {
                    }

                    @Override // com.umeng.socialize.UMAuthListener
                    public void onStart(SHARE_MEDIA share_media2) {
                    }
                };
            }
            this.f50733e.get(share_media).mo22464a(activity, PlatformConfig.getPlatform(share_media));
            this.f50733e.get(share_media).mo22439d(uMAuthListener);
        }
    }

    /* renamed from: a */
    public void m23349a(Context context) {
        this.f50736h = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m23348a(Bundle bundle) {
        int i;
        String str;
        SHARE_MEDIA share_media = this.f50731a;
        if (share_media == null || !(share_media == SHARE_MEDIA.WEIXIN || this.f50731a == SHARE_MEDIA.QQ || this.f50731a == SHARE_MEDIA.SINA)) {
            str = "";
            i = -1;
        } else {
            str = this.f50731a.toString();
            i = 0;
        }
        bundle.putString(f50729b, str);
        bundle.putInt(f50730c, i);
        this.f50731a = null;
    }

    /* renamed from: a */
    public void m23346a(UMShareConfig uMShareConfig) {
        Map<SHARE_MEDIA, UMSSOHandler> map = this.f50733e;
        if (!(map == null || map.isEmpty())) {
            for (Map.Entry<SHARE_MEDIA, UMSSOHandler> entry : this.f50733e.entrySet()) {
                UMSSOHandler value = entry.getValue();
                if (value != null) {
                    value.m23131a(uMShareConfig);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m23352a(Activity activity, SHARE_MEDIA share_media) {
        if (!this.f50735g.m23322a(activity, share_media)) {
            return false;
        }
        this.f50733e.get(share_media).mo22464a(activity, PlatformConfig.getPlatform(share_media));
        return this.f50733e.get(share_media).mo22444c();
    }

    /* renamed from: b */
    public void m23335b(final Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (this.f50735g.m23322a(activity, share_media)) {
            UMSSOHandler uMSSOHandler = this.f50733e.get(share_media);
            uMSSOHandler.mo22464a(activity, PlatformConfig.getPlatform(share_media));
            final String valueOf = String.valueOf(System.currentTimeMillis());
            if (C16502a.m22599a() != null) {
                C16390c.m22995a(C16502a.m22599a(), share_media, valueOf);
            }
            final int ordinal = share_media.ordinal();
            m23337b(ordinal, uMAuthListener);
            UMAuthListener uMAuthListener2 = new UMAuthListener() { // from class: com.umeng.socialize.a.a.2
                @Override // com.umeng.socialize.UMAuthListener
                public void onCancel(SHARE_MEDIA share_media2, int i) {
                    UMAuthListener d = C16277a.this.m23327d(ordinal);
                    if (d != null) {
                        d.onCancel(share_media2, i);
                    }
                    if (C16502a.m22599a() != null) {
                        C16390c.m22993a(C16502a.m22599a(), share_media2, C16398a.f51289W, "", valueOf, null);
                    }
                }

                @Override // com.umeng.socialize.UMAuthListener
                public void onComplete(SHARE_MEDIA share_media2, int i, Map<String, String> map) {
                    UMAuthListener d = C16277a.this.m23327d(ordinal);
                    if (d != null) {
                        d.onComplete(share_media2, i, map);
                    }
                    if (C16502a.m22599a() != null) {
                        C16390c.m22993a(C16502a.m22599a(), share_media2, C16398a.f51290X, "", valueOf, map);
                    }
                }

                @Override // com.umeng.socialize.UMAuthListener
                public void onError(SHARE_MEDIA share_media2, int i, Throwable th) {
                    String str;
                    UMAuthListener d = C16277a.this.m23327d(ordinal);
                    if (d != null) {
                        d.onError(share_media2, i, th);
                    }
                    if (th != null) {
                        C16504c.m22583a(activity, C16508g.f51754V);
                        C16504c.m22575c(th.getMessage());
                        str = C16508g.f51757Y + C16509h.f51804K;
                    } else {
                        str = Constants.f8361n;
                    }
                    C16504c.m22575c(str);
                    if (C16502a.m22599a() != null && th != null) {
                        C16390c.m22993a(C16502a.m22599a(), share_media2, C16398a.f51288V, th.getMessage(), valueOf, null);
                    }
                }

                @Override // com.umeng.socialize.UMAuthListener
                public void onStart(SHARE_MEDIA share_media2) {
                    UMAuthListener d = C16277a.this.m23327d(ordinal);
                    if (d != null) {
                        d.onStart(share_media2);
                    }
                }
            };
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.a.a.3
                @Override // java.lang.Runnable
                public void run() {
                    uMAuthListener.onStart(share_media);
                }
            });
            uMSSOHandler.mo22443c(uMAuthListener2);
        }
    }

    /* renamed from: b */
    public boolean m23336b(Activity activity, SHARE_MEDIA share_media) {
        if (!this.f50735g.m23322a(activity, share_media)) {
            return false;
        }
        this.f50733e.get(share_media).mo22464a(activity, PlatformConfig.getPlatform(share_media));
        return this.f50733e.get(share_media).mo23126h();
    }

    /* renamed from: c */
    public String m23330c(Activity activity, SHARE_MEDIA share_media) {
        if (!this.f50735g.m23322a(activity, share_media)) {
            return "";
        }
        this.f50733e.get(share_media).mo22464a(activity, PlatformConfig.getPlatform(share_media));
        return this.f50733e.get(share_media).m23121o();
    }

    /* renamed from: c */
    public void m23329c(Activity activity, final SHARE_MEDIA share_media, final UMAuthListener uMAuthListener) {
        if (this.f50735g.m23322a(activity, share_media)) {
            UMSSOHandler uMSSOHandler = this.f50733e.get(share_media);
            uMSSOHandler.mo22464a(activity, PlatformConfig.getPlatform(share_media));
            String valueOf = String.valueOf(System.currentTimeMillis());
            if (C16502a.m22599a() != null) {
                C16390c.m22992a(C16502a.m22599a(), share_media, uMSSOHandler.m23121o(), uMSSOHandler.mo22444c(), valueOf);
            }
            int ordinal = share_media.ordinal();
            m23358a(ordinal, uMAuthListener);
            UMAuthListener a = m23356a(ordinal, valueOf, uMSSOHandler.mo22444c());
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.a.a.4
                @Override // java.lang.Runnable
                public void run() {
                    uMAuthListener.onStart(share_media);
                }
            });
            uMSSOHandler.mo22448b(a);
            this.f50731a = share_media;
        }
    }

    /* renamed from: d */
    public boolean m23326d(Activity activity, SHARE_MEDIA share_media) {
        if (!this.f50735g.m23322a(activity, share_media)) {
            return false;
        }
        this.f50733e.get(share_media).mo22464a(activity, PlatformConfig.getPlatform(share_media));
        return this.f50733e.get(share_media).mo22465a();
    }
}
