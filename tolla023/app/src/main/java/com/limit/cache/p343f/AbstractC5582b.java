package com.limit.cache.p343f;

import com.basics.frame.bean.Auth;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.bean.ActorMovie;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.DZListData;
import com.limit.cache.bean.FeedBack;
import com.limit.cache.bean.FeedBackType;
import com.limit.cache.bean.HtmlEntiy;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MovieBuyResult;
import com.limit.cache.bean.MoviesAndTag;
import com.limit.cache.bean.MoviesComment;
import com.limit.cache.bean.MoviesDetail;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.MvSearchType;
import com.limit.cache.bean.MyShareEntity;
import com.limit.cache.bean.MyShareHistoryEntity;
import com.limit.cache.bean.MyShareHistoryItemEntity;
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.MyVipEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.Notice;
import com.limit.cache.bean.ObGame;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.ObPayment;
import com.limit.cache.bean.PayResult;
import com.limit.cache.bean.PlayRecord;
import com.limit.cache.bean.ProductData;
import com.limit.cache.bean.ProductDetail;
import com.limit.cache.bean.Question;
import com.limit.cache.bean.RechargeData;
import com.limit.cache.bean.RechargeMoney;
import com.limit.cache.bean.RechargeStatus;
import com.limit.cache.bean.Recommend;
import com.limit.cache.bean.SheetData;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.bean.SheetFolder;
import com.limit.cache.bean.SheetFolderList;
import com.limit.cache.bean.SmsCode;
import com.limit.cache.bean.Star;
import com.limit.cache.bean.StarDetailData;
import com.limit.cache.bean.StarListData;
import com.limit.cache.bean.SubscriptionProduct;
import com.limit.cache.bean.SubscriptionStart;
import com.limit.cache.bean.ThemeDetail;
import com.limit.cache.bean.UpdateAvatarResult;
import com.limit.cache.bean.VideoBean;
import com.limit.cache.bean.VideoComment;
import com.limit.cache.bean.VideoData;
import com.limit.cache.bean.VideoShare;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.bean.ViewTimes;
import com.limit.cache.bean.VipBuyData;
import com.limit.cache.bean.chat.ChatHomeBean;
import com.limit.cache.bean.chat.msg.ChatSearUInfoBean;
import com.limit.cache.bean.home.HomeItemEntity;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.bean.login.RegisterEntity;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.bean.vip.PayHistoryEntity;
import java.util.Map;
import p397d.p398a.AbstractC7252g;
import p451h.C7926z;
import p475k.p478b0.AbstractC8022c;
import p475k.p478b0.AbstractC8024e;
import p475k.p478b0.AbstractC8031l;
import p475k.p478b0.AbstractC8034o;
import p475k.p478b0.AbstractC8036q;

/* renamed from: com.limit.cache.f.b */
/* loaded from: classes.dex */
public interface AbstractC5582b {
    @AbstractC8024e
    @AbstractC8034o("/api/member/question_show")
    /* renamed from: A */
    AbstractC7252g<BaseEntity<Question>> m7974A(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/up_down")
    /* renamed from: A0 */
    AbstractC7252g<BaseEntity<Object>> m7973A0(@AbstractC8022c("movie_id") String str, @AbstractC8022c("up_down") int i);

    @AbstractC8034o("/api/member/feedback_type")
    /* renamed from: B */
    AbstractC7252g<BaseEntity<ListEntity<FeedBackType>>> m7972B();

    @AbstractC8024e
    @AbstractC8034o("/api/product/detail")
    /* renamed from: B0 */
    AbstractC7252g<BaseEntity<ProductDetail>> m7971B0(@AbstractC8022c("id") String str);

    @AbstractC8034o("/api/signin/sign")
    /* renamed from: C */
    AbstractC7252g<BaseEntity<Object>> m7970C();

    @AbstractC8024e
    @AbstractC8034o("/api/movie/playend")
    /* renamed from: C0 */
    AbstractC7252g<BaseEntity<Object>> m7969C0(@AbstractC8022c("id") String str, @AbstractC8022c("start_time") String str2, @AbstractC8022c("end_time") String str3);

    @AbstractC8024e
    @AbstractC8034o("/api/member/history")
    /* renamed from: D */
    AbstractC7252g<BaseEntity<ListEntity<CacheMovie>>> m7968D(@AbstractC8022c("page") String str);

    @AbstractC8034o("/api/member/view_times_v3")
    /* renamed from: D0 */
    AbstractC7252g<BaseEntity<ViewTimes>> m7967D0();

    @AbstractC8034o("/api/folder/index")
    /* renamed from: E */
    AbstractC7252g<BaseEntity<SheetFolderList>> m7966E();

    @AbstractC8034o("/api/app/click_obgame_index")
    /* renamed from: E0 */
    AbstractC7252g<BaseEntity<Object>> m7965E0();

    @AbstractC8024e
    @AbstractC8034o("/api/theme/movie_list")
    /* renamed from: F */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7964F(@AbstractC8022c("theme_id") String str, @AbstractC8022c("page") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/index")
    /* renamed from: F0 */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7963F0(@AbstractC8022c("category_id") String str, @AbstractC8022c("type_id") String str2, @AbstractC8022c("sub_category_id") String str3, @AbstractC8022c("product_id") String str4, @AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/get_list")
    /* renamed from: G */
    AbstractC7252g<BaseEntity<ListEntity<VideoBean>>> m7962G(@AbstractC8022c("video_id") String str, @AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/ob_payment")
    /* renamed from: G0 */
    AbstractC7252g<BaseEntity<ObPayment>> m7961G0(@AbstractC8022c("amount") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/app/init_userinfo")
    /* renamed from: H */
    AbstractC7252g<BaseEntity<Auth>> m7960H(@AbstractC8022c("device_id") String str, @AbstractC8022c("time") String str2, @AbstractC8022c("sign") String str3);

    @AbstractC8024e
    @AbstractC8034o("/api/member/history")
    /* renamed from: H0 */
    AbstractC7252g<BaseEntity<ListEntity<CacheMovie>>> m7959H0(@AbstractC8022c("history_type") String str, @AbstractC8022c("page") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/star/follow")
    /* renamed from: I */
    AbstractC7252g<BaseEntity<Object>> m7958I(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/member/history_del")
    /* renamed from: I0 */
    AbstractC7252g<BaseEntity<Object>> m7957I0(@AbstractC8022c("ids") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/folder/detail")
    /* renamed from: J */
    AbstractC7252g<BaseEntity<SheetDetail>> m7956J(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/chat/search")
    /* renamed from: J0 */
    AbstractC7252g<BaseEntity<ChatSearUInfoBean>> m7955J0(@AbstractC8022c("search") String str, @AbstractC8022c("row") int i, @AbstractC8022c("page") int i2);

    @AbstractC8034o("/api/member/feedback_add")
    @AbstractC8031l
    /* renamed from: K */
    AbstractC7252g<BaseEntity<Object>> m7954K(@AbstractC8036q C7926z.C7929c c7929c, @AbstractC8036q C7926z.C7929c c7929c2, @AbstractC8036q C7926z.C7929c c7929c3);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/guess_like")
    /* renamed from: K0 */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7953K0(@AbstractC8022c("page") int i, @AbstractC8022c("id") String str);

    @AbstractC8034o("/api/vip/index")
    /* renamed from: L */
    AbstractC7252g<BaseEntity<MyVipEntity>> m7952L();

    @AbstractC8024e
    @AbstractC8034o("/api/member/message")
    /* renamed from: L0 */
    AbstractC7252g<BaseEntity<ListEntity<Notice>>> m7951L0(@AbstractC8022c("page") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/product/index")
    /* renamed from: M */
    AbstractC7252g<BaseEntity<ListEntity<ProductData>>> m7950M(@AbstractC8022c("page") int i, @AbstractC8022c("sub_category_id") int i2, @AbstractC8022c("nation_id") int i3);

    @AbstractC8034o("/api/member/clear_search_keywords")
    /* renamed from: M0 */
    AbstractC7252g<BaseEntity<Object>> m7949M0();

    @AbstractC8024e
    @AbstractC8034o("/api/app/other_total")
    /* renamed from: N */
    AbstractC7252g<BaseEntity<Object>> m7948N(@AbstractC8022c("type") String str, @AbstractC8022c("url") String str2, @AbstractC8022c("code") String str3);

    @AbstractC8034o("/api/member/search_keywords")
    /* renamed from: N0 */
    AbstractC7252g<BaseEntity<ListEntity<KeyWords>>> m7947N0();

    @AbstractC8024e
    @AbstractC8034o("/api/movie/products_search_v3")
    /* renamed from: O */
    AbstractC7252g<BaseEntity<ListEntity<ProductData>>> m7946O(@AbstractC8022c("keywords") String str, @AbstractC8022c("page") int i);

    @AbstractC8034o("/api/app/get_user_agreement")
    /* renamed from: O0 */
    AbstractC7252g<BaseEntity<HtmlEntiy>> m7945O0();

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/get_list")
    /* renamed from: P */
    AbstractC7252g<BaseEntity<ListEntity<VideoBean>>> m7944P(@AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8034o("/api/member/logout")
    /* renamed from: P0 */
    AbstractC7252g<BaseEntity<Auth>> m7943P0();

    @AbstractC8024e
    @AbstractC8034o("/api/movie/search_v2")
    /* renamed from: Q */
    AbstractC7252g<BaseEntity<MvSearchType>> m7942Q(@AbstractC8022c("keywords") String str, @AbstractC8022c("page") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/v2/module/module_movie_change")
    /* renamed from: Q0 */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7941Q0(@AbstractC8022c("page") int i, @AbstractC8022c("id") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/member/promo_list")
    /* renamed from: R */
    AbstractC7252g<BaseEntity<ListEntity<MyShareHistoryItemEntity>>> m7940R(@AbstractC8022c("page") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/play")
    /* renamed from: R0 */
    AbstractC7252g<BaseEntity<PlayRecord>> m7939R0(@AbstractC8022c("video_id") String str);

    @AbstractC8034o("/api/member/getProLike")
    /* renamed from: S */
    AbstractC7252g<BaseEntity<ListEntity<SubscriptionProduct>>> m7938S();

    @AbstractC8024e
    @AbstractC8034o("/api/Member/updateInfo")
    /* renamed from: S0 */
    AbstractC7252g<BaseEntity<Object>> m7937S0(@AbstractC8022c("account") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/play")
    /* renamed from: T */
    AbstractC7252g<BaseEntity<MoviesDetail>> m7936T(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/like_add")
    /* renamed from: T0 */
    AbstractC7252g<BaseEntity<Object>> m7935T0(@AbstractC8022c("video_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/login_game")
    /* renamed from: U */
    AbstractC7252g<BaseEntity<ObGame>> m7934U(@AbstractC8022c("id") String str, @AbstractC8022c("gameCode") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/recharge_status")
    /* renamed from: U0 */
    AbstractC7252g<BaseEntity<RechargeStatus>> m7933U0(@AbstractC8022c("order_id") String str);

    @AbstractC8034o("/api/app/ggs")
    /* renamed from: V */
    AbstractC7252g<BaseEntity<AdData>> m7932V();

    @AbstractC8024e
    @AbstractC8034o("/api/member/message_show")
    /* renamed from: V0 */
    AbstractC7252g<BaseEntity<HtmlEntiy>> m7931V0(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/member_new/LoginNew")
    /* renamed from: W */
    AbstractC7252g<BaseEntity<Auth>> m7930W(@AbstractC8022c("account") String str, @AbstractC8022c("password") String str2);

    @AbstractC8034o("/api/chat/index")
    /* renamed from: W0 */
    AbstractC7252g<BaseEntity<ChatHomeBean>> m7929W0();

    @AbstractC8024e
    @AbstractC8034o("/api/vip/buy")
    /* renamed from: X */
    AbstractC7252g<BaseEntity<VipBuyData>> m7928X(@AbstractC8022c("type") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/forget_password")
    /* renamed from: X0 */
    AbstractC7252g<BaseEntity<Object>> m7927X0(@AbstractC8022c("mobile") String str, @AbstractC8022c("verify_code") String str2, @AbstractC8022c("new_password") String str3, @AbstractC8022c("secondPassword") String str4);

    @AbstractC8024e
    @AbstractC8034o("/api/star/detail")
    /* renamed from: Y */
    AbstractC7252g<BaseEntity<StarDetailData>> m7926Y(@AbstractC8022c("star_id") String str);

    @AbstractC8034o("/api/obinfo/get_token")
    /* renamed from: Y0 */
    AbstractC7252g<BaseEntity<ObGameToken>> m7925Y0();

    @AbstractC8024e
    @AbstractC8034o("/api/app/getConfigV1")
    /* renamed from: Z */
    AbstractC7252g<BaseEntity<ConfigEntity>> m7924Z(@AbstractC8022c("app_type") String str, @AbstractC8022c("version") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/stars_search_v3")
    /* renamed from: Z0 */
    AbstractC7252g<BaseEntity<ListEntity<Star>>> m7923Z0(@AbstractC8022c("keywords") String str, @AbstractC8022c("page") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/share_info")
    /* renamed from: a */
    AbstractC7252g<BaseEntity<VideoShare>> m7922a(@AbstractC8022c("video_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/member/feedback_add")
    /* renamed from: a0 */
    AbstractC7252g<BaseEntity<Object>> m7921a0(@AbstractC8022c("feedback_type") String str, @AbstractC8022c("content") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/star/movie_list")
    /* renamed from: a1 */
    AbstractC7252g<BaseEntity<ListEntity<ActorMovie>>> m7920a1(@AbstractC8022c("star_id") String str, @AbstractC8022c("page") String str2, @AbstractC8022c("order_type") String str3);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/addPlay")
    /* renamed from: b */
    AbstractC7252g<BaseEntity<Map<String, String>>> m7919b(@AbstractC8022c("movie_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/cache")
    /* renamed from: b0 */
    AbstractC7252g<BaseEntity<CacheUrl>> m7918b0(@AbstractC8022c("movie_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/update_password")
    /* renamed from: b1 */
    AbstractC7252g<BaseEntity<Object>> m7917b1(@AbstractC8022c("old_password") String str, @AbstractC8022c("new_password") String str2, @AbstractC8022c("secondPassword") String str3);

    @AbstractC8034o("/api/tag/category")
    /* renamed from: c */
    AbstractC7252g<BaseEntity<ListEntity<MoviesTag>>> m7916c();

    @AbstractC8034o("/api/disk/index")
    /* renamed from: c0 */
    AbstractC7252g<BaseEntity<SheetData>> m7915c0();

    @AbstractC8024e
    @AbstractC8034o("/api/member/getMovieBuyList")
    /* renamed from: c1 */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7914c1(@AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8034o("/api/member/promo_list_v3")
    /* renamed from: d */
    AbstractC7252g<BaseEntity<MyShareHistoryEntity>> m7913d();

    @AbstractC8024e
    @AbstractC8034o("/api/disk/detail")
    /* renamed from: d0 */
    AbstractC7252g<BaseEntity<SheetDetail>> m7912d0(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/like_add")
    /* renamed from: d1 */
    AbstractC7252g<BaseEntity<Object>> m7911d1(@AbstractC8022c("movie_id") String str, @AbstractC8022c("folder_id") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/line_pay/log")
    /* renamed from: e */
    AbstractC7252g<BaseEntity<PayHistoryEntity>> m7910e(@AbstractC8022c("page") int i, @AbstractC8022c("type") int i2, @AbstractC8022c("row") int i3);

    @AbstractC8024e
    @AbstractC8034o("/api/member/update_nick_name")
    /* renamed from: e0 */
    AbstractC7252g<BaseEntity<Object>> m7909e0(@AbstractC8022c("nick_name") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/comment_add")
    /* renamed from: e1 */
    AbstractC7252g<BaseEntity<Object>> m7908e1(@AbstractC8022c("movie_id") String str, @AbstractC8022c("content") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/member/update_sex")
    /* renamed from: f */
    AbstractC7252g<BaseEntity<Object>> m7907f(@AbstractC8022c("sex") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/member_new/reg")
    /* renamed from: f0 */
    AbstractC7252g<BaseEntity<RegisterEntity>> m7906f0(@AbstractC8022c("account") String str, @AbstractC8022c("password") String str2, @AbstractC8022c("promo_code") String str3);

    @AbstractC8024e
    @AbstractC8034o("/api/v2/module/page_info")
    /* renamed from: f1 */
    AbstractC7252g<BaseEntity<ListEntity<HomeItemEntity>>> m7905f1(@AbstractC8022c("id") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/comment_up")
    /* renamed from: g */
    AbstractC7252g<BaseEntity<Object>> m7904g(@AbstractC8022c("movie_id") String str, @AbstractC8022c("comment_id") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/app/init_userinfo")
    /* renamed from: g0 */
    AbstractC7252g<BaseEntity<Auth>> m7903g0(@AbstractC8022c("device_id") String str, @AbstractC8022c("promotion_code") String str2, @AbstractC8022c("time") String str3, @AbstractC8022c("sign") String str4);

    @AbstractC8034o("/api/member/promote_param")
    /* renamed from: g1 */
    AbstractC7252g<BaseEntity<MyShareEntity>> m7902g1();

    @AbstractC8034o("/api/line_pay/allpay")
    /* renamed from: h */
    AbstractC7252g<BaseEntity<RechargeData>> m7901h();

    @AbstractC8024e
    @AbstractC8034o("/api/line_pay/pay")
    /* renamed from: h0 */
    AbstractC7252g<BaseEntity<PayResult>> m7900h0(@AbstractC8022c("payid") String str, @AbstractC8022c("amount") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/theme/detail")
    /* renamed from: h1 */
    AbstractC7252g<BaseEntity<ThemeDetail>> m7899h1(@AbstractC8022c("theme_id") String str);

    @AbstractC8034o("/api/member/newmessage")
    /* renamed from: i */
    AbstractC7252g<BaseEntity<NewMessageEntity>> m7898i();

    @AbstractC8024e
    @AbstractC8034o("/api/disk/collect")
    /* renamed from: i0 */
    AbstractC7252g<BaseEntity<Object>> m7897i0(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/movie_search_v3")
    /* renamed from: i1 */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7896i1(@AbstractC8022c("keywords") String str, @AbstractC8022c("page") int i, @AbstractC8022c("row") int i2, @AbstractC8022c("isTag") int i3);

    @AbstractC8024e
    @AbstractC8034o("/api/member/getMovieLike")
    /* renamed from: j */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7895j(@AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/buy_movie")
    /* renamed from: j0 */
    AbstractC7252g<BaseEntity<MovieBuyResult>> m7894j0(@AbstractC8022c("movie_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/comment_detail_replys")
    /* renamed from: j1 */
    AbstractC7252g<BaseEntity<ListEntity<MoviesComment>>> m7893j1(@AbstractC8022c("movie_id") String str, @AbstractC8022c("comment_id") String str2, @AbstractC8022c("page") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/app/check")
    /* renamed from: k */
    AbstractC7252g<BaseEntity<AppVersion>> m7892k(@AbstractC8022c("app_type") String str, @AbstractC8022c("version") String str2);

    @AbstractC8034o("/api/member/index")
    /* renamed from: k0 */
    AbstractC7252g<BaseEntity<UserInfo>> m7891k0();

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/getDzlist")
    /* renamed from: k1 */
    AbstractC7252g<BaseEntity<DZListData>> m7890k1(@AbstractC8022c("id") String str, @AbstractC8022c("pageNumber") int i, @AbstractC8022c("displayType") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/comment_add")
    /* renamed from: l */
    AbstractC7252g<BaseEntity<VideoData>> m7889l(@AbstractC8022c("video_id") String str, @AbstractC8022c("content") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/member/feedback")
    /* renamed from: l0 */
    AbstractC7252g<BaseEntity<ListEntity<FeedBack>>> m7888l0(@AbstractC8022c("page") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/like_cancel")
    /* renamed from: l1 */
    AbstractC7252g<BaseEntity<Object>> m7887l1(@AbstractC8022c("video_id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/line_pay/payprice")
    /* renamed from: m */
    AbstractC7252g<BaseEntity<ListEntity<RechargeMoney>>> m7886m(@AbstractC8022c("payid") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/star/index")
    /* renamed from: m0 */
    AbstractC7252g<BaseEntity<StarListData>> m7885m0(@AbstractC8022c("sub_category_id") String str, @AbstractC8022c("nation_id") String str2, @AbstractC8022c("sex") String str3, @AbstractC8022c("boobs") String str4, @AbstractC8022c("page") String str5);

    @AbstractC8034o("/api/app/promo_link")
    /* renamed from: m1 */
    AbstractC7252g<BaseEntity<PromoLink>> m7884m1();

    @AbstractC8024e
    @AbstractC8034o("/api/member/notice")
    /* renamed from: n */
    AbstractC7252g<BaseEntity<ListEntity<Notice>>> m7883n(@AbstractC8022c("page") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/home/nation_list")
    /* renamed from: n0 */
    AbstractC7252g<BaseEntity<ListEntity<Nation>>> m7882n0(@AbstractC8022c("type") int i);

    @AbstractC8034o("/api/module/get_nav")
    /* renamed from: n1 */
    AbstractC7252g<BaseEntity<ListEntity<Category>>> m7881n1();

    @AbstractC8024e
    @AbstractC8034o("api/member_new/login")
    /* renamed from: o */
    AbstractC7252g<BaseEntity<Auth>> m7880o(@AbstractC8022c("account") String str, @AbstractC8022c("password") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/member/question")
    /* renamed from: o0 */
    AbstractC7252g<BaseEntity<ListEntity<Question>>> m7879o0(@AbstractC8022c("page") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/movie/comment")
    /* renamed from: o1 */
    AbstractC7252g<BaseEntity<ListEntity<MoviesComment>>> m7878o1(@AbstractC8022c("id") String str, @AbstractC8022c("page") int i, @AbstractC8022c("order_type") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/reg_account")
    /* renamed from: p */
    AbstractC7252g<BaseEntity<Object>> m7877p(@AbstractC8022c("name") String str, @AbstractC8022c("password") String str2, @AbstractC8022c("secondPassword") String str3, @AbstractC8022c("promo_code") String str4);

    @AbstractC8034o("/api/server/ping")
    /* renamed from: p0 */
    AbstractC7252g<BaseEntity<Object>> m7876p0();

    @AbstractC8024e
    @AbstractC8034o("/api/module/movie_list")
    /* renamed from: p1 */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7875p1(@AbstractC8022c("id") String str, @AbstractC8022c("type") String str2, @AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/folder/add")
    /* renamed from: q */
    AbstractC7252g<BaseEntity<SheetFolder>> m7874q(@AbstractC8022c("title") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/product/follow")
    /* renamed from: q0 */
    AbstractC7252g<BaseEntity<Object>> m7873q0(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/app/click_adv")
    /* renamed from: q1 */
    AbstractC7252g<BaseEntity<Object>> m7872q1(@AbstractC8022c("adv_id") String str);

    @AbstractC8034o("/api/member/update_avatar")
    @AbstractC8031l
    /* renamed from: r */
    AbstractC7252g<BaseEntity<UpdateAvatarResult>> m7871r(@AbstractC8036q C7926z.C7929c c7929c);

    @AbstractC8024e
    @AbstractC8034o("api/member_new/bind_mobile")
    /* renamed from: r0 */
    AbstractC7252g<BaseEntity<Object>> m7870r0(@AbstractC8022c("mobile") String str, @AbstractC8022c("verify_code") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/obinfo/ob_login")
    /* renamed from: s */
    AbstractC7252g<BaseEntity<Object>> m7869s(@AbstractC8022c("name") String str, @AbstractC8022c("password") String str2);

    @AbstractC8034o("/api/User/autoRegister")
    /* renamed from: s0 */
    AbstractC7252g<BaseEntity<AutoRegisterEntity>> m7868s0();

    @AbstractC8024e
    @AbstractC8034o("/api/movie/comment_add")
    /* renamed from: t */
    AbstractC7252g<BaseEntity<Object>> m7867t(@AbstractC8022c("movie_id") String str, @AbstractC8022c("comment_id") String str2, @AbstractC8022c("content") String str3);

    @AbstractC8034o("/api/member/getStarLike")
    /* renamed from: t0 */
    AbstractC7252g<BaseEntity<ListEntity<SubscriptionStart>>> m7866t0();

    @AbstractC8024e
    @AbstractC8034o("/api/app/send_sms_code")
    /* renamed from: u */
    AbstractC7252g<BaseEntity<SmsCode>> m7865u(@AbstractC8022c("global_area_code") String str, @AbstractC8022c("mobile") String str2, @AbstractC8022c("operate") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/video_clip/comment_list")
    /* renamed from: u0 */
    AbstractC7252g<BaseEntity<ListEntity<VideoComment>>> m7864u0(@AbstractC8022c("video_id") String str, @AbstractC8022c("page") int i);

    @AbstractC8024e
    @AbstractC8034o("/api/member/notice_show")
    /* renamed from: v */
    AbstractC7252g<BaseEntity<HtmlEntiy>> m7863v(@AbstractC8022c("id") String str);

    @AbstractC8034o("/api/signin/index")
    /* renamed from: v0 */
    AbstractC7252g<BaseEntity<MySignInEntity>> m7862v0();

    @AbstractC8034o("/api/v2/line_pay/amount")
    /* renamed from: w */
    AbstractC7252g<BaseEntity<PayAmountEntity>> m7861w();

    @AbstractC8024e
    @AbstractC8034o("/api/member_new/login_mobile")
    /* renamed from: w0 */
    AbstractC7252g<BaseEntity<Auth>> m7860w0(@AbstractC8022c("mobile") String str, @AbstractC8022c("verify_code") String str2);

    @AbstractC8024e
    @AbstractC8034o("/api/folder/del")
    /* renamed from: x */
    AbstractC7252g<BaseEntity<Object>> m7859x(@AbstractC8022c("id") String str);

    @AbstractC8024e
    @AbstractC8034o("/api/tag/movie_list")
    /* renamed from: x0 */
    AbstractC7252g<BaseEntity<ListEntity<MoviesAndTag>>> m7858x0(@AbstractC8022c("tag_ids") String str, @AbstractC8022c("page") String str2);

    @AbstractC8034o("/api/app/hot_keywords")
    /* renamed from: y */
    AbstractC7252g<BaseEntity<ListEntity<VideoTag>>> m7857y();

    @AbstractC8024e
    @AbstractC8034o("/api/member/getVideoLike")
    /* renamed from: y0 */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7856y0(@AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8024e
    @AbstractC8034o("/api/member/getMovieList")
    /* renamed from: z */
    AbstractC7252g<BaseEntity<ListEntity<Movies>>> m7855z(@AbstractC8022c("page") int i, @AbstractC8022c("row") int i2);

    @AbstractC8034o("/api/home/index_recommend")
    /* renamed from: z0 */
    AbstractC7252g<BaseEntity<Recommend>> m7854z0();
}
