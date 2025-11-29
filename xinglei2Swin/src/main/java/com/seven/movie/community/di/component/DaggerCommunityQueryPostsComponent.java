package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityQueryPostsModule_ProvideCommunityQueryPostsModelFactory;
import com.seven.movie.community.di.module.CommunityQueryPostsModule_ProvideCommunityQueryPostsViewFactory;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract$Model;
import com.seven.movie.community.mvp.contract.CommunityQueryPostsContract$View;
import com.seven.movie.community.mvp.model.CommunityQueryPostsModel;
import com.seven.movie.community.mvp.model.CommunityQueryPostsModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityQueryPostsPresenter;
import com.seven.movie.community.mvp.presenter.CommunityQueryPostsPresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityQueryPostsFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityQueryPostsComponent implements CommunityQueryPostsComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityQueryPostsModel> communityQueryPostsModelProvider;
    private Provider<CommunityQueryPostsPresenter> communityQueryPostsPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityQueryPostsContract$Model> provideCommunityQueryPostsModelProvider;
    private Provider<CommunityQueryPostsContract$View> provideCommunityQueryPostsViewProvider;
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

    private DaggerCommunityQueryPostsComponent(DaggerCommunityQueryPostsComponent$Builder daggerCommunityQueryPostsComponent$Builder) {
        initialize(daggerCommunityQueryPostsComponent$Builder);
    }

    public static DaggerCommunityQueryPostsComponent$Builder builder() {
        return new DaggerCommunityQueryPostsComponent$Builder(null);
    }

    private void initialize(DaggerCommunityQueryPostsComponent$Builder daggerCommunityQueryPostsComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityQueryPostsComponent$Builder.access$100(daggerCommunityQueryPostsComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityQueryPostsComponent$Builder.access$100(daggerCommunityQueryPostsComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityQueryPostsComponent$Builder.access$100(daggerCommunityQueryPostsComponent$Builder));
        this.communityQueryPostsModelProvider = DoubleCheck.provider(CommunityQueryPostsModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityQueryPostsModelProvider = DoubleCheck.provider(CommunityQueryPostsModule_ProvideCommunityQueryPostsModelFactory.create(DaggerCommunityQueryPostsComponent$Builder.access$200(daggerCommunityQueryPostsComponent$Builder), this.communityQueryPostsModelProvider));
        this.provideCommunityQueryPostsViewProvider = DoubleCheck.provider(CommunityQueryPostsModule_ProvideCommunityQueryPostsViewFactory.create(DaggerCommunityQueryPostsComponent$Builder.access$200(daggerCommunityQueryPostsComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityQueryPostsComponent$Builder.access$100(daggerCommunityQueryPostsComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityQueryPostsComponent$Builder.access$100(daggerCommunityQueryPostsComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityQueryPostsComponent$Builder.access$100(daggerCommunityQueryPostsComponent$Builder));
        this.communityQueryPostsPresenterProvider = DoubleCheck.provider(CommunityQueryPostsPresenter_Factory.create(this.provideCommunityQueryPostsModelProvider, this.provideCommunityQueryPostsViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityQueryPostsFragment communityQueryPostsFragment) {
        injectCommunityQueryPostsFragment(communityQueryPostsFragment);
    }

    private CommunityQueryPostsFragment injectCommunityQueryPostsFragment(CommunityQueryPostsFragment communityQueryPostsFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityQueryPostsFragment, (IPresenter) this.communityQueryPostsPresenterProvider.get());
        return communityQueryPostsFragment;
    }
}
