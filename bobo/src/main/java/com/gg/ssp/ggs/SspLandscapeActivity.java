package com.gg.ssp.ggs;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import com.gg.ssp.R;
import com.gg.ssp.config.d;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.SspSimpleCallback;

public class SspLandscapeActivity extends SspBaseActivity {
    public static void openRewardAd(Activity activity, SspSimpleCallback sspSimpleCallback, SspEntity.BidsBean bidsBean) {
        openAd(activity, sspSimpleCallback, bidsBean, true);
    }

    public static void openFullAd(Activity activity, SspSimpleCallback sspSimpleCallback, SspEntity.BidsBean bidsBean) {
        openAd(activity, sspSimpleCallback, bidsBean, false);
    }

    private static void openAd(Activity activity, SspSimpleCallback sspSimpleCallback, SspEntity.BidsBean bidsBean, boolean z) {
        d.a().a(sspSimpleCallback);
        Intent intent = new Intent(activity, SspLandscapeActivity.class);
        intent.putExtra("AD_BINDSBEAN_KEY", bidsBean);
        intent.putExtra("AD_VIDEO_TYPE_KEY", z);
        activity.startActivity(intent);
        activity.overridePendingTransition(R.anim.ssp_page_in_right, R.anim.ssp_page_out_left);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ggs.SspBaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.support.v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }
}
