package com.seven.movie.common.model2;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory;
import androidx.lifecycle.ViewModelProvider.Factory;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;

public class VMManager implements ViewModelStoreOwner {
    private static VMManager instance;
    private ViewModelStore mAppViewModelStore = new ViewModelStore();
    private Factory mFactory = AndroidViewModelFactory.getInstance(AppManager.getAppManager().getApp());

    private VMManager() {
    }

    public static VMManager getInstance() {
        if (instance == null) {
            instance = new VMManager();
        }
        return instance;
    }

    private Factory getAppFactory() {
        return this.mFactory;
    }

    public ViewModelProvider getAppViewModelProvider() {
        return new ViewModelProvider(this, getAppFactory());
    }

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
