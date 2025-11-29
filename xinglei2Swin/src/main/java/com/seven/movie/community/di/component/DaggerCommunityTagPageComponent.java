package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityTagPageModule_ProvideCommunityTagPageModelFactory;
import com.seven.movie.community.di.module.CommunityTagPageModule_ProvideCommunityTagPageViewFactory;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract$Model;
import com.seven.movie.community.mvp.contract.CommunityTagPageContract$View;
import com.seven.movie.community.mvp.model.CommunityTagPageModel;
import com.seven.movie.community.mvp.model.CommunityTagPageModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityTagPagePresenter;
import com.seven.movie.community.mvp.presenter.CommunityTagPagePresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityTagPageFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityTagPageComponent implements CommunityTagPageComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityTagPageModel> communityTagPageModelProvider;
    private Provider<CommunityTagPagePresenter> communityTagPagePresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityTagPageContract$Model> provideCommunityTagPageModelProvider;
    private Provider<CommunityTagPageContract$View> provideCommunityTagPageViewProvider;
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

    private DaggerCommunityTagPageComponent(DaggerCommunityTagPageComponent$Builder daggerCommunityTagPageComponent$Builder) {
        initialize(daggerCommunityTagPageComponent$Builder);
    }

    public static DaggerCommunityTagPageComponent$Builder builder() {
        return new DaggerCommunityTagPageComponent$Builder(null);
    }

    private void initialize(DaggerCommunityTagPageComponent$Builder daggerCommunityTagPageComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityTagPageComponent$Builder.access$100(daggerCommunityTagPageComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityTagPageComponent$Builder.access$100(daggerCommunityTagPageComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityTagPageComponent$Builder.access$100(daggerCommunityTagPageComponent$Builder));
        this.communityTagPageModelProvider = DoubleCheck.provider(CommunityTagPageModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityTagPageModelProvider = DoubleCheck.provider(CommunityTagPageModule_ProvideCommunityTagPageModelFactory.create(DaggerCommunityTagPageComponent$Builder.access$200(daggerCommunityTagPageComponent$Builder), this.communityTagPageModelProvider));
        this.provideCommunityTagPageViewProvider = DoubleCheck.provider(CommunityTagPageModule_ProvideCommunityTagPageViewFactory.create(DaggerCommunityTagPageComponent$Builder.access$200(daggerCommunityTagPageComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityTagPageComponent$Builder.access$100(daggerCommunityTagPageComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityTagPageComponent$Builder.access$100(daggerCommunityTagPageComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityTagPageComponent$Builder.access$100(daggerCommunityTagPageComponent$Builder));
        this.communityTagPagePresenterProvider = DoubleCheck.provider(CommunityTagPagePresenter_Factory.create(this.provideCommunityTagPageModelProvider, this.provideCommunityTagPageViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityTagPageFragment communityTagPageFragment) {
        injectCommunityTagPageFragment(communityTagPageFragment);
    }

    private CommunityTagPageFragment injectCommunityTagPageFragment(CommunityTagPageFragment communityTagPageFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityTagPageFragment, (IPresenter) this.communityTagPagePresenterProvider.get());
        return communityTagPageFragment;
    }
}
