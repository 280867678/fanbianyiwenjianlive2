package com.liulishuo.filedownloader.p250g;

import android.app.Notification;

/* renamed from: com.liulishuo.filedownloader.g.a */
/* loaded from: classes2.dex */
public class DownloadServiceNotConnectedHelper {

    /* renamed from: a */
    private static final String f25231a = ", but the download service isn't connected yet.";

    /* renamed from: b */
    private static final String f25232b = "\nYou can use FileDownloader#isServiceConnected() to check whether the service has been connected, \nbesides you can use following functions easier to control your code invoke after the service has been connected: \n1. FileDownloader#bindService(Runnable)\n2. FileDownloader#insureServiceBind()\n3. FileDownloader#insureServiceBindAsync()";

    /* renamed from: a */
    public static boolean m11363a(String str, String str2, boolean z) {
        m11362a("request start the task([%s], [%s], [%B]) in the download service", str, str2, Boolean.valueOf(z));
        return false;
    }

    /* renamed from: a */
    public static boolean m11366a(int i) {
        m11362a("request pause the task[%d] in the download service", Integer.valueOf(i));
        return false;
    }

    /* renamed from: a */
    public static boolean m11364a(String str, String str2) {
        m11362a("request check the task([%s], [%s]) is downloading in the download service", str, str2);
        return false;
    }

    /* renamed from: b */
    public static long m11359b(int i) {
        m11362a("request get the downloaded so far byte for the task[%d] in the download service", Integer.valueOf(i));
        return 0L;
    }

    /* renamed from: c */
    public static long m11357c(int i) {
        m11362a("request get the total byte for the task[%d] in the download service", Integer.valueOf(i));
        return 0L;
    }

    /* renamed from: d */
    public static byte m11356d(int i) {
        m11362a("request get the status for the task[%d] in the download service", Integer.valueOf(i));
        return (byte) 0;
    }

    /* renamed from: a */
    public static void m11367a() {
        m11362a("request pause all tasks in the download service", new Object[0]);
    }

    /* renamed from: b */
    public static boolean m11360b() {
        m11362a("request check the download service is idle", new Object[0]);
        return true;
    }

    /* renamed from: a */
    public static void m11365a(int i, Notification notification) {
        m11362a("request set the download service as the foreground service([%d],[%s]),", Integer.valueOf(i), notification);
    }

    /* renamed from: a */
    public static void m11361a(boolean z) {
        m11362a("request cancel the foreground status[%B] for the download service", Boolean.valueOf(z));
    }

    /* renamed from: e */
    public static boolean m11355e(int i) {
        m11362a("request set the max network thread count[%d] in the download service", Integer.valueOf(i));
        return false;
    }

    /* renamed from: f */
    public static boolean m11354f(int i) {
        m11362a("request clear the task[%d] data in the database", Integer.valueOf(i));
        return false;
    }

    /* renamed from: c */
    public static boolean m11358c() {
        m11362a("request clear all tasks data in the database", new Object[0]);
        return false;
    }

    /* renamed from: a */
    private static void m11362a(String str, Object... objArr) {
        FileDownloadLog.m11334d(DownloadServiceNotConnectedHelper.class, str + f25231a + f25232b, objArr);
    }
}
