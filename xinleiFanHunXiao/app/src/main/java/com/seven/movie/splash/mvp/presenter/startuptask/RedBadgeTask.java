package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes5.dex */
public class RedBadgeTask extends HTask {
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public RedBadgeTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.RED_BADGE_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        initRedBadge();
    }

    private void initRedBadge() {
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(1, 1, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(2, 1, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(401, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(402, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(403, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(404, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(405, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(3, 2, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(300, 2, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(201, 2, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(7, 2, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(8, 2, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(4, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(5, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(6, 3, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(301, 300, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(302, 301, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(303, 301, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(101, 101, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(102, 101, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(202, 201, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(203, 202, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(204, 203, 1);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addGroup(205, 203, 1);
        finishSuccessTask();
    }
}
