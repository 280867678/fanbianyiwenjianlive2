package com.seven.movie.actress.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.actress.R;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$Model;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract$View;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.value.Values;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class ActressClassifyPresenter extends HLWBasePresenter<ActressClassifyContract$Model, ActressClassifyContract$View> {
    @Inject
    public ActressClassifyPresenter(ActressClassifyContract$Model actressClassifyContract$Model, ActressClassifyContract$View actressClassifyContract$View) {
        super(actressClassifyContract$Model, actressClassifyContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void refreshTabData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(R.array.filter_publish));
        context = Arrays.asList(context.getResources().getStringArray(R.array.filter_age));
        List cups = Values.getInstance().getCups();
        List arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(context);
        arrayList.add(cups);
        ((ActressClassifyContract$View) this.mRootView).refreshTabDataSuccess(arrayList);
    }
}
