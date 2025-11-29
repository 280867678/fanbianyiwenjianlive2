package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.p001v4.app.FragmentTransaction;
import com.blmvl.blvl.fragment.DiscoverVideoListFragment;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p135d.IntentUtil;

/* loaded from: classes.dex */
public class DiscoverVideoActivity extends AbsActivity {
    /* renamed from: a */
    public static void m21169a(Context context) {
        IntentUtil.m9081a(context, DiscoverVideoActivity.class);
    }

    /* renamed from: G */
    public final void m21170G() {
        try {
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, DiscoverVideoListFragment.m20487c(2));
            beginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_latest_upload;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_discover_video));
        m21170G();
    }
}
