package com.one.tomato.mvp.p080ui.agent.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.AgentPerformanceBean;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.p083ui.mine.MyShareActivity;
import com.one.tomato.thirdpart.roundimage.RoundedImageView;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity */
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

    /* renamed from: com.one.tomato.mvp.ui.agent.view.AgentPerformanceActivity$Companion */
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
            relativeLayout.setOnClickListener(new AgentPerformanceActivity$initView$1(this));
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_income);
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new AgentPerformanceActivity$initView$2(this));
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_update_rank);
        if (textView != null) {
            textView.setOnClickListener(new AgentPerformanceActivity$initView$3(this));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_withdraw);
        if (textView2 != null) {
            textView2.setOnClickListener(new AgentPerformanceActivity$initView$4(this));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_ex_wallet);
        if (textView3 != null) {
            textView3.setOnClickListener(new AgentPerformanceActivity$initView$5(this));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        requestData();
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestAgentAccount().compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).doOnSubscribe(new AgentPerformanceActivity$requestData$1(this)).subscribe(new AgentPerformanceActivity$requestData$2(this));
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
