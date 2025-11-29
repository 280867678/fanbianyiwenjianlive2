package com.tencent.qmsp.sdk.g.d;

import android.os.AsyncTask;

/* loaded from: classes2.dex */
public class d extends AsyncTask<Void, Void, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public a f6662a;

    /* renamed from: b  reason: collision with root package name */
    public c f6663b;

    public d(a aVar, c cVar) {
        this.f6662a = aVar;
        this.f6663b = cVar;
    }

    /* renamed from: a */
    public Boolean doInBackground(Void... voidArr) {
        boolean c2;
        c cVar;
        int i2 = 0;
        if (this.f6662a == null) {
            return false;
        }
        while (true) {
            try {
                c2 = this.f6662a.c();
            } catch (InterruptedException unused) {
            }
            if (c2) {
                break;
            }
            Thread.sleep(10L);
            i2++;
            if (i2 >= 30) {
                break;
            }
        }
        if (c2 && (cVar = this.f6663b) != null) {
            cVar.a(true);
        }
        return Boolean.valueOf(c2);
    }

    /* renamed from: a */
    public void onPostExecute(Boolean bool) {
        super.onPostExecute(bool);
    }
}
