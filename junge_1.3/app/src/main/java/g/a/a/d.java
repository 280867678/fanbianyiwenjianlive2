package g.a.a;

import android.database.SQLException;
import android.util.Log;

/* loaded from: classes.dex */
public class d extends SQLException {
    public d(String str) {
        super(str);
    }

    public d(String str, Throwable th) {
        super(str);
        try {
            initCause(th);
        } catch (Throwable th2) {
            Log.e("greenDAO", "Could not set initial cause", th2);
            Log.e("greenDAO", "Initial cause is:", th);
        }
    }

    public d(Throwable th) {
        try {
            initCause(th);
        } catch (Throwable th2) {
            Log.e("greenDAO", "Could not set initial cause", th2);
            Log.e("greenDAO", "Initial cause is:", th);
        }
    }
}
