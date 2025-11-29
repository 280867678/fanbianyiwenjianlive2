package com.limit.cache.p338f;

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
import p392d.p393a.AbstractC6910g;
import p446h.C7562z;
import p469k.p472b0.AbstractC7656c;
import p469k.p472b0.AbstractC7658e;
import p469k.p472b0.AbstractC7665l;
import p469k.p472b0.AbstractC7668o;
import p469k.p472b0.AbstractC7670q;

/* renamed from: com.limit.cache.f.b */
/* loaded from: classes.dex */
public interface AbstractC5470b {
    @AbstractC7658e
    @AbstractC7668o("/api/theme/movie_list")
    /* renamed from: A */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7213A(@AbstractC7656c("theme_id") String str, @AbstractC7656c("page") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/member/message_show")
    /* renamed from: A0 */
    AbstractC6910g<BaseEntity<HtmlEntiy>> m7212A0(@AbstractC7656c("id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/app/init_userinfo")
    /* renamed from: B */
    AbstractC6910g<BaseEntity<Auth>> m7211B(@AbstractC7656c("device_id") String str, @AbstractC7656c("time") String str2, @AbstractC7656c("sign") String str3);

    @AbstractC7658e
    @AbstractC7668o("/api/obinfo/forget_password")
    /* renamed from: B0 */
    AbstractC6910g<BaseEntity<Object>> m7210B0(@AbstractC7656c("mobile") String str, @AbstractC7656c("verify_code") String str2, @AbstractC7656c("new_password") String str3, @AbstractC7656c("secondPassword") String str4);

    @AbstractC7658e
    @AbstractC7668o("/api/star/follow")
    /* renamed from: C */
    AbstractC6910g<BaseEntity<Object>> m7209C(@AbstractC7656c("id") String str);

    @AbstractC7668o("/api/obinfo/get_token")
    /* renamed from: C0 */
    AbstractC6910g<BaseEntity<ObGameToken>> m7208C0();

    @AbstractC7658e
    @AbstractC7668o("/api/folder/detail")
    /* renamed from: D */
    AbstractC6910g<BaseEntity<SheetDetail>> m7207D(@AbstractC7656c("id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/stars_search_v3")
    /* renamed from: D0 */
    AbstractC6910g<BaseEntity<ListEntity<Star>>> m7206D0(@AbstractC7656c("keywords") String str, @AbstractC7656c("page") int i);

    @AbstractC7668o("/api/vip/index")
    /* renamed from: E */
    AbstractC6910g<BaseEntity<MyVipEntity>> m7205E();

    @AbstractC7658e
    @AbstractC7668o("/api/star/movie_list")
    /* renamed from: E0 */
    AbstractC6910g<BaseEntity<ListEntity<ActorMovie>>> m7204E0(@AbstractC7656c("star_id") String str, @AbstractC7656c("page") String str2, @AbstractC7656c("order_type") String str3);

    @AbstractC7658e
    @AbstractC7668o("/api/product/index")
    /* renamed from: F */
    AbstractC6910g<BaseEntity<ListEntity<ProductData>>> m7203F(@AbstractC7656c("page") int i, @AbstractC7656c("sub_category_id") int i2, @AbstractC7656c("nation_id") int i3);

    @AbstractC7658e
    @AbstractC7668o("/api/obinfo/update_password")
    /* renamed from: F0 */
    AbstractC6910g<BaseEntity<Object>> m7202F0(@AbstractC7656c("old_password") String str, @AbstractC7656c("new_password") String str2, @AbstractC7656c("secondPassword") String str3);

    @AbstractC7658e
    @AbstractC7668o("/api/app/other_total")
    /* renamed from: G */
    AbstractC6910g<BaseEntity<Object>> m7201G(@AbstractC7656c("type") String str, @AbstractC7656c("url") String str2, @AbstractC7656c("code") String str3);

    @AbstractC7658e
    @AbstractC7668o("/api/member/getMovieBuyList")
    /* renamed from: G0 */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7200G0(@AbstractC7656c("page") int i, @AbstractC7656c("row") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/products_search_v3")
    /* renamed from: H */
    AbstractC6910g<BaseEntity<ListEntity<ProductData>>> m7199H(@AbstractC7656c("keywords") String str, @AbstractC7656c("page") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/like_add")
    /* renamed from: H0 */
    AbstractC6910g<BaseEntity<Object>> m7198H0(@AbstractC7656c("movie_id") String str, @AbstractC7656c("folder_id") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/search_v2")
    /* renamed from: I */
    AbstractC6910g<BaseEntity<MvSearchType>> m7197I(@AbstractC7656c("keywords") String str, @AbstractC7656c("page") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/comment_add")
    /* renamed from: I0 */
    AbstractC6910g<BaseEntity<Object>> m7196I0(@AbstractC7656c("movie_id") String str, @AbstractC7656c("content") String str2);

    @AbstractC7668o("/api/member/getProLike")
    /* renamed from: J */
    AbstractC6910g<BaseEntity<ListEntity<SubscriptionProduct>>> m7195J();

    @AbstractC7658e
    @AbstractC7668o("/api/v2/module/page_info")
    /* renamed from: J0 */
    AbstractC6910g<BaseEntity<ListEntity<HomeItemEntity>>> m7194J0(@AbstractC7656c("id") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/play")
    /* renamed from: K */
    AbstractC6910g<BaseEntity<MoviesDetail>> m7193K(@AbstractC7656c("id") String str);

    @AbstractC7668o("/api/member/promote_param")
    /* renamed from: K0 */
    AbstractC6910g<BaseEntity<MyShareEntity>> m7192K0();

    @AbstractC7668o("/api/app/ggs")
    /* renamed from: L */
    AbstractC6910g<BaseEntity<AdData>> m7191L();

    @AbstractC7658e
    @AbstractC7668o("/api/theme/detail")
    /* renamed from: L0 */
    AbstractC6910g<BaseEntity<ThemeDetail>> m7190L0(@AbstractC7656c("theme_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/member_new/LoginNew")
    /* renamed from: M */
    AbstractC6910g<BaseEntity<Auth>> m7189M(@AbstractC7656c("account") String str, @AbstractC7656c("password") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/movie_search_v3")
    /* renamed from: M0 */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7188M0(@AbstractC7656c("keywords") String str, @AbstractC7656c("page") int i, @AbstractC7656c("row") int i2, @AbstractC7656c("isTag") int i3);

    @AbstractC7658e
    @AbstractC7668o("/api/vip/buy")
    /* renamed from: N */
    AbstractC6910g<BaseEntity<VipBuyData>> m7187N(@AbstractC7656c("type") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/comment_detail_replys")
    /* renamed from: N0 */
    AbstractC6910g<BaseEntity<ListEntity<MoviesComment>>> m7186N0(@AbstractC7656c("movie_id") String str, @AbstractC7656c("comment_id") String str2, @AbstractC7656c("page") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/star/detail")
    /* renamed from: O */
    AbstractC6910g<BaseEntity<StarDetailData>> m7185O(@AbstractC7656c("star_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/video_clip/like_cancel")
    /* renamed from: O0 */
    AbstractC6910g<BaseEntity<Object>> m7184O0(@AbstractC7656c("video_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/app/getConfigV1")
    /* renamed from: P */
    AbstractC6910g<BaseEntity<ConfigEntity>> m7183P(@AbstractC7656c("app_type") String str, @AbstractC7656c("version") String str2);

    @AbstractC7668o("/api/app/promo_link")
    /* renamed from: P0 */
    AbstractC6910g<BaseEntity<PromoLink>> m7182P0();

    @AbstractC7658e
    @AbstractC7668o("/api/movie/cache")
    /* renamed from: Q */
    AbstractC6910g<BaseEntity<CacheUrl>> m7181Q(@AbstractC7656c("movie_id") String str);

    @AbstractC7668o("/api/module/get_nav")
    /* renamed from: Q0 */
    AbstractC6910g<BaseEntity<ListEntity<Category>>> m7180Q0();

    @AbstractC7658e
    @AbstractC7668o("/api/member/update_nick_name")
    /* renamed from: R */
    AbstractC6910g<BaseEntity<Object>> m7179R(@AbstractC7656c("nick_name") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/comment")
    /* renamed from: R0 */
    AbstractC6910g<BaseEntity<ListEntity<MoviesComment>>> m7178R0(@AbstractC7656c("id") String str, @AbstractC7656c("page") int i, @AbstractC7656c("order_type") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/member_new/reg")
    /* renamed from: S */
    AbstractC6910g<BaseEntity<RegisterEntity>> m7177S(@AbstractC7656c("account") String str, @AbstractC7656c("password") String str2, @AbstractC7656c("promo_code") String str3);

    @AbstractC7658e
    @AbstractC7668o("/api/module/movie_list")
    /* renamed from: S0 */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7176S0(@AbstractC7656c("id") String str, @AbstractC7656c("type") String str2, @AbstractC7656c("page") int i, @AbstractC7656c("row") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/app/init_userinfo")
    /* renamed from: T */
    AbstractC6910g<BaseEntity<Auth>> m7175T(@AbstractC7656c("device_id") String str, @AbstractC7656c("promotion_code") String str2, @AbstractC7656c("time") String str3, @AbstractC7656c("sign") String str4);

    @AbstractC7658e
    @AbstractC7668o("/api/app/click_adv")
    /* renamed from: T0 */
    AbstractC6910g<BaseEntity<Object>> m7174T0(@AbstractC7656c("adv_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/line_pay/pay")
    /* renamed from: U */
    AbstractC6910g<BaseEntity<PayResult>> m7173U(@AbstractC7656c("payid") String str, @AbstractC7656c("amount") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/buy_movie")
    /* renamed from: V */
    AbstractC6910g<BaseEntity<MovieBuyResult>> m7172V(@AbstractC7656c("movie_id") String str);

    @AbstractC7668o("/api/member/index")
    /* renamed from: W */
    AbstractC6910g<BaseEntity<UserInfo>> m7171W();

    @AbstractC7658e
    @AbstractC7668o("/api/star/index")
    /* renamed from: X */
    AbstractC6910g<BaseEntity<StarListData>> m7170X(@AbstractC7656c("sub_category_id") String str, @AbstractC7656c("nation_id") String str2, @AbstractC7656c("sex") String str3, @AbstractC7656c("boobs") String str4, @AbstractC7656c("page") String str5);

    @AbstractC7658e
    @AbstractC7668o("/api/home/nation_list")
    /* renamed from: Y */
    AbstractC6910g<BaseEntity<ListEntity<Nation>>> m7169Y(@AbstractC7656c("type") int i);

    @AbstractC7668o("/api/server/ping")
    /* renamed from: Z */
    AbstractC6910g<BaseEntity<Object>> m7168Z();

    @AbstractC7658e
    @AbstractC7668o("/api/video_clip/share_info")
    /* renamed from: a */
    AbstractC6910g<BaseEntity<VideoShare>> m7167a(@AbstractC7656c("video_id") String str);

    @AbstractC7668o("api/home/km_adv")
    /* renamed from: a0 */
    AbstractC6910g<BaseEntity<ListEntity<Banner>>> m7166a0();

    @AbstractC7658e
    @AbstractC7668o("/api/movie/addPlay")
    /* renamed from: b */
    AbstractC6910g<BaseEntity<Map<String, String>>> m7165b(@AbstractC7656c("movie_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/product/follow")
    /* renamed from: b0 */
    AbstractC6910g<BaseEntity<Object>> m7164b0(@AbstractC7656c("id") String str);

    @AbstractC7668o("/api/tag/category")
    /* renamed from: c */
    AbstractC6910g<BaseEntity<ListEntity<MoviesTag>>> m7163c();

    @AbstractC7658e
    @AbstractC7668o("api/member_new/bind_mobile")
    /* renamed from: c0 */
    AbstractC6910g<BaseEntity<Object>> m7162c0(@AbstractC7656c("mobile") String str, @AbstractC7656c("verify_code") String str2);

    @AbstractC7668o("/api/member/promo_list_v3")
    /* renamed from: d */
    AbstractC6910g<BaseEntity<MyShareHistoryEntity>> m7161d();

    @AbstractC7668o("/api/User/autoRegister")
    /* renamed from: d0 */
    AbstractC6910g<BaseEntity<AutoRegisterEntity>> m7160d0();

    @AbstractC7658e
    @AbstractC7668o("/api/line_pay/log")
    /* renamed from: e */
    AbstractC6910g<BaseEntity<PayHistoryEntity>> m7159e(@AbstractC7656c("page") int i, @AbstractC7656c("type") int i2, @AbstractC7656c("row") int i3);

    @AbstractC7668o("/api/member/getStarLike")
    /* renamed from: e0 */
    AbstractC6910g<BaseEntity<ListEntity<SubscriptionStart>>> m7158e0();

    @AbstractC7658e
    @AbstractC7668o("/api/member/update_sex")
    /* renamed from: f */
    AbstractC6910g<BaseEntity<Object>> m7157f(@AbstractC7656c("sex") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/video_clip/comment_list")
    /* renamed from: f0 */
    AbstractC6910g<BaseEntity<ListEntity<VideoComment>>> m7156f0(@AbstractC7656c("video_id") String str, @AbstractC7656c("page") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/comment_up")
    /* renamed from: g */
    AbstractC6910g<BaseEntity<Object>> m7155g(@AbstractC7656c("movie_id") String str, @AbstractC7656c("comment_id") String str2);

    @AbstractC7668o("/api/signin/index")
    /* renamed from: g0 */
    AbstractC6910g<BaseEntity<MySignInEntity>> m7154g0();

    @AbstractC7668o("/api/line_pay/allpay")
    /* renamed from: h */
    AbstractC6910g<BaseEntity<RechargeData>> m7153h();

    @AbstractC7658e
    @AbstractC7668o("/api/member_new/login_mobile")
    /* renamed from: h0 */
    AbstractC6910g<BaseEntity<Auth>> m7152h0(@AbstractC7656c("mobile") String str, @AbstractC7656c("verify_code") String str2);

    @AbstractC7668o("/api/member/newmessage")
    /* renamed from: i */
    AbstractC6910g<BaseEntity<NewMessageEntity>> m7151i();

    @AbstractC7658e
    @AbstractC7668o("/api/tag/movie_list")
    /* renamed from: i0 */
    AbstractC6910g<BaseEntity<ListEntity<MoviesAndTag>>> m7150i0(@AbstractC7656c("tag_ids") String str, @AbstractC7656c("page") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/member/getMovieLike")
    /* renamed from: j */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7149j(@AbstractC7656c("page") int i, @AbstractC7656c("row") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/member/getVideoLike")
    /* renamed from: j0 */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7148j0(@AbstractC7656c("page") int i, @AbstractC7656c("row") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/app/check")
    /* renamed from: k */
    AbstractC6910g<BaseEntity<AppVersion>> m7147k(@AbstractC7656c("app_type") String str, @AbstractC7656c("version") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/up_down")
    /* renamed from: k0 */
    AbstractC6910g<BaseEntity<Object>> m7146k0(@AbstractC7656c("movie_id") String str, @AbstractC7656c("up_down") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/video_clip/comment_add")
    /* renamed from: l */
    AbstractC6910g<BaseEntity<VideoData>> m7145l(@AbstractC7656c("video_id") String str, @AbstractC7656c("content") String str2);

    @AbstractC7658e
    @AbstractC7668o("/api/product/detail")
    /* renamed from: l0 */
    AbstractC6910g<BaseEntity<ProductDetail>> m7144l0(@AbstractC7656c("id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/line_pay/payprice")
    /* renamed from: m */
    AbstractC6910g<BaseEntity<ListEntity<RechargeMoney>>> m7143m(@AbstractC7656c("payid") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/playend")
    /* renamed from: m0 */
    AbstractC6910g<BaseEntity<Object>> m7142m0(@AbstractC7656c("id") String str, @AbstractC7656c("start_time") String str2, @AbstractC7656c("end_time") String str3);

    @AbstractC7658e
    @AbstractC7668o("/api/member/notice")
    /* renamed from: n */
    AbstractC6910g<BaseEntity<ListEntity<Notice>>> m7141n(@AbstractC7656c("page") String str);

    @AbstractC7668o("/api/member/view_times_v3")
    /* renamed from: n0 */
    AbstractC6910g<BaseEntity<ViewTimes>> m7140n0();

    @AbstractC7658e
    @AbstractC7668o("/api/folder/add")
    /* renamed from: o */
    AbstractC6910g<BaseEntity<SheetFolder>> m7139o(@AbstractC7656c("title") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/index")
    /* renamed from: o0 */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7138o0(@AbstractC7656c("category_id") String str, @AbstractC7656c("type_id") String str2, @AbstractC7656c("sub_category_id") String str3, @AbstractC7656c("product_id") String str4, @AbstractC7656c("page") int i, @AbstractC7656c("row") int i2);

    @AbstractC7668o("/api/member/update_avatar")
    @AbstractC7665l
    /* renamed from: p */
    AbstractC6910g<BaseEntity<UpdateAvatarResult>> m7137p(@AbstractC7670q C7562z.C7565c c7565c);

    @AbstractC7658e
    @AbstractC7668o("/api/member/history_del")
    /* renamed from: p0 */
    AbstractC6910g<BaseEntity<Object>> m7136p0(@AbstractC7656c("ids") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/comment_add")
    /* renamed from: q */
    AbstractC6910g<BaseEntity<Object>> m7135q(@AbstractC7656c("movie_id") String str, @AbstractC7656c("comment_id") String str2, @AbstractC7656c("content") String str3);

    @AbstractC7658e
    @AbstractC7668o("/api/movie/guess_like")
    /* renamed from: q0 */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7134q0(@AbstractC7656c("page") int i, @AbstractC7656c("id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/app/send_sms_code")
    /* renamed from: r */
    AbstractC6910g<BaseEntity<SmsCode>> m7133r(@AbstractC7656c("global_area_code") String str, @AbstractC7656c("mobile") String str2, @AbstractC7656c("operate") int i);

    @AbstractC7658e
    @AbstractC7668o("/api/member/message")
    /* renamed from: r0 */
    AbstractC6910g<BaseEntity<ListEntity<Notice>>> m7132r0(@AbstractC7656c("page") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/member/notice_show")
    /* renamed from: s */
    AbstractC6910g<BaseEntity<HtmlEntiy>> m7131s(@AbstractC7656c("id") String str);

    @AbstractC7668o("/api/member/clear_search_keywords")
    /* renamed from: s0 */
    AbstractC6910g<BaseEntity<Object>> m7130s0();

    @AbstractC7668o("/api/v2/line_pay/amount")
    /* renamed from: t */
    AbstractC6910g<BaseEntity<PayAmountEntity>> m7129t();

    @AbstractC7668o("/api/member/search_keywords")
    /* renamed from: t0 */
    AbstractC6910g<BaseEntity<ListEntity<KeyWords>>> m7128t0();

    @AbstractC7658e
    @AbstractC7668o("/api/folder/del")
    /* renamed from: u */
    AbstractC6910g<BaseEntity<Object>> m7127u(@AbstractC7656c("id") String str);

    @AbstractC7668o("/api/app/get_user_agreement")
    /* renamed from: u0 */
    AbstractC6910g<BaseEntity<HtmlEntiy>> m7126u0();

    @AbstractC7668o("/api/app/hot_keywords")
    /* renamed from: v */
    AbstractC6910g<BaseEntity<ListEntity<VideoTag>>> m7125v();

    @AbstractC7668o("/api/member/logout")
    /* renamed from: v0 */
    AbstractC6910g<BaseEntity<Auth>> m7124v0();

    @AbstractC7658e
    @AbstractC7668o("/api/member/getMovieList")
    /* renamed from: w */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7123w(@AbstractC7656c("page") int i, @AbstractC7656c("row") int i2);

    @AbstractC7658e
    @AbstractC7668o("/api/v2/module/module_movie_change")
    /* renamed from: w0 */
    AbstractC6910g<BaseEntity<ListEntity<Movies>>> m7122w0(@AbstractC7656c("page") int i, @AbstractC7656c("id") int i2);

    @AbstractC7668o("/api/signin/sign")
    /* renamed from: x */
    AbstractC6910g<BaseEntity<Object>> m7121x();

    @AbstractC7658e
    @AbstractC7668o("/api/video_clip/play")
    /* renamed from: x0 */
    AbstractC6910g<BaseEntity<PlayRecord>> m7120x0(@AbstractC7656c("video_id") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/member/history")
    /* renamed from: y */
    AbstractC6910g<BaseEntity<ListEntity<CacheMovie>>> m7119y(@AbstractC7656c("page") String str);

    @AbstractC7658e
    @AbstractC7668o("/api/Member/updateInfo")
    /* renamed from: y0 */
    AbstractC6910g<BaseEntity<Object>> m7118y0(@AbstractC7656c("account") String str);

    @AbstractC7668o("/api/folder/index")
    /* renamed from: z */
    AbstractC6910g<BaseEntity<SheetFolderList>> m7117z();

    @AbstractC7658e
    @AbstractC7668o("/api/video_clip/like_add")
    /* renamed from: z0 */
    AbstractC6910g<BaseEntity<Object>> m7116z0(@AbstractC7656c("video_id") String str);
}
