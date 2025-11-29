package com.mixpanel.android.mpmetrics;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.AsyncTask;
import com.mixpanel.android.util.C8428a;
import com.mixpanel.android.util.C8438i;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.mpmetrics.c */
/* loaded from: classes4.dex */
public class C8353c {

    /* renamed from: a */
    private static final int f26943a = Color.argb((int) Opcodes.USHR_INT_2ADDR, 28, 28, 28);

    /* renamed from: b */
    private static final String f26944b = "MixpanelAPI.BackgroundCapture";

    /* renamed from: com.mixpanel.android.mpmetrics.c$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8356b {
        /* renamed from: a */
        void m42832a(Bitmap bitmap, int i);
    }

    C8353c() {
    }

    /* renamed from: a */
    public static void m42835a(final Activity activity, final AbstractC8356b bVar) {
        activity.runOnUiThread(new Runnable() { // from class: com.mixpanel.android.mpmetrics.c.1
            @Override // java.lang.Runnable
            public void run() {
                new AsyncTaskC8355a(activity, bVar).execute(new Void[0]);
            }
        });
    }

    /* renamed from: com.mixpanel.android.mpmetrics.c$a */
    /* loaded from: classes4.dex */
    private static class AsyncTaskC8355a extends AsyncTask<Void, Void, Void> {

        /* renamed from: a */
        private final AbstractC8356b f26947a;

        /* renamed from: b */
        private final Activity f26948b;

        /* renamed from: c */
        private Bitmap f26949c;

        /* renamed from: d */
        private int f26950d = -16777216;

        public AsyncTaskC8355a(Activity activity, AbstractC8356b bVar) {
            this.f26948b = activity;
            this.f26947a = bVar;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            this.f26949c = C8428a.m42411a(this.f26948b, 2, 2, true);
            this.f26950d = C8428a.m42410a(this.f26949c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            Bitmap bitmap = this.f26949c;
            if (bitmap != null) {
                try {
                    C8438i.m42380a(bitmap, 20);
                    new Canvas(this.f26949c).drawColor(C8353c.f26943a, PorterDuff.Mode.SRC_ATOP);
                } catch (ArrayIndexOutOfBoundsException unused) {
                    this.f26949c = null;
                } catch (OutOfMemoryError unused2) {
                    this.f26949c = null;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Void r3) {
            this.f26947a.m42832a(this.f26949c, this.f26950d);
        }
    }
}
