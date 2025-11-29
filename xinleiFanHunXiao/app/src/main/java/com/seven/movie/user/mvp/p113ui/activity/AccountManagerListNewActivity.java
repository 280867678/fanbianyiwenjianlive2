package com.seven.movie.user.mvp.p113ui.activity;

import android.content.Intent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.cache.session.SessionManager;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.USER_MODEL_ACCOUNT_MANAGER)
/* renamed from: com.seven.movie.user.mvp.ui.activity.AccountManagerListNewActivity */
/* loaded from: classes6.dex */
public class AccountManagerListNewActivity extends AccountManagerListActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.user.mvp.p113ui.activity.AccountManagerListActivity, com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        if (!SessionManager.getDefault().isLogin()) {
            SessionManager.getDefault().putCommonCache("launcher_password", System.currentTimeMillis());
            ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(204);
            EventBus.getDefault().post(true, "launcher_password");
        }
        initRedPoint();
        this.mLlLauncherPassword.setVisibility(0);
        this.mLlLauncherPassword.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.AccountManagerListNewActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SessionManager.getDefault().putCommonCache("launcher_password", System.currentTimeMillis());
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(204);
                EventBus.getDefault().post(true, "launcher_password");
                AccountManagerListNewActivity.this.vRedPoint.setVisibility(8);
                AccountManagerListNewActivity.this.startActivity(new Intent(AccountManagerListNewActivity.this.getBaseContext(), PatternLockSetttingActivity.class));
            }
        });
    }

    public void initRedPoint() {
        this.vRedPoint.setVisibility(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(204).getCount() > 0 ? 0 : 8);
    }
}
