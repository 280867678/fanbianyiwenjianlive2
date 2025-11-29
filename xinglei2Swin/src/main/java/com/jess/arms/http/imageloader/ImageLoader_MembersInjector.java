package com.jess.arms.http.imageloader;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class ImageLoader_MembersInjector implements MembersInjector<ImageLoader> {
    private final Provider<BaseImageLoaderStrategy> mStrategyProvider;

    public ImageLoader_MembersInjector(Provider<BaseImageLoaderStrategy> provider) {
        this.mStrategyProvider = provider;
    }

    public static MembersInjector<ImageLoader> create(Provider<BaseImageLoaderStrategy> provider) {
        return new ImageLoader_MembersInjector(provider);
    }

    public void injectMembers(ImageLoader imageLoader) {
        injectMStrategy(imageLoader, (BaseImageLoaderStrategy) this.mStrategyProvider.get());
    }

    public static void injectMStrategy(ImageLoader imageLoader, BaseImageLoaderStrategy baseImageLoaderStrategy) {
        imageLoader.mStrategy = baseImageLoaderStrategy;
    }
}
