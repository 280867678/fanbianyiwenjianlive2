package com.seven.movie.user.p112di.component;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.base.BaseFragment_MembersInjector;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePresenter_MembersInjector;
import com.seven.movie.user.mvp.contract.MyNewContract;
import com.seven.movie.user.mvp.model.MyNewModel;
import com.seven.movie.user.mvp.model.MyNewModel_Factory;
import com.seven.movie.user.mvp.p113ui.fragment.MyNewFragment;
import com.seven.movie.user.mvp.presenter.MyRebuildNewPresenter;
import com.seven.movie.user.mvp.presenter.MyRebuildNewPresenter_Factory;
import com.seven.movie.user.p112di.component.MyNewComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

/* renamed from: com.seven.movie.user.di.component.DaggerMyNewComponent */
/* loaded from: classes6.dex */
public final class DaggerMyNewComponent implements MyNewComponent {
    private AppComponent appComponent;
    private com_jess_arms_di_component_AppComponent_application applicationProvider;
    private com_jess_arms_di_component_AppComponent_gson gsonProvider;
    private Provider<MyNewModel> myNewModelProvider;
    private com_jess_arms_di_component_AppComponent_repositoryManager repositoryManagerProvider;
    private MyNewContract.View view;

    private DaggerMyNewComponent(Builder builder) {
        initialize(builder);
    }

    public static MyNewComponent.Builder builder() {
        return new Builder();
    }

    private MyRebuildNewPresenter getMyRebuildNewPresenter() {
        return injectMyRebuildNewPresenter(MyRebuildNewPresenter_Factory.newMyRebuildNewPresenter(this.myNewModelProvider.get(), this.view));
    }

    private void initialize(Builder builder) {
        this.repositoryManagerProvider = new com_jess_arms_di_component_AppComponent_repositoryManager(builder.appComponent);
        this.gsonProvider = new com_jess_arms_di_component_AppComponent_gson(builder.appComponent);
        this.applicationProvider = new com_jess_arms_di_component_AppComponent_application(builder.appComponent);
        this.myNewModelProvider = DoubleCheck.provider(MyNewModel_Factory.create(this.repositoryManagerProvider, this.gsonProvider, this.applicationProvider));
        this.view = builder.view;
        this.appComponent = builder.appComponent;
    }

    @Override // com.seven.movie.user.p112di.component.MyNewComponent
    public void inject(MyNewFragment myNewFragment) {
        injectMyNewFragment(myNewFragment);
    }

    private MyRebuildNewPresenter injectMyRebuildNewPresenter(MyRebuildNewPresenter myRebuildNewPresenter) {
        HLWBasePresenter_MembersInjector.injectMErrorHandler(myRebuildNewPresenter, (RxErrorHandler) Preconditions.checkNotNull(this.appComponent.rxErrorHandler(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMApplication(myRebuildNewPresenter, (Application) Preconditions.checkNotNull(this.appComponent.application(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMImageLoader(myRebuildNewPresenter, (ImageLoader) Preconditions.checkNotNull(this.appComponent.imageLoader(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMAppManager(myRebuildNewPresenter, (AppManager) Preconditions.checkNotNull(this.appComponent.appManager(), "Cannot return null from a non-@Nullable component method"));
        HLWBasePresenter_MembersInjector.injectMRepositoryManager(myRebuildNewPresenter, (IRepositoryManager) Preconditions.checkNotNull(this.appComponent.repositoryManager(), "Cannot return null from a non-@Nullable component method"));
        return myRebuildNewPresenter;
    }

    private MyNewFragment injectMyNewFragment(MyNewFragment myNewFragment) {
        BaseFragment_MembersInjector.injectMPresenter(myNewFragment, getMyRebuildNewPresenter());
        return myNewFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerMyNewComponent$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder implements MyNewComponent.Builder {
        private AppComponent appComponent;
        private MyNewContract.View view;

        private Builder() {
        }

        @Override // com.seven.movie.user.p112di.component.MyNewComponent.Builder
        public MyNewComponent build() {
            if (this.appComponent == null) {
                throw new IllegalStateException(AppComponent.class.getCanonicalName() + " must be set");
            } else if (this.view != null) {
                return new DaggerMyNewComponent(this);
            } else {
                throw new IllegalStateException(MyNewContract.View.class.getCanonicalName() + " must be set");
            }
        }

        @Override // com.seven.movie.user.p112di.component.MyNewComponent.Builder
        public Builder view(MyNewContract.View view) {
            this.view = (MyNewContract.View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // com.seven.movie.user.p112di.component.MyNewComponent.Builder
        public Builder appComponent(AppComponent appComponent) {
            this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.seven.movie.user.di.component.DaggerMyNewComponent$com_jess_arms_di_component_AppComponent_repositoryManager */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerMyNewComponent$com_jess_arms_di_component_AppComponent_gson */
    /* loaded from: classes6.dex */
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
    /* renamed from: com.seven.movie.user.di.component.DaggerMyNewComponent$com_jess_arms_di_component_AppComponent_application */
    /* loaded from: classes6.dex */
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
