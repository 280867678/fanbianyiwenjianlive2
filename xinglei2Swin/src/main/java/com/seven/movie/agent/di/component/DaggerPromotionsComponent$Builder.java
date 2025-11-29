package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.agent.di.module.PromotionsModule;
import dagger.internal.Preconditions;

public final class DaggerPromotionsComponent$Builder {
    private AppComponent appComponent;
    private PromotionsModule promotionsModule;

    private DaggerPromotionsComponent$Builder() {
    }

    public PromotionsComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.promotionsModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(PromotionsModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerPromotionsComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerPromotionsComponent$Builder promotionsModule(PromotionsModule promotionsModule) {
        this.promotionsModule = (PromotionsModule) Preconditions.checkNotNull(promotionsModule);
        return this;
    }

    public DaggerPromotionsComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
