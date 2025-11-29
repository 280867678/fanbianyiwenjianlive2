package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory;
import com.seven.movie.community.di.module.CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieContract$View;
import com.seven.movie.community.mvp.model.CommunityApplyMovieModel;
import com.seven.movie.community.mvp.model.CommunityApplyMovieModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMoviePresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityApplyMovieComponent implements CommunityApplyMovieComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityApplyMovieModel> communityApplyMovieModelProvider;
    private Provider<CommunityApplyMoviePresenter> communityApplyMoviePresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityApplyMovieContract$Model> provideCommunityApplyMovieModelProvider;
    private Provider<CommunityApplyMovieContract$View> provideCommunityApplyMovieViewProvider;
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

    private DaggerCommunityApplyMovieComponent(DaggerCommunityApplyMovieComponent$Builder daggerCommunityApplyMovieComponent$Builder) {
        initialize(daggerCommunityApplyMovieComponent$Builder);
    }

    public static DaggerCommunityApplyMovieComponent$Builder builder() {
        return new DaggerCommunityApplyMovieComponent$Builder(null);
    }

    private void initialize(DaggerCommunityApplyMovieComponent$Builder daggerCommunityApplyMovieComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityApplyMovieComponent$Builder.access$100(daggerCommunityApplyMovieComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityApplyMovieComponent$Builder.access$100(daggerCommunityApplyMovieComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityApplyMovieComponent$Builder.access$100(daggerCommunityApplyMovieComponent$Builder));
        this.communityApplyMovieModelProvider = DoubleCheck.provider(CommunityApplyMovieModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityApplyMovieModelProvider = DoubleCheck.provider(CommunityApplyMovieModule_ProvideCommunityApplyMovieModelFactory.create(DaggerCommunityApplyMovieComponent$Builder.access$200(daggerCommunityApplyMovieComponent$Builder), this.communityApplyMovieModelProvider));
        this.provideCommunityApplyMovieViewProvider = DoubleCheck.provider(CommunityApplyMovieModule_ProvideCommunityApplyMovieViewFactory.create(DaggerCommunityApplyMovieComponent$Builder.access$200(daggerCommunityApplyMovieComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityApplyMovieComponent$Builder.access$100(daggerCommunityApplyMovieComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityApplyMovieComponent$Builder.access$100(daggerCommunityApplyMovieComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityApplyMovieComponent$Builder.access$100(daggerCommunityApplyMovieComponent$Builder));
        this.communityApplyMoviePresenterProvider = DoubleCheck.provider(CommunityApplyMoviePresenter_Factory.create(this.provideCommunityApplyMovieModelProvider, this.provideCommunityApplyMovieViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityApplyMovieFragment communityApplyMovieFragment) {
        injectCommunityApplyMovieFragment(communityApplyMovieFragment);
    }

    private CommunityApplyMovieFragment injectCommunityApplyMovieFragment(CommunityApplyMovieFragment communityApplyMovieFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieFragment, (IPresenter) this.communityApplyMoviePresenterProvider.get());
        return communityApplyMovieFragment;
    }
}
