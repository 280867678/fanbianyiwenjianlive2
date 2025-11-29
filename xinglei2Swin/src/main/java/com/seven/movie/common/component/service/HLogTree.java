package com.seven.movie.common.component.service;

import org.jetbrains.annotations.NotNull;
import timber.log.Timber.DebugTree;

public class HLogTree extends DebugTree {
    protected void log(int i, String str, @NotNull String str2, Throwable th) {
        super.log(i, str, str2, th);
    }
}
