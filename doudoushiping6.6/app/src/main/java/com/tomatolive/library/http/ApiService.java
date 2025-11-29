package com.tomatolive.library.http;

import android.support.annotation.AbstractC0208af;
import com.tomatolive.library.model.ActivityListEntity;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.AnchorStartLiveEntity;
import com.tomatolive.library.model.AppealHistoryEntity;
import com.tomatolive.library.model.AppealInfoEntity;
import com.tomatolive.library.model.AwardDetailEntity;
import com.tomatolive.library.model.AwardHistoryEntity;
import com.tomatolive.library.model.BackpackItemEntity;
import com.tomatolive.library.model.BannedEntity;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.BoomStatusEntity;
import com.tomatolive.library.model.CarDownloadEntity;
import com.tomatolive.library.model.CarEntity;
import com.tomatolive.library.model.CarHistoryRecordEntity;
import com.tomatolive.library.model.ChatPreviewEntity;
import com.tomatolive.library.model.CheckTicketEntity;
import com.tomatolive.library.model.ComponentsEntity;
import com.tomatolive.library.model.CountryCodeEntity;
import com.tomatolive.library.model.CoverEntity;
import com.tomatolive.library.model.ExpenseCarDetailEntity;
import com.tomatolive.library.model.ExpenseMenuEntity;
import com.tomatolive.library.model.GiftDownloadItemEntity;
import com.tomatolive.library.model.GiftIncomeExpenseDetail;
import com.tomatolive.library.model.GiftWallEntity;
import com.tomatolive.library.model.GuardIncomeExpenseDetail;
import com.tomatolive.library.model.GuardItemEntity;
import com.tomatolive.library.model.HdDrawEndEntity;
import com.tomatolive.library.model.ImpressionEntity;
import com.tomatolive.library.model.IncomeMenuEntity;
import com.tomatolive.library.model.IndexRankEntity;
import com.tomatolive.library.model.LabelEntity;
import com.tomatolive.library.model.LiveAdEntity;
import com.tomatolive.library.model.LiveEndEntity;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.model.LiveEvaluationEntity;
import com.tomatolive.library.model.LiveHelperAppConfigEntity;
import com.tomatolive.library.model.LiveInitInfoEntity;
import com.tomatolive.library.model.LiveItemEntity;
import com.tomatolive.library.model.LivePreNoticeEntity;
import com.tomatolive.library.model.LiveStatusEntity;
import com.tomatolive.library.model.LogEventConfigEntity;
import com.tomatolive.library.model.LotteryLuckReportEntity;
import com.tomatolive.library.model.LotteryRecordEntity;
import com.tomatolive.library.model.LotteryTicketNumEntity;
import com.tomatolive.library.model.LotteryTurntableDrawEntity;
import com.tomatolive.library.model.LotteryTurntableInfoEntity;
import com.tomatolive.library.model.LotteryUserRankEntity;
import com.tomatolive.library.model.LuckValueEntity;
import com.tomatolive.library.model.MedalEntity;
import com.tomatolive.library.model.MessageDetailEntity;
import com.tomatolive.library.model.MyAccountEntity;
import com.tomatolive.library.model.MyCarEntity;
import com.tomatolive.library.model.MyClanEntity;
import com.tomatolive.library.model.MyLiveEntity;
import com.tomatolive.library.model.MyNobilityEntity;
import com.tomatolive.library.model.MyTicketEntity;
import com.tomatolive.library.model.NobilityDownLoadEntity;
import com.tomatolive.library.model.NobilityEntity;
import com.tomatolive.library.model.NobilityOpenRecordEntity;
import com.tomatolive.library.model.NobilityRecommendHistoryEntity;
import com.tomatolive.library.model.NobleIncomeExpenseEntity;
import com.tomatolive.library.model.OnLineUsersEntity;
import com.tomatolive.library.model.PKConfigEntity;
import com.tomatolive.library.model.PKRecordEntity;
import com.tomatolive.library.model.PaidLiveIncomeExpenseEntity;
import com.tomatolive.library.model.PayLiveEntity;
import com.tomatolive.library.model.PopularCardEntity;
import com.tomatolive.library.model.PropConfigEntity;
import com.tomatolive.library.model.PropsIncomeExpenseDetail;
import com.tomatolive.library.model.QMInteractTaskConfigEntity;
import com.tomatolive.library.model.QMInteractTaskEntity;
import com.tomatolive.library.model.QMInteractTaskListEntity;
import com.tomatolive.library.model.ReceiveGiftRecordPageEntity;
import com.tomatolive.library.model.RelationLastLiveEntity;
import com.tomatolive.library.model.ScoreGiftIncomeExpenseDetail;
import com.tomatolive.library.model.StartLiveNotifyEntity;
import com.tomatolive.library.model.StartLiveVerifyEntity;
import com.tomatolive.library.model.SysParamsInfoEntity;
import com.tomatolive.library.model.TaskBoxEntity;
import com.tomatolive.library.model.TicketRoomInfoEntity;
import com.tomatolive.library.model.TrumpetStatusEntity;
import com.tomatolive.library.model.TurntableGiftIncomeExpenseDetail;
import com.tomatolive.library.model.UploadFileEntity;
import com.tomatolive.library.model.UserAchieveEntity;
import com.tomatolive.library.model.UserCardEntity;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.model.WeekStarAnchorEntity;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.model.YYNoticeEntity;
import com.tomatolive.library.model.YYRTCEntity;
import com.tomatolive.library.model.cache.VersionCacheEntity;
import com.tomatolive.library.model.p399db.GiftBoxEntity;
import io.reactivex.AbstractC18590z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import retrofit2.p609b.AbstractC21727a;
import retrofit2.p609b.AbstractC21732f;
import retrofit2.p609b.AbstractC21737k;
import retrofit2.p609b.AbstractC21741o;
import retrofit2.p609b.AbstractC21746t;
import retrofit2.p609b.AbstractC21749w;
import retrofit2.p609b.AbstractC21750x;

/* loaded from: classes3.dex */
public interface ApiService {
    public static final String BASE_START_LIVE_NOTIFY_URL = "tl/live/startLiveNotify/";
    public static final String BASE_TL_ACTIVITY_URL = "tl/activity/";
    public static final String BASE_TL_ANCHOR_INCOME_SERVER_URL = "tl/statistic/mobile/anchor/income";
    public static final String BASE_TL_ANCHOR_PK_LM_URL = "tl/anchorPk/lianmai/";
    public static final String BASE_TL_ANCHOR_PK_URL = "tl/anchorPk/";
    public static final String BASE_TL_AUDIO_URL = "tl/audio/";
    public static final String BASE_TL_AUDIO_VIDEO_ROOM_ANCHOR_URL = "tl/audio/videoRoom/anchor/";
    public static final String BASE_TL_AUDIO_VIDEO_ROOM_URL = "tl/audio/videoRoom/";
    public static final String BASE_TL_AUDIO_VIDEO_ROOM_USER_URL = "tl/audio/videoRoom/user/";
    public static final String BASE_TL_AUDIO_VOICE_ROOM_ANCHOR_URL = "tl/audio/voiceRoom/anchor/";
    public static final String BASE_TL_AUDIO_VOICE_ROOM_URL = "tl/audio/voiceRoom/";
    public static final String BASE_TL_AUDIO_VOICE_ROOM_USER_URL = "tl/audio/voiceRoom/user/";
    public static final String BASE_TL_AUTH_URL = "tl/auth/";
    public static final String BASE_TL_AUTH_USER_SERVICE_INDEX_URL = "tl/auth/userService/mobile/index/";
    public static final String BASE_TL_CLAN_URL = "tl/clan/clanAdmin/";
    public static final String BASE_TL_EXP_ROOM_ACTION = "tl/exp/room/action";
    public static final String BASE_TL_FOLLOW_SERVER_URL = "tl/follow/mobile/follow/";
    public static final String BASE_TL_GIFT_ANCHOR_INCOME_SERVER_URL = "tl/gift/mobile/anchor/income/";
    public static final String BASE_TL_GIFT_ANCHOR_SERVER_URL = "tl/gift/anchor/";
    public static final String BASE_TL_GIFT_SERVER_URL = "tl/gift/";
    public static final String BASE_TL_GUARD_ANCHOR_INCOME_SERVER_URL = "tl/guard/mobile/anchor/income/";
    public static final String BASE_TL_GUARD_SERVER_URL = "tl/guard/";
    public static final String BASE_TL_GUARD_V1_SERVER_URL = "tl/guard/v1/guard/";
    public static final String BASE_TL_IMPRESSION_URL = "tl/user/impression/";
    public static final String BASE_TL_INDEX_ADV_URL = "tl/index/adv/";
    public static final String BASE_TL_INDEX_CACHE_URL = "tl/index/cache/";
    public static final String BASE_TL_INDEX_LIVE_URL = "tl/index/live/";
    public static final String BASE_TL_INDEX_MOBILE_URL = "tl/index/mobile/";
    public static final String BASE_TL_INDEX_SEARCH_URL = "tl/index/search/";
    public static final String BASE_TL_INDEX_URL = "tl/index/";
    public static final String BASE_TL_INTIMATE_ANCHOR_URL = "tl/activity/intimate/anchor/";
    public static final String BASE_TL_INTIMATE_URL = "tl/activity/intimate/";
    public static final String BASE_TL_INTIMATE_USER_URL = "tl/activity/intimate/user/";
    public static final String BASE_TL_ITEM_GIFT_BOX_SERVER_URL = "tl/item/giftBox/";
    public static final String BASE_TL_ITEM_MOBILE_SERVER_URL = "tl/item/mobile/";
    public static final String BASE_TL_ITEM_PROPS_SERVER_URL = "tl/item/mobile/props/";
    public static final String BASE_TL_ITEM_SERVER_URL = "tl/item/";
    public static final String BASE_TL_ITEM_TASK_BOX_SERVER_URL = "tl/item/taskBox/";
    public static final String BASE_TL_ITEM_USER_PROPS_SERVER_URL = "tl/item/mobile/userProps/";
    public static final String BASE_TL_LIVE_CORE_MOBILE_LIVE_URL = "tl/liveCore/mobile/live/";
    public static final String BASE_TL_LIVE_CORE_URL = "tl/liveCore/";
    public static final String BASE_TL_LIVE_DRAW_URL = "tl/activity/liveDraw/";
    public static final String BASE_TL_LIVE_HISTORY_URL = "tl/liveHistory/";
    public static final String BASE_TL_LIVE_MANGE_MOBILE_MY_LIVE_URL = "tl/liveManage/mobile/myLive/";
    public static final String BASE_TL_LIVE_MANGE_URL = "tl/liveManage/";
    public static final String BASE_TL_LIVE_MOBILE_LIVE_URL = "tl/live/mobile/live/";
    public static final String BASE_TL_LIVE_MOBILE_MY_LIVE_URL = "tl/live/mobile/myLive/";
    public static final String BASE_TL_LIVE_MOBILE_URL = "tl/live/mobile/";
    public static final String BASE_TL_LIVE_TICKET_ROOM_URL = "tl/live/ticketRoom/";
    public static final String BASE_TL_LIVE_URL = "tl/live/";
    public static final String BASE_TL_MESSAGE_URL = "tl/activity/messageBox/";
    public static final String BASE_TL_MOBILE_STATISTICS_SERVER_URL = "tl/statistic/mobile/statistics/";
    public static final String BASE_TL_MOBILE_STATISTIC_SERVER_URL = "tl/statistic/mobile/";
    public static final String BASE_TL_NOBILITY_SERVER_URL = "tl/nobility/";
    public static final String BASE_TL_POPULARITY_CARD = "tl/shop/myPopularityCard/";
    public static final String BASE_TL_REPORT_SERVER_URL = "tl/offence/offenceContent/";
    public static final String BASE_TL_SHOP_CAR_SERVER_URL = "tl/shop/car/";
    public static final String BASE_TL_SHOP_SERVER_URL = "tl/shop/";
    public static final String BASE_TL_STATISTIC_SERVER_URL = "tl/statistic/";
    public static final String BASE_TL_STATISTIC_USER_EXPENSE_SERVER_URL = "tl/statistic/user/expense/";
    public static final String BASE_TL_STREAM_SERVER_URL = "tl/streams/stream/";
    public static final String BASE_TL_TURNTABLE_SERVER_URL = "tl/turntable/";
    public static final String BASE_TL_URL = "tl/";
    public static final String BASE_TL_USER_ANCHOR_URL = "tl/user/anchor/";
    public static final String BASE_TL_USER_EXPENSE_SERVER_URL = "tl/statistic/mobile/user/expense";
    public static final String BASE_TL_USER_MOBILE_SERVER_URL = "tl/user/userService/mobile/";
    public static final String BASE_TL_USER_MOBILE_URL = "tl/user/mobile/";
    public static final String BASE_TL_USER_URL = "tl/user/";
    public static final String BASE_USER_CHAT_URL = "tl/chat/userMark/";
    public static final String BASE_USER_MARK_URL = "tl/user/userMark/";

    @AbstractC21741o(m385a = "tl/activity/liveDraw/saveWinningUserAddress")
    AbstractC18590z<HttpResultModel<Object>> addAddress(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/messageBox//addWinningMessage")
    AbstractC18590z<HttpResultModel<Object>> addWinningMessage(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/intimateTaskList")
    AbstractC18590z<HttpResultModel<List<QMInteractTaskEntity>>> anchorAcceptedTaskListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/intimateTaskList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<QMInteractTaskEntity>>> anchorSelectTaskListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/showTask")
    AbstractC18590z<HttpResultModel<QMInteractTaskListEntity>> anchorShowTaskListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/mobile/live/broadcastClickCountUpdate")
    AbstractC18590z<HttpResultModel<Object>> broadcastClickCountUpdate(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/cancelAppeal")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<Object>>> cancelAppealInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/userMark/cancel")
    AbstractC18590z<HttpResultModel<Object>> cancelWearCenterService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/mobile/live/submit/changeLiveStream")
    AbstractC18590z<HttpResultModel<Object>> changeLiveStreamService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/taskBox/finished")
    AbstractC18590z<HttpResultModel<Object>> changeTaskState(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/chargeTaskDel")
    AbstractC18590z<HttpResultModel<Object>> chargeTaskDelService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/chargeTaskList")
    AbstractC18590z<HttpResultModel<List<QMInteractTaskEntity>>> chargeTaskListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/publish")
    AbstractC18590z<HttpResultModel<Object>> chargeTaskPublishService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/chargeTaskUpdate")
    AbstractC18590z<HttpResultModel<QMInteractTaskEntity>> chargeTaskUpdateService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/configGiftThreshold")
    AbstractC18590z<HttpResultModel<Object>> configGiftThresholdService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21732f
    @AbstractC21749w
    AbstractC18590z<AbstractC19979ae> downLoadFile(@AbstractC0208af @AbstractC21750x String str);

    @AbstractC21741o(m385a = "tl/user/userMark/equip")
    AbstractC18590z<HttpResultModel<Object>> equipWearCenterService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/acceptInvitePk")
    AbstractC18590z<HttpResultModel<Object>> getAcceptInvitePkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/achievement/wall")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<UserAchieveEntity>>> getAchieveWallService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/addBlack")
    AbstractC18590z<HttpResultModel<Object>> getAddBlackService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/mobile/live/addHerald")
    AbstractC18590z<HttpResultModel<Object>> getAddLivePreNoticeService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/live/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveEntity>>> getAllListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/mobile/anchor/ispass")
    AbstractC18590z<HttpResultModel<AnchorEntity>> getAnchorAuthService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveHistory/liveFeedback/add")
    AbstractC18590z<HttpResultModel<Object>> getAnchorFeedbackService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/anchor/isFrozen")
    AbstractC18590z<HttpResultModel<AnchorEntity>> getAnchorFrozenStatusService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/guard/anchor/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getAnchorGuardListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/anchor/info")
    AbstractC18590z<HttpResultModel<AnchorEntity>> getAnchorInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/mobile/live/detail")
    AbstractC18590z<HttpResultModel<LiveEndEntity>> getAnchorLiveDetailService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/mobile/live/startLive/submit")
    AbstractC18590z<HttpResultModel<Object>> getAnchorStartLiveSubmitService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/mobile/live/startLive/verify")
    AbstractC18590z<HttpResultModel<StartLiveVerifyEntity>> getAnchorStartPayLiveService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/sysParam/appParamConfig/view")
    AbstractC18590z<HttpResultModel<PopularCardEntity>> getAppParamConfigService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/appealInfo")
    AbstractC18590z<HttpResultModel<AppealInfoEntity>> getAppealInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/appeal/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<AppealHistoryEntity>>> getAppealListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/follow/mobile/follow/followAnchorList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveEntity>>> getAttentionAnchorListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/follow/mobile/follow/addOrCancel")
    AbstractC18590z<HttpResultModel<Object>> getAttentionAnchorService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/getUserWinningDetailById")
    AbstractC18590z<HttpResultModel<AwardDetailEntity>> getAwardDetail(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/searchMyWinningRecodePageByUserId")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<AwardHistoryEntity>>> getAwardListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/userMark/badgeListForOwn")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<MedalEntity>>> getBadgeListForOwnService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/userMark/badgeListForUsed")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<MedalEntity>>> getBadgeListForUsedService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveManage/getBanPostUserIdAndLiveId")
    AbstractC18590z<HttpResultModel<LiveItemEntity>> getBanPostService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveManage/mobile/myLive/banPostSetting/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<BannedEntity>>> getBannedListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveManage/mobile/myLive/banPostSetting/banPost")
    AbstractC18590z<HttpResultModel<Object>> getBannedSetService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/adv/list")
    AbstractC18590z<HttpResultModel<List<BannerEntity>>> getBannerListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/boomStatus")
    AbstractC18590z<HttpResultModel<BoomStatusEntity>> getBoomStatusService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/car/buy")
    AbstractC18590z<HttpResultModel<Object>> getBuyCarService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/user/buyLiveTicket")
    AbstractC18590z<HttpResultModel<MyAccountEntity>> getBuyLiveTicketService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21732f(m395a = "tl/index/cache/version")
    AbstractC18590z<HttpResultModel<VersionCacheEntity>> getCacheVersionService(@AbstractC21746t(m378a = "appId") String str);

    @AbstractC21741o(m385a = "tl/anchorPk/cancelInvitePK")
    AbstractC18590z<HttpResultModel<Object>> getCancelInvitePkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/cancelRandomMathPK")
    AbstractC18590z<HttpResultModel<Object>> getCancelRandomMathPKService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/car/resource")
    AbstractC18590z<HttpResultModel<List<CarDownloadEntity>>> getCarDownloadList(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/car/record")
    AbstractC18590z<HttpResultModel<List<CarHistoryRecordEntity>>> getCarHistoryRecordListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/car/list")
    AbstractC18590z<HttpResultModel<List<CarEntity>>> getCarListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/statistics/income")
    AbstractC18590z<HttpResultModel<List<AnchorEntity>>> getCharmTopListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/chat/userMark/chatPreview")
    AbstractC18590z<HttpResultModel<ChatPreviewEntity>> getChatPreviewService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/user/checkTicket")
    AbstractC18590z<HttpResultModel<CheckTicketEntity>> getCheckTicketService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/adv/hits")
    AbstractC18590z<HttpResultModel<Object>> getClickAdService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/config/get")
    AbstractC18590z<HttpResultModel<PKConfigEntity>> getConfigInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/config/update")
    AbstractC18590z<HttpResultModel<Object>> getConfigUpdateService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/sys/countryCode/findAllCountryCode")
    AbstractC18590z<HttpResultModel<List<CountryCodeEntity>>> getCountryCodeService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/userService/mobile/live/getCurrentOnlineUserList")
    AbstractC18590z<HttpResultModel<OnLineUsersEntity>> getCurrentOnlineUserListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/statistics/expendByAnchorId")
    AbstractC18590z<HttpResultModel<List<AnchorEntity>>> getDedicateTopListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/searchAnchorDrawResultByDrawId")
    AbstractC18590z<HttpResultModel<HdDrawEndEntity>> getEndLiveDrawInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/enjoyList")
    AbstractC18590z<HttpResultModel<List<LiveEntity>>> getEnjoyListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/enterHide/set")
    AbstractC18590z<HttpResultModel<Object>> getEnterHideService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/auth/userService/mobile/index/leaveLiveModule")
    AbstractC18590z<HttpResultModel<Object>> getExitSDKService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/user/expense/car")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<ExpenseCarDetailEntity>>> getExpenseCarListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/user/expense/gift")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<GiftIncomeExpenseDetail>>> getExpenseGiftListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/user/expense/guard")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<GuardIncomeExpenseDetail>>> getExpenseGuardListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/user/expense/nobility")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<NobleIncomeExpenseEntity>>> getExpenseNobleListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/user/expense/liveTicket")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<PaidLiveIncomeExpenseEntity>>> getExpensePaidLiveService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/mobile/props/expendRecords")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getExpensePropsListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/expense/prop")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getExpensePropsPriceListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/user/expense/score")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<ScoreGiftIncomeExpenseDetail>>> getExpenseScoreGiftListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = BASE_TL_USER_EXPENSE_SERVER_URL)
    AbstractC18590z<HttpResultModel<ExpenseMenuEntity>> getExpenseStatisticsService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/user/expense/luckyGift")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<TurntableGiftIncomeExpenseDetail>>> getExpenseTurntableGiftListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/feeList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveEntity>>> getFeeTagListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/component/list")
    AbstractC18590z<HttpResultModel<List<ComponentsEntity>>> getGameComponentService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/giftBag/get")
    AbstractC18590z<HttpResultModel<ActivityListEntity>> getGiftBagService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/giftBox/list")
    AbstractC18590z<HttpResultModel<List<GiftBoxEntity>>> getGiftBoxListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/anchor/giftWall/list")
    AbstractC18590z<HttpResultModel<List<GiftWallEntity>>> getGiftWallAnchorListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/giftWall")
    AbstractC18590z<HttpResultModel<List<GiftWallEntity.GiftWallGiftItemEntity>>> getGiftWallListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/anchor/giftWall")
    AbstractC18590z<HttpResultModel<GiftWallEntity>> getGiftWallService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/searchMyGivenPrizeRecordPageByUserId")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<AwardHistoryEntity>>> getGivenAwardListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/guard/v1/guard/list")
    AbstractC18590z<HttpResultModel<List<GuardItemEntity>>> getGuardListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/statistics/indexRank")
    AbstractC18590z<HttpResultModel<List<AnchorEntity>>> getHomeCharmTopListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/search/hotKey")
    AbstractC18590z<HttpResultModel<List<LabelEntity>>> getHotKeyListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveManage/mobile/myLive/liveManager")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<BannedEntity>>> getHouseListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveManage/mobile/myLive/liveManager/set")
    AbstractC18590z<HttpResultModel<Object>> getHouseManagerSetService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/impression/list")
    AbstractC18590z<HttpResultModel<List<ImpressionEntity>>> getImpressionListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/mobile/anchor/income/gift")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<GiftIncomeExpenseDetail>>> getIncomeGiftListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/guard/mobile/anchor/income/guard")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<GuardIncomeExpenseDetail>>> getIncomeGuardListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/anchor/income")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<NobleIncomeExpenseEntity>>> getIncomeNobleListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveHistory/mobile/anchor/income/liveTicket")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<PaidLiveIncomeExpenseEntity>>> getIncomePaidLiveService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/mobile/props/incomeRecords")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getIncomePropsListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/anchor/income/propRecord")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<PropsIncomeExpenseDetail>>> getIncomePropsPriceListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/anchor/income/scoreGift")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<ScoreGiftIncomeExpenseDetail>>> getIncomeScoreGiftListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = BASE_TL_ANCHOR_INCOME_SERVER_URL)
    AbstractC18590z<HttpResultModel<IncomeMenuEntity>> getIncomeStatisticsService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/anchor/income/luckyGift")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<TurntableGiftIncomeExpenseDetail>>> getIncomeTurntableGiftListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/statistics/getIndexRankConfig")
    AbstractC18590z<HttpResultModel<List<String>>> getIndexRankConfigService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/indexRank")
    AbstractC18590z<HttpResultModel<List<IndexRankEntity>>> getIndexRankService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/invitePk")
    AbstractC18590z<HttpResultModel<Object>> getInvitePkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/isOpenWeekGuard")
    AbstractC18590z<HttpResultModel<GuardItemEntity>> getIsOpenWeekGuardService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/lianmai/joinChannel")
    AbstractC18590z<HttpResultModel<Object>> getJoinLinkMicRoomService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveManage/judgeUserBanPost")
    AbstractC18590z<HttpResultModel<UserEntity>> getJudgeUserBanPostService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/mobile/labels")
    AbstractC18590z<HttpResultModel<List<LabelEntity>>> getLabelListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/lastStarGiftAnchorList")
    AbstractC18590z<HttpResultModel<List<WeekStarAnchorEntity>>> getLastStarGiftAnchorListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/v2/liveCountPage")
    AbstractC18590z<HttpResultModel<ReceiveGiftRecordPageEntity>> getLiveCountPageService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveHistory/liveEvaluation/add")
    AbstractC18590z<HttpResultModel<Object>> getLiveEndEvaluationService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/exp/room/action/enter")
    AbstractC18590z<HttpResultModel<Object>> getLiveEnterActionService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveHistory/liveEvaluation/get")
    AbstractC18590z<HttpResultModel<LiveEvaluationEntity>> getLiveEvaluationService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/mobile/live/getLiveInitInfo")
    AbstractC18590z<HttpResultModel<LiveInitInfoEntity>> getLiveInitInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = BASE_TL_EXP_ROOM_ACTION)
    AbstractC18590z<HttpResultModel<Object>> getLiveLeaveActionService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/liveOpenList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveEntity>>> getLiveOpenListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21732f(m395a = "tl/index/live/getLivePopularity")
    AbstractC18590z<HttpResultModel<LiveEntity>> getLivePopularityService(@AbstractC21746t(m378a = "appId") String str, @AbstractC21746t(m378a = "userAppId") String str2, @AbstractC21746t(m378a = "liveId") String str3);

    @AbstractC21741o(m385a = "tl/live/mobile/live/getHerald")
    AbstractC18590z<HttpResultModel<LivePreNoticeEntity>> getLivePreNoticeService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/liveStatus")
    AbstractC18590z<HttpResultModel<LiveStatusEntity>> getLiveStatusService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/data/event/config")
    AbstractC18590z<HttpResultModel<List<LogEventConfigEntity>>> getLogEventConfigService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/mobile/drawRecord")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LotteryRecordEntity>>> getLotteryDrawRecordService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/lotteryTicket/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<MyTicketEntity>>> getLotteryTicketListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/lotteryTicket/num")
    @Deprecated
    AbstractC18590z<HttpResultModel<LotteryTicketNumEntity>> getLotteryTicketService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/luckValue")
    AbstractC18590z<HttpResultModel<LuckValueEntity>> getLuckValueService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/messageBox/pageListWinningLeaveMessage")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<MessageDetailEntity>>> getMessageDetail(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/msgBroadcast/send")
    AbstractC18590z<HttpResultModel<Object>> getMsgBroadcastService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/car/me")
    AbstractC18590z<HttpResultModel<List<MyCarEntity>>> getMyCarListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/clan/clanAdmin/anchor/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<MyClanEntity>>> getMyClanListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/guard/me")
    AbstractC18590z<HttpResultModel<GuardItemEntity>> getMyGuardInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/mobile/myLive/initData")
    AbstractC18590z<HttpResultModel<MyLiveEntity>> getMyLiveInitDataService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/myNobility")
    AbstractC18590z<HttpResultModel<MyNobilityEntity>> getMyNobilityService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/buy")
    AbstractC18590z<HttpResultModel<MyAccountEntity>> getNobilityBuyService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/list")
    AbstractC18590z<HttpResultModel<List<NobilityEntity>>> getNobilityListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/record")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<NobilityOpenRecordEntity>>> getNobilityOpenRecordListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/myRecommendList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<NobilityRecommendHistoryEntity>>> getNobilityRecommendListtService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/source/list")
    AbstractC18590z<HttpResultModel<List<NobilityDownLoadEntity>>> getNobilitySourceListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/adv/notice")
    AbstractC18590z<HttpResultModel<BannerEntity>> getNoticeListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/guard/v1/guard/save")
    AbstractC18590z<HttpResultModel<GuardItemEntity>> getOpenGuardService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/blackList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getPKBlackListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/getFP")
    AbstractC18590z<HttpResultModel<PKRecordEntity>> getPKFPService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/getFP/list")
    AbstractC18590z<HttpResultModel<List<AnchorEntity>>> getPKRankListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/getAnchorPkRecordPage")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<PKRecordEntity>>> getPKRecordListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/lianmai/matchTimeout")
    AbstractC18590z<HttpResultModel<Object>> getPKTimeoutService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/mobile/live/submit/chargeInfo")
    AbstractC18590z<HttpResultModel<PayLiveEntity>> getPayLiveSubmitService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/channel/app/live/api")
    AbstractC18590z<HttpResultModel<Object>> getPhoneCodeService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/myPopularityCard/additionRemainTime")
    AbstractC18590z<HttpResultModel<PopularCardEntity>> getPopularityCardAdditionRemainTimeService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/myPopularityCard/list")
    AbstractC18590z<HttpResultModel<List<PopularCardEntity>>> getPopularityCardListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/mobile/live/getPreStartLiveInfo")
    AbstractC18590z<HttpResultModel<CoverEntity>> getPreStartLiveInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/userMark/prefixListForOwn")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<MedalEntity>>> getPrefixForOwnService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/userMark/prefixListForUsed")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<MedalEntity>>> getPrefixListForUsedService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/fragmentConfig/get")
    AbstractC18590z<HttpResultModel<PropConfigEntity>> getPropFragmentConfigService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/channel/queryBalance")
    AbstractC18590z<HttpResultModel<MyAccountEntity>> getQueryBalanceService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/randomMatchPk")
    AbstractC18590z<HttpResultModel<Object>> getRandomMatchPkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/lianmai/readyPK")
    AbstractC18590z<HttpResultModel<Object>> getReadyPKService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveHistory/queryRecentlyTicketRoom")
    AbstractC18590z<HttpResultModel<RelationLastLiveEntity>> getRecentlyTicketRoomService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/anchor/commendatory")
    AbstractC18590z<HttpResultModel<List<AnchorEntity>>> getRecommendAnchorService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/rejectInvitePk")
    AbstractC18590z<HttpResultModel<Object>> getRejectInvitePkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/startLiveNotify/remainCount")
    AbstractC18590z<HttpResultModel<StartLiveNotifyEntity>> getRemainCountService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/removeBlack")
    AbstractC18590z<HttpResultModel<Object>> getRemoveBlackService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/lianmai/rtcDisconnected")
    AbstractC18590z<HttpResultModel<Object>> getRtcDisconnectedService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/lianmai/rtcError")
    AbstractC18590z<HttpResultModel<Object>> getRtcErrorService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/getRunAwayTimes")
    AbstractC18590z<HttpResultModel<PKRecordEntity>> getRunAwayTimesService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/saveGivenPrizeInfo")
    AbstractC18590z<HttpResultModel<Object>> getSaveGivenPrizeInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/offence/offenceContent/save")
    AbstractC18590z<HttpResultModel<Object>> getSaveReportService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/auth/userService/mobile/index/syncUserInfo2LiveModuleAndGetToken")
    AbstractC18590z<HttpResultModel<UserEntity>> getSdkLoginService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/search/anchor")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getSearchAnchorListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/anchorPk/searchInviteAnchorPage")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<AnchorEntity>>> getSearchInviteAnchorListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/search/live")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveEntity>>> getSearchLiveListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/mobile/myLive/searchUsers")
    AbstractC18590z<HttpResultModel<List<BannedEntity>>> getSearchUserListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/messageBox/sendOfflinePrivateMessage")
    AbstractC18590z<HttpResultModel<Object>> getSendOfflinePrivateMessageService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/messageBox/getSendPrizeUnRead")
    AbstractC18590z<HttpResultModel<MessageDetailEntity>> getSendPrizeUnReadService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/live/searchByTag")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveEntity>>> getSortListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/starGifList")
    AbstractC18590z<HttpResultModel<List<GiftDownloadItemEntity>>> getStarGifListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/starGiftAnchorList")
    AbstractC18590z<HttpResultModel<List<WeekStarAnchorEntity>>> getStarGiftAnchorListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/starGiftAnchorList/rank")
    AbstractC18590z<HttpResultModel<WeekStarAnchorEntity>> getStarGiftAnchorRankService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/starGiftUserList")
    AbstractC18590z<HttpResultModel<List<WeekStarAnchorEntity>>> getStarGiftUserListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/starGiftUserList/rank")
    AbstractC18590z<HttpResultModel<WeekStarAnchorEntity>> getStarGiftUserRankService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/getStartLiveAppConfig")
    AbstractC18590z<HttpResultModel<LiveHelperAppConfigEntity>> getStartLiveAppConfigService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/mobile/live/startLive")
    AbstractC18590z<HttpResultModel<AnchorStartLiveEntity>> getStartLiveService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/statistics/expend")
    AbstractC18590z<HttpResultModel<List<AnchorEntity>>> getStrengthTopListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/mobile/auth")
    AbstractC18590z<HttpResultModel<Object>> getSubmitAnchorAuthService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/ticketRoom/switch")
    AbstractC18590z<HttpResultModel<Object>> getSwitchTicketRoomService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/tlInitConfig")
    AbstractC18590z<HttpResultModel<SysParamsInfoEntity>> getSysParamsInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/taskBox/list")
    AbstractC18590z<HttpResultModel<List<TaskBoxEntity>>> getTaskBoxList(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/taskBox/take")
    AbstractC18590z<HttpResultModel<Object>> getTaskBoxTake(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/getTaskConfig")
    AbstractC18590z<HttpResultModel<QMInteractTaskConfigEntity>> getTaskConfigService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/ticketRoom/baseInfo")
    AbstractC18590z<HttpResultModel<TicketRoomInfoEntity>> getTicketRoomBaseInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/ticketRoom/userList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<UserEntity>>> getTicketRoomUserListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/trumpet/detail")
    AbstractC18590z<HttpResultModel<TrumpetStatusEntity>> getTrumpetStatus(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/luckyGift")
    AbstractC18590z<HttpResultModel<List<AnchorEntity>>> getTurntableAnchorRankService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/awardInfo")
    AbstractC18590z<HttpResultModel<LotteryTurntableInfoEntity>> getTurntableAwardInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/draw")
    AbstractC18590z<HttpResultModel<LotteryTurntableDrawEntity>> getTurntableDrawService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/turntable/luckReportHistory/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LotteryLuckReportEntity>>> getTurntableLuckReportService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/mobile/drawRank")
    AbstractC18590z<HttpResultModel<List<LotteryUserRankEntity>>> getTurntableUserRankService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/auth/updateToken")
    AbstractC18590z<HttpResultModel<UserEntity>> getUpdateTokenService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/userService/mobile/index/syncUserInfo2LiveModule")
    AbstractC18590z<HttpResultModel<Object>> getUpdateUserInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/streams/stream/errorReport")
    AbstractC18590z<HttpResultModel<Object>> getUploadErrorReportService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/mobile/live/liveCoverAuthAdd")
    AbstractC18590z<HttpResultModel<Object>> getUploadLiveCoverService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/car/use")
    AbstractC18590z<HttpResultModel<Object>> getUseCarService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/propFragment/use")
    AbstractC18590z<HttpResultModel<Object>> getUsePropService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/getUserCardInfo")
    AbstractC18590z<HttpResultModel<UserEntity>> getUserCardInfo(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/businessCard/extraInfo")
    AbstractC18590z<HttpResultModel<UserCardEntity>> getUserCardService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/mobile/user/userInfo")
    AbstractC18590z<HttpResultModel<UserEntity>> getUserInfoService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/getNotice")
    AbstractC18590z<HttpResultModel<YYNoticeEntity>> getUserLinkNoticeService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/getUserParticipationDrawFlag")
    AbstractC18590z<HttpResultModel<HdDrawEndEntity>> getUserParticipationDrawFlagService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/item/mobile/userProps/list")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<BackpackItemEntity>>> getUserPropsListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/liveList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveAdEntity>>> getV03AllListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/index/recommendList")
    AbstractC18590z<HttpResultModel<HttpResultPageModel<LiveAdEntity>>> getV03RecommendListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/vipSeat/list")
    AbstractC18590z<HttpResultModel<List<UserEntity>>> getVipSeatListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/watchHistory/report")
    AbstractC18590z<HttpResultModel<Object>> getWatchHistoryService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/liveCore/getWsConnectAddressAndKey")
    AbstractC18590z<HttpResultModel<LiveEntity>> getWebSocketAddressService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/messageBox/getWinningUnRead")
    AbstractC18590z<HttpResultModel<MessageDetailEntity>> getWinningUnReadService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/gift/v2/giftList")
    AbstractC18590z<HttpResultModel<List<GiftDownloadItemEntity>>> giftListV2(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/recommend")
    AbstractC18590z<HttpResultModel<Object>> recommend(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/activity/searchActivityListByAppId")
    AbstractC18590z<HttpResultModel<ArrayList<ActivityListEntity>>> searchActivityListByAppIdService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/liveInfoForRecommend")
    AbstractC18590z<HttpResultModel<AnchorEntity>> searchLive(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/trumpet/send")
    AbstractC18590z<HttpResultModel<Object>> sendTrumpet(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/rank/hidden")
    AbstractC18590z<HttpResultModel<Object>> setHiddenInRankList(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/live/startLiveNotify/clickCountUpdate")
    AbstractC18590z<HttpResultModel<Object>> startLiveNoticeClickCountUpdateService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/statistic/buriendPoints/event")
    AbstractC18590z<AbstractC19979ae> statisticsReportService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/status/update")
    AbstractC18590z<HttpResultModel<Object>> statusUpdateService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/liveDraw/submitAppeal")
    AbstractC18590z<HttpResultModel<Object>> submitAppealService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/taskConfigAdd")
    AbstractC18590z<HttpResultModel<QMInteractTaskEntity>> taskConfigAddService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/anchor/taskConfigDel")
    AbstractC18590z<HttpResultModel<Object>> taskConfigDelService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/nobility/trumpet/clickCountUpdate")
    AbstractC18590z<HttpResultModel<Object>> updateClickTrumpetCount(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/user/impression/update")
    AbstractC18590z<HttpResultModel<List<ImpressionEntity>>> updateImpressionListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21737k(m388a = {"urlName:upload"})
    @AbstractC21741o
    AbstractC18590z<HttpResultModel<UploadFileEntity>> uploadFile(@AbstractC21750x String str, @AbstractC21727a AbstractC19973ac acVar);

    @AbstractC21741o(m385a = "data/action/log")
    AbstractC18590z<HttpResultModel<Object>> uploadLogEventService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/shop/myPopularityCard/use")
    AbstractC18590z<HttpResultModel<Object>> usePopularityCardService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/user/commit")
    AbstractC18590z<HttpResultModel<Object>> userCommitTaskListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/user/userPendingTask")
    AbstractC18590z<HttpResultModel<QMInteractTaskEntity>> userPendingTaskService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/user/record")
    AbstractC18590z<HttpResultModel<List<QMInteractTaskEntity>>> userRecordListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/user/showTask")
    AbstractC18590z<HttpResultModel<QMInteractTaskListEntity>> userShowTaskListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/activity/intimate/user/taskList")
    AbstractC18590z<HttpResultModel<QMInteractTaskListEntity>> userTaskListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/anchor/setQuiet")
    AbstractC18590z<HttpResultModel<Object>> videoRoomAnchorSetQuietService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/anchor/call/detail")
    AbstractC18590z<HttpResultModel<YYLinkApplyEntity>> videoRoomLinkDetailService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/user/invite/deal")
    AbstractC18590z<HttpResultModel<YYRTCEntity>> videoRoomUserAcceptService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/user/apply/call")
    AbstractC18590z<HttpResultModel<Object>> videoRoomUserApplyLinkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/user/apply/list")
    AbstractC18590z<HttpResultModel<List<YYLinkApplyEntity>>> videoRoomUserApplyListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/user/connectSuccess")
    AbstractC18590z<HttpResultModel<Object>> videoRoomUserConnectSuccessService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/user/disconnect")
    AbstractC18590z<HttpResultModel<Object>> videoRoomUserDisconnectLinkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/videoRoom/user/rtcError")
    AbstractC18590z<HttpResultModel<Object>> videoRoomUserRTCErrorService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/getUserSurplusLikeNum")
    AbstractC18590z<HttpResultModel<YYLinkApplyEntity>> voiceRoomGetLikeNumService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/likeSeat")
    AbstractC18590z<HttpResultModel<Object>> voiceRoomLikeActionService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/anchor/muteSeat")
    AbstractC18590z<HttpResultModel<Object>> voiceRoomMuteActionService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/seat/list")
    AbstractC18590z<HttpResultModel<List<YYLinkApplyEntity>>> voiceRoomSeatListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/accept")
    AbstractC18590z<HttpResultModel<YYRTCEntity>> voiceRoomUserAcceptService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/apply/list")
    AbstractC18590z<HttpResultModel<List<YYLinkApplyEntity>>> voiceRoomUserApplyListService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/apply/call")
    AbstractC18590z<HttpResultModel<Object>> voiceRoomUserApplyService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/disconnect")
    AbstractC18590z<HttpResultModel<Object>> voiceRoomUserDisconnectLinkService(@AbstractC21727a Map<String, Object> map);

    @AbstractC21741o(m385a = "tl/audio/voiceRoom/user/refuse")
    AbstractC18590z<HttpResultModel<YYRTCEntity>> voiceRoomUserRefuseService(@AbstractC21727a Map<String, Object> map);
}
