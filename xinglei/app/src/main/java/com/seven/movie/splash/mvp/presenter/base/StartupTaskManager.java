package com.seven.movie.splash.mvp.presenter.base;

import android.os.Handler;
import com.alibaba.android.alpha.AlphaManager;
import com.alibaba.android.alpha.ITaskCreator;
import com.alibaba.android.alpha.OnProjectExecuteListener;
import com.alibaba.android.alpha.Project;
import com.alibaba.android.alpha.Task;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.splash.mvp.presenter.startuptask.AdultModeTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckAdDataTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckBrandTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckChannelTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckDomainTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckHotfixTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckLiquidlinkTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckLiveTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckNetworkTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckPermissionTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckPhoneTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckStartupTask;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckUninstall;
import com.seven.movie.splash.mvp.presenter.startuptask.CleanTempTask;
import com.seven.movie.splash.mvp.presenter.startuptask.HomeModeTask;
import com.seven.movie.splash.mvp.presenter.startuptask.IPLimitTask;
import com.seven.movie.splash.mvp.presenter.startuptask.InitServiceTask;
import com.seven.movie.splash.mvp.presenter.startuptask.InstallLibraryTask;
import com.seven.movie.splash.mvp.presenter.startuptask.LoadCacheResTask;
import com.seven.movie.splash.mvp.presenter.startuptask.LoadIpfsTask;
import com.seven.movie.splash.mvp.presenter.startuptask.LoadUserInfoTask;
import com.seven.movie.splash.mvp.presenter.startuptask.PatternLockTask;
import com.seven.movie.splash.mvp.presenter.startuptask.RedBadgeTask;
import java.util.HashMap;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class StartupTaskManager {
    public static final int STARTUP_TYPE_ALL = 1;
    public static final int STARTUP_TYPE_MAIN = 3;
    public static final int STARTUP_TYPE_SPLASH = 2;
    private static StartupTaskManager instance;
    private IView loadingView;
    private StartupTaskListener startupTaskListener;
    private int startupType = 2;
    private Map<String, Boolean> startupTaskRunStatusMap = new HashMap();
    private int runProjectTimes = 0;
    private Handler runProjectHandler = new Handler();
    private ITaskCreator mTaskCreator = new StartupTaskCreator(this);

    /* loaded from: classes4.dex */
    public interface OnTaskRunListener {
        void onProjectOnceFailFinish();

        void onProjectSuccessFinish();

        void onTaskFinish(String str);
    }

    /* loaded from: classes4.dex */
    public interface StartupTask {
        public static final String ADULT_MODE_TASK = "adult_mode_task";
        public static final String CHECK_AD_DATA_TASK = "check_ad_data_task";
        public static final String CHECK_BRAND_TASK = "check_brand_task";
        public static final String CHECK_CHANNEL_TASK = "check_channel_task";
        public static final String CHECK_DOMAIN_TASK = "check_domain_task";
        public static final String CHECK_LIQUID_LINK_TASK = "check_liquid_link_task";
        public static final String CHECK_LIVE_TASK = "check_live_task";
        public static final String CHECK_NETWORK_TASK = "check_network_task";
        public static final String CHECK_PERMISSION_TASK = "check_permission_task";
        public static final String CHECK_PHONE_TASK = "check_phone_task";
        public static final String CHECK_STARTUP_TASK = "check_startup_task";
        public static final String CHECK_UNINSTALL_TASK = "check_uninstall_task";
        public static final String CLEAN_TEMP_TASK = "clean_temp_task";
        public static final String HOME_MODE_TASK = "home_mode_task";
        public static final String HOTFIX_TASK = "hotfix_task";
        public static final String INIT_SERVICE_TASK = "init_service_task";
        public static final String INSTALL_LIBRARY_TASK = "install_library_task";
        public static final String IP_LIMIT_TASK = "ip_limit_task";
        public static final String LOAD_CACHE_RES_TASK = "load_cache_res_task";
        public static final String LOAD_IPFS_TASK = "load_ipfs_task";
        public static final String LOAD_USERINFO_TASK = "load_userinfo_task";
        public static final String PATTERN_LOCK_TASK = "pattern_lock_task";
        public static final String RED_BADGE_TASK = "red_badge_task";
    }

    static /* synthetic */ int access$008(StartupTaskManager startupTaskManager) {
        int i = startupTaskManager.runProjectTimes;
        startupTaskManager.runProjectTimes = i + 1;
        return i;
    }

    public StartupTaskManager() {
        initTaskStatus();
    }

    public static StartupTaskManager getInstance() {
        if (instance == null) {
            instance = new StartupTaskManager();
        }
        return instance;
    }

    public void init(int i, IView iView, StartupTaskListener startupTaskListener) {
        this.startupType = i;
        this.loadingView = iView;
        this.startupTaskListener = startupTaskListener;
    }

    private void initTaskStatus() {
        this.startupTaskRunStatusMap.put(StartupTask.PATTERN_LOCK_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_PERMISSION_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_NETWORK_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_DOMAIN_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_LIQUID_LINK_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_STARTUP_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_AD_DATA_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_PHONE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_UNINSTALL_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_BRAND_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_LIVE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CLEAN_TEMP_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.INIT_SERVICE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_CACHE_RES_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_IPFS_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.IP_LIMIT_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.ADULT_MODE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.RED_BADGE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.INSTALL_LIBRARY_TASK, false);
    }

    public void checkLauncherTask(int i) {
        if (i == 0) {
            return;
        }
        if (i == 1) {
            loginLauncher();
        } else if (i == 2) {
            logoutLauncher();
        } else if (i == 3) {
            registerLauncher();
        } else if (i == 4) {
            cancelAccountLauncher();
        }
    }

    private void registerLauncher() {
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_BRAND_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, false);
    }

    private void loginLauncher() {
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_BRAND_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, false);
    }

    private void logoutLauncher() {
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_BRAND_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, false);
    }

    private void cancelAccountLauncher() {
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_BRAND_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_STARTUP_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, false);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, false);
    }

    public boolean checkStartupTaskStatus() {
        return this.startupTaskRunStatusMap.get(StartupTask.CHECK_STARTUP_TASK).booleanValue();
    }

    public boolean checkUserInfoTaskStatus() {
        return this.startupTaskRunStatusMap.get(StartupTask.LOAD_USERINFO_TASK).booleanValue();
    }

    public void reloadUserInfoTask() {
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkAllTaskStatus() {
        for (String str : this.startupTaskRunStatusMap.keySet()) {
            boolean booleanValue = this.startupTaskRunStatusMap.get(str).booleanValue();
            if (booleanValue) {
                char c = 65535;
                if (str.hashCode() == -1853719694 && str.equals(StartupTask.LOAD_USERINFO_TASK)) {
                    c = 0;
                }
                if (c != 0) {
                    continue;
                } else {
                    SystemConfigMrg.INSTANCE.userDataInitFinish();
                    SessionManager.getDefault().systemStartupFinish();
                    SystemConfigMrg.INSTANCE.systemStartupFinish();
                    continue;
                }
            }
            if (!booleanValue) {
                return false;
            }
        }
        return true;
    }

    public void start(OnProjectExecuteListener onProjectExecuteListener) {
        config(onProjectExecuteListener);
        AlphaManager.getInstance(AppManager.getAppManager().getApp()).start();
    }

    public void start(final OnTaskRunListener onTaskRunListener) {
        Timber.Tree tag = Timber.tag("SSS");
        tag.i("run project count: " + this.runProjectTimes, new Object[0]);
        start(new OnProjectExecuteListener() { // from class: com.seven.movie.splash.mvp.presenter.base.StartupTaskManager.1
            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onProjectStart() {
            }

            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onTaskFinish(String str) {
            }

            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onTaskStart(Task task) {
            }

            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onProjectFinish() {
                OnTaskRunListener onTaskRunListener2;
                StartupTaskManager.access$008(StartupTaskManager.this);
                if (StartupTaskManager.this.checkAllTaskStatus()) {
                    OnTaskRunListener onTaskRunListener3 = onTaskRunListener;
                    if (onTaskRunListener3 != null) {
                        onTaskRunListener3.onProjectSuccessFinish();
                    }
                    SessionManager.getDefault().systemStartupFinish();
                    SystemConfigMrg.INSTANCE.systemStartupFinish();
                    return;
                }
                if (StartupTaskManager.this.runProjectTimes == 1 && (onTaskRunListener2 = onTaskRunListener) != null) {
                    onTaskRunListener2.onProjectOnceFailFinish();
                }
                StartupTaskManager.this.runProjectHandler.postDelayed(new Runnable() { // from class: com.seven.movie.splash.mvp.presenter.base.StartupTaskManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1 r0 = AnonymousClass1.this;
                        StartupTaskManager.this.start(onTaskRunListener);
                    }
                }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        });
    }

    private void config(OnProjectExecuteListener onProjectExecuteListener) {
        Project.Builder withTaskCreator = new Project.Builder().withTaskCreator(this.mTaskCreator);
        withTaskCreator.add(StartupTask.CHECK_PERMISSION_TASK);
        withTaskCreator.add(StartupTask.PATTERN_LOCK_TASK).after(StartupTask.CHECK_PERMISSION_TASK);
        withTaskCreator.add(StartupTask.CHECK_NETWORK_TASK).after(StartupTask.PATTERN_LOCK_TASK);
        withTaskCreator.add(StartupTask.CHECK_LIQUID_LINK_TASK).after(StartupTask.CHECK_NETWORK_TASK);
        withTaskCreator.add(StartupTask.CHECK_DOMAIN_TASK).after(StartupTask.CHECK_LIQUID_LINK_TASK);
        withTaskCreator.add(StartupTask.CHECK_STARTUP_TASK).after(StartupTask.CHECK_DOMAIN_TASK);
        withTaskCreator.add(StartupTask.IP_LIMIT_TASK).after(StartupTask.CHECK_STARTUP_TASK);
        withTaskCreator.add(StartupTask.CHECK_BRAND_TASK).after(StartupTask.IP_LIMIT_TASK);
        withTaskCreator.add(StartupTask.CHECK_CHANNEL_TASK).after(StartupTask.CHECK_BRAND_TASK);
        withTaskCreator.add(StartupTask.INSTALL_LIBRARY_TASK).after(StartupTask.CHECK_CHANNEL_TASK);
        withTaskCreator.add(StartupTask.CHECK_AD_DATA_TASK).after(StartupTask.INSTALL_LIBRARY_TASK);
        withTaskCreator.add(StartupTask.HOME_MODE_TASK).after(StartupTask.CHECK_AD_DATA_TASK);
        withTaskCreator.add(StartupTask.INIT_SERVICE_TASK).after(StartupTask.HOME_MODE_TASK);
        withTaskCreator.add(StartupTask.CLEAN_TEMP_TASK).after(StartupTask.INIT_SERVICE_TASK);
        withTaskCreator.add(StartupTask.LOAD_IPFS_TASK).after(StartupTask.CLEAN_TEMP_TASK);
        withTaskCreator.add(StartupTask.LOAD_USERINFO_TASK).after(StartupTask.LOAD_IPFS_TASK);
        withTaskCreator.add(StartupTask.LOAD_CACHE_RES_TASK).after(StartupTask.LOAD_USERINFO_TASK);
        withTaskCreator.add(StartupTask.CHECK_LIVE_TASK).after(StartupTask.LOAD_USERINFO_TASK);
        withTaskCreator.add(StartupTask.CHECK_PHONE_TASK).after(StartupTask.CHECK_LIVE_TASK);
        withTaskCreator.add(StartupTask.CHECK_UNINSTALL_TASK).after(StartupTask.CHECK_PHONE_TASK);
        withTaskCreator.add(StartupTask.RED_BADGE_TASK).after(StartupTask.CHECK_UNINSTALL_TASK);
        withTaskCreator.add(StartupTask.ADULT_MODE_TASK).after(StartupTask.RED_BADGE_TASK);
        if (onProjectExecuteListener != null) {
            withTaskCreator.setOnProjectExecuteListener(onProjectExecuteListener);
        }
        AlphaManager.getInstance(AppManager.getAppManager().getApp()).addProject(withTaskCreator.create());
    }

    public void finishCurrentTask() {
        AlphaManager.getInstance(AppManager.getAppManager().getApp()).currentTask.finishTask();
    }

    public Task currentTask() {
        return AlphaManager.getInstance(AppManager.getAppManager().getApp()).currentTask;
    }

    /* loaded from: classes5.dex */
    private class StartupTaskCreator implements ITaskCreator {
        private StartupTaskManager startupTaskManager;

        public StartupTaskCreator(StartupTaskManager startupTaskManager) {
            this.startupTaskManager = startupTaskManager;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.alibaba.android.alpha.ITaskCreator
        public Task createTask(String str) {
            char c;
            switch (str.hashCode()) {
                case -2145411396:
                    if (str.equals(StartupTask.HOTFIX_TASK)) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case -2062225830:
                    if (str.equals(StartupTask.LOAD_CACHE_RES_TASK)) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case -1891214697:
                    if (str.equals(StartupTask.LOAD_IPFS_TASK)) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case -1853719694:
                    if (str.equals(StartupTask.LOAD_USERINFO_TASK)) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case -1335108903:
                    if (str.equals(StartupTask.CHECK_UNINSTALL_TASK)) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1269553535:
                    if (str.equals(StartupTask.CHECK_LIVE_TASK)) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -1016701398:
                    if (str.equals(StartupTask.PATTERN_LOCK_TASK)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -840118370:
                    if (str.equals(StartupTask.INIT_SERVICE_TASK)) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -540919084:
                    if (str.equals(StartupTask.CHECK_BRAND_TASK)) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -122510370:
                    if (str.equals(StartupTask.CHECK_STARTUP_TASK)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 37224109:
                    if (str.equals(StartupTask.INSTALL_LIBRARY_TASK)) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 169023905:
                    if (str.equals(StartupTask.IP_LIMIT_TASK)) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 392405429:
                    if (str.equals(StartupTask.CHECK_AD_DATA_TASK)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 555704653:
                    if (str.equals(StartupTask.CHECK_PHONE_TASK)) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 610408602:
                    if (str.equals(StartupTask.CLEAN_TEMP_TASK)) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 755211454:
                    if (str.equals(StartupTask.CHECK_PERMISSION_TASK)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 771423836:
                    if (str.equals(StartupTask.ADULT_MODE_TASK)) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 824535311:
                    if (str.equals(StartupTask.RED_BADGE_TASK)) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 858811241:
                    if (str.equals(StartupTask.CHECK_DOMAIN_TASK)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1619519297:
                    if (str.equals(StartupTask.HOME_MODE_TASK)) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 1833962776:
                    if (str.equals(StartupTask.CHECK_CHANNEL_TASK)) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1895609037:
                    if (str.equals(StartupTask.CHECK_NETWORK_TASK)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 2022580670:
                    if (str.equals(StartupTask.CHECK_LIQUID_LINK_TASK)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return new CheckPermissionTask(this.startupTaskManager);
                case 1:
                    return new PatternLockTask(this.startupTaskManager);
                case 2:
                    return new CheckNetworkTask(this.startupTaskManager);
                case 3:
                    return new CheckLiquidlinkTask(this.startupTaskManager);
                case 4:
                    return new CheckDomainTask(this.startupTaskManager);
                case 5:
                    return new CheckStartupTask(this.startupTaskManager);
                case 6:
                    return new CheckAdDataTask(this.startupTaskManager);
                case 7:
                    return new CheckChannelTask(this.startupTaskManager);
                case '\b':
                    return new CheckPhoneTask(this.startupTaskManager);
                case '\t':
                    return new CheckUninstall(this.startupTaskManager);
                case '\n':
                    return new CheckBrandTask(this.startupTaskManager);
                case 11:
                    return new CheckLiveTask(this.startupTaskManager);
                case '\f':
                    return new InitServiceTask(this.startupTaskManager);
                case '\r':
                    return new CleanTempTask(this.startupTaskManager);
                case 14:
                    return new LoadCacheResTask(this.startupTaskManager);
                case 15:
                    return new LoadIpfsTask(this.startupTaskManager);
                case 16:
                    return new LoadUserInfoTask(this.startupTaskManager);
                case 17:
                    return new HomeModeTask(this.startupTaskManager);
                case 18:
                    return new IPLimitTask(this.startupTaskManager);
                case 19:
                    return new AdultModeTask(this.startupTaskManager);
                case 20:
                    return new CheckHotfixTask(this.startupTaskManager);
                case 21:
                    return new RedBadgeTask(this.startupTaskManager);
                case 22:
                    return new InstallLibraryTask(this.startupTaskManager);
                default:
                    return null;
            }
        }
    }

    public int getStartupType() {
        return this.startupType;
    }

    public IView getLoadingView() {
        return this.loadingView;
    }

    public StartupTaskListener getStartupTaskListener() {
        return this.startupTaskListener;
    }

    public Map<String, Boolean> getStartupTaskRunStatusMap() {
        return this.startupTaskRunStatusMap;
    }

    public void cleanProjectTask() {
        this.runProjectHandler.removeCallbacksAndMessages(null);
        this.runProjectTimes = 0;
    }
}
