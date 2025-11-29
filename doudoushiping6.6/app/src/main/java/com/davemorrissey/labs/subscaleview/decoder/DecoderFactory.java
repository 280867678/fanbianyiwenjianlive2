package com.davemorrissey.labs.subscaleview.decoder;

import android.support.annotation.AbstractC0208af;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public interface DecoderFactory<T> {
    @AbstractC0208af
    T make() throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException;
}
