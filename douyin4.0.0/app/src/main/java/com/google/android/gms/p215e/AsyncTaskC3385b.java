package com.google.android.gms.p215e;

import android.content.Context;
import android.os.AsyncTask;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.p215e.C3383a;

/* renamed from: com.google.android.gms.e.b */
/* loaded from: classes.dex */
final class AsyncTaskC3385b extends AsyncTask<Void, Void, Integer> {

    /* renamed from: a */
    private final /* synthetic */ Context f21884a;

    /* renamed from: b */
    private final /* synthetic */ C3383a.AbstractC3384a f21885b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AsyncTaskC3385b(Context context, C3383a.AbstractC3384a aVar) {
        this.f21884a = context;
        this.f21885b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final Integer doInBackground(Void... voidArr) {
        try {
            C3383a.m20866a(this.f21884a);
            return 0;
        } catch (GooglePlayServicesNotAvailableException e) {
            return Integer.valueOf(e.errorCode);
        } catch (GooglePlayServicesRepairableException e2) {
            return Integer.valueOf(e2.getConnectionStatusCode());
        }
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(Integer num) {
        C3135e eVar;
        Integer num2 = num;
        if (num2.intValue() == 0) {
            this.f21885b.m20862a();
            return;
        }
        eVar = C3383a.f21881b;
        this.f21885b.m20861a(num2.intValue(), eVar.mo21780a(this.f21884a, num2.intValue(), "pi"));
    }
}
