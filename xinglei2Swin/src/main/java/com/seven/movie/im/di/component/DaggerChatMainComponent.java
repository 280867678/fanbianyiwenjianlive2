package com.seven.movie.im.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseActivity_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IPresenter;
import com.seven.movie.im.di.module.ChatMainModule_ProvideChatMainModelFactory;
import com.seven.movie.im.di.module.ChatMainModule_ProvideChatMainViewFactory;
import com.seven.movie.im.mvp.contract.ChatMainContract$Model;
import com.seven.movie.im.mvp.contract.ChatMainContract$View;
import com.seven.movie.im.mvp.model.ChatMainModel;
import com.seven.movie.im.mvp.model.ChatMainModel_Factory;
import com.seven.movie.im.mvp.presenter.ChatMainPresenter;
import com.seven.movie.im.mvp.presenter.ChatMainPresenter_Factory;
import com.seven.movie.im.mvp.ui.activity.ChatMainActivity;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerChatMainComponent implements ChatMainComponent {
    private com_jess_arms_di_component_AppComponent_appManager appManagerProvider;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private Provider<ChatMainModel> chatMainModelProvider;
    private Provider<ChatMainPresenter> chatMainPresenterProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private com_jess_arms_di_component_AppComponent_imageLoader imageLoaderProvider;
    private Provider<ChatMainContract$Model> provideChatMainModelProvider;
    private Provider<ChatMainContract$View> provideChatMainViewProvider;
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

    private DaggerChatMainComponent(DaggerChatMainComponent$Builder daggerChatMainComponent$Builder) {
        initialize(daggerChatMainComponent$Builder);
    }

    public static DaggerChatMainComponent$Builder builder() {
        return new DaggerChatMainComponent$Builder(null);
    }

    private void initialize(DaggerChatMainComponent$Builder daggerChatMainComponent$Builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(DaggerChatMainComponent$Builder.access$100(daggerChatMainComponent$Builder));
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(DaggerChatMainComponent$Builder.access$100(daggerChatMainComponent$Builder));
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(DaggerChatMainComponent$Builder.access$100(daggerChatMainComponent$Builder));
        this.chatMainModelProvider = DoubleCheck.provider(ChatMainModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.provideChatMainModelProvider = DoubleCheck.provider(ChatMainModule_ProvideChatMainModelFactory.create(DaggerChatMainComponent$Builder.access$200(daggerChatMainComponent$Builder), this.chatMainModelProvider));
        this.provideChatMainViewProvider = DoubleCheck.provider(ChatMainModule_ProvideChatMainViewFactory.create(DaggerChatMainComponent$Builder.access$200(daggerChatMainComponent$Builder)));
        this.rxErrorHandlerProvider = new com_jess_arms_di_component_AppComponent_rxErrorHandler(DaggerChatMainComponent$Builder.access$100(daggerChatMainComponent$Builder));
        this.imageLoaderProvider = new com_jess_arms_di_component_AppComponent_imageLoader(DaggerChatMainComponent$Builder.access$100(daggerChatMainComponent$Builder));
        this.appManagerProvider = new com_jess_arms_di_component_AppComponent_appManager(DaggerChatMainComponent$Builder.access$100(daggerChatMainComponent$Builder));
        this.chatMainPresenterProvider = DoubleCheck.provider(ChatMainPresenter_Factory.create(this.provideChatMainModelProvider, this.provideChatMainViewProvider, this.rxErrorHandlerProvider, this.applicationProvider, this.imageLoaderProvider, this.appManagerProvider, this.repositoryManagerProvider));
    }

    public void inject(ChatMainActivity chatMainActivity) {
        injectChatMainActivity(chatMainActivity);
    }

    private ChatMainActivity injectChatMainActivity(ChatMainActivity chatMainActivity) {
        BaseActivity_MembersInjector.injectMPresenter(chatMainActivity, (IPresenter) this.chatMainPresenterProvider.get());
        return chatMainActivity;
    }
}
