package com.seven.movie.community.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.community.di.module.StoryMenuModule;
import dagger.internal.Preconditions;

public final class DaggerStoryMenuComponent$Builder {
    private AppComponent appComponent;
    private StoryMenuModule storyMenuModule;

    private DaggerStoryMenuComponent$Builder() {
    }

    public StoryMenuComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.storyMenuModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(StoryMenuModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerStoryMenuComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerStoryMenuComponent$Builder storyMenuModule(StoryMenuModule storyMenuModule) {
        this.storyMenuModule = (StoryMenuModule) Preconditions.checkNotNull(storyMenuModule);
        return this;
    }

    public DaggerStoryMenuComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
