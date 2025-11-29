package com.kwad.sdk.crash.report;

import com.kwad.sdk.crash.model.message.ExceptionMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public abstract class c implements e {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<a> f3580a = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private ExceptionMessage f3581a;

        /* renamed from: b  reason: collision with root package name */
        private int f3582b;

        a(ExceptionMessage exceptionMessage, int i) {
            this.f3581a = exceptionMessage;
            this.f3582b = i;
        }
    }

    private void b() {
        if (!this.f3580a.isEmpty()) {
            try {
                Iterator<a> it = this.f3580a.iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    b(next.f3581a, next.f3582b, null);
                    it.remove();
                }
            } catch (Throwable th) {
                com.kwad.sdk.core.d.b.b(th);
            }
        }
    }

    private static void b(ExceptionMessage exceptionMessage, int i, CountDownLatch countDownLatch) {
        if (exceptionMessage == null) {
            return;
        }
        if (i == 3) {
            com.kwad.sdk.crash.report.a.a(exceptionMessage);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(com.kwad.sdk.crash.report.request.c.a(exceptionMessage));
        new com.kwad.sdk.crash.report.request.b().a(arrayList, countDownLatch);
    }

    public final void a(ExceptionMessage exceptionMessage, int i, CountDownLatch countDownLatch) {
        try {
            b();
            b(exceptionMessage, i, countDownLatch);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.b(th);
            this.f3580a.add(new a(exceptionMessage, i));
            if (countDownLatch == null) {
                return;
            }
            countDownLatch.countDown();
        }
    }
}
