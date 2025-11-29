package mirror.android.app.job;

import android.annotation.TargetApi;
import android.os.IBinder;
import android.os.PersistableBundle;
import mirror.RefClass;
import mirror.RefInt;
import mirror.RefObject;

@TargetApi(21)
/* loaded from: classes.dex */
public class JobParameters {
    public static Class<?> TYPE = android.app.job.JobParameters.class;
    public static RefObject<IBinder> callback;
    public static RefObject<PersistableBundle> extras;
    public static RefInt jobId;

    static {
        RefClass.load(JobParameters.class, android.app.job.JobParameters.class);
    }
}
