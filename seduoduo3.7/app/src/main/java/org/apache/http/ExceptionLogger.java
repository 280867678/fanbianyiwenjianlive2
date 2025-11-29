package org.apache.http;

/* loaded from: classes3.dex */
public interface ExceptionLogger {

    /* renamed from: a */
    public static final ExceptionLogger f42557a = new ExceptionLogger() { // from class: org.apache.http.ExceptionLogger.1
        @Override // org.apache.http.ExceptionLogger
        /* renamed from: a */
        public void mo2116a(Exception exc) {
        }
    };

    /* renamed from: b */
    public static final ExceptionLogger f42558b = new ExceptionLogger() { // from class: org.apache.http.ExceptionLogger.2
        @Override // org.apache.http.ExceptionLogger
        /* renamed from: a */
        public void mo2116a(Exception exc) {
            exc.printStackTrace();
        }
    };

    /* renamed from: a */
    void mo2116a(Exception exc);
}
