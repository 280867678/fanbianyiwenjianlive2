package com.limit.cache.p339f;

import com.basics.frame.bean.Auth;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.bean.ActorMovie;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.Banner;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.Category;
import com.limit.cache.bean.ConfigEntity;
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
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.MyVipEntity;
import com.limit.cache.bean.Nation;
import com.limit.cache.bean.NewMessageEntity;
import com.limit.cache.bean.Notice;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.bean.PayResult;
import com.limit.cache.bean.PlayRecord;
import com.limit.cache.bean.ProductData;
import com.limit.cache.bean.ProductDetail;
import com.limit.cache.bean.RechargeData;
import com.limit.cache.bean.RechargeMoney;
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
import com.limit.cache.bean.VideoComment;
import com.limit.cache.bean.VideoData;
import com.limit.cache.bean.VideoShare;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.bean.ViewTimes;
import com.limit.cache.bean.VipBuyData;
import com.limit.cache.bean.home.HomeItemEntity;
import com.limit.cache.bean.login.AutoRegisterEntity;
import com.limit.cache.bean.login.RegisterEntity;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.bean.vip.PayHistoryEntity;
import java.util.Map;
import p393d.p394a.AbstractC6883g;
import p448h.C7535z;
import p472k.p475b0.AbstractC7629c;
import p472k.p475b0.AbstractC7631e;
import p472k.p475b0.AbstractC7638l;
import p472k.p475b0.AbstractC7641o;
import p472k.p475b0.AbstractC7643q;

/* renamed from: com.limit.cache.f.b */
/* loaded from: classes.dex */
public interface AbstractC5444b {
    @AbstractC7631e
    @AbstractC7641o("/api/theme/movie_list")
    /* renamed from: A */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo20978A(@AbstractC7629c("theme_id") String str, @AbstractC7629c("page") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/member/message_show")
    /* renamed from: A0 */
    AbstractC6883g<BaseEntity<HtmlEntiy>> mo20979A0(@AbstractC7629c("id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/app/init_userinfo")
    /* renamed from: B */
    AbstractC6883g<BaseEntity<Auth>> mo20980B(@AbstractC7629c("device_id") String str, @AbstractC7629c("time") String str2, @AbstractC7629c("sign") String str3);

    @AbstractC7631e
    @AbstractC7641o("/api/obinfo/forget_password")
    /* renamed from: B0 */
    AbstractC6883g<BaseEntity<Object>> mo20981B0(@AbstractC7629c("mobile") String str, @AbstractC7629c("verify_code") String str2, @AbstractC7629c("new_password") String str3, @AbstractC7629c("secondPassword") String str4);

    @AbstractC7631e
    @AbstractC7641o("/api/star/follow")
    /* renamed from: C */
    AbstractC6883g<BaseEntity<Object>> mo20982C(@AbstractC7629c("id") String str);

    @AbstractC7641o("/api/obinfo/get_token")
    /* renamed from: C0 */
    AbstractC6883g<BaseEntity<ObGameToken>> mo20983C0();

    @AbstractC7631e
    @AbstractC7641o("/api/folder/detail")
    /* renamed from: D */
    AbstractC6883g<BaseEntity<SheetDetail>> mo20984D(@AbstractC7629c("id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/stars_search_v3")
    /* renamed from: D0 */
    AbstractC6883g<BaseEntity<ListEntity<Star>>> mo20985D0(@AbstractC7629c("keywords") String str, @AbstractC7629c("page") int i);

    @AbstractC7641o("/api/vip/index")
    /* renamed from: E */
    AbstractC6883g<BaseEntity<MyVipEntity>> mo20986E();

    @AbstractC7631e
    @AbstractC7641o("/api/star/movie_list")
    /* renamed from: E0 */
    AbstractC6883g<BaseEntity<ListEntity<ActorMovie>>> mo20987E0(@AbstractC7629c("star_id") String str, @AbstractC7629c("page") String str2, @AbstractC7629c("order_type") String str3);

    @AbstractC7631e
    @AbstractC7641o("/api/product/index")
    /* renamed from: F */
    AbstractC6883g<BaseEntity<ListEntity<ProductData>>> mo20988F(@AbstractC7629c("page") int i, @AbstractC7629c("sub_category_id") int i2, @AbstractC7629c("nation_id") int i3);

    @AbstractC7631e
    @AbstractC7641o("/api/obinfo/update_password")
    /* renamed from: F0 */
    AbstractC6883g<BaseEntity<Object>> mo20989F0(@AbstractC7629c("old_password") String str, @AbstractC7629c("new_password") String str2, @AbstractC7629c("secondPassword") String str3);

    @AbstractC7631e
    @AbstractC7641o("/api/app/other_total")
    /* renamed from: G */
    AbstractC6883g<BaseEntity<Object>> mo20990G(@AbstractC7629c("type") String str, @AbstractC7629c("url") String str2, @AbstractC7629c("code") String str3);

    @AbstractC7631e
    @AbstractC7641o("/api/member/getMovieBuyList")
    /* renamed from: G0 */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo20991G0(@AbstractC7629c("page") int i, @AbstractC7629c("row") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/products_search_v3")
    /* renamed from: H */
    AbstractC6883g<BaseEntity<ListEntity<ProductData>>> mo20992H(@AbstractC7629c("keywords") String str, @AbstractC7629c("page") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/like_add")
    /* renamed from: H0 */
    AbstractC6883g<BaseEntity<Object>> mo20993H0(@AbstractC7629c("movie_id") String str, @AbstractC7629c("folder_id") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/search_v2")
    /* renamed from: I */
    AbstractC6883g<BaseEntity<MvSearchType>> mo20994I(@AbstractC7629c("keywords") String str, @AbstractC7629c("page") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/comment_add")
    /* renamed from: I0 */
    AbstractC6883g<BaseEntity<Object>> mo20995I0(@AbstractC7629c("movie_id") String str, @AbstractC7629c("content") String str2);

    @AbstractC7641o("/api/member/getProLike")
    /* renamed from: J */
    AbstractC6883g<BaseEntity<ListEntity<SubscriptionProduct>>> mo20996J();

    @AbstractC7631e
    @AbstractC7641o("/api/v2/module/page_info")
    /* renamed from: J0 */
    AbstractC6883g<BaseEntity<ListEntity<HomeItemEntity>>> mo20997J0(@AbstractC7629c("id") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/play")
    /* renamed from: K */
    AbstractC6883g<BaseEntity<MoviesDetail>> mo20998K(@AbstractC7629c("id") String str);

    @AbstractC7641o("/api/member/promote_param")
    /* renamed from: K0 */
    AbstractC6883g<BaseEntity<MyShareEntity>> mo20999K0();

    @AbstractC7641o("/api/app/ggs")
    /* renamed from: L */
    AbstractC6883g<BaseEntity<AdData>> mo21000L();

    @AbstractC7631e
    @AbstractC7641o("/api/theme/detail")
    /* renamed from: L0 */
    AbstractC6883g<BaseEntity<ThemeDetail>> mo21001L0(@AbstractC7629c("theme_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/member_new/LoginNew")
    /* renamed from: M */
    AbstractC6883g<BaseEntity<Auth>> mo21002M(@AbstractC7629c("account") String str, @AbstractC7629c("password") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/movie_search_v3")
    /* renamed from: M0 */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21003M0(@AbstractC7629c("keywords") String str, @AbstractC7629c("page") int i, @AbstractC7629c("row") int i2, @AbstractC7629c("isTag") int i3);

    @AbstractC7631e
    @AbstractC7641o("/api/vip/buy")
    /* renamed from: N */
    AbstractC6883g<BaseEntity<VipBuyData>> mo21004N(@AbstractC7629c("type") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/comment_detail_replys")
    /* renamed from: N0 */
    AbstractC6883g<BaseEntity<ListEntity<MoviesComment>>> mo21005N0(@AbstractC7629c("movie_id") String str, @AbstractC7629c("comment_id") String str2, @AbstractC7629c("page") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/star/detail")
    /* renamed from: O */
    AbstractC6883g<BaseEntity<StarDetailData>> mo21006O(@AbstractC7629c("star_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/video_clip/like_cancel")
    /* renamed from: O0 */
    AbstractC6883g<BaseEntity<Object>> mo21007O0(@AbstractC7629c("video_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/app/getConfigV1")
    /* renamed from: P */
    AbstractC6883g<BaseEntity<ConfigEntity>> mo21008P(@AbstractC7629c("app_type") String str, @AbstractC7629c("version") String str2);

    @AbstractC7641o("/api/app/promo_link")
    /* renamed from: P0 */
    AbstractC6883g<BaseEntity<PromoLink>> mo21009P0();

    @AbstractC7631e
    @AbstractC7641o("/api/movie/cache")
    /* renamed from: Q */
    AbstractC6883g<BaseEntity<CacheUrl>> mo21010Q(@AbstractC7629c("movie_id") String str);

    @AbstractC7641o("/api/module/get_nav")
    /* renamed from: Q0 */
    AbstractC6883g<BaseEntity<ListEntity<Category>>> mo21011Q0();

    @AbstractC7631e
    @AbstractC7641o("/api/member/update_nick_name")
    /* renamed from: R */
    AbstractC6883g<BaseEntity<Object>> mo21012R(@AbstractC7629c("nick_name") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/comment")
    /* renamed from: R0 */
    AbstractC6883g<BaseEntity<ListEntity<MoviesComment>>> mo21013R0(@AbstractC7629c("id") String str, @AbstractC7629c("page") int i, @AbstractC7629c("order_type") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/member_new/reg")
    /* renamed from: S */
    AbstractC6883g<BaseEntity<RegisterEntity>> mo21014S(@AbstractC7629c("account") String str, @AbstractC7629c("password") String str2, @AbstractC7629c("promo_code") String str3);

    @AbstractC7631e
    @AbstractC7641o("/api/module/movie_list")
    /* renamed from: S0 */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21015S0(@AbstractC7629c("id") String str, @AbstractC7629c("type") String str2, @AbstractC7629c("page") int i, @AbstractC7629c("row") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/app/init_userinfo")
    /* renamed from: T */
    AbstractC6883g<BaseEntity<Auth>> mo21016T(@AbstractC7629c("device_id") String str, @AbstractC7629c("promotion_code") String str2, @AbstractC7629c("time") String str3, @AbstractC7629c("sign") String str4);

    @AbstractC7631e
    @AbstractC7641o("/api/app/click_adv")
    /* renamed from: T0 */
    AbstractC6883g<BaseEntity<Object>> mo21017T0(@AbstractC7629c("adv_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/line_pay/pay")
    /* renamed from: U */
    AbstractC6883g<BaseEntity<PayResult>> mo21018U(@AbstractC7629c("payid") String str, @AbstractC7629c("amount") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/buy_movie")
    /* renamed from: V */
    AbstractC6883g<BaseEntity<MovieBuyResult>> mo21019V(@AbstractC7629c("movie_id") String str);

    @AbstractC7641o("/api/member/index")
    /* renamed from: W */
    AbstractC6883g<BaseEntity<UserInfo>> mo21020W();

    @AbstractC7631e
    @AbstractC7641o("/api/star/index")
    /* renamed from: X */
    AbstractC6883g<BaseEntity<StarListData>> mo21021X(@AbstractC7629c("sub_category_id") String str, @AbstractC7629c("nation_id") String str2, @AbstractC7629c("sex") String str3, @AbstractC7629c("boobs") String str4, @AbstractC7629c("page") String str5);

    @AbstractC7631e
    @AbstractC7641o("/api/home/nation_list")
    /* renamed from: Y */
    AbstractC6883g<BaseEntity<ListEntity<Nation>>> mo21022Y(@AbstractC7629c("type") int i);

    @AbstractC7641o("/api/server/ping")
    /* renamed from: Z */
    AbstractC6883g<BaseEntity<Object>> mo21023Z();

    @AbstractC7631e
    @AbstractC7641o("/api/video_clip/share_info")
    /* renamed from: a */
    AbstractC6883g<BaseEntity<VideoShare>> mo21024a(@AbstractC7629c("video_id") String str);

    @AbstractC7641o("api/home/km_adv")
    /* renamed from: a0 */
    AbstractC6883g<BaseEntity<ListEntity<Banner>>> mo21025a0();

    @AbstractC7631e
    @AbstractC7641o("/api/movie/addPlay")
    /* renamed from: b */
    AbstractC6883g<BaseEntity<Map<String, String>>> mo21026b(@AbstractC7629c("movie_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/product/follow")
    /* renamed from: b0 */
    AbstractC6883g<BaseEntity<Object>> mo21027b0(@AbstractC7629c("id") String str);

    @AbstractC7641o("/api/tag/category")
    /* renamed from: c */
    AbstractC6883g<BaseEntity<ListEntity<MoviesTag>>> mo21028c();

    @AbstractC7631e
    @AbstractC7641o("api/member_new/bind_mobile")
    /* renamed from: c0 */
    AbstractC6883g<BaseEntity<Object>> mo21029c0(@AbstractC7629c("mobile") String str, @AbstractC7629c("verify_code") String str2);

    @AbstractC7641o("/api/member/promo_list_v3")
    /* renamed from: d */
    AbstractC6883g<BaseEntity<MyShareHistoryEntity>> mo21030d();

    @AbstractC7641o("/api/User/autoRegister")
    /* renamed from: d0 */
    AbstractC6883g<BaseEntity<AutoRegisterEntity>> mo21031d0();

    @AbstractC7631e
    @AbstractC7641o("/api/line_pay/log")
    /* renamed from: e */
    AbstractC6883g<BaseEntity<PayHistoryEntity>> mo21032e(@AbstractC7629c("page") int i, @AbstractC7629c("type") int i2, @AbstractC7629c("row") int i3);

    @AbstractC7641o("/api/member/getStarLike")
    /* renamed from: e0 */
    AbstractC6883g<BaseEntity<ListEntity<SubscriptionStart>>> mo21033e0();

    @AbstractC7631e
    @AbstractC7641o("/api/member/update_sex")
    /* renamed from: f */
    AbstractC6883g<BaseEntity<Object>> mo21034f(@AbstractC7629c("sex") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/video_clip/comment_list")
    /* renamed from: f0 */
    AbstractC6883g<BaseEntity<ListEntity<VideoComment>>> mo21035f0(@AbstractC7629c("video_id") String str, @AbstractC7629c("page") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/comment_up")
    /* renamed from: g */
    AbstractC6883g<BaseEntity<Object>> mo21036g(@AbstractC7629c("movie_id") String str, @AbstractC7629c("comment_id") String str2);

    @AbstractC7641o("/api/signin/index")
    /* renamed from: g0 */
    AbstractC6883g<BaseEntity<MySignInEntity>> mo21037g0();

    @AbstractC7641o("/api/line_pay/allpay")
    /* renamed from: h */
    AbstractC6883g<BaseEntity<RechargeData>> mo21038h();

    @AbstractC7631e
    @AbstractC7641o("/api/member_new/login_mobile")
    /* renamed from: h0 */
    AbstractC6883g<BaseEntity<Auth>> mo21039h0(@AbstractC7629c("mobile") String str, @AbstractC7629c("verify_code") String str2);

    @AbstractC7641o("/api/member/newmessage")
    /* renamed from: i */
    AbstractC6883g<BaseEntity<NewMessageEntity>> mo21040i();

    @AbstractC7631e
    @AbstractC7641o("/api/tag/movie_list")
    /* renamed from: i0 */
    AbstractC6883g<BaseEntity<ListEntity<MoviesAndTag>>> mo21041i0(@AbstractC7629c("tag_ids") String str, @AbstractC7629c("page") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/member/getMovieLike")
    /* renamed from: j */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21042j(@AbstractC7629c("page") int i, @AbstractC7629c("row") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/member/getVideoLike")
    /* renamed from: j0 */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21043j0(@AbstractC7629c("page") int i, @AbstractC7629c("row") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/app/check")
    /* renamed from: k */
    AbstractC6883g<BaseEntity<AppVersion>> mo21044k(@AbstractC7629c("app_type") String str, @AbstractC7629c("version") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/up_down")
    /* renamed from: k0 */
    AbstractC6883g<BaseEntity<Object>> mo21045k0(@AbstractC7629c("movie_id") String str, @AbstractC7629c("up_down") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/video_clip/comment_add")
    /* renamed from: l */
    AbstractC6883g<BaseEntity<VideoData>> mo21046l(@AbstractC7629c("video_id") String str, @AbstractC7629c("content") String str2);

    @AbstractC7631e
    @AbstractC7641o("/api/product/detail")
    /* renamed from: l0 */
    AbstractC6883g<BaseEntity<ProductDetail>> mo21047l0(@AbstractC7629c("id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/line_pay/payprice")
    /* renamed from: m */
    AbstractC6883g<BaseEntity<ListEntity<RechargeMoney>>> mo21048m(@AbstractC7629c("payid") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/playend")
    /* renamed from: m0 */
    AbstractC6883g<BaseEntity<Object>> mo21049m0(@AbstractC7629c("id") String str, @AbstractC7629c("start_time") String str2, @AbstractC7629c("end_time") String str3);

    @AbstractC7631e
    @AbstractC7641o("/api/member/notice")
    /* renamed from: n */
    AbstractC6883g<BaseEntity<ListEntity<Notice>>> mo21050n(@AbstractC7629c("page") String str);

    @AbstractC7641o("/api/member/view_times_v3")
    /* renamed from: n0 */
    AbstractC6883g<BaseEntity<ViewTimes>> mo21051n0();

    @AbstractC7631e
    @AbstractC7641o("/api/folder/add")
    /* renamed from: o */
    AbstractC6883g<BaseEntity<SheetFolder>> mo21052o(@AbstractC7629c("title") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/index")
    /* renamed from: o0 */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21053o0(@AbstractC7629c("category_id") String str, @AbstractC7629c("type_id") String str2, @AbstractC7629c("sub_category_id") String str3, @AbstractC7629c("product_id") String str4, @AbstractC7629c("page") int i, @AbstractC7629c("row") int i2);

    @AbstractC7641o("/api/member/update_avatar")
    @AbstractC7638l
    /* renamed from: p */
    AbstractC6883g<BaseEntity<UpdateAvatarResult>> mo21054p(@AbstractC7643q C7535z.C7538c c7538c);

    @AbstractC7631e
    @AbstractC7641o("/api/member/history_del")
    /* renamed from: p0 */
    AbstractC6883g<BaseEntity<Object>> mo21055p0(@AbstractC7629c("ids") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/comment_add")
    /* renamed from: q */
    AbstractC6883g<BaseEntity<Object>> mo21056q(@AbstractC7629c("movie_id") String str, @AbstractC7629c("comment_id") String str2, @AbstractC7629c("content") String str3);

    @AbstractC7631e
    @AbstractC7641o("/api/movie/guess_like")
    /* renamed from: q0 */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21057q0(@AbstractC7629c("page") int i, @AbstractC7629c("id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/app/send_sms_code")
    /* renamed from: r */
    AbstractC6883g<BaseEntity<SmsCode>> mo21058r(@AbstractC7629c("global_area_code") String str, @AbstractC7629c("mobile") String str2, @AbstractC7629c("operate") int i);

    @AbstractC7631e
    @AbstractC7641o("/api/member/message")
    /* renamed from: r0 */
    AbstractC6883g<BaseEntity<ListEntity<Notice>>> mo21059r0(@AbstractC7629c("page") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/member/notice_show")
    /* renamed from: s */
    AbstractC6883g<BaseEntity<HtmlEntiy>> mo21060s(@AbstractC7629c("id") String str);

    @AbstractC7641o("/api/member/clear_search_keywords")
    /* renamed from: s0 */
    AbstractC6883g<BaseEntity<Object>> mo21061s0();

    @AbstractC7641o("/api/v2/line_pay/amount")
    /* renamed from: t */
    AbstractC6883g<BaseEntity<PayAmountEntity>> mo21062t();

    @AbstractC7641o("/api/member/search_keywords")
    /* renamed from: t0 */
    AbstractC6883g<BaseEntity<ListEntity<KeyWords>>> mo21063t0();

    @AbstractC7631e
    @AbstractC7641o("/api/folder/del")
    /* renamed from: u */
    AbstractC6883g<BaseEntity<Object>> mo21064u(@AbstractC7629c("id") String str);

    @AbstractC7641o("/api/app/get_user_agreement")
    /* renamed from: u0 */
    AbstractC6883g<BaseEntity<HtmlEntiy>> mo21065u0();

    @AbstractC7641o("/api/app/hot_keywords")
    /* renamed from: v */
    AbstractC6883g<BaseEntity<ListEntity<VideoTag>>> mo21066v();

    @AbstractC7641o("/api/member/logout")
    /* renamed from: v0 */
    AbstractC6883g<BaseEntity<Auth>> mo21067v0();

    @AbstractC7631e
    @AbstractC7641o("/api/member/getMovieList")
    /* renamed from: w */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21068w(@AbstractC7629c("page") int i, @AbstractC7629c("row") int i2);

    @AbstractC7631e
    @AbstractC7641o("/api/v2/module/module_movie_change")
    /* renamed from: w0 */
    AbstractC6883g<BaseEntity<ListEntity<Movies>>> mo21069w0(@AbstractC7629c("page") int i, @AbstractC7629c("id") int i2);

    @AbstractC7641o("/api/signin/sign")
    /* renamed from: x */
    AbstractC6883g<BaseEntity<Object>> mo21070x();

    @AbstractC7631e
    @AbstractC7641o("/api/video_clip/play")
    /* renamed from: x0 */
    AbstractC6883g<BaseEntity<PlayRecord>> mo21071x0(@AbstractC7629c("video_id") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/member/history")
    /* renamed from: y */
    AbstractC6883g<BaseEntity<ListEntity<CacheMovie>>> mo21072y(@AbstractC7629c("page") String str);

    @AbstractC7631e
    @AbstractC7641o("/api/Member/updateInfo")
    /* renamed from: y0 */
    AbstractC6883g<BaseEntity<Object>> mo21073y0(@AbstractC7629c("account") String str);

    @AbstractC7641o("/api/folder/index")
    /* renamed from: z */
    AbstractC6883g<BaseEntity<SheetFolderList>> mo21074z();

    @AbstractC7631e
    @AbstractC7641o("/api/video_clip/like_add")
    /* renamed from: z0 */
    AbstractC6883g<BaseEntity<Object>> mo21075z0(@AbstractC7629c("video_id") String str);
}
