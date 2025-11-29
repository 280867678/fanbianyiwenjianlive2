package com.seven.movie.splash.mvp.presenter.startuptask;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.cache.session.SessionManager;

class AdultModeTask$1 implements OnClickListener {
    final /* synthetic */ AdultModeTask this$0;

    AdultModeTask$1(AdultModeTask adultModeTask) {
        this.this$0 = adultModeTask;
    }

    public void onClick(View view) {
        SessionManager.getDefault().putCommonCache("minor_warning", true);
        AdultModeTask.access$000(this.this$0);
    }
}
