package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentTransaction;
import com.blmvl.blvl.dialog.VideoCollectDetailFragment;
import p067e.p130f.p131a.p135d.IntentUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class VideoCollectDetailActivity extends AbsActivity {
    /* renamed from: a */
    public static void m20749a(Context context, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("VIDEO_COLLECT_ID", i);
        IntentUtil.m9080a(context, VideoCollectDetailActivity.class, bundle);
    }

    /* renamed from: G */
    public final void m20750G() {
        try {
            int i = getIntent().getExtras().getInt("VIDEO_COLLECT_ID", -1);
            if (i == -1) {
                finish();
                return;
            }
            m21291d(getString(R.string.str_video_collect_detail));
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, VideoCollectDetailFragment.m20548d(i));
            beginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_collect_detail;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20750G();
    }
}
