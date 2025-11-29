package com.airbnb.lottie.p052c;

import android.os.AsyncTask;
import android.util.JsonReader;
import com.airbnb.lottie.AbstractC2470b;
import com.airbnb.lottie.AbstractC2553j;
import com.airbnb.lottie.C2535f;
import java.io.IOException;

/* renamed from: com.airbnb.lottie.c.e */
/* loaded from: classes2.dex */
public final class AsyncTaskC2491e extends AsyncTask<JsonReader, Void, C2535f> implements AbstractC2470b {

    /* renamed from: a */
    private final AbstractC2553j f4765a;

    public AsyncTaskC2491e(AbstractC2553j jVar) {
        this.f4765a = jVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C2535f doInBackground(JsonReader... jsonReaderArr) {
        try {
            return C2535f.C2536a.m67471a(jsonReaderArr[0]);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(C2535f fVar) {
        this.f4765a.mo67390a(fVar);
    }

    @Override // com.airbnb.lottie.AbstractC2470b
    /* renamed from: a */
    public void mo67622a() {
        cancel(true);
    }
}
