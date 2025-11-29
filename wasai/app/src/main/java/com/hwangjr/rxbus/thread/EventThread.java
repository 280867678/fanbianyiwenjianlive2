package com.hwangjr.rxbus.thread;

import p471rx.Scheduler;
import p471rx.android.schedulers.AndroidSchedulers;
import p471rx.android.schedulers.HandlerScheduler;
import p471rx.schedulers.Schedulers;

/* loaded from: classes.dex */
public enum EventThread {
    MAIN_THREAD,
    NEW_THREAD,
    IO,
    COMPUTATION,
    TRAMPOLINE,
    IMMEDIATE,
    EXECUTOR,
    HANDLER;

    public static Scheduler getScheduler(EventThread eventThread) {
        switch (eventThread) {
            case MAIN_THREAD:
                return AndroidSchedulers.mainThread();
            case NEW_THREAD:
                return Schedulers.newThread();
            case IO:
                return Schedulers.m44io();
            case COMPUTATION:
                return Schedulers.computation();
            case TRAMPOLINE:
                return Schedulers.trampoline();
            case IMMEDIATE:
                return Schedulers.immediate();
            case EXECUTOR:
                return Schedulers.from(ThreadHandler.DEFAULT.getExecutor());
            case HANDLER:
                return HandlerScheduler.from(ThreadHandler.DEFAULT.getHandler());
            default:
                return AndroidSchedulers.mainThread();
        }
    }
}
