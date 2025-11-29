package com.huawei.p290a.p291a.p292a.p297b.p298a;

import android.content.Context;
import android.os.AsyncTask;
import com.huawei.p290a.p291a.p292a.p297b.C3173d;
import java.io.InputStream;

/* renamed from: com.huawei.a.a.a.b.a.d */
/* loaded from: classes.dex */
public class AsyncTaskC3166d extends AsyncTask<Context, Integer, InputStream> {

    /* renamed from: a */
    private static final String f15211a = "d";

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public InputStream doInBackground(Context... contextArr) {
        InputStream inputStream;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            inputStream = C3163a.m9528a(contextArr[0]);
        } catch (Exception e) {
            String str = f15211a;
            C3168f.m9506d(str, "doInBackground: exception : " + e.getMessage());
            inputStream = null;
        }
        String str2 = f15211a;
        C3168f.m9509a(str2, "doInBackground: get bks from hms tss cost : " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
        return inputStream;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(InputStream inputStream) {
        String str = f15211a;
        C3168f.m9509a(str, "onPostExecute: current thread name is : " + Thread.currentThread().getName());
        if (inputStream == null) {
            C3168f.m9506d(f15211a, "get bks from tss error , result is null");
        } else {
            C3173d.m9490a(inputStream);
        }
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        String str = f15211a;
        C3168f.m9509a(str, "onPreExecute: current thread name is : " + Thread.currentThread().getName());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onProgressUpdate(Integer... numArr) {
        String str = f15211a;
        C3168f.m9508b(str, "onProgressUpdate: current thread name is : " + Thread.currentThread().getName());
    }
}
