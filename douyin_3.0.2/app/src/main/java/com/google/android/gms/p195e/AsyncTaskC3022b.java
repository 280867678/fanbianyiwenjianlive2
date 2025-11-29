package com.google.android.gms.p195e;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.p195e.C3020a;

/* renamed from: com.google.android.gms.e.b */
/* loaded from: classes.dex */
final class AsyncTaskC3022b extends AsyncTask<Void, Void, Integer> {

    /* renamed from: a */
    private final /* synthetic */ Context f19858a;

    /* renamed from: b */
    private final /* synthetic */ C3020a.AbstractC3021a f19859b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3022b(Context context, C3020a.AbstractC3021a aVar) {
        this.f19858a = context;
        this.f19859b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final Integer doInBackground(Void... voidArr) {
        try {
            C3020a.m18281a(this.f19858a);
            return 0;
        } catch (GooglePlayServicesNotAvailableException e) {
            return Integer.valueOf(e.errorCode);
        } catch (GooglePlayServicesRepairableException e2) {
            return Integer.valueOf(e2.getConnectionStatusCode());
        }
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(Integer num) {
        C2772e eVar;
        Integer num2 = num;
        if (num2.intValue() == 0) {
            this.f19859b.m18277a();
            return;
        }
        eVar = C3020a.f19855b;
        this.f19859b.m18276a(num2.intValue(), eVar.mo19195a(this.f19858a, num2.intValue(), "pi"));
    }
}
