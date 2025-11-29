package com.google.stat.utils;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes7.dex */
public class CloseUtils {
    public static void close(Closeable... closeableArr) {
        if (closeableArr != null) {
            for (Closeable closeable : closeableArr) {
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }
}
