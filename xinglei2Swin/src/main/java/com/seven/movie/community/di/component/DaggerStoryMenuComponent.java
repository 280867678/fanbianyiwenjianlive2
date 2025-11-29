package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.StoryMenuModule_ProvideStoryMenuModelFactory;
import com.seven.movie.community.di.module.StoryMenuModule_ProvideStoryMenuViewFactory;
import com.seven.movie.community.mvp.contract.StoryMenuContract$Model;
import com.seven.movie.community.mvp.contract.StoryMenuContract$View;
import com.seven.movie.community.mvp.model.StoryMenuModel;
import com.seven.movie.community.mvp.model.StoryMenuModel_Factory;
import com.seven.movie.community.mvp.presenter.StoryMenuPresenter;
import com.seven.movie.community.mvp.presenter.StoryMenuPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.StoryMenuActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerStoryMenuComponent implements StoryMenuComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<StoryMenuContract$Model> provideStoryMenuModelProvider;
    private Provider<StoryMenuContract$View> provideStoryMenuViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;
    private Provider<StoryMenuModel> storyMenuModelProvider;
    private Provider<StoryMenuPresenter> storyMenuPresenterProvider;

    private static class com_jess_arms_di_component_AppComponent_appManager implements Provider<AppManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_appManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public AppManager get() {
            return (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_imageLoader implements Provider<ImageLoader> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_imageLoader(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public ImageLoader get() {
            return (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private static class com_jess_arms_di_component_AppComponent_rxErrorHandler implements Provider<RxErrorHandler> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_rxErrorHandler(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public RxErrorHandler get() {
            return (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private DaggerStoryMenuComponent(DaggerStoryMenuComponent$Builder daggerStoryMenuComponent$Builder) {
        initialize(daggerStoryMenuComponent$Builder);
    }

    public static DaggerStoryMenuComponent$Builder builder() {
        return new DaggerStoryMenuComponent$Builder(null);
    }

    private void initialize(DaggerStoryMenuComponent$Builder daggerStoryMenuComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerStoryMenuComponent$Builder.access$100(daggerStoryMenuComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerStoryMenuComponent$Builder.access$100(daggerStoryMenuComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerStoryMenuComponent$Builder.access$100(daggerStoryMenuComponent$Builder));
        this.storyMenuModelProvider = DoubleCheck.provider(StoryMenuModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideStoryMenuModelProvider = DoubleCheck.provider(StoryMenuModule_ProvideStoryMenuModelFactory.create(DaggerStoryMenuComponent$Builder.access$200(daggerStoryMenuComponent$Builder), this.storyMenuModelProvider));
        this.provideStoryMenuViewProvider = DoubleCheck.provider(StoryMenuModule_ProvideStoryMenuViewFactory.create(DaggerStoryMenuComponent$Builder.access$200(daggerStoryMenuComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerStoryMenuComponent$Builder.access$100(daggerStoryMenuComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerStoryMenuComponent$Builder.access$100(daggerStoryMenuComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerStoryMenuComponent$Builder.access$100(daggerStoryMenuComponent$Builder));
        this.storyMenuPresenterProvider = DoubleCheck.provider(StoryMenuPresenter_Factory.create(this.provideStoryMenuModelProvider, this.provideStoryMenuViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(StoryMenuActivity storyMenuActivity) {
        injectStoryMenuActivity(storyMenuActivity);
    }

    private StoryMenuActivity injectStoryMenuActivity(StoryMenuActivity storyMenuActivity) {
        BaseActivity_MembersInjector.injectMPresenter(storyMenuActivity, (IPresenter) this.storyMenuPresenterProvider.get());
        return storyMenuActivity;
    }
}
