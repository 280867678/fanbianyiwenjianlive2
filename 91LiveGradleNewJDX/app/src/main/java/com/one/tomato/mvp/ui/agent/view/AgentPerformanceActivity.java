package com.one.tomato.mvp.ui.agent.view;

import android.content.Context;
import android.content.Intent;
import android.support.v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.dialog.AgentIncomeToPackageDialog;
import com.one.tomato.dialog.AgentRankDialog;
import com.one.tomato.entity.AgentPerformanceBean;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.agent.view.AgentRecordActivity;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.ui.income.IncomeActivity;
import com.one.tomato.ui.mine.MyShareActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AgentPerformanceActivity.kt */
/* loaded from: classes3.dex */
public final class AgentPerformanceActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private AgentPerformanceBean bean;
    private String lecel = "";
    private String nextLevel = "";

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_recharge_performance;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    public final String getLecel() {
        return this.lecel;
    }

    public final void setLecel(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.lecel = str;
    }

    public final String getNextLevel() {
        return this.nextLevel;
    }

    public final void setNextLevel(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.nextLevel = str;
    }

    /* compiled from: AgentPerformanceActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context) {
            Intent intent = new Intent(context, AgentPerformanceActivity.class);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        ImageLoaderUtil.loadHeadImage(getMContext(), (RoundedImageView) _$_findCachedViewById(R$id.round_head_view), new ImageBean(userInfo.getAvatar()));
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_promote);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    AgentRecordActivity.Companion companion = AgentRecordActivity.Companion;
                    mContext = AgentPerformanceActivity.this.getMContext();
                    companion.startAct(mContext, 1);
                }
            });
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_income);
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    AgentRecordActivity.Companion companion = AgentRecordActivity.Companion;
                    mContext = AgentPerformanceActivity.this.getMContext();
                    companion.startAct(mContext, 0);
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_update_rank);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AgentPerformanceBean agentPerformanceBean;
                    AgentPerformanceBean agentPerformanceBean2;
                    Context mContext;
                    AgentPerformanceBean agentPerformanceBean3;
                    AgentPerformanceBean agentPerformanceBean4;
                    AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg;
                    AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg2;
                    agentPerformanceBean = AgentPerformanceActivity.this.bean;
                    if (agentPerformanceBean != null) {
                        agentPerformanceBean2 = AgentPerformanceActivity.this.bean;
                        if ((agentPerformanceBean2 != null ? agentPerformanceBean2.getCurrentLevel() : 0) < 5) {
                            mContext = AgentPerformanceActivity.this.getMContext();
                            Integer num = null;
                            if (mContext != null) {
                                AgentRankDialog agentRankDialog = new AgentRankDialog(mContext);
                                agentRankDialog.setTitle("升级提示");
                                StringBuilder sb = new StringBuilder();
                                sb.append("当前为");
                                sb.append(AgentPerformanceActivity.this.getLecel());
                                sb.append("，");
                                sb.append(AgentPerformanceActivity.this.getNextLevel());
                                sb.append("还需");
                                agentPerformanceBean3 = AgentPerformanceActivity.this.bean;
                                sb.append((agentPerformanceBean3 == null || (agentLevelCfg2 = agentPerformanceBean3.getAgentLevelCfg()) == null) ? null : Integer.valueOf(agentLevelCfg2.getNextMemberAmount()));
                                sb.append("直推付费会员+");
                                agentPerformanceBean4 = AgentPerformanceActivity.this.bean;
                                if (!(agentPerformanceBean4 == null || (agentLevelCfg = agentPerformanceBean4.getAgentLevelCfg()) == null)) {
                                    num = Integer.valueOf(agentLevelCfg.getNextAgentAmount());
                                }
                                sb.append(num);
                                sb.append("直属");
                                sb.append(AgentPerformanceActivity.this.getLecel());
                                sb.append("以上");
                                agentRankDialog.setMessage(sb.toString());
                                return;
                            }
                            Intrinsics.throwNpe();
                            throw null;
                        }
                    }
                }
            });
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_withdraw);
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    IncomeActivity.Companion companion = IncomeActivity.Companion;
                    mContext = AgentPerformanceActivity.this.getMContext();
                    if (mContext != null) {
                        companion.startActivity(mContext, 5);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            });
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_ex_wallet);
        if (textView3 != null) {
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    Context mContext2;
                    mContext = AgentPerformanceActivity.this.getMContext();
                    if (mContext != null) {
                        final AgentRankDialog agentRankDialog = new AgentRankDialog(mContext);
                        agentRankDialog.setTitle("特别提示");
                        SpannableString spannableString = new SpannableString("请留意，代理收益至钱包余额后操作不可逆，且不可转回。钱包余额可在社区、直播、游戏消费");
                        mContext2 = AgentPerformanceActivity.this.getMContext();
                        if (mContext2 != null) {
                            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(mContext2, R.color.color_FC4C7B)), 4, 30, 18);
                            agentRankDialog.setMessage(spannableString);
                            agentRankDialog.setConfirmButton("我知道了", new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$initView$5.1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    Context mContext3;
                                    AgentPerformanceBean agentPerformanceBean;
                                    agentRankDialog.dismiss();
                                    mContext3 = AgentPerformanceActivity.this.getMContext();
                                    agentPerformanceBean = AgentPerformanceActivity.this.bean;
                                    new AgentIncomeToPackageDialog(mContext3, agentPerformanceBean);
                                }
                            });
                            return;
                        }
                        Intrinsics.throwNpe();
                        throw null;
                    }
                    Intrinsics.throwNpe();
                    throw null;
                }
            });
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        requestData();
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestAgentAccount().compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$requestData$1
            public final void accept(Disposable disposable) {
                AgentPerformanceActivity.this.showWaitingDialog();
            }
        }).subscribe(new ApiDisposableObserver<AgentPerformanceBean>() { // from class: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$requestData$2
            public void onResult(AgentPerformanceBean agentPerformanceBean) {
                AgentPerformanceActivity.this.hideWaitingDialog();
                AgentPerformanceActivity.this.bean = agentPerformanceBean;
                if (agentPerformanceBean != null) {
                    int currentLevel = agentPerformanceBean.getCurrentLevel();
                    if (currentLevel == 0) {
                        AgentPerformanceActivity agentPerformanceActivity = AgentPerformanceActivity.this;
                        String string = agentPerformanceActivity.getString(R.string.agent_level);
                        Intrinsics.checkExpressionValueIsNotNull(string, "getString(R.string.agent_level)");
                        agentPerformanceActivity.setLecel(string);
                        AgentPerformanceActivity agentPerformanceActivity2 = AgentPerformanceActivity.this;
                        agentPerformanceActivity2.setNextLevel(AgentPerformanceActivity.this.getString(R.string.agent_update_next_rank) + AgentPerformanceActivity.this.getString(R.string.agent_level_1));
                    } else if (currentLevel == 1) {
                        AgentPerformanceActivity agentPerformanceActivity3 = AgentPerformanceActivity.this;
                        String string2 = agentPerformanceActivity3.getString(R.string.agent_level_1);
                        Intrinsics.checkExpressionValueIsNotNull(string2, "getString(R.string.agent_level_1)");
                        agentPerformanceActivity3.setLecel(string2);
                        AgentPerformanceActivity agentPerformanceActivity4 = AgentPerformanceActivity.this;
                        agentPerformanceActivity4.setNextLevel(AgentPerformanceActivity.this.getString(R.string.agent_update_next_rank) + AgentPerformanceActivity.this.getString(R.string.agent_level_2));
                    } else if (currentLevel == 2) {
                        AgentPerformanceActivity agentPerformanceActivity5 = AgentPerformanceActivity.this;
                        String string3 = agentPerformanceActivity5.getString(R.string.agent_level_2);
                        Intrinsics.checkExpressionValueIsNotNull(string3, "getString(R.string.agent_level_2)");
                        agentPerformanceActivity5.setLecel(string3);
                        AgentPerformanceActivity agentPerformanceActivity6 = AgentPerformanceActivity.this;
                        agentPerformanceActivity6.setNextLevel(AgentPerformanceActivity.this.getString(R.string.agent_update_next_rank) + AgentPerformanceActivity.this.getString(R.string.agent_level_3));
                    } else if (currentLevel == 3) {
                        AgentPerformanceActivity agentPerformanceActivity7 = AgentPerformanceActivity.this;
                        String string4 = agentPerformanceActivity7.getString(R.string.agent_level_3);
                        Intrinsics.checkExpressionValueIsNotNull(string4, "getString(R.string.agent_level_3)");
                        agentPerformanceActivity7.setLecel(string4);
                        AgentPerformanceActivity agentPerformanceActivity8 = AgentPerformanceActivity.this;
                        agentPerformanceActivity8.setNextLevel(AgentPerformanceActivity.this.getString(R.string.agent_update_next_rank) + AgentPerformanceActivity.this.getString(R.string.agent_level_4));
                    } else if (currentLevel == 4) {
                        AgentPerformanceActivity agentPerformanceActivity9 = AgentPerformanceActivity.this;
                        String string5 = agentPerformanceActivity9.getString(R.string.agent_level_4);
                        Intrinsics.checkExpressionValueIsNotNull(string5, "getString(R.string.agent_level_4)");
                        agentPerformanceActivity9.setLecel(string5);
                        AgentPerformanceActivity agentPerformanceActivity10 = AgentPerformanceActivity.this;
                        agentPerformanceActivity10.setNextLevel(AgentPerformanceActivity.this.getString(R.string.agent_update_next_rank) + AgentPerformanceActivity.this.getString(R.string.agent_level_5));
                    } else if (currentLevel == 5) {
                        AgentPerformanceActivity agentPerformanceActivity11 = AgentPerformanceActivity.this;
                        String string6 = agentPerformanceActivity11.getString(R.string.agent_level_5);
                        Intrinsics.checkExpressionValueIsNotNull(string6, "getString(R.string.agent_level_5)");
                        agentPerformanceActivity11.setLecel(string6);
                        AgentPerformanceActivity agentPerformanceActivity12 = AgentPerformanceActivity.this;
                        String string7 = agentPerformanceActivity12.getString(R.string.agent_level_6);
                        Intrinsics.checkExpressionValueIsNotNull(string7, "getString(R.string.agent_level_6)");
                        agentPerformanceActivity12.setNextLevel(string7);
                    }
                    TextView textView = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_rank);
                    if (textView != null) {
                        textView.setText(AgentPerformanceActivity.this.getLecel());
                    }
                    TextView textView2 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_update_rank);
                    if (textView2 != null) {
                        textView2.setText(AgentPerformanceActivity.this.getNextLevel());
                    }
                    TextView textView3 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_current_divided);
                    if (textView3 != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(AgentPerformanceActivity.this.getString(R.string.agent_fencheng));
                        AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg = agentPerformanceBean.getAgentLevelCfg();
                        Intrinsics.checkExpressionValueIsNotNull(agentLevelCfg, "it.agentLevelCfg");
                        sb.append(agentLevelCfg.getCurrentLevelRate());
                        sb.append("%");
                        textView3.setText(sb.toString());
                    }
                    TextView textView4 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_to_divided);
                    if (textView4 != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(AgentPerformanceActivity.this.getString(R.string.agent_fencheng));
                        AgentPerformanceBean.AgentLevelCfgBean agentLevelCfg2 = agentPerformanceBean.getAgentLevelCfg();
                        Intrinsics.checkExpressionValueIsNotNull(agentLevelCfg2, "it.agentLevelCfg");
                        sb2.append(agentLevelCfg2.getNextLevelRate());
                        sb2.append("%");
                        textView4.setText(sb2.toString());
                    }
                    TextView textView5 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_income);
                    if (textView5 != null) {
                        textView5.setText(String.valueOf(agentPerformanceBean.getBalance()));
                    }
                    TextView textView6 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_today_income);
                    if (textView6 != null) {
                        textView6.setText(String.valueOf(agentPerformanceBean.getTodayEarn()));
                    }
                    TextView textView7 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_yesterday_income);
                    if (textView7 != null) {
                        textView7.setText(String.valueOf(agentPerformanceBean.getYesterdayEarn()));
                    }
                    TextView textView8 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_total_income);
                    if (textView8 != null) {
                        textView8.setText(String.valueOf(agentPerformanceBean.getTotalEarn()));
                    }
                    TextView textView9 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_promote_num_1);
                    if (textView9 != null) {
                        textView9.setText(agentPerformanceBean.getChildPersons() + "人");
                    }
                    TextView textView10 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_promote_num_2);
                    if (textView10 != null) {
                        textView10.setText(agentPerformanceBean.getChildPayPersons() + "人");
                    }
                    TextView textView11 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.text_promote_num_3);
                    if (textView11 != null) {
                        textView11.setText(agentPerformanceBean.getChildAgentPersons() + "人");
                    }
                    TextView textView12 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.promote_income_2);
                    if (textView12 != null) {
                        textView12.setText(AgentPerformanceActivity.this.getString(R.string.agent_share_income) + agentPerformanceBean.getEarnChildAmount() + AppUtil.getString(R.string.common_renmingbi));
                    }
                    TextView textView13 = (TextView) AgentPerformanceActivity.this._$_findCachedViewById(R$id.promote_income_3);
                    if (textView13 != null) {
                        textView13.setText(AgentPerformanceActivity.this.getString(R.string.agent_share_income) + agentPerformanceBean.getEarnLevelAmount() + AppUtil.getString(R.string.common_renmingbi));
                    }
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                AgentPerformanceActivity.this.hideWaitingDialog();
            }
        });
    }

    public final void onBack(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        onBackPressed();
    }

    public final void onShare(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        MyShareActivity.startActivity(getMContext());
    }
}
