package com.seven.movie.actress.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.ActressClassifyContract;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.value.Values;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes8.dex */
public class ActressClassifyPresenter extends HLWBasePresenter<ActressClassifyContract.Model, ActressClassifyContract.View> {
    @Inject
    public ActressClassifyPresenter(ActressClassifyContract.Model model, ActressClassifyContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void refreshTabData(Context context) {
        List asList = Arrays.asList(context.getResources().getStringArray(C3623R.array.filter_publish));
        List asList2 = Arrays.asList(context.getResources().getStringArray(C3623R.array.filter_age));
        List<String> cups = Values.getInstance().getCups();
        ArrayList arrayList = new ArrayList();
        arrayList.add(asList);
        arrayList.add(asList2);
        arrayList.add(cups);
        ((ActressClassifyContract.View) this.mRootView).refreshTabDataSuccess(arrayList);
    }
}
