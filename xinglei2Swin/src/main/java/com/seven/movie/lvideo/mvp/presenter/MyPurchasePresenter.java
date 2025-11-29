package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract$Model;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract$View;
import com.seven.movie.lvideo.mvp.ui.fragment.LongVideoFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class MyPurchasePresenter extends HLWBasePresenter<MyPurchaseContract$Model, MyPurchaseContract$View> {
    List<Fragment> mFragments = new ArrayList();
    private int type;

    @Inject
    public MyPurchasePresenter(MyPurchaseContract$Model myPurchaseContract$Model, MyPurchaseContract$View myPurchaseContract$View) {
        super(myPurchaseContract$Model, myPurchaseContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.type = bundle.getInt("type");
        initViewPager();
    }

    public void initViewPager() {
        String[] stringArray = ((MyPurchaseContract$View) this.mRootView).getHActivity().getResources().getStringArray(R.array.buys_title);
        for (String str : stringArray) {
            Object obj = -1;
            int hashCode = str.hashCode();
            if (hashCode != 30636088) {
                if (hashCode == 37910858) {
                    if (str.equals("长视频")) {
                        obj = null;
                    }
                }
            } else if (str.equals("短视频")) {
                obj = 1;
            }
            String str2 = "video_type";
            if (obj == null) {
                Fragment longVideoFragment = new LongVideoFragment();
                Bundle bundle = new Bundle();
                bundle.putBoolean(str2, true);
                longVideoFragment.setArguments(bundle);
                this.mFragments.add(longVideoFragment);
            } else if (obj == 1) {
                Fragment longVideoFragment2 = new LongVideoFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean(str2, false);
                longVideoFragment2.setArguments(bundle2);
                this.mFragments.add(longVideoFragment2);
            }
        }
        if (this.mFragments.size() > 1) {
            ((MyPurchaseContract$View) this.mRootView).setViewPager(this.mFragments, Arrays.asList(stringArray), this.type);
        } else if (this.mFragments.size() == 1) {
            ((MyPurchaseContract$View) this.mRootView).setFragment((Fragment) this.mFragments.get(0));
        }
    }
}
