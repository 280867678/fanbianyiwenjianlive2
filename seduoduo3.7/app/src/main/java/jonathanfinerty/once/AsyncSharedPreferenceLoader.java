package jonathanfinerty.once;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public class AsyncSharedPreferenceLoader {

    /* renamed from: a */
    public final Context f40145a;

    /* renamed from: b */
    public final AsyncTask<String, Void, SharedPreferences> f40146b = new AsyncTask<String, Void, SharedPreferences>() { // from class: jonathanfinerty.once.AsyncSharedPreferenceLoader.1
        /* renamed from: a */
        public SharedPreferences doInBackground(String... strArr) {
            return AsyncSharedPreferenceLoader.this.f40145a.getSharedPreferences(strArr[0], 0);
        }
    };

    public AsyncSharedPreferenceLoader(Context context, String str) {
        this.f40145a = context;
        this.f40146b.execute(str);
    }

    /* renamed from: a */
    public SharedPreferences m4449a() {
        try {
            return this.f40146b.get();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }
}
