package mirror.android.media;

import android.os.IInterface;
import mirror.RefClass;
import mirror.RefStaticMethod;
import mirror.RefStaticObject;

/* loaded from: classes.dex */
public class AudioManager {
    public static Class<?> TYPE = android.media.AudioManager.class;
    public static RefStaticMethod getService;
    public static RefStaticObject<IInterface> sService;

    static {
        RefClass.load(AudioManager.class, android.media.AudioManager.class);
    }
}
