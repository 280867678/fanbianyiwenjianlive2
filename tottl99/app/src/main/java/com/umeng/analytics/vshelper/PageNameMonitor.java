package com.umeng.analytics.vshelper;

/* loaded from: classes.dex */
public class PageNameMonitor implements AbstractC6589a {
    private static String currentActivity;
    private static String currentCustomPage;
    private static Object lock = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.vshelper.PageNameMonitor$a */
    /* loaded from: classes.dex */
    public static class C6588a {

        /* renamed from: a */
        private static final PageNameMonitor f24714a = new PageNameMonitor();

        private C6588a() {
        }
    }

    private PageNameMonitor() {
    }

    public static PageNameMonitor getInstance() {
        return C6588a.f24714a;
    }

    @Override // com.umeng.analytics.vshelper.AbstractC6589a
    public void activityPause(String str) {
        synchronized (lock) {
            currentActivity = null;
        }
    }

    @Override // com.umeng.analytics.vshelper.AbstractC6589a
    public void activityResume(String str) {
        synchronized (lock) {
            currentActivity = str;
        }
    }

    @Override // com.umeng.analytics.vshelper.AbstractC6589a
    public void customPageBegin(String str) {
        synchronized (lock) {
            currentCustomPage = str;
        }
    }

    @Override // com.umeng.analytics.vshelper.AbstractC6589a
    public void customPageEnd(String str) {
        synchronized (lock) {
            currentCustomPage = null;
        }
    }

    public String getCurrenPageName() {
        synchronized (lock) {
            String str = currentCustomPage;
            if (str != null) {
                return str;
            }
            String str2 = currentActivity;
            if (str2 == null) {
                return null;
            }
            return str2;
        }
    }
}
