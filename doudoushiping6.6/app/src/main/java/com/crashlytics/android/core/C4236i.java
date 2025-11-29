package com.crashlytics.android.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.ScrollView;
import android.widget.TextView;
import io.fabric.sdk.android.services.settings.C17712p;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.crashlytics.android.core.i */
/* loaded from: classes2.dex */
class C4236i {

    /* renamed from: a */
    private final C4241b f12381a;

    /* renamed from: b */
    private final AlertDialog.Builder f12382b;

    /* renamed from: com.crashlytics.android.core.i$a */
    /* loaded from: classes2.dex */
    interface AbstractC4240a {
        /* renamed from: a */
        void mo56331a(boolean z);
    }

    /* renamed from: a */
    private static int m56455a(float f, int i) {
        return (int) (f * i);
    }

    /* renamed from: com.crashlytics.android.core.i$b */
    /* loaded from: classes2.dex */
    private static class C4241b {

        /* renamed from: a */
        private boolean f12387a;

        /* renamed from: b */
        private final CountDownLatch f12388b;

        private C4241b() {
            this.f12387a = false;
            this.f12388b = new CountDownLatch(1);
        }

        /* renamed from: a */
        void m56449a(boolean z) {
            this.f12387a = z;
            this.f12388b.countDown();
        }

        /* renamed from: a */
        boolean m56450a() {
            return this.f12387a;
        }

        /* renamed from: b */
        void m56448b() {
            try {
                this.f12388b.await();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public static C4236i m56454a(Activity activity, C17712p pVar, final AbstractC4240a aVar) {
        final C4241b bVar = new C4241b();
        C4310y yVar = new C4310y(activity, pVar);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        ScrollView a = m56453a(activity, yVar.m56249b());
        builder.setView(a).setTitle(yVar.m56252a()).setCancelable(false).setNeutralButton(yVar.m56247c(), new DialogInterface.OnClickListener() { // from class: com.crashlytics.android.core.i.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                C4241b.this.m56449a(true);
                dialogInterface.dismiss();
            }
        });
        if (pVar.f56240d) {
            builder.setNegativeButton(yVar.m56245e(), new DialogInterface.OnClickListener() { // from class: com.crashlytics.android.core.i.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    C4241b.this.m56449a(false);
                    dialogInterface.dismiss();
                }
            });
        }
        if (pVar.f56242f) {
            builder.setPositiveButton(yVar.m56246d(), new DialogInterface.OnClickListener() { // from class: com.crashlytics.android.core.i.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractC4240a.this.mo56331a(true);
                    bVar.m56449a(true);
                    dialogInterface.dismiss();
                }
            });
        }
        return new C4236i(builder, bVar);
    }

    /* renamed from: a */
    private static ScrollView m56453a(Activity activity, String str) {
        float f = activity.getResources().getDisplayMetrics().density;
        int a = m56455a(f, 5);
        TextView textView = new TextView(activity);
        textView.setAutoLinkMask(15);
        textView.setText(str);
        textView.setTextAppearance(activity, 16973892);
        textView.setPadding(a, a, a, a);
        textView.setFocusable(false);
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setPadding(m56455a(f, 14), m56455a(f, 2), m56455a(f, 10), m56455a(f, 12));
        scrollView.addView(textView);
        return scrollView;
    }

    private C4236i(AlertDialog.Builder builder, C4241b bVar) {
        this.f12381a = bVar;
        this.f12382b = builder;
    }

    /* renamed from: a */
    public void m56456a() {
        this.f12382b.show();
    }

    /* renamed from: b */
    public void m56452b() {
        this.f12381a.m56448b();
    }

    /* renamed from: c */
    public boolean m56451c() {
        return this.f12381a.m56450a();
    }
}
