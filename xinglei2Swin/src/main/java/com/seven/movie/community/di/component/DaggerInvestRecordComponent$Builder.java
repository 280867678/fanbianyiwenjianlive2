package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.InvestRecordModule;
import dagger.internal.Preconditions;

public final class DaggerInvestRecordComponent$Builder {
    private AppComponent appComponent;
    private InvestRecordModule investRecordModule;

    private DaggerInvestRecordComponent$Builder() {
    }

    public InvestRecordComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.investRecordModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(InvestRecordModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerInvestRecordComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerInvestRecordComponent$Builder investRecordModule(InvestRecordModule investRecordModule) {
        this.investRecordModule = (InvestRecordModule) Preconditions.checkNotNull(investRecordModule);
        return this;
    }

    public DaggerInvestRecordComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
