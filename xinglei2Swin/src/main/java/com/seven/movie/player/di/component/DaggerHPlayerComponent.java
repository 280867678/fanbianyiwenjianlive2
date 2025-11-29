package com.seven.movie.player.di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import com.seven.movie.player.mvp.contract.HPlayerContract.Model;
import com.seven.movie.player.mvp.model.HPlayerModel;
import com.seven.movie.player.mvp.model.HPlayerModel_Factory;
import com.seven.movie.player.mvp.ui.fragment.HPlayerFragment;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import com.seven.movie.player.presenter.HPlayerNewPresenter_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

public final class DaggerHPlayerComponent implements HPlayerComponent {
    private AppComponent appComponent;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private Provider<HPlayerModel> hPlayerModelProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private HPlayerContract$View view;

    private static final class Builder implements com.seven.movie.player.di.component.HPlayerComponent.Builder {
        private AppComponent appComponent;
        private HPlayerContract$View view;

        private Builder() {
        }

        public HPlayerComponent build() {
            String str = " must be set";
            StringBuilder stringBuilder;
            if (this.appComponent == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(AppComponent.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            } else if (this.view != null) {
                return new DaggerHPlayerComponent();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(HPlayerContract$View.class.getCanonicalName());
                stringBuilder.append(str);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }

        public Builder view(HPlayerContract$View hPlayerContract$View) {
            this.view = (HPlayerContract$View) Preconditions.checkNotNull(hPlayerContract$View);
            return this;
        }

        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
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

    private static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    private DaggerHPlayerComponent(Builder builder) {
        initialize(builder);
    }

    public static com.seven.movie.player.di.component.HPlayerComponent.Builder builder() {
        return new Builder();
    }

    private HPlayerNewPresenter getHPlayerNewPresenter() {
        return injectHPlayerNewPresenter(HPlayerNewPresenter_Factory.newHPlayerNewPresenter((Model) this.hPlayerModelProvider.get(), this.view));
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.hPlayerModelProvider = DoubleCheck.provider(HPlayerModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.view = builder.view;
        this.appComponent = builder.appComponent;
    }

    public void inject(HPlayerFragment hPlayerFragment) {
        injectHPlayerFragment(hPlayerFragment);
    }

    private HPlayerNewPresenter injectHPlayerNewPresenter(HPlayerNewPresenter hPlayerNewPresenter) {
        String str = "Cannot return null from a non-@Nullable component method";
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hPlayerNewPresenter, (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), str));
        HLWBasePresenter_MembersInjector.injectMApplication(hPlayerNewPresenter, (Application) Preconditions.checkNotNull(this.appComponent.application(), str));
        HLWBasePresenter_MembersInjector.injectMImageLoader(hPlayerNewPresenter, (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), str));
        HLWBasePresenter_MembersInjector.injectMAppManager(hPlayerNewPresenter, (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), str));
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hPlayerNewPresenter, (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), str));
        return hPlayerNewPresenter;
    }

    private HPlayerFragment injectHPlayerFragment(HPlayerFragment hPlayerFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hPlayerFragment, getHPlayerNewPresenter());
        return hPlayerFragment;
    }
}
