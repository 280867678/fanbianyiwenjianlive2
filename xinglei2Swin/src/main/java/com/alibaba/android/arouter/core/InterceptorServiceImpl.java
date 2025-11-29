package com.alibaba.android.arouter.core;

import android.content.Context;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.alibaba.android.arouter.utils.MapUtils;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@Route(path = "/arouter/service/interceptor")
public class InterceptorServiceImpl implements InterceptorService {
    private static boolean interceptorHasInit;
    private static final Object interceptorInitLock = new Object();

    public void doInterceptions(final Postcard postcard, final InterceptorCallback interceptorCallback) {
        List list = Warehouse.interceptors;
        if (list == null || list.size() <= 0) {
            interceptorCallback.onContinue(postcard);
        } else {
            checkInterceptorsInitStatus();
            if (interceptorHasInit) {
                LogisticsCenter.executor.execute(new Runnable() {
                    public void run() {
                        CountDownLatch cancelableCountDownLatch = new CancelableCountDownLatch(Warehouse.interceptors.size());
                        try {
                            InterceptorServiceImpl._excute(0, cancelableCountDownLatch, postcard);
                            cancelableCountDownLatch.await((long) postcard.getTimeout(), TimeUnit.SECONDS);
                            if (cancelableCountDownLatch.getCount() > 0) {
                                interceptorCallback.onInterrupt(new HandlerException("The interceptor processing timed out."));
                            } else if (postcard.getTag() != null) {
                                interceptorCallback.onInterrupt(new HandlerException(postcard.getTag().toString()));
                            } else {
                                interceptorCallback.onContinue(postcard);
                            }
                        } catch (Throwable e) {
                            interceptorCallback.onInterrupt(e);
                        }
                    }
                });
            } else {
                interceptorCallback.onInterrupt(new HandlerException("Interceptors initialization takes too much time."));
            }
        }
    }

    private static void _excute(final int i, final CancelableCountDownLatch cancelableCountDownLatch, final Postcard postcard) {
        if (i < Warehouse.interceptors.size()) {
            ((IInterceptor) Warehouse.interceptors.get(i)).process(postcard, new InterceptorCallback() {
                public void onContinue(Postcard postcard) {
                    cancelableCountDownLatch.countDown();
                    InterceptorServiceImpl._excute(i + 1, cancelableCountDownLatch, postcard);
                }

                public void onInterrupt(Throwable th) {
                    postcard.setTag(th == null ? new HandlerException("No message.") : th.getMessage());
                    cancelableCountDownLatch.cancel();
                }
            });
        }
    }

    public void init(final Context context) {
        LogisticsCenter.executor.execute(new Runnable() {
            public void run() {
                if (MapUtils.isNotEmpty(Warehouse.interceptorsIndex)) {
                    for (Entry value : Warehouse.interceptorsIndex.entrySet()) {
                        Class cls = (Class) value.getValue();
                        try {
                            IInterceptor iInterceptor = (IInterceptor) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                            iInterceptor.init(context);
                            Warehouse.interceptors.add(iInterceptor);
                        } catch (Exception e) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("ARouter::ARouter init interceptor error! name = [");
                            stringBuilder.append(cls.getName());
                            stringBuilder.append("], reason = [");
                            stringBuilder.append(e.getMessage());
                            stringBuilder.append("]");
                            throw new HandlerException(stringBuilder.toString());
                        }
                    }
                    InterceptorServiceImpl.interceptorHasInit = true;
                    ARouter.logger.info("ARouter::", "ARouter interceptors init over.");
                    synchronized (InterceptorServiceImpl.interceptorInitLock) {
                        InterceptorServiceImpl.interceptorInitLock.notifyAll();
                    }
                }
            }
        });
    }

    private static void checkInterceptorsInitStatus() {
        synchronized (interceptorInitLock) {
            while (!interceptorHasInit) {
                try {
                    interceptorInitLock.wait(10000);
                } catch (InterruptedException e) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("ARouter::Interceptor init cost too much time error! reason = [");
                    stringBuilder.append(e.getMessage());
                    stringBuilder.append("]");
                    throw new HandlerException(stringBuilder.toString());
                }
            }
        }
    }
}
