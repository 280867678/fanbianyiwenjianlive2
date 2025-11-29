package com.seven.movie.splash.mvp.presenter.base;

import android.os.Handler;
import com.alibaba.android.alpha.AlphaManager;
import com.alibaba.android.alpha.ITaskCreator;
import com.alibaba.android.alpha.OnProjectExecuteListener;
import com.alibaba.android.alpha.Project.Builder;
import com.alibaba.android.alpha.Task;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.HashMap;
import java.util.Map;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class StartupTaskManager {
    public static final int STARTUP_TYPE_ALL = 1;
    public static final int STARTUP_TYPE_MAIN = 3;
    public static final int STARTUP_TYPE_SPLASH = 2;
    private static StartupTaskManager instance;
    private IView loadingView;
    private ITaskCreator mTaskCreator = new StartupTaskManager$StartupTaskCreator(this, this);
    private Handler runProjectHandler = new Handler();
    private int runProjectTimes = 0;
    private StartupTaskListener startupTaskListener;
    private Map<String, Boolean> startupTaskRunStatusMap = new HashMap();
    private int startupType = 2;

    public interface OnTaskRunListener {
        void onProjectOnceFailFinish();

        void onProjectSuccessFinish();

        void onTaskFinish(String str);
    }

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
        Map map = this.startupTaskRunStatusMap;
        Boolean valueOf = Boolean.valueOf(false);
        map.put(StartupTask.PATTERN_LOCK_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_PERMISSION_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_NETWORK_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_DOMAIN_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_LIQUID_LINK_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_STARTUP_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_AD_DATA_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_PHONE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_UNINSTALL_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_BRAND_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_LIVE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CLEAN_TEMP_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.INIT_SERVICE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_CACHE_RES_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_IPFS_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.IP_LIMIT_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.ADULT_MODE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.RED_BADGE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.INSTALL_LIBRARY_TASK, valueOf);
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
        Map map = this.startupTaskRunStatusMap;
        Boolean valueOf = Boolean.valueOf(false);
        map.put(StartupTask.CHECK_BRAND_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, valueOf);
    }

    private void loginLauncher() {
        Map map = this.startupTaskRunStatusMap;
        Boolean valueOf = Boolean.valueOf(false);
        map.put(StartupTask.CHECK_BRAND_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, valueOf);
    }

    private void logoutLauncher() {
        Map map = this.startupTaskRunStatusMap;
        Boolean valueOf = Boolean.valueOf(false);
        map.put(StartupTask.CHECK_BRAND_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, valueOf);
    }

    private void cancelAccountLauncher() {
        Map map = this.startupTaskRunStatusMap;
        Boolean valueOf = Boolean.valueOf(false);
        map.put(StartupTask.CHECK_BRAND_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.HOME_MODE_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_STARTUP_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.CHECK_CHANNEL_TASK, valueOf);
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, valueOf);
    }

    public boolean checkStartupTaskStatus() {
        return ((Boolean) this.startupTaskRunStatusMap.get(StartupTask.CHECK_STARTUP_TASK)).booleanValue();
    }

    public boolean checkUserInfoTaskStatus() {
        return ((Boolean) this.startupTaskRunStatusMap.get(StartupTask.LOAD_USERINFO_TASK)).booleanValue();
    }

    public void reloadUserInfoTask() {
        this.startupTaskRunStatusMap.put(StartupTask.LOAD_USERINFO_TASK, Boolean.valueOf(false));
    }

    private boolean checkAllTaskStatus() {
        for (String str : this.startupTaskRunStatusMap.keySet()) {
            boolean booleanValue = ((Boolean) this.startupTaskRunStatusMap.get(str)).booleanValue();
            if (booleanValue) {
                Object obj = -1;
                if (str.hashCode() == -1853719694) {
                    if (str.equals(StartupTask.LOAD_USERINFO_TASK)) {
                        obj = null;
                    }
                }
                if (obj != null) {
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

    public void start(OnTaskRunListener onTaskRunListener) {
        Tree tag = Timber.tag("SSS");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("run project count: ");
        stringBuilder.append(this.runProjectTimes);
        tag.i(stringBuilder.toString(), new Object[0]);
        start(new StartupTaskManager$1(this, onTaskRunListener));
    }

    private void config(OnProjectExecuteListener onProjectExecuteListener) {
        Builder withTaskCreator = new Builder().withTaskCreator(this.mTaskCreator);
        String str = StartupTask.CHECK_PERMISSION_TASK;
        withTaskCreator.add(str);
        String str2 = StartupTask.PATTERN_LOCK_TASK;
        withTaskCreator.add(str2).after(str);
        str = StartupTask.CHECK_NETWORK_TASK;
        withTaskCreator.add(str).after(str2);
        str2 = StartupTask.CHECK_LIQUID_LINK_TASK;
        withTaskCreator.add(str2).after(str);
        str = StartupTask.CHECK_DOMAIN_TASK;
        withTaskCreator.add(str).after(str2);
        str2 = StartupTask.CHECK_STARTUP_TASK;
        withTaskCreator.add(str2).after(str);
        str = StartupTask.IP_LIMIT_TASK;
        withTaskCreator.add(str).after(str2);
        str2 = StartupTask.CHECK_BRAND_TASK;
        withTaskCreator.add(str2).after(str);
        str = StartupTask.CHECK_CHANNEL_TASK;
        withTaskCreator.add(str).after(str2);
        str2 = StartupTask.INSTALL_LIBRARY_TASK;
        withTaskCreator.add(str2).after(str);
        str = StartupTask.CHECK_AD_DATA_TASK;
        withTaskCreator.add(str).after(str2);
        str2 = StartupTask.HOME_MODE_TASK;
        withTaskCreator.add(str2).after(str);
        str = StartupTask.INIT_SERVICE_TASK;
        withTaskCreator.add(str).after(str2);
        str2 = StartupTask.CLEAN_TEMP_TASK;
        withTaskCreator.add(str2).after(str);
        withTaskCreator.add(StartupTask.LOAD_IPFS_TASK).after(str2);
        str = StartupTask.LOAD_USERINFO_TASK;
        withTaskCreator.add(str).after(StartupTask.LOAD_IPFS_TASK);
        withTaskCreator.add(StartupTask.LOAD_CACHE_RES_TASK).after(str);
        withTaskCreator.add(StartupTask.CHECK_LIVE_TASK).after(str);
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
