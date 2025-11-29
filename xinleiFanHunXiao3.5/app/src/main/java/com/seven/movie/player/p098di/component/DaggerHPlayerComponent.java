package com.seven.movie.player.p098di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.model.HPlayerModel;
import com.seven.movie.player.mvp.model.HPlayerModel_Factory;
import com.seven.movie.player.mvp.p099ui.fragment.HPlayerFragment;
import com.seven.movie.player.p098di.component.HPlayerComponent;
import com.seven.movie.player.presenter.HPlayerNewPresenter;
import com.seven.movie.player.presenter.HPlayerNewPresenter_Factory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.player.di.component.DaggerHPlayerComponent */
/* loaded from: classes3.dex */
public final class DaggerHPlayerComponent implements HPlayerComponent {
    private AppComponent appComponent;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private Provider<HPlayerModel> hPlayerModelProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private HPlayerContract.View view;

    private DaggerHPlayerComponent(Builder builder) {
        initialize(builder);
    }

    public static HPlayerComponent.Builder builder() {
        return new Builder();
    }

    private HPlayerNewPresenter getHPlayerNewPresenter() {
        return injectHPlayerNewPresenter(HPlayerNewPresenter_Factory.newHPlayerNewPresenter(this.hPlayerModelProvider.get(), this.view));
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.hPlayerModelProvider = DoubleCheck.provider(HPlayerModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.view = builder.view;
        this.appComponent = builder.appComponent;
    }

    @Override // com.seven.movie.player.p098di.component.HPlayerComponent
    public void inject(HPlayerFragment hPlayerFragment) {
        injectHPlayerFragment(hPlayerFragment);
    }

    private HPlayerNewPresenter injectHPlayerNewPresenter(HPlayerNewPresenter hPlayerNewPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(hPlayerNewPresenter, (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMApplication(hPlayerNewPresenter, (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMImageLoader(hPlayerNewPresenter, (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMAppManager(hPlayerNewPresenter, (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(hPlayerNewPresenter, (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method"));
        return hPlayerNewPresenter;
    }

    private HPlayerFragment injectHPlayerFragment(HPlayerFragment hPlayerFragment) {
        BaseFragment_MembersInjector.injectMPresenter(hPlayerFragment, getHPlayerNewPresenter());
        return hPlayerFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.di.component.DaggerHPlayerComponent$Builder */
    /* loaded from: classes3.dex */
    public static final class Builder implements HPlayerComponent.Builder {
        private AppComponent appComponent;
        private HPlayerContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.player.p098di.component.HPlayerComponent.Builder
        public HPlayerComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerHPlayerComponent(this);
            } else {
                throw new IllegalStateException(HPlayerContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.player.p098di.component.HPlayerComponent.Builder
        public Builder view(HPlayerContract.View view) {
            this.view = (HPlayerContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.player.p098di.component.HPlayerComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.di.component.DaggerHPlayerComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes3.dex */
    public static class com_jess_arms_di_component_AppComponent_repositoryManager implements Provider<IRepositoryManager> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_repositoryManager(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public IRepositoryManager get() {
            return (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.di.component.DaggerHPlayerComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes3.dex */
    public static class com_jess_arms_di_component_AppComponent_gson implements Provider<Gson> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_gson(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Gson get() {
            return (Gson) Preconditions.checkNotNull(this.appComponent.gson(), "Cannot return null from a non-@Nullable component method");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.player.di.component.DaggerHPlayerComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes3.dex */
    public static class com_jess_arms_di_component_AppComponent_application implements Provider<Application> {
        private final AppComponent appComponent;

        com_jess_arms_di_component_AppComponent_application(AppComponent appComponent) {
            this.appComponent = appComponent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // javax.inject.Provider
        public Application get() {
            return (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method");
        }
    }
}
