package com.one.cucumber.p290i;

import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.i.b */
/* loaded from: classes3.dex */
public class C8987b {

    /* renamed from: a */
    private static final String f29651a = "用户ID";

    /* renamed from: b */
    private static final String f29652b = "付费用户";

    /* renamed from: c */
    private static final String f29653c = "版本号";

    /* renamed from: com.one.cucumber.i.b$a */
    /* loaded from: classes4.dex */
    public static class C8988a {

        /* renamed from: a */
        private static final String f29654a = "游戏-";

        /* renamed from: com.one.cucumber.i.b$a$a */
        /* loaded from: classes4.dex */
        public static class C8989a {

            /* renamed from: a */
            public static final String f29655a = "游戏-首页频道";

            /* renamed from: b */
            public static final String f29656b = "游戏-视频详情游戏";

            /* renamed from: c */
            public static final String f29657c = "游戏-短视频游戏";

            /* renamed from: d */
            public static final String f29658d = "游戏-直播游戏";
        }
    }

    /* renamed from: com.one.cucumber.i.b$b */
    /* loaded from: classes4.dex */
    public static class C8990b {

        /* renamed from: a */
        public static final String f29659a = "首页专栏-";

        /* renamed from: b */
        private static final String f29660b = "首页-";

        /* renamed from: com.one.cucumber.i.b$b$a */
        /* loaded from: classes4.dex */
        public static class C8991a {

            /* renamed from: a */
            public static final String f29661a = "首页-上传";

            /* renamed from: b */
            public static final String f29662b = "首页-搜索框";

            /* renamed from: c */
            public static final String f29663c = "首页-热门搜索";

            /* renamed from: d */
            public static final String f29664d = "首页-历史搜索";

            /* renamed from: e */
            public static final String f29665e = "首页-搜索使用";
        }

        /* renamed from: com.one.cucumber.i.b$b$b */
        /* loaded from: classes4.dex */
        public static class C8992b {

            /* renamed from: com.one.cucumber.i.b$b$b$a */
            /* loaded from: classes4.dex */
            public static class C8993a {

                /* renamed from: a */
                private static final String f29666a = "首页精选-";

                /* renamed from: com.one.cucumber.i.b$b$b$a$a */
                /* loaded from: classes4.dex */
                public static class C8994a {

                    /* renamed from: a */
                    public static final String f29667a = "首页精选-社区";

                    /* renamed from: b */
                    public static final String f29668b = "首页精选-排行榜";

                    /* renamed from: c */
                    public static final String f29669c = "首页精选-付费影片";

                    /* renamed from: d */
                    public static final String f29670d = "首页精选-推荐女优";
                }
            }

            /* renamed from: com.one.cucumber.i.b$b$b$b */
            /* loaded from: classes4.dex */
            public static class C8995b {

                /* renamed from: a */
                private static final String f29671a = "全民推广-";

                /* renamed from: com.one.cucumber.i.b$b$b$b$a */
                /* loaded from: classes4.dex */
                public static class C8996a {

                    /* renamed from: a */
                    public static final String f29672a = "全民推广-首页";

                    /* renamed from: b */
                    public static final String f29673b = "全民推广-我的";
                }
            }
        }
    }

    /* renamed from: com.one.cucumber.i.b$c */
    /* loaded from: classes4.dex */
    public static class C8997c {

        /* renamed from: a */
        private static final String f29674a = "启动-";

        /* renamed from: com.one.cucumber.i.b$c$a */
        /* loaded from: classes4.dex */
        public static class C8998a {

            /* renamed from: a */
            public static final String f29675a = "启动-应用启动";

            /* renamed from: b */
            public static final String f29676b = "启动-启动页广告关闭";

            /* renamed from: c */
            public static final String f29677c = "启动-启动蒙层广告关闭";
        }
    }

    /* renamed from: com.one.cucumber.i.b$d */
    /* loaded from: classes4.dex */
    public static class C8999d {

        /* renamed from: com.one.cucumber.i.b$d$a */
        /* loaded from: classes4.dex */
        public static class C9000a {

            /* renamed from: com.one.cucumber.i.b$d$a$a */
            /* loaded from: classes4.dex */
            public static class C9001a {

                /* renamed from: a */
                private static final String f29678a = "激活码-";

                /* renamed from: com.one.cucumber.i.b$d$a$a$a */
                /* loaded from: classes4.dex */
                public static class C9002a {

                    /* renamed from: a */
                    public static final String f29679a = "激活码-立即兑换";

                    /* renamed from: b */
                    public static final String f29680b = "激活码-朕知道了-兑换成功";
                }
            }

            /* renamed from: com.one.cucumber.i.b$d$a$b */
            /* loaded from: classes4.dex */
            public static class C9003b {

                /* renamed from: a */
                private static final String f29681a = "立即反馈-";

                /* renamed from: com.one.cucumber.i.b$d$a$b$a */
                /* loaded from: classes4.dex */
                public static class C9004a {

                    /* renamed from: a */
                    public static final String f29682a = "立即反馈-提交反馈";
                }
            }

            /* renamed from: com.one.cucumber.i.b$d$a$c */
            /* loaded from: classes4.dex */
            public static class C9005c {

                /* renamed from: a */
                private static final String f29683a = "我的-";

                /* renamed from: com.one.cucumber.i.b$d$a$c$a */
                /* loaded from: classes4.dex */
                public static class C9006a {

                    /* renamed from: a */
                    public static final String f29684a = "我的-登录注册";

                    /* renamed from: b */
                    public static final String f29685b = "我的-通知";

                    /* renamed from: c */
                    public static final String f29686c = "我的-钱包";

                    /* renamed from: d */
                    public static final String f29687d = "我的-VIP入口";

                    /* renamed from: e */
                    public static final String f29688e = "我的-推广VIP";

                    /* renamed from: f */
                    public static final String f29689f = "我的-我的上传";

                    /* renamed from: g */
                    public static final String f29690g = "我的-up主";

                    /* renamed from: h */
                    public static final String f29691h = "我的-申请up主";
                }
            }

            /* renamed from: com.one.cucumber.i.b$d$a$d */
            /* loaded from: classes4.dex */
            public static class C9007d {

                /* renamed from: a */
                private static final String f29692a = "我的上传-";

                /* renamed from: com.one.cucumber.i.b$d$a$d$a */
                /* loaded from: classes4.dex */
                public static class C9008a {

                    /* renamed from: a */
                    public static final String f29693a = "我的上传-上传成功";

                    /* renamed from: b */
                    public static final String f29694b = "我的上传-上传失败";
                }
            }

            /* renamed from: com.one.cucumber.i.b$d$a$e */
            /* loaded from: classes4.dex */
            public static class C9009e {

                /* renamed from: a */
                private static final String f29695a = "钱包-";

                /* renamed from: com.one.cucumber.i.b$d$a$e$a */
                /* loaded from: classes4.dex */
                public static class C9010a {

                    /* renamed from: a */
                    public static final String f29696a = "钱包-进入钱包界面";

                    /* renamed from: b */
                    public static final String f29697b = "钱包-T+3日到账，确认提现";

                    /* renamed from: c */
                    public static final String f29698c = "钱包-余额界面确认充值";

                    /* renamed from: d */
                    public static final String f29699d = "钱包-【充值反馈】提交反馈";
                }
            }

            /* renamed from: com.one.cucumber.i.b$d$a$f */
            /* loaded from: classes4.dex */
            public static class C9011f {

                /* renamed from: a */
                private static final String f29700a = "推广应用-";

                /* renamed from: com.one.cucumber.i.b$d$a$f$a */
                /* loaded from: classes4.dex */
                public static class C9012a {

                    /* renamed from: a */
                    public static final String f29701a = "推广应用-复制邀请码";

                    /* renamed from: b */
                    public static final String f29702b = "推广应用-分享二维码";

                    /* renamed from: c */
                    public static final String f29703c = "推广应用-复制推广链接";
                }
            }

            /* renamed from: com.one.cucumber.i.b$d$a$g */
            /* loaded from: classes4.dex */
            public static class C9013g {

                /* renamed from: a */
                private static final String f29704a = "VIP-";

                /* renamed from: com.one.cucumber.i.b$d$a$g$a */
                /* loaded from: classes4.dex */
                public static class C9014a {

                    /* renamed from: a */
                    public static final String f29705a = "VIP-会员充值页面打开";

                    /* renamed from: b */
                    public static final String f29706b = "VIP-订单查询";

                    /* renamed from: c */
                    public static final String f29707c = "VIP-充值反馈";

                    /* renamed from: d */
                    public static final String f29708d = "VIP-立即购买";
                }
            }
        }
    }

    /* renamed from: com.one.cucumber.i.b$e */
    /* loaded from: classes4.dex */
    public static class C9015e {

        /* renamed from: a */
        private static final String f29709a = "短视频-";

        /* renamed from: com.one.cucumber.i.b$e$a */
        /* loaded from: classes4.dex */
        public static class C9016a {

            /* renamed from: a */
            public static final String f29710a = "短视频-短视频-精选/推荐/关注";

            /* renamed from: b */
            public static final String f29711b = "短视频-最新与最多";

            /* renamed from: c */
            public static final String f29712c = "短视频-点击加号关注";

            /* renamed from: d */
            public static final String f29713d = "短视频-分享";
        }
    }

    /* renamed from: com.one.cucumber.i.b$f */
    /* loaded from: classes4.dex */
    public static class C9017f {

        /* renamed from: a */
        private static final String f29714a = "社区-";

        /* renamed from: com.one.cucumber.i.b$f$a */
        /* loaded from: classes4.dex */
        public static class C9018a {

            /* renamed from: a */
            public static final String f29715a = "社区-分类标签";

            /* renamed from: b */
            public static final String f29716b = "社区-点击话题";

            /* renamed from: c */
            public static final String f29717c = "社区-点击楼主头像";

            /* renamed from: d */
            public static final String f29718d = "社区-点击关注按钮";

            /* renamed from: e */
            public static final String f29719e = "社区-帖子详情";

            /* renamed from: f */
            public static final String f29720f = "社区-回复贴子";

            /* renamed from: g */
            public static final String f29721g = "社区-评论区点赞";

            /* renamed from: h */
            public static final String f29722h = "社区-点击喜欢";
        }
    }

    /* renamed from: com.one.cucumber.i.b$g */
    /* loaded from: classes4.dex */
    public static class C9019g {

        /* renamed from: a */
        private static final String f29723a = "注册登陆-";

        /* renamed from: com.one.cucumber.i.b$g$a */
        /* loaded from: classes4.dex */
        public static class C9020a {

            /* renamed from: a */
            public static final String f29724a = "注册登陆-注册成功";
        }
    }

    /* renamed from: com.one.cucumber.i.b$h */
    /* loaded from: classes4.dex */
    public static class C9021h {

        /* renamed from: com.one.cucumber.i.b$h$a */
        /* loaded from: classes4.dex */
        public static class C9022a {

            /* renamed from: a */
            public static final String f29725a = "试看结束";

            /* renamed from: b */
            public static final String f29726b = "试看结束点击购买";

            /* renamed from: c */
            public static final String f29727c = "试看结束点击推广";

            /* renamed from: d */
            public static final String f29728d = "购买影片";

            /* renamed from: e */
            public static final String f29729e = "购买VIP";

            /* renamed from: f */
            public static final String f29730f = "购买影片确认支付";

            /* renamed from: g */
            public static final String f29731g = "充值余额";
        }
    }

    /* renamed from: com.one.cucumber.i.b$i */
    /* loaded from: classes4.dex */
    public static class C9023i {

        /* renamed from: a */
        private static final String f29732a = "视频播放-";

        /* renamed from: com.one.cucumber.i.b$i$a */
        /* loaded from: classes4.dex */
        public static class C9024a {

            /* renamed from: a */
            public static final String f29733a = "视频播放-暂停/播放";

            /* renamed from: b */
            public static final String f29734b = "视频播放-开通vip【按钮】";
        }
    }

    /* renamed from: a */
    public static JSONObject m41161a() {
        String str = "";
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        long j = -1;
        try {
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l != null) {
                j = l.getUserId();
                if (l.getIsPaid() > 0) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        m41160a(jSONObject, f29651a, Long.valueOf(j));
        m41160a(jSONObject, f29652b, Boolean.valueOf(z));
        try {
            str = "v" + C10680c.m36265t() + AbstractC17582d.f55805a + Integer.parseInt(C8915i.f29237c.replace("dd", str));
            if (C10633an.m36595a().m36551s() != -1) {
                str = str + AbstractC17582d.f55805a + C10633an.m36595a().m36551s();
            }
        } catch (Exception unused2) {
        }
        m41160a(jSONObject, f29653c, str);
        return jSONObject;
    }

    /* renamed from: a */
    private static void m41160a(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject != null) {
            try {
                jSONObject.putOpt(str, obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
