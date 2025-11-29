package com.seven.movie.lvideo.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.lvideo.di.module.ReviewLVideoModule_ProvideReviewLVideoModelFactory;
import com.seven.movie.lvideo.di.module.ReviewLVideoModule_ProvideReviewLVideoViewFactory;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$View;
import com.seven.movie.lvideo.mvp.model.ReviewLVideoModel;
import com.seven.movie.lvideo.mvp.model.ReviewLVideoModel_Factory;
import com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter;
import com.seven.movie.lvideo.mvp.presenter.ReviewLVideoPresenter_Factory;
import com.seven.movie.lvideo.mvp.ui.activity.ReviewLongVideoActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerReviewLongVideoComponent implements ReviewLongVideoComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ReviewLVideoContract$Model> provideReviewLVideoModelProvider;
    private Provider<ReviewLVideoContract$View> provideReviewLVideoViewProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private Provider<ReviewLVideoModel> reviewLVideoModelProvider;
    private Provider<ReviewLVideoPresenter> reviewLVideoPresenterProvider;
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

    private DaggerReviewLongVideoComponent(DaggerReviewLongVideoComponent$Builder daggerReviewLongVideoComponent$Builder) {
        initialize(daggerReviewLongVideoComponent$Builder);
    }

    public static DaggerReviewLongVideoComponent$Builder builder() {
        return new DaggerReviewLongVideoComponent$Builder(null);
    }

    private void initialize(DaggerReviewLongVideoComponent$Builder daggerReviewLongVideoComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerReviewLongVideoComponent$Builder.access$100(daggerReviewLongVideoComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerReviewLongVideoComponent$Builder.access$100(daggerReviewLongVideoComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerReviewLongVideoComponent$Builder.access$100(daggerReviewLongVideoComponent$Builder));
        this.reviewLVideoModelProvider = DoubleCheck.provider(ReviewLVideoModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideReviewLVideoModelProvider = DoubleCheck.provider(ReviewLVideoModule_ProvideReviewLVideoModelFactory.create(DaggerReviewLongVideoComponent$Builder.access$200(daggerReviewLongVideoComponent$Builder), this.reviewLVideoModelProvider));
        this.provideReviewLVideoViewProvider = DoubleCheck.provider(ReviewLVideoModule_ProvideReviewLVideoViewFactory.create(DaggerReviewLongVideoComponent$Builder.access$200(daggerReviewLongVideoComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerReviewLongVideoComponent$Builder.access$100(daggerReviewLongVideoComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerReviewLongVideoComponent$Builder.access$100(daggerReviewLongVideoComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerReviewLongVideoComponent$Builder.access$100(daggerReviewLongVideoComponent$Builder));
        this.reviewLVideoPresenterProvider = DoubleCheck.provider(ReviewLVideoPresenter_Factory.create(this.provideReviewLVideoModelProvider, this.provideReviewLVideoViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(ReviewLongVideoActivity reviewLongVideoActivity) {
        injectReviewLongVideoActivity(reviewLongVideoActivity);
    }

    private ReviewLongVideoActivity injectReviewLongVideoActivity(ReviewLongVideoActivity reviewLongVideoActivity) {
        BaseActivity_MembersInjector.injectMPresenter(reviewLongVideoActivity, (IPresenter) this.reviewLVideoPresenterProvider.get());
        return reviewLongVideoActivity;
    }
}
