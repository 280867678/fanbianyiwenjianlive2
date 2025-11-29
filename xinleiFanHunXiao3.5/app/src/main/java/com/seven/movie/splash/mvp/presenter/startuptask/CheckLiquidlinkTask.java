package com.seven.movie.splash.mvp.presenter.startuptask;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.DeviceUtils;
import com.p054pm.liquidlink.LiquidLink;
import com.p054pm.liquidlink.listener.AppInstallAdapter;
import com.p054pm.liquidlink.model.AppData;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.operation.InitLiquidLink;
import com.seven.movie.commonservice.operation.RecordConstant;
import com.seven.movie.commonservice.operation.RecordOnceOperation;
import com.seven.movie.commonservice.operation.RecordOperation;
import com.seven.movie.commonservice.operation.aspect.OperationAspect;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.runtime.internal.AroundClosure;
import org.aspectj.runtime.reflect.Factory;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class CheckLiquidlinkTask extends HTask {
    private static final String LIQUIDLINK_KEY = "aaaaaa";
    private static /* synthetic */ Annotation ajc$anno$0;
    private static /* synthetic */ Annotation ajc$anno$1;
    private static final /* synthetic */ JoinPoint.StaticPart ajc$tjp_0 = null;
    private static final /* synthetic */ JoinPoint.StaticPart ajc$tjp_1 = null;

    /* loaded from: classes4.dex */
    public class AjcClosure1 extends AroundClosure {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.aspectj.runtime.internal.AroundClosure
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            CheckLiquidlinkTask.initInstall_aroundBody0((CheckLiquidlinkTask) objArr2[0], (JoinPoint) objArr2[1]);
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public class AjcClosure3 extends AroundClosure {
        public AjcClosure3(Object[] objArr) {
            super(objArr);
        }

        @Override // org.aspectj.runtime.internal.AroundClosure
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            CheckLiquidlinkTask.recordInvitationCode_aroundBody2((CheckLiquidlinkTask) objArr2[0], (JoinPoint) objArr2[1]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        Factory factory = new Factory("CheckLiquidlinkTask.java", CheckLiquidlinkTask.class);
        ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig("1", "initInstall", "com.seven.movie.splash.mvp.presenter.startuptask.CheckLiquidlinkTask", "", "", "", "void"), 116);
        ajc$tjp_1 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig("2", "recordInvitationCode", "com.seven.movie.splash.mvp.presenter.startuptask.CheckLiquidlinkTask", "", "", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6);
    }

    static final /* synthetic */ void recordInvitationCode_aroundBody2(CheckLiquidlinkTask checkLiquidlinkTask, JoinPoint joinPoint) {
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public CheckLiquidlinkTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_LIQUID_LINK_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckLiquidlinkTask$A82drapvOxl5q_1ZjcxywUHDn8A
            @Override // java.lang.Runnable
            public final void run() {
                CheckLiquidlinkTask.this.lambda$runTask$0$CheckLiquidlinkTask();
            }
        }, 100L);
    }

    public /* synthetic */ void lambda$runTask$0$CheckLiquidlinkTask() {
        if (!otherChannelInit()) {
            initLiquidLink();
            initInstall();
        }
    }

    public boolean otherChannelInit() {
        Activity topActivity;
        try {
            topActivity = AppManager.getAppManager().getTopActivity();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!StringUtils.emptyString(DeviceUtils.getAppKey(topActivity)).equalsIgnoreCase(LIQUIDLINK_KEY)) {
            return false;
        }
        String clipboardContentTest = CopyUtils.getClipboardContentTest(topActivity);
        if (TextUtils.isEmpty(clipboardContentTest)) {
            return false;
        }
        String emptyString = StringUtils.emptyString(OpenInstallDataUtils.getBandId(clipboardContentTest));
        String emptyString2 = StringUtils.emptyString(OpenInstallDataUtils.getAppKey(clipboardContentTest));
        int parseInt = Integer.parseInt(emptyString);
        if (!TextUtils.isEmpty(emptyString2) && emptyString2.length() >= 4 && emptyString2.length() <= 8) {
            String emptyString3 = StringUtils.emptyString(OpenInstallDataUtils.getInvitationCode(clipboardContentTest));
            if (parseInt == ServiceTransfer.getInstance().getBrandId()) {
                AppData appData = new AppData();
                HashMap hashMap = new HashMap();
                hashMap.put("a", emptyString2);
                hashMap.put("t", emptyString3);
                appData.setData(new Gson().toJson(hashMap));
                parseData(appData);
                return true;
            }
            return false;
        }
        return false;
    }

    private void initLiquidLink() {
        new InitLiquidLink().init(this.mView.getHActivity().getApplication());
    }

    static final /* synthetic */ void initInstall_aroundBody0(CheckLiquidlinkTask checkLiquidlinkTask, JoinPoint joinPoint) {
        final long currentTimeMillis = System.currentTimeMillis();
        IView iView = checkLiquidlinkTask.mView;
        if (iView != null) {
            iView.showLoadingView();
        }
        LiquidLink.getInstall(new AppInstallAdapter() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckLiquidlinkTask.1
            @Override // com.p054pm.liquidlink.listener.AppInstallAdapter
            public void onInstall(AppData appData) {
                long currentTimeMillis2 = System.currentTimeMillis();
                Timber.Tree tag = Timber.tag("HHH");
                StringBuilder sb = new StringBuilder();
                sb.append("castTime:");
                sb.append(currentTimeMillis2 - currentTimeMillis);
                sb.append(" appData:");
                sb.append(appData == null ? "appData=null" : appData);
                tag.mo18i(sb.toString(), new Object[0]);
                if (((HTask) CheckLiquidlinkTask.this).mView != null) {
                    ((HTask) CheckLiquidlinkTask.this).mView.hiddenLoading();
                }
                CheckLiquidlinkTask.this.parseData(appData);
            }
        });
    }

    @RecordOperation(RecordConstant.EFFECT_ID_STARTUP)
    public void initInstall() {
        JoinPoint makeJP = Factory.makeJP(ajc$tjp_0, this, this);
        OperationAspect aspectOf = OperationAspect.aspectOf();
        ProceedingJoinPoint linkClosureAndJoinPoint = new AjcClosure1(new Object[]{this, makeJP}).linkClosureAndJoinPoint(69648);
        Annotation annotation = ajc$anno$0;
        if (annotation == null) {
            annotation = CheckLiquidlinkTask.class.getDeclaredMethod("initInstall", new Class[0]).getAnnotation(RecordOperation.class);
            ajc$anno$0 = annotation;
        }
        aspectOf.record(linkClosureAndJoinPoint, (RecordOperation) annotation);
    }

    public void parseData(AppData appData) {
        if (appData == null || StringUtils.isEmpty(appData.getData())) {
            initInviteData(SessionManager.getDefault().getOpenInstallData());
        } else {
            String data = appData.getData();
            SessionManager.getDefault().setOpenInstallData(data);
            initInviteData(data);
        }
        finishSuccessTask();
    }

    public void initInviteData(String str) {
        String invitationAppKey = OpenInstallDataUtils.getInvitationAppKey(str);
        if (StringUtils.isNotEmpty(OpenInstallDataUtils.getInvitationNewCode(str))) {
            recordInvitationCode();
        }
        if (StringUtils.isNotEmpty(invitationAppKey)) {
            ServiceTransfer.getInstance().setOpenInstallAppKey(invitationAppKey);
            ServiceTransfer.getInstance().setAppKeyUseType(1);
            return;
        }
        ServiceTransfer.getInstance().setAppKeyUseType(2);
    }

    @RecordOnceOperation(RecordConstant.EFFECT_ID_STARTUP_WITH_INVITATION)
    private void recordInvitationCode() {
        JoinPoint makeJP = Factory.makeJP(ajc$tjp_1, this, this);
        OperationAspect aspectOf = OperationAspect.aspectOf();
        ProceedingJoinPoint linkClosureAndJoinPoint = new AjcClosure3(new Object[]{this, makeJP}).linkClosureAndJoinPoint(69648);
        Annotation annotation = ajc$anno$1;
        if (annotation == null) {
            annotation = CheckLiquidlinkTask.class.getDeclaredMethod("recordInvitationCode", new Class[0]).getAnnotation(RecordOnceOperation.class);
            ajc$anno$1 = annotation;
        }
        aspectOf.recordOnce(linkClosureAndJoinPoint, (RecordOnceOperation) annotation);
    }
}
