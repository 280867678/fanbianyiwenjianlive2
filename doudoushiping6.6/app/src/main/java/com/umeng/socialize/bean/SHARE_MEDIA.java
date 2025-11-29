package com.umeng.socialize.bean;

import android.text.TextUtils;
import com.tencent.p387mm.opensdk.constants.ConstantsAPI;
import com.umeng.p412qq.handler.QQConstant;
import com.umeng.socialize.Config;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.shareboard.C16458d;

/* loaded from: classes3.dex */
public enum SHARE_MEDIA {
    GOOGLEPLUS,
    GENERIC,
    SMS,
    EMAIL,
    SINA,
    QZONE,
    QQ,
    RENREN,
    WEIXIN,
    WEIXIN_CIRCLE,
    WEIXIN_FAVORITE,
    TENCENT,
    DOUBAN,
    FACEBOOK,
    FACEBOOK_MESSAGER,
    TWITTER,
    LAIWANG,
    LAIWANG_DYNAMIC,
    YIXIN,
    YIXIN_CIRCLE,
    INSTAGRAM,
    PINTEREST,
    EVERNOTE,
    POCKET,
    LINKEDIN,
    FOURSQUARE,
    YNOTE,
    WHATSAPP,
    LINE,
    FLICKR,
    TUMBLR,
    ALIPAY,
    KAKAO,
    DROPBOX,
    VKONTAKTE,
    DINGTALK,
    MORE;

    public static SHARE_MEDIA convertToEmun(String str) {
        SHARE_MEDIA[] values;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equals("wxtimeline")) {
            return WEIXIN_CIRCLE;
        }
        if (str.equals("wxsession")) {
            return WEIXIN;
        }
        for (SHARE_MEDIA share_media : values()) {
            if (share_media.toString().trim().equals(str)) {
                return share_media;
            }
        }
        return null;
    }

    public static C16458d createSnsPlatform(String str, String str2, String str3, String str4, int i) {
        C16458d dVar = new C16458d();
        dVar.f51602b = str;
        dVar.f51603c = str3;
        dVar.f51604d = str4;
        dVar.f51605e = i;
        dVar.f51601a = str2;
        return dVar;
    }

    public C16458d toSnsPlatform() {
        C16458d dVar = new C16458d();
        if (toString().equals("QQ")) {
            dVar.f51602b = C16299b.f50835f;
            dVar.f51603c = "umeng_socialize_qq";
            dVar.f51604d = "umeng_socialize_qq";
            dVar.f51605e = 0;
            dVar.f51601a = "qq";
        } else if (toString().equals("SMS")) {
            dVar.f51602b = C16299b.f50831b;
            dVar.f51603c = "umeng_socialize_sms";
            dVar.f51604d = "umeng_socialize_sms";
            dVar.f51605e = 1;
            dVar.f51601a = "sms";
        } else if (toString().equals("GOOGLEPLUS")) {
            dVar.f51602b = C16299b.f50830a;
            dVar.f51603c = "umeng_socialize_google";
            dVar.f51604d = "umeng_socialize_google";
            dVar.f51605e = 0;
            dVar.f51601a = "gooleplus";
        } else if (!toString().equals("GENERIC")) {
            if (toString().equals("EMAIL")) {
                dVar.f51602b = C16299b.f50832c;
                dVar.f51603c = "umeng_socialize_gmail";
                dVar.f51604d = "umeng_socialize_gmail";
                dVar.f51605e = 2;
                dVar.f51601a = "email";
            } else if (toString().equals("SINA")) {
                dVar.f51602b = C16299b.f50833d;
                dVar.f51603c = "umeng_socialize_sina";
                dVar.f51604d = "umeng_socialize_sina";
                dVar.f51605e = 0;
                dVar.f51601a = "sina";
            } else if (toString().equals("QZONE")) {
                dVar.f51602b = C16299b.f50834e;
                dVar.f51603c = "umeng_socialize_qzone";
                dVar.f51604d = "umeng_socialize_qzone";
                dVar.f51605e = 0;
                dVar.f51601a = QQConstant.f50571s;
            } else if (toString().equals("RENREN")) {
                dVar.f51602b = C16299b.f50836g;
                dVar.f51603c = "umeng_socialize_renren";
                dVar.f51604d = "umeng_socialize_renren";
                dVar.f51605e = 0;
                dVar.f51601a = "renren";
            } else if (toString().equals("WEIXIN")) {
                dVar.f51602b = C16299b.f50837h;
                dVar.f51603c = "umeng_socialize_wechat";
                dVar.f51604d = "umeng_socialize_weichat";
                dVar.f51605e = 0;
                dVar.f51601a = ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE;
            } else if (toString().equals("WEIXIN_CIRCLE")) {
                dVar.f51602b = C16299b.f50838i;
                dVar.f51603c = "umeng_socialize_wxcircle";
                dVar.f51604d = "umeng_socialize_wxcircle";
                dVar.f51605e = 0;
                dVar.f51601a = "wxcircle";
            } else if (toString().equals("WEIXIN_FAVORITE")) {
                dVar.f51602b = C16299b.f50839j;
                dVar.f51603c = "umeng_socialize_fav";
                dVar.f51604d = "umeng_socialize_fav";
                dVar.f51605e = 0;
                dVar.f51601a = "wechatfavorite";
            } else if (toString().equals("TENCENT")) {
                dVar.f51602b = C16299b.f50840k;
                dVar.f51603c = "umeng_socialize_tx";
                dVar.f51604d = "umeng_socialize_tx";
                dVar.f51605e = 0;
                dVar.f51601a = C16443b.f51483T;
            } else if (toString().equals("FACEBOOK")) {
                dVar.f51602b = C16299b.f50842m;
                dVar.f51603c = "umeng_socialize_facebook";
                dVar.f51604d = "umeng_socialize_facebook";
                dVar.f51605e = 0;
                dVar.f51601a = "facebook";
            } else if (toString().equals("FACEBOOK_MESSAGER")) {
                dVar.f51602b = C16299b.f50843n;
                dVar.f51603c = "umeng_socialize_fbmessage";
                dVar.f51604d = "umeng_socialize_fbmessage";
                dVar.f51605e = 0;
                dVar.f51601a = "facebook_messager";
            } else if (toString().equals("YIXIN")) {
                dVar.f51602b = C16299b.f50847r;
                dVar.f51603c = "umeng_socialize_yixin";
                dVar.f51604d = "umeng_socialize_yixin";
                dVar.f51605e = 0;
                dVar.f51601a = "yinxin";
            } else if (toString().equals("TWITTER")) {
                dVar.f51602b = C16299b.f50844o;
                dVar.f51603c = "umeng_socialize_twitter";
                dVar.f51604d = "umeng_socialize_twitter";
                dVar.f51605e = 0;
                dVar.f51601a = "twitter";
            } else if (toString().equals("LAIWANG")) {
                dVar.f51602b = C16299b.f50845p;
                dVar.f51603c = "umeng_socialize_laiwang";
                dVar.f51604d = "umeng_socialize_laiwang";
                dVar.f51605e = 0;
                dVar.f51601a = "laiwang";
            } else if (toString().equals("LAIWANG_DYNAMIC")) {
                dVar.f51602b = C16299b.f50846q;
                dVar.f51603c = "umeng_socialize_laiwang_dynamic";
                dVar.f51604d = "umeng_socialize_laiwang_dynamic";
                dVar.f51605e = 0;
                dVar.f51601a = "laiwang_dynamic";
            } else if (toString().equals("INSTAGRAM")) {
                dVar.f51602b = C16299b.f50849t;
                dVar.f51603c = "umeng_socialize_instagram";
                dVar.f51604d = "umeng_socialize_instagram";
                dVar.f51605e = 0;
                dVar.f51601a = "instagram";
            } else if (toString().equals("YIXIN_CIRCLE")) {
                dVar.f51602b = C16299b.f50848s;
                dVar.f51603c = "umeng_socialize_yixin_circle";
                dVar.f51604d = "umeng_socialize_yixin_circle";
                dVar.f51605e = 0;
                dVar.f51601a = "yinxincircle";
            } else if (toString().equals("PINTEREST")) {
                dVar.f51602b = C16299b.f50850u;
                dVar.f51603c = "umeng_socialize_pinterest";
                dVar.f51604d = "umeng_socialize_pinterest";
                dVar.f51605e = 0;
                dVar.f51601a = "pinterest";
            } else if (toString().equals("EVERNOTE")) {
                dVar.f51602b = C16299b.f50851v;
                dVar.f51603c = "umeng_socialize_evernote";
                dVar.f51604d = "umeng_socialize_evernote";
                dVar.f51605e = 0;
                dVar.f51601a = "evernote";
            } else if (toString().equals("POCKET")) {
                dVar.f51602b = C16299b.f50852w;
                dVar.f51603c = "umeng_socialize_pocket";
                dVar.f51604d = "umeng_socialize_pocket";
                dVar.f51605e = 0;
                dVar.f51601a = "pocket";
            } else if (toString().equals("LINKEDIN")) {
                dVar.f51602b = C16299b.f50853x;
                dVar.f51603c = "umeng_socialize_linkedin";
                dVar.f51604d = "umeng_socialize_linkedin";
                dVar.f51605e = 0;
                dVar.f51601a = "linkedin";
            } else if (toString().equals("FOURSQUARE")) {
                dVar.f51602b = C16299b.f50854y;
                dVar.f51603c = "umeng_socialize_foursquare";
                dVar.f51604d = "umeng_socialize_foursquare";
                dVar.f51605e = 0;
                dVar.f51601a = "foursquare";
            } else if (toString().equals("YNOTE")) {
                dVar.f51602b = C16299b.f50855z;
                dVar.f51603c = "umeng_socialize_ynote";
                dVar.f51604d = "umeng_socialize_ynote";
                dVar.f51605e = 0;
                dVar.f51601a = "ynote";
            } else if (toString().equals("WHATSAPP")) {
                dVar.f51602b = C16299b.f50820A;
                dVar.f51603c = "umeng_socialize_whatsapp";
                dVar.f51604d = "umeng_socialize_whatsapp";
                dVar.f51605e = 0;
                dVar.f51601a = "whatsapp";
            } else if (toString().equals("LINE")) {
                dVar.f51602b = C16299b.f50821B;
                dVar.f51603c = "umeng_socialize_line";
                dVar.f51604d = "umeng_socialize_line";
                dVar.f51605e = 0;
                dVar.f51601a = "line";
            } else if (toString().equals("FLICKR")) {
                dVar.f51602b = C16299b.f50822C;
                dVar.f51603c = "umeng_socialize_flickr";
                dVar.f51604d = "umeng_socialize_flickr";
                dVar.f51605e = 0;
                dVar.f51601a = "flickr";
            } else if (toString().equals("TUMBLR")) {
                dVar.f51602b = C16299b.f50823D;
                dVar.f51603c = "umeng_socialize_tumblr";
                dVar.f51604d = "umeng_socialize_tumblr";
                dVar.f51605e = 0;
                dVar.f51601a = "tumblr";
            } else if (toString().equals("KAKAO")) {
                dVar.f51602b = C16299b.f50825F;
                dVar.f51603c = "umeng_socialize_kakao";
                dVar.f51604d = "umeng_socialize_kakao";
                dVar.f51605e = 0;
                dVar.f51601a = "kakao";
            } else if (toString().equals("DOUBAN")) {
                dVar.f51602b = C16299b.f50841l;
                dVar.f51603c = "umeng_socialize_douban";
                dVar.f51604d = "umeng_socialize_douban";
                dVar.f51605e = 0;
                dVar.f51601a = "douban";
            } else if (toString().equals("ALIPAY")) {
                dVar.f51602b = C16299b.f50824E;
                dVar.f51603c = "umeng_socialize_alipay";
                dVar.f51604d = "umeng_socialize_alipay";
                dVar.f51605e = 0;
                dVar.f51601a = "alipay";
            } else if (toString().equals("MORE")) {
                dVar.f51602b = C16299b.f50829J;
                dVar.f51603c = "umeng_socialize_more";
                dVar.f51604d = "umeng_socialize_more";
                dVar.f51605e = 0;
                dVar.f51601a = "more";
            } else if (toString().equals("DINGTALK")) {
                dVar.f51602b = C16299b.f50828I;
                dVar.f51603c = "umeng_socialize_ding";
                dVar.f51604d = "umeng_socialize_ding";
                dVar.f51605e = 0;
                dVar.f51601a = "ding";
            } else if (toString().equals("VKONTAKTE")) {
                dVar.f51602b = C16299b.f50827H;
                dVar.f51603c = "vk_icon";
                dVar.f51604d = "vk_icon";
                dVar.f51605e = 0;
                dVar.f51601a = "vk";
            } else if (toString().equals("DROPBOX")) {
                dVar.f51602b = C16299b.f50826G;
                dVar.f51603c = "umeng_socialize_dropbox";
                dVar.f51604d = "umeng_socialize_dropbox";
                dVar.f51605e = 0;
                dVar.f51601a = "dropbox";
            }
        }
        dVar.f51606f = this;
        return dVar;
    }

    public String getauthstyle(boolean z) {
        if (toString().equals("QQ")) {
            return "sso";
        }
        if (toString().equals("SINA")) {
            return z ? "sso" : Config.isUmengSina.booleanValue() ? "cloudy self" : "cloudy third";
        }
        if (toString().equals("QZONE")) {
            return "sso";
        }
        if (toString().equals("RENREN")) {
            return "cloudy self";
        }
        if (toString().equals("WEIXIN")) {
            return "sso";
        }
        if (toString().equals("FACEBOOK")) {
            return z ? "sso" : "cloudy third";
        }
        if (toString().equals("TENCENT")) {
            return "cloudy self";
        }
        if (toString().equals("YIXIN") || toString().equals("TWITTER") || toString().equals("LAIWANG") || toString().equals("LINE")) {
            return "sso";
        }
        if (!toString().equals("DOUBAN") && !toString().equals("TWITTER") && !toString().equals("LINKEDIN")) {
            return null;
        }
        return "cloudy self";
    }

    public String getsharestyle(boolean z) {
        return toString().equals("QQ") ? "sso" : toString().equals("SINA") ? Config.isUmengSina.booleanValue() ? "cloudy self" : z ? "sso" : "cloudy third" : toString().equals("FACEBOOK") ? z ? "sso" : "cloudy third" : (!toString().equals("RENREN") && !toString().equals("DOUBAN") && !toString().equals("TENCENT") && !toString().equals("TWITTER") && !toString().equals("LINKEDIN")) ? "sso" : "cloudy self";
    }

    @Override // java.lang.Enum
    public String toString() {
        return super.toString();
    }

    public String getName() {
        return toString().equals("WEIXIN") ? "wxsession" : toString().equals("WEIXIN_CIRCLE") ? "wxtimeline" : toString().equals("WEIXIN_FAVORITE") ? "wxfavorite" : toString().toLowerCase();
    }
}
