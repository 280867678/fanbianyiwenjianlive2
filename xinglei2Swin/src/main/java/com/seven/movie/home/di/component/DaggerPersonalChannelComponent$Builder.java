package com.seven.movie.home.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.home.di.module.PersonalChannelModule;
import dagger.internal.Preconditions;

public final class DaggerPersonalChannelComponent$Builder {
    private AppComponent appComponent;
    private PersonalChannelModule personalChannelModule;

    private DaggerPersonalChannelComponent$Builder() {
    }

    public PersonalChannelComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.personalChannelModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(PersonalChannelModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerPersonalChannelComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerPersonalChannelComponent$Builder personalChannelModule(PersonalChannelModule personalChannelModule) {
        this.personalChannelModule = (PersonalChannelModule) Preconditions.checkNotNull(personalChannelModule);
        return this;
    }

    public DaggerPersonalChannelComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
