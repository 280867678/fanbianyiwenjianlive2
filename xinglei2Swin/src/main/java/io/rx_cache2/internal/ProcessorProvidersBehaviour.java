package io.rx_cache2.internal;

import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.rx_cache2.ConfigProvider;
import io.rx_cache2.EvictDynamicKey;
import io.rx_cache2.EvictDynamicKeyGroup;
import io.rx_cache2.Reply;
import io.rx_cache2.RxCacheException;
import io.rx_cache2.Source;
import io.rx_cache2.internal.cache.EvictExpiredRecordsPersistence;
import io.rx_cache2.internal.cache.GetDeepCopy;
import io.rx_cache2.internal.cache.TwoLayersCache;
import io.rx_cache2.internal.migration.DoMigrations;
import java.util.concurrent.Callable;
import javax.inject.Inject;

public final class ProcessorProvidersBehaviour implements ProcessorProviders {
    private final GetDeepCopy getDeepCopy;
    private volatile Boolean hasProcessesEnded = Boolean.valueOf(false);
    private final Observable<Integer> oProcesses;
    private final TwoLayersCache twoLayersCache;
    private final Boolean useExpiredDataIfLoaderNotAvailable;

    @Inject
    public ProcessorProvidersBehaviour(TwoLayersCache twoLayersCache, Boolean bool, EvictExpiredRecordsPersistence evictExpiredRecordsPersistence, GetDeepCopy getDeepCopy, DoMigrations doMigrations) {
        this.twoLayersCache = twoLayersCache;
        this.useExpiredDataIfLoaderNotAvailable = bool;
        this.getDeepCopy = getDeepCopy;
        this.oProcesses = startProcesses(doMigrations, evictExpiredRecordsPersistence);
    }

    private Observable<Integer> startProcesses(DoMigrations doMigrations, final EvictExpiredRecordsPersistence evictExpiredRecordsPersistence) {
        doMigrations = doMigrations.react().flatMap(new Function<Integer, ObservableSource<Integer>>() {
            public ObservableSource<Integer> apply(Integer num) throws Exception {
                return evictExpiredRecordsPersistence.startEvictingExpiredRecords();
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).share();
        doMigrations.subscribe(new Consumer<Integer>() {
            public void accept(Integer num) throws Exception {
                ProcessorProvidersBehaviour.this.hasProcessesEnded = Boolean.valueOf(true);
            }
        });
        return doMigrations;
    }

    public <T> Observable<T> process(final ConfigProvider configProvider) {
        return Observable.defer(new Callable<ObservableSource<? extends T>>() {
            public ObservableSource<? extends T> call() throws Exception {
                if (ProcessorProvidersBehaviour.this.hasProcessesEnded.booleanValue()) {
                    return ProcessorProvidersBehaviour.this.getData(configProvider);
                }
                return ProcessorProvidersBehaviour.this.oProcesses.flatMap(new Function<Integer, ObservableSource<? extends T>>() {
                    public ObservableSource<? extends T> apply(Integer num) throws Exception {
                        num = AnonymousClass3.this;
                        return ProcessorProvidersBehaviour.this.getData(configProvider);
                    }
                });
            }
        });
    }

    <T> Observable<T> getData(final ConfigProvider configProvider) {
        Observable dataFromLoader;
        Record retrieve = this.twoLayersCache.retrieve(configProvider.getProviderKey(), configProvider.getDynamicKey(), configProvider.getDynamicKeyGroup(), this.useExpiredDataIfLoaderNotAvailable.booleanValue(), configProvider.getLifeTimeMillis(), configProvider.isEncrypted());
        if (retrieve == null || configProvider.evictProvider().evict()) {
            dataFromLoader = getDataFromLoader(configProvider, retrieve);
        } else {
            dataFromLoader = Observable.just(new Reply(retrieve.getData(), retrieve.getSource(), configProvider.isEncrypted()));
        }
        return dataFromLoader.map(new Function<Reply, Object>() {
            public Object apply(Reply reply) throws Exception {
                return ProcessorProvidersBehaviour.this.getReturnType(configProvider, reply);
            }
        });
    }

    private Observable<Reply> getDataFromLoader(final ConfigProvider configProvider, final Record record) {
        return configProvider.getLoaderObservable().map(new Function<Object, Reply>() {
            public Reply apply(Object obj) throws Exception {
                Boolean useExpiredDataIfNotLoaderAvailable;
                if (configProvider.useExpiredDataIfNotLoaderAvailable() != null) {
                    useExpiredDataIfNotLoaderAvailable = configProvider.useExpiredDataIfNotLoaderAvailable();
                } else {
                    useExpiredDataIfNotLoaderAvailable = ProcessorProvidersBehaviour.this.useExpiredDataIfLoaderNotAvailable;
                }
                boolean booleanValue = useExpiredDataIfNotLoaderAvailable.booleanValue();
                if (obj == null && booleanValue) {
                    Record record = record;
                    if (record != null) {
                        return new Reply(record.getData(), record.getSource(), configProvider.isEncrypted());
                    }
                }
                ProcessorProvidersBehaviour.this.clearKeyIfNeeded(configProvider);
                if (obj != null) {
                    ProcessorProvidersBehaviour.this.twoLayersCache.save(configProvider.getProviderKey(), configProvider.getDynamicKey(), configProvider.getDynamicKeyGroup(), obj, configProvider.getLifeTimeMillis(), configProvider.isExpirable(), configProvider.isEncrypted());
                    return new Reply(obj, Source.CLOUD, configProvider.isEncrypted());
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The Loader provided did not return any data and there is not data to load from the Cache ");
                stringBuilder.append(configProvider.getProviderKey());
                throw new RxCacheException(stringBuilder.toString());
            }
        }).onErrorReturn(new Function<Object, Object>() {
            public Object apply(Object obj) throws Exception {
                Boolean useExpiredDataIfNotLoaderAvailable;
                ProcessorProvidersBehaviour.this.clearKeyIfNeeded(configProvider);
                if (configProvider.useExpiredDataIfNotLoaderAvailable() != null) {
                    useExpiredDataIfNotLoaderAvailable = configProvider.useExpiredDataIfNotLoaderAvailable();
                } else {
                    useExpiredDataIfNotLoaderAvailable = ProcessorProvidersBehaviour.this.useExpiredDataIfLoaderNotAvailable;
                }
                if (useExpiredDataIfNotLoaderAvailable.booleanValue()) {
                    Record record = record;
                    if (record != null) {
                        return new Reply(record.getData(), record.getSource(), configProvider.isEncrypted());
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The Loader provided did not return any data and there is not data to load from the Cache ");
                stringBuilder.append(configProvider.getProviderKey());
                throw new RxCacheException(stringBuilder.toString(), (Throwable) obj);
            }
        });
    }

    private void clearKeyIfNeeded(ConfigProvider configProvider) {
        if (configProvider.evictProvider().evict()) {
            if (configProvider.evictProvider() instanceof EvictDynamicKeyGroup) {
                this.twoLayersCache.evictDynamicKeyGroup(configProvider.getProviderKey(), configProvider.getDynamicKey().toString(), configProvider.getDynamicKeyGroup().toString());
            } else if (configProvider.evictProvider() instanceof EvictDynamicKey) {
                this.twoLayersCache.evictDynamicKey(configProvider.getProviderKey(), configProvider.getDynamicKey().toString());
            } else {
                this.twoLayersCache.evictProviderKey(configProvider.getProviderKey());
            }
        }
    }

    private Object getReturnType(ConfigProvider configProvider, Reply reply) {
        Object deepCopy = this.getDeepCopy.deepCopy(reply.getData());
        return configProvider.requiredDetailedResponse() ? new Reply(deepCopy, reply.getSource(), configProvider.isEncrypted()) : deepCopy;
    }

    public Observable<Void> evictAll() {
        return Observable.defer(new Callable<ObservableSource<Void>>() {
            public ObservableSource<Void> call() throws Exception {
                ProcessorProvidersBehaviour.this.twoLayersCache.evictAll();
                return Completable.complete().toObservable();
            }
        });
    }
}
