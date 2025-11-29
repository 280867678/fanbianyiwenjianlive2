package com.seven.movie.community.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.community.di.module.InvestRecordModule_ProvideInvestRecordModelFactory;
import com.seven.movie.community.di.module.InvestRecordModule_ProvideInvestRecordViewFactory;
import com.seven.movie.community.mvp.contract.InvestRecordContract$Model;
import com.seven.movie.community.mvp.contract.InvestRecordContract$View;
import com.seven.movie.community.mvp.model.InvestRecordModel;
import com.seven.movie.community.mvp.model.InvestRecordModel_Factory;
import com.seven.movie.community.mvp.presenter.InvestRecordPresenter;
import com.seven.movie.community.mvp.presenter.InvestRecordPresenter_Factory;
import com.seven.movie.community.mvp.ui.activity.InvestRecordActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerInvestRecordComponent implements InvestRecordComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<InvestRecordModel> investRecordModelProvider;
    private Provider<InvestRecordPresenter> investRecordPresenterProvider;
    private Provider<InvestRecordContract$Model> provideInvestRecordModelProvider;
    private Provider<InvestRecordContract$View> provideInvestRecordViewProvider;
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

    private DaggerInvestRecordComponent(DaggerInvestRecordComponent$Builder daggerInvestRecordComponent$Builder) {
        initialize(daggerInvestRecordComponent$Builder);
    }

    public static DaggerInvestRecordComponent$Builder builder() {
        return new DaggerInvestRecordComponent$Builder(null);
    }

    private void initialize(DaggerInvestRecordComponent$Builder daggerInvestRecordComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerInvestRecordComponent$Builder.access$100(daggerInvestRecordComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerInvestRecordComponent$Builder.access$100(daggerInvestRecordComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerInvestRecordComponent$Builder.access$100(daggerInvestRecordComponent$Builder));
        this.investRecordModelProvider = DoubleCheck.provider(InvestRecordModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideInvestRecordModelProvider = DoubleCheck.provider(InvestRecordModule_ProvideInvestRecordModelFactory.create(DaggerInvestRecordComponent$Builder.access$200(daggerInvestRecordComponent$Builder), this.investRecordModelProvider));
        this.provideInvestRecordViewProvider = DoubleCheck.provider(InvestRecordModule_ProvideInvestRecordViewFactory.create(DaggerInvestRecordComponent$Builder.access$200(daggerInvestRecordComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerInvestRecordComponent$Builder.access$100(daggerInvestRecordComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerInvestRecordComponent$Builder.access$100(daggerInvestRecordComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerInvestRecordComponent$Builder.access$100(daggerInvestRecordComponent$Builder));
        this.investRecordPresenterProvider = DoubleCheck.provider(InvestRecordPresenter_Factory.create(this.provideInvestRecordModelProvider, this.provideInvestRecordViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(InvestRecordActivity investRecordActivity) {
        injectInvestRecordActivity(investRecordActivity);
    }

    private InvestRecordActivity injectInvestRecordActivity(InvestRecordActivity investRecordActivity) {
        BaseActivity_MembersInjector.injectMPresenter(investRecordActivity, (IPresenter) this.investRecordPresenterProvider.get());
        return investRecordActivity;
    }
}
