package c.c.a.a.f;

import android.content.Context;
import android.os.AsyncTask;
import c.c.a.a.f.a;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.e;

/* loaded from: classes.dex */
final class b extends AsyncTask<Void, Void, Integer> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Context f2728a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ a.AbstractC0095a f2729b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, a.AbstractC0095a aVar) {
        this.f2728a = context;
        this.f2729b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final Integer doInBackground(Void... voidArr) {
        try {
            a.a(this.f2728a);
            return 0;
        } catch (GooglePlayServicesNotAvailableException e) {
            return Integer.valueOf(e.errorCode);
        } catch (GooglePlayServicesRepairableException e2) {
            return Integer.valueOf(e2.getConnectionStatusCode());
        }
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(Integer num) {
        e eVar;
        Integer num2 = num;
        if (num2.intValue() == 0) {
            this.f2729b.a();
            return;
        }
        eVar = a.f2724a;
        this.f2729b.a(num2.intValue(), eVar.a(this.f2728a, num2.intValue(), "pi"));
    }
}
