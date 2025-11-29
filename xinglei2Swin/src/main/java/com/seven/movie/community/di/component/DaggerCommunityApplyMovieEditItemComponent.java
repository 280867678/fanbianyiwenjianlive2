package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemModelFactory;
import com.seven.movie.community.di.module.CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemViewFactory;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieEditItemContract$View;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditItemModel;
import com.seven.movie.community.mvp.model.CommunityApplyMovieEditItemModel_Factory;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieEditItemPresenter_Factory;
import com.seven.movie.community.mvp.ui.fragment.CommunityApplyMovieEditItemFragment;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerCommunityApplyMovieEditItemComponent implements CommunityApplyMovieEditItemComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<CommunityApplyMovieEditItemModel> communityApplyMovieEditItemModelProvider;
    private Provider<CommunityApplyMovieEditItemPresenter> communityApplyMovieEditItemPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<CommunityApplyMovieEditItemContract$Model> provideCommunityApplyMovieEditItemModelProvider;
    private Provider<CommunityApplyMovieEditItemContract$View> provideCommunityApplyMovieEditItemViewProvider;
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

    private DaggerCommunityApplyMovieEditItemComponent(DaggerCommunityApplyMovieEditItemComponent$Builder daggerCommunityApplyMovieEditItemComponent$Builder) {
        initialize(daggerCommunityApplyMovieEditItemComponent$Builder);
    }

    public static DaggerCommunityApplyMovieEditItemComponent$Builder builder() {
        return new DaggerCommunityApplyMovieEditItemComponent$Builder(null);
    }

    private void initialize(DaggerCommunityApplyMovieEditItemComponent$Builder daggerCommunityApplyMovieEditItemComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerCommunityApplyMovieEditItemComponent$Builder.access$100(daggerCommunityApplyMovieEditItemComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerCommunityApplyMovieEditItemComponent$Builder.access$100(daggerCommunityApplyMovieEditItemComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerCommunityApplyMovieEditItemComponent$Builder.access$100(daggerCommunityApplyMovieEditItemComponent$Builder));
        this.communityApplyMovieEditItemModelProvider = DoubleCheck.provider(CommunityApplyMovieEditItemModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideCommunityApplyMovieEditItemModelProvider = DoubleCheck.provider(CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemModelFactory.create(DaggerCommunityApplyMovieEditItemComponent$Builder.access$200(daggerCommunityApplyMovieEditItemComponent$Builder), this.communityApplyMovieEditItemModelProvider));
        this.provideCommunityApplyMovieEditItemViewProvider = DoubleCheck.provider(CommunityApplyMovieEditItemModule_ProvideCommunityApplyMovieEditItemViewFactory.create(DaggerCommunityApplyMovieEditItemComponent$Builder.access$200(daggerCommunityApplyMovieEditItemComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerCommunityApplyMovieEditItemComponent$Builder.access$100(daggerCommunityApplyMovieEditItemComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerCommunityApplyMovieEditItemComponent$Builder.access$100(daggerCommunityApplyMovieEditItemComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerCommunityApplyMovieEditItemComponent$Builder.access$100(daggerCommunityApplyMovieEditItemComponent$Builder));
        this.communityApplyMovieEditItemPresenterProvider = DoubleCheck.provider(CommunityApplyMovieEditItemPresenter_Factory.create(this.provideCommunityApplyMovieEditItemModelProvider, this.provideCommunityApplyMovieEditItemViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment) {
        injectCommunityApplyMovieEditItemFragment(communityApplyMovieEditItemFragment);
    }

    private CommunityApplyMovieEditItemFragment injectCommunityApplyMovieEditItemFragment(CommunityApplyMovieEditItemFragment communityApplyMovieEditItemFragment) {
        BaseFragment_MembersInjector.injectMPresenter(communityApplyMovieEditItemFragment, (IPresenter) this.communityApplyMovieEditItemPresenterProvider.get());
        return communityApplyMovieEditItemFragment;
    }
}
