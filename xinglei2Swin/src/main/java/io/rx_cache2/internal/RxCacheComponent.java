package io.rx_cache2.internal;

import dagger.Component;
import javax.inject.Singleton;

@Singleton
@Component(modules = {RxCacheModule.class})
public interface RxCacheComponent {
    ProcessorProviders providers();
}
