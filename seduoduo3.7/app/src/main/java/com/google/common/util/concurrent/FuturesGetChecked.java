package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.collect.Ordering;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class FuturesGetChecked {

    /* renamed from: a */
    public static final Ordering<Constructor<?>> f26569a = Ordering.m17845b().m17848a(new Function<Constructor<?>, Boolean>() { // from class: com.google.common.util.concurrent.FuturesGetChecked.1
        /* renamed from: a */
        public Boolean apply(Constructor<?> constructor) {
            return Boolean.valueOf(Arrays.asList(constructor.getParameterTypes()).contains(String.class));
        }
    }).mo17753f();

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes2.dex */
    public interface GetCheckedTypeValidator {
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class GetCheckedTypeValidatorHolder {

        /* renamed from: a */
        public static final String f26570a = GetCheckedTypeValidatorHolder.class.getName() + "$ClassValueValidator";

        /* renamed from: b */
        public static final GetCheckedTypeValidator f26571b = m16797a();

        /* loaded from: classes2.dex */
        enum ClassValueValidator implements GetCheckedTypeValidator {
            INSTANCE;
            

            /* renamed from: b */
            public static final ClassValue<Boolean> f26573b = new ClassValue<Boolean>() { // from class: com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidatorHolder.ClassValueValidator.1
            };
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public enum WeakSetValidator implements GetCheckedTypeValidator {
            INSTANCE;
            

            /* renamed from: b */
            public static final Set<WeakReference<Class<? extends Exception>>> f26576b = new CopyOnWriteArraySet();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static GetCheckedTypeValidator m16797a() {
            try {
                return (GetCheckedTypeValidator) Class.forName(f26570a).getEnumConstants()[0];
            } catch (Throwable unused) {
                return FuturesGetChecked.m16799a();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public static GetCheckedTypeValidator m16799a() {
        return GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
    }
}
