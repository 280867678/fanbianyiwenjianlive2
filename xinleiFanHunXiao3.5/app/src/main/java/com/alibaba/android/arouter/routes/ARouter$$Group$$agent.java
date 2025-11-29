package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.agent.app.service.AgentModelServiceImpl;
import com.seven.movie.agent.app.service.AgentServiceImpl;
import com.seven.movie.agent.mvp.p063ui.activity.AgentIncomeActivity;
import com.seven.movie.agent.mvp.p063ui.activity.AgentMakeMoneyIntroActivity;
import com.seven.movie.agent.mvp.p063ui.activity.AgentWalletActivity;
import com.seven.movie.agent.mvp.p063ui.activity.GameActivityDetailActivity;
import com.seven.movie.agent.mvp.p063ui.activity.GameCenterActivity;
import com.seven.movie.agent.mvp.p063ui.activity.GameCenterNewMainActivity;
import com.seven.movie.agent.mvp.p063ui.activity.PromotionsActivity;
import com.seven.movie.agent.mvp.p063ui.activity.QuotaConversionActivity;
import com.seven.movie.agent.mvp.p063ui.activity.RecyclingDialogNewActivity;
import com.seven.movie.agent.mvp.p063ui.activity.UniversalPromotionMainNewActivity;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterKFragment;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterNewFragment;
import com.seven.movie.agent.mvp.p063ui.fragment.MyCashFragment;
import com.seven.movie.agent.mvp.p063ui.fragment.UniversalPromotionMainFragment;
import com.seven.movie.commonsdk.core.RouterHub;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$agent implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.AGENT_INCOME, RouteMeta.build(RouteType.ACTIVITY, AgentIncomeActivity.class, "/agent/agentincomeactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_MAKE_MONEY, RouteMeta.build(RouteType.ACTIVITY, AgentMakeMoneyIntroActivity.class, "/agent/agentmakemoneyintroactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_GAME_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, GameActivityDetailActivity.class, "/agent/gameactivitydetailactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_GAME_CENTER, RouteMeta.build(RouteType.ACTIVITY, GameCenterActivity.class, "/agent/gamecenteractivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_GAME_CENTER_K, RouteMeta.build(RouteType.FRAGMENT, GameCenterKFragment.class, "/agent/gamecenterkfragment", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_GAME_CENTER_NEW, RouteMeta.build(RouteType.FRAGMENT, GameCenterNewFragment.class, "/agent/gamecenternewfragment", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_GAME_CENTER_NEW_MAIN, RouteMeta.build(RouteType.ACTIVITY, GameCenterNewMainActivity.class, "/agent/gamecenternewmainactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_MYCASH, RouteMeta.build(RouteType.FRAGMENT, MyCashFragment.class, "/agent/mycashfragment", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_WALLET, RouteMeta.build(RouteType.ACTIVITY, AgentWalletActivity.class, "/agent/mynewwalletactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_GAME_PROMOTIONS, RouteMeta.build(RouteType.ACTIVITY, PromotionsActivity.class, "/agent/promotionsactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_QUOTA_CONVERSION, RouteMeta.build(RouteType.ACTIVITY, QuotaConversionActivity.class, "/agent/quotaconversionactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_RECYCLING_DIALOG, RouteMeta.build(RouteType.ACTIVITY, RecyclingDialogNewActivity.class, "/agent/recyclingdialognewactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN, RouteMeta.build(RouteType.FRAGMENT, UniversalPromotionMainFragment.class, "/agent/universalpromotionmainfragment", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN_ACTIVITY, RouteMeta.build(RouteType.ACTIVITY, UniversalPromotionMainNewActivity.class, "/agent/universalpromotionmainnewactivity", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, AgentModelServiceImpl.class, "/agent/service/agentmodelsevice", "agent", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.AgentComponent.AGRENT_SERVICE, RouteMeta.build(RouteType.PROVIDER, AgentServiceImpl.class, "/agent/service/agentsevice", "agent", null, -1, Integer.MIN_VALUE));
    }
}
