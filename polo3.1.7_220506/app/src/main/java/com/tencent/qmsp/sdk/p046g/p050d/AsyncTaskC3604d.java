package com.tencent.qmsp.sdk.p046g.p050d;

import android.os.AsyncTask;

/* renamed from: com.tencent.qmsp.sdk.g.d.d */
/* loaded from: classes2.dex */
public class AsyncTaskC3604d extends AsyncTask<Void, Void, Boolean> {

    /* renamed from: a */
    public AbstractC3598a f10679a;

    /* renamed from: b */
    public AbstractC3603c f10680b;

    public AsyncTaskC3604d(AbstractC3598a aVar, AbstractC3603c cVar) {
        this.f10679a = aVar;
        this.f10680b = cVar;
    }

    /* renamed from: a */
    public Boolean doInBackground(Void... voidArr) {
        boolean c;
        AbstractC3603c cVar;
        int i = 0;
        if (this.f10679a == null) {
            return false;
        }
        while (true) {
            try {
                c = this.f10679a.mo12066c();
            } catch (InterruptedException unused) {
            }
            if (c) {
                break;
            }
            Thread.sleep(10L);
            i++;
            if (i >= 30) {
                break;
            }
        }
        if (c && (cVar = this.f10680b) != null) {
            cVar.mo12052a(true);
        }
        return Boolean.valueOf(c);
    }

    /* renamed from: a */
    public void onPostExecute(Boolean bool) {
        super.onPostExecute(bool);
    }
}
