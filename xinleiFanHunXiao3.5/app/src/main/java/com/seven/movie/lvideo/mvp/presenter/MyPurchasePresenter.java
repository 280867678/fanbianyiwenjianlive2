package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LongVideoFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class MyPurchasePresenter extends HLWBasePresenter<MyPurchaseContract.Model, MyPurchaseContract.View> {
    List<Fragment> mFragments = new ArrayList();
    private int type;

    @Inject
    public MyPurchasePresenter(MyPurchaseContract.Model model, MyPurchaseContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type");
        initViewPager();
    }

    public void initViewPager() {
        String[] stringArray = ((MyPurchaseContract.View) this.mRootView).getHActivity().getResources().getStringArray(C4717R.array.buys_title);
        for (String str : stringArray) {
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 30636088) {
                if (hashCode == 37910858 && str.equals("长视频")) {
                    c = 0;
                }
            } else if (str.equals("短视频")) {
                c = 1;
            }
            if (c == 0) {
                LongVideoFragment longVideoFragment = new LongVideoFragment();
                Bundle bundle = new Bundle();
                bundle.putBoolean("video_type", true);
                longVideoFragment.setArguments(bundle);
                this.mFragments.add(longVideoFragment);
            } else if (c == 1) {
                LongVideoFragment longVideoFragment2 = new LongVideoFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("video_type", false);
                longVideoFragment2.setArguments(bundle2);
                this.mFragments.add(longVideoFragment2);
            }
        }
        if (this.mFragments.size() > 1) {
            ((MyPurchaseContract.View) this.mRootView).setViewPager(this.mFragments, Arrays.asList(stringArray), this.type);
        } else if (this.mFragments.size() == 1) {
            ((MyPurchaseContract.View) this.mRootView).setFragment(this.mFragments.get(0));
        }
    }
}
