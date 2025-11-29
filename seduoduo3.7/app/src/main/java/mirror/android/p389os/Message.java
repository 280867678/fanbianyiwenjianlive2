package mirror.android.p389os;

import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefStaticMethod;

/* renamed from: mirror.android.os.Message */
/* loaded from: classes.dex */
public class Message {
    public static Class<?> TYPE = android.os.Message.class;
    @MethodParams({int.class})
    public static RefStaticMethod<Void> updateCheckRecycle;

    static {
        RefClass.load(Message.class, android.os.Message.class);
    }
}
