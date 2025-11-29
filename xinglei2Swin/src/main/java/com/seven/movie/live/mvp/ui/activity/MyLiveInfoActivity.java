package com.seven.movie.live.mvp.ui.activity;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.slzhibo.library.ui.activity.mylive.MyLiveActivity;
import com.slzhibo.library.ui.presenter.MyLivePresenter;

@Route(path = "/live/MyLiveInfoActivity")
public class MyLiveInfoActivity extends MyLiveActivity {
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    protected MyLivePresenter createPresenter() {
        return super.createPresenter();
    }
}
