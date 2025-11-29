package com.seven.movie.common.model2;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;

/* loaded from: classes10.dex */
public class VMManager implements ViewModelStoreOwner {
    private static VMManager instance;
    private ViewModelStore mAppViewModelStore = new ViewModelStore();
    private ViewModelProvider.Factory mFactory = ViewModelProvider.AndroidViewModelFactory.getInstance(AppManager.getAppManager().getApp());

    private VMManager() {
    }

    public static VMManager getInstance() {
        if (instance == null) {
            instance = new VMManager();
        }
        return instance;
    }

    private ViewModelProvider.Factory getAppFactory() {
        return this.mFactory;
    }

    public ViewModelProvider getAppViewModelProvider() {
        return new ViewModelProvider(this, getAppFactory());
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    @NonNull
    public ViewModelStore getViewModelStore() {
        return this.mAppViewModelStore;
    }

    public SessionUser getUser() {
        return ((UserViewModel) getAppViewModelProvider().get(UserViewModel.class)).getUser();
    }

    public UserViewModel getUserViewModel() {
        return (UserViewModel) getAppViewModelProvider().get(UserViewModel.class);
    }

    public SessionSysConfig getSysConfig() {
        return ((SysConfigViewModel) getAppViewModelProvider().get(SysConfigViewModel.class)).getSysConfig();
    }

    public SysConfigViewModel getSysConfigViewModel() {
        return (SysConfigViewModel) getAppViewModelProvider().get(SysConfigViewModel.class);
    }

    public SessionBrand getBrand() {
        return ((BrandViewModel) getAppViewModelProvider().get(BrandViewModel.class)).getBrand();
    }

    public BrandViewModel getBrandViewModel() {
        return (BrandViewModel) getAppViewModelProvider().get(BrandViewModel.class);
    }
}
