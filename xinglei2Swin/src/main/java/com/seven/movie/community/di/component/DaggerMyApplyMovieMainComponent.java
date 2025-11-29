package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory;
import com.seven.movie.community.di.module.MyApplyMovieMainModule_ProvideMyApplyMovieMainViewFactory;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$Model;
import com.seven.movie.community.mvp.contract.MyApplyMovieMainContract$View;
import com.seven.movie.community.mvp.model.MyApplyMovieMainModel;
import com.seven.movie.community.mvp.model.MyApplyMovieMainModel_Factory;
import com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter;
import com.seven.movie.community.mvp.presenter.MyApplyMovieMainPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.MyApplyMovieMainActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerMyApplyMovieMainComponent implements MyApplyMovieMainComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<MyApplyMovieMainModel> myApplyMovieMainModelProvider;
    private Provider<MyApplyMovieMainPresenter> myApplyMovieMainPresenterProvider;
    private Provider<MyApplyMovieMainContract$Model> provideMyApplyMovieMainModelProvider;
    private Provider<MyApplyMovieMainContract$View> provideMyApplyMovieMainViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private com_jess_arms_di_component_AppComponent_rxErrorHandler rxErrorHandlerProvider;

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

    private DaggerMyApplyMovieMainComponent(DaggerMyApplyMovieMainComponent$Builder daggerMyApplyMovieMainComponent$Builder) {
        initialize(daggerMyApplyMovieMainComponent$Builder);
    }

    public static DaggerMyApplyMovieMainComponent$Builder builder() {
        return new DaggerMyApplyMovieMainComponent$Builder(null);
    }

    private void initialize(DaggerMyApplyMovieMainComponent$Builder daggerMyApplyMovieMainComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerMyApplyMovieMainComponent$Builder.access$100(daggerMyApplyMovieMainComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerMyApplyMovieMainComponent$Builder.access$100(daggerMyApplyMovieMainComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerMyApplyMovieMainComponent$Builder.access$100(daggerMyApplyMovieMainComponent$Builder));
        this.myApplyMovieMainModelProvider = DoubleCheck.provider(MyApplyMovieMainModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideMyApplyMovieMainModelProvider = DoubleCheck.provider(MyApplyMovieMainModule_ProvideMyApplyMovieMainModelFactory.create(DaggerMyApplyMovieMainComponent$Builder.access$200(daggerMyApplyMovieMainComponent$Builder), this.myApplyMovieMainModelProvider));
        this.provideMyApplyMovieMainViewProvider = DoubleCheck.provider(MyApplyMovieMainModule_ProvideMyApplyMovieMainViewFactory.create(DaggerMyApplyMovieMainComponent$Builder.access$200(daggerMyApplyMovieMainComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerMyApplyMovieMainComponent$Builder.access$100(daggerMyApplyMovieMainComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerMyApplyMovieMainComponent$Builder.access$100(daggerMyApplyMovieMainComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerMyApplyMovieMainComponent$Builder.access$100(daggerMyApplyMovieMainComponent$Builder));
        this.myApplyMovieMainPresenterProvider = DoubleCheck.provider(MyApplyMovieMainPresenter_Factory.create(this.provideMyApplyMovieMainModelProvider, this.provideMyApplyMovieMainViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(MyApplyMovieMainActivity myApplyMovieMainActivity) {
        injectMyApplyMovieMainActivity(myApplyMovieMainActivity);
    }

    private MyApplyMovieMainActivity injectMyApplyMovieMainActivity(MyApplyMovieMainActivity myApplyMovieMainActivity) {
        BaseActivity_MembersInjector.injectMPresenter(myApplyMovieMainActivity, (IPresenter) this.myApplyMovieMainPresenterProvider.get());
        return myApplyMovieMainActivity;
    }
}
