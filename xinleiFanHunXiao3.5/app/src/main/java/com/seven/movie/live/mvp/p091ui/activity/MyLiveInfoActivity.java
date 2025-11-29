package com.seven.movie.live.mvp.p091ui.activity;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.RouterHub;
import com.slzhibo.library.p115ui.activity.mylive.MyLiveActivity;
import com.slzhibo.library.p115ui.presenter.MyLivePresenter;

@Route(path = RouterHub.Live.MY_LIVE)
/* renamed from: com.seven.movie.live.mvp.ui.activity.MyLiveInfoActivity */
/* loaded from: classes13.dex */
public class MyLiveInfoActivity extends MyLiveActivity {
    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.p115ui.activity.mylive.MyLiveActivity, com.slzhibo.library.base.BaseActivity
    public MyLivePresenter createPresenter() {
        return super.createPresenter();
    }
}
