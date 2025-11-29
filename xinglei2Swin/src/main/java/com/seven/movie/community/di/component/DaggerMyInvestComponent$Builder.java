package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.MyInvestModule;
import dagger.internal.Preconditions;

public final class DaggerMyInvestComponent$Builder {
    private AppComponent appComponent;
    private MyInvestModule myInvestModule;

    private DaggerMyInvestComponent$Builder() {
    }

    public MyInvestComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.myInvestModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(MyInvestModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerMyInvestComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerMyInvestComponent$Builder myInvestModule(MyInvestModule myInvestModule) {
        this.myInvestModule = (MyInvestModule) Preconditions.checkNotNull(myInvestModule);
        return this;
    }

    public DaggerMyInvestComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
